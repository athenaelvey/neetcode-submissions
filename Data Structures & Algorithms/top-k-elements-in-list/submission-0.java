class Solution {

    public int getFrequency(List<Integer> num, int target)
    {
        int freq = 0;

        for(int i = 0; i < num.size(); i++)
        {
            if(num.get(i) == target)
                freq++;
        }

        return freq;
    }

    public int[] topKFrequent(int[] nums, int k) {

        List<Integer> numsApp = new ArrayList<>();
        List<Integer> answer = new ArrayList<>();

        for(int i = 0; i < nums.length; i++)
        {
            numsApp.add(nums[i]);
        }

        for(int j = 0; j < k; j++)
        {
            int highestFreq = 0;
            int highestNum = 0;

            for(int i = 0; i < numsApp.size(); i++)
            {
                int currFreq = getFrequency(numsApp, numsApp.get(i));

                if(currFreq > highestFreq)
                {
                    highestFreq = currFreq;
                    highestNum = numsApp.get(i);
                }
            }

            answer.add(highestNum);

            final int numToRemove = highestNum;
            numsApp.removeIf(n -> n == numToRemove);
        }

        int[] intAnswer = answer.stream()
                                 .mapToInt(Integer::intValue)
                                 .toArray();

        return intAnswer;
    }
}