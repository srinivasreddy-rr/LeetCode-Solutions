class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n==0){
            return 0;
        }
        int longest = 1;
        HashSet<Integer> obj = new HashSet<>();
        for(int i = 0;i<n;i++){
            obj.add(nums[i]);
        }
        for(int it : obj){
    if(!obj.contains(it-1)){
    int count = 1;
    int x = it;
    while(obj.contains(x+1)){
        x++;
        count++;
    }
    longest = Math.max(longest,count);
    }
}
return longest;
    }
}