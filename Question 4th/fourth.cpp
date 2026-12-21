#include <iostream>
#include <vector>
#include <unordered_map>
using namespace std;

int main() {
    vector<int> tags = {3, 1, 3, 2, 1, 3, 4};
    int n = tags.size();

    unordered_map<int, int> mp;

    for(int i = 0; i < n; i++) {
        mp[tags[i]]++;
    }

    for(int i = 0; i < n; i++) {
        if(mp[tags[i]] > 0) {
            cout << tags[i] << " : " << mp[tags[i]] <<endl;
            mp[tags[i]] = 0;
        }
    }

    return 0;
}