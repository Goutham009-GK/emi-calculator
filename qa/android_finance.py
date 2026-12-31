import decimal, json, subprocess, random
from decimal import Decimal as D
decimal.getcontext().prec=60
html=open('index.html').read()
js=html[html.index('function schedule('):html.index('const plans=new Map()')]+html[html.index('function quoteMath('):html.index('(()=>{',html.index('function quoteMath('))]
js+='function actual(P,rate,n,flat,extra,once,when){const r=rate/1200;'+next(x for x in html.splitlines() if 'const emi=flat?' in x)+'return schedule(P,rate,n,flat,emi,extra,once,when)}'
js+="""
const xs=JSON.parse(require('fs').readFileSync(0,'utf8'));
for(const a of xs){
 const x=actual(...a);
 const q=quoteMath(10400000,3000000,a[0],a[2],10000,5000,a[1],a[3]);
 console.log(JSON.stringify([x.emi,x.term,x.paid,x.interest,x.rows.at(-1).end,x.rows.reduce((s,y)=>s+y.principal,0),x.used,q]));
}
"""
rng=random.Random(2026)
cases=[[74000,12,12,False,0,0,0],[5000000,8.5,360,False,5000,0,0],[1000000000,100,480,False,0,0,0],[500000,14,60,False,0,500000,6]]
for i in range(12000):
 P=rng.randint(1000,100000000)
 n=rng.choice([1,6,12,18,24,60,120,240,360,480,611])
 cases.append([P,rng.choice([0,0.001,7.25,12,36,99.99,100]),n,bool(i%2),rng.choice([0,0,5000,P//10]),rng.choice([0,0,P//3,P]),rng.randint(1,n)])
out=subprocess.check_output(['node','-e',js],input=json.dumps(cases).encode()).splitlines()
assert len(out)==len(cases)
bad=[];quotes=0
for a,line in zip(cases,out):
 P,rate,n,flat,extra,once,when=a
 r=D(str(rate))/1200
 emi=D(P)/n+P*r if flat else D(P)/n if not r else P*r/(1-(1+r)**-n)
 bal=D(P);paid=interest=used=D(0)
 for i in range(1,n+1):
  due=bal*(1+r*n if flat else 1+r)
  if i==when:used=min(D(once),max(D(0),due-emi-extra))
  payment=min(due,emi+extra+(once if i==when else 0))
  cost=payment*r*n/(1+r*n) if flat else bal*r
  paid+=payment;interest+=cost;bal-=payment-cost
  if bal<D('0.0000001'):break
 *actual,q=json.loads(line)
 expected=[emi,i,paid,interest,0,P,used]
 if any(abs(D(str(v))-w)>D('0.005') for v,w in zip(actual,expected)):bad.append((a,actual,list(map(float,expected))))
 ok=q['principal']==7410000 and q['cost']==P*n+3005000-10400000
 if P*n>=7410000:
  t=D(str(q['reducing']))/1200
  ok &= abs(P*((1-(1+t)**-n)/t if t else n)-7410000)<D('0.5')
 else:ok &= q['reducing'] is None
 quotes+=int(ok)
print('loans',len(out),'failed',len(bad),'quotes passed',quotes,'examples',bad[:2])
assert not bad and quotes==len(out)
