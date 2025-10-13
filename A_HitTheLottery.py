#Solution to problem  996A
n=int(input())
c1=c5=c10=c20=c100=0
if 1<=n<=pow(10,9):
    if(n>=100):
        c100=n//100
        n%=100
    if(n>=20):
        c20=n//20
        n%=20
    if(n>=10):
        c10=n//10
        n%=10
    if(n>=5):
        c5=n//5
        n%=5
    if(n>=1):
        c1=n
s=c1+c5+c10+c20+c100
print(s)