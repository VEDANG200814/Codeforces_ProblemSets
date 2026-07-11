//1915C
#include <iostream>
#include <cmath>
#include <vector>
using namespace std;
int main(){
    int t;
    cin>>t;
    vector <string> a(t);
    long long n, s, k;
    for(int i=0;i<t;i++){
        cin>>n;
        s=0;
        for(int j=1;j<=n;j++){
            cin>>k;
            s+=k;
        }
        long long root=(long long)sqrt(s);
        if(s==root*root)
        a[i] ="YES";
        else
        a[i] ="NO";
    } 
    for (int i=0;i<t;i++)
    cout<<a[i]<<endl;
}