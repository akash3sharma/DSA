class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1;
        
        int i = 0;

        int prevlen = 0;

        while(i < nums.length){
            int len = 0;
            int j = i;
            
            while(j + 1 < nums.length && nums[j] <= nums[j + 1]){
                j++;
            }

            len = j - i + 1;

            // case 1 

            ans = Math.max(ans , Math.min(len + 1 , n));


            // case 2 merging

            boolean left = i >= 2 && nums[i - 2] <= nums[i];

            boolean curr = i > 0 && i + 1 < n && nums[i - 1] <= nums[i + 1];

            if(left || curr){
                ans = Math.max(ans , prevlen + len);
            }


            prevlen = len;

            i = j + 1;
        }
        return ans;
    }
}