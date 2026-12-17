class Solution {
    public boolean search(int[] nums, int k) {
          int n = nums.length;
       int low = 0;
       int high = n-1;
      boolean ans = false;
    while (low <= high) {
    int mid = (low + high) / 2;

    if (nums[mid] == k) {
       ans = true;
       break;
    }
    else if (nums[low] == nums[mid] && nums[mid] == nums[high]){
        low++;
        high--;
        continue;
    }
    else if (nums[low] <= nums[mid]) {
        if (nums[low] <= k && k <= nums[mid]){
            high = mid-1;
        }
        else{
            low = mid+1;
        }
    }
    else {
         if (nums[mid] <= k && k <= nums[high]){
            low = mid+1;
        }
        else{
          high = mid-1;
        }
    }
}
return ans;
    }
}