class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;
        else
        {
            char str1[] = s.toCharArray();
            char str2[] = t.toCharArray();

            Arrays.sort(str1);
            Arrays.sort(str2);

            String salph = new String(str1);
            String talph = new String(str2);

            for(int i = 0; i < salph.length(); i ++)
            {
                if(salph.charAt(i) != talph.charAt(i))
                    return false;
            }
        }

        return true;
    }
}
