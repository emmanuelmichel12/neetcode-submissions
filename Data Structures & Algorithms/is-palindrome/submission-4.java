class Solution {
    public boolean isPalindrome(String s) {
        int x = 0;
        int y = s.length() - 1;

        while(x < y)
        {
            char hold1 = Character.toLowerCase(s.charAt(x));
            char hold2 = Character.toLowerCase(s.charAt(y));


            if(!Character.isLetterOrDigit(hold1) || !Character.isLetterOrDigit(hold2))
            {
                if(!Character.isLetterOrDigit(hold1) && !Character.isLetterOrDigit(hold2))
                {
                    x++;
                    y--;
                }

                else if(!Character.isLetterOrDigit(hold2))
                {
                    y--;
                }
                else
                {
                    x++;
                }
            }

            else if(hold1 == hold2)
            {
                x++;
                y--;
            }
            else
            {
                return false;
            }
        }

        return true;
    }
}
