class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean [] [] check = new boolean [128][128];


        for(char [] c : mappings){
            check[c[0]][c[1]] = true;
        }

        int k = 0;

        while(k < (s.length() - sub.length() + 1) ){

           int i = 0;
           int j = k;
           while(i < sub.length()){
              char a = s.charAt(j);
              char b = sub.charAt(i);
              if(b == a || check[b][a]){
                i++;
                j++;
              }
              else{
                break;
              }
           }
           if(i == sub.length())return true;
           k++;
        }

       return false;
    }
}