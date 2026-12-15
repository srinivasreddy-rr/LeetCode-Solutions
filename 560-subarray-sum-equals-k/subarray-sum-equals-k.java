class Solution {
    public int subarraySum(int[] arr, int k) {
       HashMap<Integer,Integer> presum = new HashMap<>();
       int sum = 0;
       int maxlen = 0;
       int count = 0;
       for(int i = 0;i<arr.length;i++){
            sum += arr[i];
            if(sum == k){
                count++;
            }
            int rem = sum-k;
            if (presum.containsKey(rem)) {
    count += presum.get(rem);
}
            
             presum.put(sum, presum.getOrDefault(sum, 0) + 1);
        
       }
       return count;
    }
}