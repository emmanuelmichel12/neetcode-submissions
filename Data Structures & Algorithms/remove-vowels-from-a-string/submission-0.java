class Solution {
    public String removeVowels(String s) {
        ArrayList<Character> vowels = new ArrayList<>();
        StringBuilder sb = new StringBuilder("");
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');

        for(int i = 0; i < s.length(); i++)
        {
            if(!vowels.contains(s.charAt(i)))
            {
                sb.append(s.charAt(i));
            }
        }

        String sF = sb.toString();
        return sF;
    }
}
