package io.github.goutham009_gk.loanlens;

import android.app.Activity;
import android.content.*;
import android.os.Bundle;
import android.util.Base64;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.webkit.*;
import android.widget.Toast;
import java.io.*;

public class MainActivity extends Activity {
    private static final String ROOT = "https://loanlens.invalid/";
    private WebView page;
    private byte[] pending;
    private FrameLayout surface;
    private final Paint dock = new Paint();

    private void applyBars(boolean dark) {
        int top = dark ? 0xff0d1422 : 0xfff1f5f7;
        int bottom = dark ? 0xff162739 : 0xffffffff;
        dock.setColor(bottom);
        surface.setBackgroundColor(top);
        surface.invalidate();
        if (page != null) page.setBackgroundColor(top);
        if (Build.VERSION.SDK_INT >= 30) {
            int mask = WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                     | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
            getWindow().getInsetsController().setSystemBarsAppearance(dark ? 0 : mask, mask);
        } else {
            View decor = getWindow().getDecorView();
            int mask = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            decor.setSystemUiVisibility((decor.getSystemUiVisibility() & ~mask) | (dark ? 0 : mask));
        }
        if (Build.VERSION.SDK_INT < 35) {
            getWindow().setStatusBarColor(top);
            getWindow().setNavigationBarColor(bottom);
        }
    }

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        long launch = android.os.SystemClock.elapsedRealtime();
        boolean dark = getPreferences(MODE_PRIVATE).getBoolean("dark", false);
        surface = new FrameLayout(this) {
            @Override protected void onDraw(Canvas canvas) {
                super.onDraw(canvas);
                canvas.drawRect(0, getHeight() - getPaddingBottom(), getWidth(), getHeight(), dock);
            }
        };
        surface.setWillNotDraw(false);
        android.widget.TextView loading = new android.widget.TextView(this);
        loading.setGravity(android.view.Gravity.CENTER);
        loading.setTextSize(22);
        loading.setTextColor(dark ? 0xff63e1c9 : 0xff006e61);
        loading.setText("LoanLens");
        surface.addView(loading);
        setContentView(surface);
        if (Build.VERSION.SDK_INT >= 29) getWindow().setNavigationBarContrastEnforced(false);
        applyBars(dark);
        surface.setOnApplyWindowInsetsListener((v, i) -> {
            v.setPadding(i.getSystemWindowInsetLeft(), i.getSystemWindowInsetTop(),
                         i.getSystemWindowInsetRight(), i.getSystemWindowInsetBottom());
            return i.consumeSystemWindowInsets();
        });
        // Let Android render the native launch view before initializing the WebView provider.
        surface.post(() -> openCalculator(loading, launch, dark));
    }

    private void openCalculator(android.widget.TextView loading, long launch, boolean dark) {
        if (isDestroyed() || isFinishing()) return;
        page = new WebView(this);
        surface.addView(page);
        loading.setBackgroundColor(dark ? 0xff0d1422 : 0xfff1f5f7);
        applyBars(dark);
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
                    "(()=>{const sync=()=>Device.theme(document.body.classList.contains('dark'));" +
                    "new MutationObserver(sync).observe(document.body,{attributes:true,attributeFilter:['class']});sync()})();" +
                    "download=(data,type,ext)=>{const reader=new FileReader();" +
                    "reader.onload=()=>Device.save(reader.result.split(',')[1],ext);" +
                    "reader.onerror=()=>alert('Export failed');reader.readAsDataURL(new Blob([data]))};" +
                    "document.getElementById('send').onclick=()=>Device.share(document.getElementById('summaryText').value);" +
                    "Object.defineProperty(navigator,'share',{configurable:true,value:async o=>Device.share(o.text)});",
                    null);
                v.evaluateJavascript("document.getElementById('emi') && !!document.getElementById('emi').textContent", result -> {
                    if (isDestroyed()) return;
                    if (!"true".equals(result)) {
                        loading.bringToFront();
                        loading.setText("Calculator unavailable. Update Android System WebView and reopen LoanLens.");
                        return;
                    }
                    // Do not mutate the view hierarchy during a WebView draw callback.
                    surface.removeView(loading);
                    v.postVisualStateCallback(1, new WebView.VisualStateCallback() {
                        @Override public void onComplete(long id) {
                            if (isDestroyed()) return;
                            // A visual-state callback guarantees the NEXT draw contains
                            // the committed DOM. Request that frame even on an idle page.
                            v.post(() -> {
                                if (isDestroyed()) return;
                                surface.invalidate();
                                v.invalidate();
                                v.postOnAnimationDelayed(() -> {
                                    if (isDestroyed()) return;
                                    v.invalidate();
                                    reportFullyDrawn();
                                }, 120);
                            });
                            android.util.Log.i("LoanLens", "Ready ms " + (android.os.SystemClock.elapsedRealtime()-launch));
                        }
                    });
                });
            }
        });
        page.loadUrl(ROOT + "index.html");
    }

    private WebResourceResponse asset(String name, String type) throws IOException {
        return new WebResourceResponse(type, type.startsWith("image") ? null : "UTF-8", getAssets().open(name));
    }

    public class Device {
        @JavascriptInterface public void theme(boolean dark) {
            runOnUiThread(() -> {
                if (isDestroyed()) return;
                applyBars(dark);
                getPreferences(MODE_PRIVATE).edit().putBoolean("dark", dark).apply();
            });
        }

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
        if (page == null) { finish(); return; }
        page.evaluateJavascript("(()=>{const d=document.querySelector('dialog[open]');if(d)d.close();return !!d})()",
            closed -> { if (!"true".equals(closed)) finish(); });
    }

    @Override protected void onDestroy() {
        if (page != null) { surface.removeView(page); page.destroy(); }
        super.onDestroy();
    }
}
