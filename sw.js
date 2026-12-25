const CACHE='emi-calculator-v15';
const url=path=>new URL(path,self.registration.scope).href;
const index=url('./index.html');
const assets=['manifest.webmanifest','icon.svg','lens-192.png','lens-512.png'].map(url);
self.addEventListener('install',event=>event.waitUntil((async()=>{
 const cache=await caches.open(CACHE);
 await cache.add(new Request(index,{cache:'reload'}));
 await Promise.allSettled(assets.map(src=>cache.add(new Request(src,{cache:'reload'}))));
 await self.skipWaiting();
})()));
self.addEventListener('activate',event=>event.waitUntil((async()=>{
 for(const key of await caches.keys()){
  if(key.startsWith('emi-calculator-')&&key!==CACHE)await caches.delete(key);
 }
 await self.clients.claim();
})()));
async function navigate(request){
 const cache=await caches.open(CACHE);
 const controller=new AbortController();
 const timeout=setTimeout(()=>controller.abort(),5000);
 let response;
 try{
  response=await fetch(request,{cache:'no-store',signal:controller.signal});
  if(response.ok&&!response.redirected&&response.headers.get('content-type')?.includes('text/html')){
   await cache.put(index,response.clone()).catch(()=>{});
   return response;
  }
 }catch{}finally{clearTimeout(timeout)}
 return await cache.match(index)||response||Response.error();
}
self.addEventListener('fetch',event=>{
 const req=event.request;
 if(req.method!=='GET')return;
 const target=new URL(req.url);
 target.search='';
 if(req.mode==='navigate'&&[url('./'),index].includes(target.href)){
  event.respondWith(navigate(req));
 }else if(assets.includes(target.href)){
  event.respondWith(caches.open(CACHE).then(async cache=>await cache.match(target.href)||fetch(req)));
 }
});
