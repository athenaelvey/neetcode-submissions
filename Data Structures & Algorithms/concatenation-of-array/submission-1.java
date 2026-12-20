class Solution {
    public int[] getConcatenation(int[] nums) {
        int size = 2*nums.length;
        int ogSize = nums.length;
        int[] ans = new int[size];

        for(int i = 0; i < ogSize; i ++)
        {
            ans[i] = nums[i];
            ans[i + ogSize] = nums[i];
        }

        return ans;
    }
}