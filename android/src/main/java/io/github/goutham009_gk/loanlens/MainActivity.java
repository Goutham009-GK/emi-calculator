package io.github.goutham009_gk.loanlens;

import android.app.Activity;
import android.content.*;
import android.os.Bundle;
import android.util.Base64;
import android.view.WindowInsets;
import android.webkit.*;
import android.widget.Toast;
import java.io.*;

public class MainActivity extends Activity {
    private static final String ROOT = "https://loanlens.invalid/";
    private WebView page;
    private byte[] pending;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        page = new WebView(this);
        setContentView(page);
        findViewById(android.R.id.content).setOnApplyWindowInsetsListener((v, i) -> {
            v.setPadding(i.getSystemWindowInsetLeft(), i.getSystemWindowInsetTop(),
                         i.getSystemWindowInsetRight(), i.getSystemWindowInsetBottom());
            return i.consumeSystemWindowInsets();
        });
        WebSettings settings = page.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setBlockNetworkLoads(true);
        page.setWebChromeClient(new WebChromeClient());
        page.addJavascriptInterface(new Device(), "Device");
        page.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest req) {
                return true;
            }
            @Override public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest req) {
                String url = req.getUrl().toString();
                try {
                    if (url.equals(ROOT + "index.html"))
                        return asset("index.html", "text/html");
                    if (url.equals(ROOT + "lens-192.png"))
                        return asset("lens-192.png", "image/png");
                    if (url.equals(ROOT + "manifest.webmanifest"))
                        return asset("manifest.webmanifest", "application/manifest+json");
                } catch (IOException ignored) {}
                return new WebResourceResponse("text/plain", "UTF-8", null);
            }
            @Override public void onPageFinished(WebView v, String url) {
                if (url.equals(ROOT + "index.html")) v.evaluateJavascript(
                    "download=(data,type,ext)=>{const reader=new FileReader();" +
                    "reader.onload=()=>Device.save(reader.result.split(',')[1],ext);" +
                    "reader.onerror=()=>alert('Export failed');reader.readAsDataURL(new Blob([data]))};" +
                    "document.getElementById('send').onclick=()=>Device.share(document.getElementById('summaryText').value);" +
                    "Object.defineProperty(navigator,'share',{configurable:true,value:async o=>Device.share(o.text)});",
                    null);
            }
        });
        page.loadUrl(ROOT + "index.html");
    }

    private WebResourceResponse asset(String name, String type) throws IOException {
        return new WebResourceResponse(type, type.startsWith("image") ? null : "UTF-8", getAssets().open(name));
    }

    public class Device {
        @JavascriptInterface public void share(String text) {
            runOnUiThread(() -> startActivity(Intent.createChooser(
                new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text),
                "Share LoanLens summary")));
        }

        @JavascriptInterface public void save(String encoded, String ext) {
            if (!"pdf".equals(ext) && !"xlsx".equals(ext)) return;
            byte[] bytes = Base64.decode(encoded, Base64.DEFAULT);
            runOnUiThread(() -> {
                if (pending != null) return;
                pending = bytes;
                String type = "pdf".equals(ext) ? "application/pdf" :
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                try {
                    startActivityForResult(new Intent(Intent.ACTION_CREATE_DOCUMENT)
                        .addCategory(Intent.CATEGORY_OPENABLE).setType(type)
                        .putExtra(Intent.EXTRA_TITLE, "LoanLens." + ext), 42);
                } catch (ActivityNotFoundException e) {
                    pending = null;
                    message("No document picker available");
                }
            });
        }
    }

    private void message(String text) {
        Toast.makeText(this, text, Toast.LENGTH_SHORT).show();
    }

    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request != 42) return;
        byte[] bytes = pending;
        pending = null;
        if (result != RESULT_OK || data == null || data.getData() == null) return;
        if (bytes == null) { message("Please export again"); return; }
        new Thread(() -> {
            try (OutputStream out = getContentResolver().openOutputStream(data.getData())) {
                if (out == null) throw new IOException();
                out.write(bytes);
            } catch (Exception e) {
                runOnUiThread(() -> message("Could not save file"));
                return;
            }
            runOnUiThread(() -> message("File saved"));
        }).start();
    }

    @Override public void onBackPressed() {
        page.evaluateJavascript("(()=>{const d=document.querySelector('dialog[open]');if(d)d.close();return !!d})()",
            closed -> { if (!"true".equals(closed)) finish(); });
    }

    @Override protected void onDestroy() {
        page.destroy();
        super.onDestroy();
    }
}
