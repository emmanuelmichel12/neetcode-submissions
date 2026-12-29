class Solution {
    public int[] twoSum(int[] numbers, int target) {

        int x = 0;
        int y = numbers.length - 1;
        int sum = 0;
        int[] sol = new int[2];

        while(x < y)
        {
            sum = numbers[x] + numbers[y];

            if(sum == target)
            {
                sol[0] = x + 1;
                sol[1] = y + 1;
                return sol;
            }
            else if(sum > target)
            {
                y--;
            }
            else
            {
                x++;
            }
        }

        return sol;
        
    }
}
