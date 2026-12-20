class Solution {
    public boolean findAnagram(String s, String t)
    {
        ArrayList<Character> stringOneArray = new ArrayList<>();
        ArrayList<Character> stringTwoArray = new ArrayList<>();

        if(s.length() != t.length())
            return false;
        
        for(int i = 0; i < s.length(); i ++)
        {
            stringOneArray.add(s.charAt(i));
        }

        for(int j = 0; j < t.length(); j++)
        {
            stringTwoArray.add(t.charAt(j));
        }

        Collections.sort(stringOneArray);
        Collections.sort(stringTwoArray);

        for(int i = 0; i < stringOneArray.size(); i ++)
        {
            if(stringOneArray.get(i) != stringTwoArray.get(i))
                return false;
        }

        return true;
    
    }

    public boolean checkRepeated(List<String> ls1, List<String> ls2)
    {

        if(ls1.size() != ls2.size())
            return true;

        for(int i = 0; i < ls1.size(); i++)
        {
            if(!ls1.contains(ls2.get(i)))
                return true;
        }

        return false;
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        
        List<List<String>> answer = new ArrayList<>();

        for(int i = 0; i < strs.length; i ++)
        {
            String str1 = strs[i];
            List<String> subAnswer = new ArrayList<>();
            subAnswer.add(str1);

            for(int j = 0; j < strs.length; j ++)
            {
                String str2 = strs[j];

                if(i != j)
                {                  
                    if(findAnagram(str1, str2))
                    {    
                        subAnswer.add(str2);
                    }
                }
            }

            boolean addAnswer = true;
            for(int k = 0; k < answer.size(); k ++)
            {
                if(!checkRepeated(answer.get(k), subAnswer))
                    addAnswer = false;
            }

            if(addAnswer)
                answer.add(subAnswer);
        }

    return answer;

    }

    
}
