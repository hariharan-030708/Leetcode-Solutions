class Solution {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int temp;
        for(int i=0; i<n; i++) {
            nums[i] = nums[i] * nums[i];
        }
        for(int i=0; i<n; i++) {
            for(int j=i+1; j<n; j++) {
                if(nums[j] < nums[i]) {
                    temp = nums[j];
                    nums[j] = nums[i];
                    nums[i] = temp;
                }
            }
        }
        return nums;
    }
}
