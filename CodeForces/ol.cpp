#include<bits/stdc++.h>
using namespace std;
int main(){
    int T; cin >> T;
    while (T--) {
        int n; cin >> n;         
        int freq[10] = {0};   
        int found = 0;
        for (int i = 1; i <= n; i++) {
            int x; cin >> x;
            freq[x]++; 
            if (!found && freq[0] >= 3 && freq[1] >= 1 &&
                freq[2] >= 2 && freq[3] >= 1 && freq[5] >= 1) {
                cout << i << endl;
                found = 1;
            }
        }
        if (!found) cout << 0 << endl; 
    }
}
