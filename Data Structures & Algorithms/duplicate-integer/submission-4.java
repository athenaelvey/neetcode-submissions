class Solution {
    public boolean hasDuplicate(int[] nums) {
        
        int ind = 0;

        while(ind != nums.length)
        {
            int temp = nums[ind];
            int count = 0;
            
            for(int i = 0; i < nums.length; i++)
            {
                if(temp == nums[i])
                    count++;
                if(count > 1)
                    return true;
            }
            ind++;
        }
        return false;
    }
}