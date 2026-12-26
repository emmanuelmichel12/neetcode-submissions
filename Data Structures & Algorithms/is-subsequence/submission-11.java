class Solution {
    public boolean isSubsequence(String s, String t) {

        int i = 0;

        if(s.isEmpty())
        {
            return true;
        }


        for(int j = 0; j < t.length(); j++)
        {
            if(i == s.length())
            {
                return true;
            }
            if(s.charAt(i) == t.charAt(j))
            {
                i++;
            }
        }

        boolean val = (i == s.length()) ? true : false;

        return val;
        
    }
}