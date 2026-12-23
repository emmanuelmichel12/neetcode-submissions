class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] finalVals = new int[2];
        HashMap<Integer, Integer> map = new HashMap<>();
        int diff = 0;

        for(int i = 0; i < nums.length; i++)
        {
            diff = target - nums[i];
            if(map.containsKey(diff))
            {
                finalVals[0] = map.get(diff);
                finalVals[1] = i;
                return finalVals;
            }

            map.put(nums[i], i);
        }
        return finalVals;
    }
}
