class Solution {
    public String minWindow(String s, String t) {
        int [] freq = new int [128];

        int [] count = new int [128];

        for(char i : t.toCharArray()){
            count[i]++;
        }

        int i = 0 ;
        int j = 0;

        int ans = Integer.MAX_VALUE;

        String s1 = "";
        while(j < s.length()){
            char c = s.charAt(j);
            freq[c]++;
            while(check(freq , count)){
                if(j - i + 1 < ans){
                    s1 = s.substring(i , j + 1);
                    ans = j - i + 1;
                }
                freq[s.charAt(i)]--;
                i++;
            }
            j++;
        }

        return ans == Integer.MAX_VALUE ? "" : s1;
    }boolean check (int [] freq , int [] count){
        for(int i = 0 ; i < 128 ; i++){
            if(freq[i] < count[i])return false;
        }
        return true;
    }
}