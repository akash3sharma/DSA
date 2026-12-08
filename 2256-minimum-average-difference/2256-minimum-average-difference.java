class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long [] pref = new long [n];

        pref[n - 1] = nums[n - 1];

        for(int i = n-2 ; i >= 0 ; i--){
           pref[i] = pref[i + 1] + nums[i];
        }

        long ans = Integer.MAX_VALUE;

        long sum = 0;

        int j = -1;

        for(int i = 0 ; i < n ; i++){
           
           sum += nums[i];

           long av1 = sum / (i + 1);

           long av2 = 0;

           if((n - i - 1) != 0){
             av2 =  (pref[i + 1] / (n - i - 1));
           }

           if(ans > (long)Math.abs(av1 - av2)){
                j = i;
                ans = (long)Math.abs(av1 - av2);
           }
        }

        return j;
    }
}