import java.util.Arrays;
class Solution {
    public int first(int[] arr,int x){ int n = arr.length;
          int low = 0;
          int high = n-1;
          int first = -1;
          while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==x){
                first = mid;
                high = mid-1;
            }
            else if(arr[mid] < x){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
          }
          return first;
    } 
    public int last(int[] arr,int x){ int n = arr.length;
        int low = 0;
        int high = n-1;
        int last = -1;
         while(low<=high){
            int mid = (low+high)/2;
            if(arr[mid]==x){
                last = mid;
                low = mid+1;
            }
            else if(arr[mid] > x){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
          }
          return last;
    }
    
    public int[] searchRange(int[] arr, int x) {
       
           int floor = first(arr, x);
        int ceil = last(arr, x);

        return new int[]{floor, ceil};
    }
}