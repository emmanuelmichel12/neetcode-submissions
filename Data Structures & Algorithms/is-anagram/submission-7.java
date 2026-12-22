class Solution {
    public boolean isAnagram(String s, String t) {

        int sLen = s.length();
        int tLen = t.length();

        if(sLen != tLen)
        {
            return false;
        }

        Map<Character, Integer> sMap = new HashMap <>();
        Map<Character, Integer> tMap = new HashMap <>();

        for(int i = 0; i < s.length(); i++)
        {
            char key = s.charAt(i);
            sMap.put(key , sMap.getOrDefault(key, 0) + 1);
        }

        for(int i = 0; i < t.length(); i++)
        {
            char key = t.charAt(i);
            tMap.put(key , tMap.getOrDefault(key, 0) + 1);
        }

        boolean isEqual = sMap.equals(tMap);
        return isEqual;

    }
}
