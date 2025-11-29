#include <iostream>
#include <string>
using namespace std;

int main() {
    int t;
    cin >> t;
    string r[t];
    
    for (int i = 0; i < t; i++) {
        int n;
        cin >> n;
        string w;
        cin >> w;
        string c = "bcd", v = "ae";
        
        if (n >= 4)
            r[i] = w.substr(0, 2);
        else if (n <= 3)
            r[i] = w;
            
        for (int j = 2; j < n - 1; j++) {
            if (c.find(w[j]) != string::npos && c.find(w[j + 1]) != string::npos)
                r[i] += w[j];
            else if (j + 3 == n) {
                r[i] += "." + w.substr(j);
                j += 3;
            }
            else {
                r[i] += ".";
                r[i] += w[j];
                j++;
                r[i] += w[j];
            }
        }
    }
    
    for (int i = 0; i < t; i++) {
        cout << r[i] << endl;
    }
    
    return 0;
}