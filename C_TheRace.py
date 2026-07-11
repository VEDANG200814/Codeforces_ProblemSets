#Solution to Problem 48C
n=int(input())
f=0
# l={}
s="not unique"
a=tuple(map(int,input().split()))
for i in range(n-1):
    if a[i+1]-a[i]!=1:
        f=1
        s="unique"
if f==1:
    print(s)
    print((a[n-1])+(a[n-2]-a[n-3]))
else:
    print(s)