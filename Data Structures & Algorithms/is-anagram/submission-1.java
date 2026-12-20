class Solution {
    public boolean isAnagram(String s, String t) {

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
}
