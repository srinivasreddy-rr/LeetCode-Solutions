class Solution {
    public int singleNonDuplicate(int[] arr) {
        HashMap<Integer, Integer> obj = new HashMap<>();
        int n = arr.length;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            obj.put(arr[i], obj.getOrDefault(arr[i], 0) + 1);
        }
        for (int i = 0; i < n; i++) {
            if (obj.get(arr[i]) == 1) {
                ans = arr[i];
                break;
            }
        }
        return ans;
    }
}