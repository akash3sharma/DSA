class Solution {
    public String resultingString(String s) {
        Stack <Character> st = new Stack <>();

        for(int i = 0 ; i < s.length() ; i++){


            if(st.isEmpty()){
                st.push(s.charAt(i));
                continue;
            }

            char c = s.charAt(i);

            if((int)Math.abs((int)c - (int)st.peek()) == 1 || (int)Math.abs((int)c - (int)st.peek()) == 25){
                st.pop();
            }else{
                st.push(c);
            }
        }

        StringBuilder ans = new StringBuilder ();

        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}