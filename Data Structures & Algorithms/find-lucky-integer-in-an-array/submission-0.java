class Solution {
    public int findLucky(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int luckyVal = -1;

        for(int i = 0; i < arr.length; i++)
        {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        for(var i : map.entrySet())
        {
            int key = i.getKey();
            int val = i.getValue();

            if(key == val && key > luckyVal)
            {
                luckyVal = key;
            }
        }

        return luckyVal;
        
    }
}