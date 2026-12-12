class Solution {
    public long maxProduct(int[] nums) {
        
      long a = Integer.MIN_VALUE;

      long b = Integer.MIN_VALUE;

      for(int i : nums){
        if(Math.abs(i) > a){
            b = a;
            a = Math.abs(i);
        }else if(Math.abs(i) > b){
            b = Math.abs(i);
        }
      }


      return a * b * 100000;
    }
}