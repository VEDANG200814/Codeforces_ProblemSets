#include <iostream>
using namespace std;
int main(){
    long long n=0,k=0;
    cin>>n;
    cin>>k;
    if(n%2==0){
        if(n/2>=k)
        cout<<2*k-1<<endl;
        else
        cout<<k-(n-k)<<endl;
    }
    else{
        if(n/2+1>=k)
        cout<<2*k-1<<endl;
        else
        cout<<k-(n-k+1)<<endl;
    }
    return 0;
}