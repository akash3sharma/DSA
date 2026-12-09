class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap <Character , HashSet <Character>> hp = new HashMap <>();


        for(char [] c : mappings){
            if(hp.containsKey(c[0])){
                hp.get(c[0]).add(c[1]);
            }else{
                HashSet <Character> temp = new HashSet<>();
                temp.add(c[1]);
                hp.put(c[0] , temp);
            }
        }

        int k = 0;

        while(k < (s.length() - sub.length() + 1) ){

           int i = 0;
           int j = k;
           while(i < sub.length()){
              char a = s.charAt(j);
              char b = sub.charAt(i);
              if(b == a || (hp.containsKey(b) && hp.get(b).contains(a))){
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