#include <iostream>
#include <vector>

using namespace std;

int main() {
    vector<int> units = {180, 220, 195, 310, 275, 200};
    int n = units.size();
    int sum = 0;
    int peak = 1;
    int maxi = units[0];
    int count = 0;
    double average;

    for(int i=0; i<n; i++) {
        sum += units[i];
        if(units[i] > maxi) {
            maxi = units[i];
            peak = i+1;
        }
    }

    average = (double)sum / n;

    for(int i=0; i<n; i++) {
        if(units[i] > average) {
            count++;
        }
    }

    cout <<"Average : "<<average<< endl;
    cout<<"Maximum Unit : "<<maxi<<endl;
    cout << "Peak Month : "<< peak <<endl;
    cout << "Above-Average: " << count << endl;

    return 0;
}