class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {

        HashMap <Integer , Integer> hp = new HashMap <>();

        for(int i = 0 ; i < nums.length ; i++){
            hp.put(nums[i] , i);
        }

        for(int [] j : op ){
            int element = j[0];

            int toChange = j[1];

            int index = hp.get(element);

            nums[index] = toChange;

            hp.remove(element);

            hp.put(toChange , index);
        }


        return nums;

    }
}