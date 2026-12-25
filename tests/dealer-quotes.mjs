import {readFileSync} from 'node:fs';
import assert from 'node:assert/strict';
const script=readFileSync('index.html','utf8').split('<script>')[1].split('</script>')[0];
new Function(script);
const quote=new Function(script.slice(script.indexOf('function quoteMath('),script.indexOf('(()=>{\n const rows='))+';return quoteMath')();
for(const n of [1,12,18,24,60,611]){
 const payment=Math.ceil(8000000/n)+10000;
 const x=quote(10000000,2000000,payment,n,0,0,null,false);
 assert.equal(x.total,payment*n+2000000);
 assert.equal(x.cost,payment*n-8000000);
 let balance=x.principal;
 for(let i=0;i<n;i++)balance=balance*(1+x.reducing/1200)-payment;
 assert.ok(Math.abs(balance)<0.01);
 for(const flat of [true,false]){
  const rate=flat?x.flatRate:x.reducing;
  assert.equal(quote(10000000,2000000,payment,n,0,0,rate,flat).gap,0);
 }
}
const withFees=quote(10000000,2000000,770000,12,400000,25000,10,true);
assert.equal(withFees.gap,0);
assert.equal(withFees.principal,8400000);
assert.equal(withFees.total,11265000);
assert.equal(withFees.cost,1265000);
assert.equal(quote(120000,0,10000,12,0,0,0,false).reducing,0);
assert.equal(quote(120001,0,10000,12,0,0,0,false).reducing,null);


// Same cash price, different deposits. Equal outlay must remain a tie.
const first=quote(10000000,2000000,750000,12,0,0,10,true);
const second=quote(10000000,3000000,500000,16,0,0,10,true);
assert.equal(first.total,second.total);
assert.equal(first.principal-second.principal,1000000);
const known=quote(10000000,2000000,750000,12,100000,25000,10,true);
assert.equal(first.gap-known.gap,100000);
assert.equal(known.total-first.total,25000);
assert.equal(known.implied,first.implied);
