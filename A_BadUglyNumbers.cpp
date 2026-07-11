//1326A
#include <iostream>
#include <string>
using namespace std;
int main(){
    int t=0;
    cin>>t;
    string s[t];
    for(int i=0;i<t;i++){
        int n;
        cin>>n;
        if(n>=2&&n<=100000){
            s[i]="2";
            while(s[i].length()!=n)
                s[i]+="3";
        }else
            s[i]="-1";
    }
    for(int i=0;i<t;i++)
    cout<<s[i]<<endl;
}