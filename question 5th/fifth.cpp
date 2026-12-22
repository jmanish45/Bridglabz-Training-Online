#include <iostream>
#include <vector>
using namespace std;

int main() {
    vector<int> packs = {1, 2, 4, 5, 6};
    int n = packs.size() + 1;
    int expectedSum = n * (n + 1) / 2;
    int actualSum = 0;

    for(int i = 0; i < packs.size(); i++) {
        actualSum += packs[i];
    }
    int missing = expectedSum - actualSum;

    cout << "Missing Pack Number: " << missing << endl;
    return 0;
}