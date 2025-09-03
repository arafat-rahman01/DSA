<<<<<<< HEAD
#include<iostream>
#include<vector>
using namespace std;

void merge(vector<int>& arr,int st,int mid,int end){   // T.C=O(n)
    vector<int>temp;
    int i=st,j=mid+1;

    while (i<=mid && j<=end)
    {
        if(arr[i]<=arr[j]){                 //>= Order change
            temp.push_back(arr[i]);
            i++;
        }else{
            temp.push_back(arr[j]);
            j++;
        }
    }
    while (i<=mid)
    {
        temp.push_back(arr[i]);
        i++;
    }
    while (j<=end)
    {
        temp.push_back(arr[j]);
        j++;
    }
    for(int idx=0;idx<temp.size();idx++){
        arr[idx+st]=temp[idx];
    }
    
    
}

void mergeSort(vector<int>& arr,int st,int end){
    if(st<end){
        int mid=st+(end-st)/2;

        mergeSort(arr,st,mid);  //recurtion
        mergeSort(arr,mid+1,end); //recurtion

        merge(arr,st,mid,end);  //Backtaking
    }
}

int main(){
    vector<int>arr={12,31,35,8,32,17};
    mergeSort(arr, 0, arr.size()-1);
    for(int val:arr){
        cout<<val<<" ";
    }
    return 0;
=======
#include<iostream>
#include<vector>
using namespace std;

void merge(vector<int>& arr,int st,int mid,int end){
    vector<int>temp;
    int i=st,j=mid+1;

    while (i<=mid && j<=end)
    {
        if(arr[i]<=arr[j]){
            temp.push_back(arr[i]);
            i++;
        }else{
            temp.push_back(arr[j]);
            j++;
        }
    }
    while (i<=mid)
    {
        temp.push_back(arr[i]);
        i++;
    }
    while (j<=end)
    {
        temp.push_back(arr[j]);
        j++;
    }
    for(int idx=0;idx<temp.size();idx++){
        arr[idx+st]=temp[idx];
    }
    
    
}

void mergeSort(vector<int>& arr,int st,int end){
    if(st<end){
        int mid=st+(end-st)/2;

        mergeSort(arr,st,mid);
        mergeSort(arr,mid+1,end);

        merge(arr,st,mid,end);
    }
}

int main(){
    vector<int>arr={12,31,35,8,32,17};
    mergeSort(arr, 0, arr.size()-1);
    for(int val:arr){
        cout<<val<<" ";
    }
    return 0;
>>>>>>> dcf7698f78d5fba492694336eb35f5b07dbfe5cb
}