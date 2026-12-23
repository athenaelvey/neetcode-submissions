class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> number = new HashMap<>();

        int[] result = new int[2];
        
        for(int j = 0; j < nums.length; j ++)
        {
            int comp = target - nums[j];
            if(number.containsKey(comp))
            {
                if(number.get(comp) < j)
                {
                    result[0] = number.get(comp);
                    result[1] = j;
                }
                else
                {
                    result[0] = j;
                    result[1] = number.get(comp);
                }
            }
            else
            {
                number.put(nums[j], j);
            }
        }
        return result;
    }
}
