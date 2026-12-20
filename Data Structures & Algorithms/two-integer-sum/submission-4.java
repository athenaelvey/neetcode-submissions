class Solution {
    public int[] twoSum(int[] nums, int target) {
        
        int[] answer = {0, 0};

        for(int i = 0; i < nums.length; i ++)
        {
            int attemptOne = nums[i];

            for(int j = 1; j < nums.length; j ++)
            {
                int attemptTwo = nums[j];

                if(attemptOne + attemptTwo == target && i != j)
                {
                    if( i < j || i == j)
                    {
                        answer[0] = i;
                        answer[1] = j;
                    }

                    else
                    {
                        answer[0] = j;
                        answer[1] = i;
                    }
                }

            }
        }

        return answer;
    }
}
