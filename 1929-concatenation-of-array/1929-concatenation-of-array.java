class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int a = 2*n;
        int[] ans = new int[a];
        for(int i=0; i<n; i++) {
            ans[i] = nums[i];
        }
        for(int i=0; i<n; i++) {
            ans[i+n] = nums[i];
        }
        return ans;
    }
}