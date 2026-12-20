#include <iostream>
#include <vector>
using namespace std;

int main() {
    vector<int> readings = {-11, -15, 6, 9, 7, 11};
    int n = readings.size();
    bool danger = false;

    for(int i = 0; i < n; i++) {
        if(readings[i] < -10) {
            cout << "Sensor glitch: " << readings[i]<< endl;
            continue;
        }

        if(readings[i] > 8) {
            cout << "Danger at Reading #"
                 << i+1 << " (" << readings[i] << ")" << endl;
            danger = true;
            break;
        }
    }

    if(!danger) {
        cout << "All Safe" << endl;
    }

    return 0;
}