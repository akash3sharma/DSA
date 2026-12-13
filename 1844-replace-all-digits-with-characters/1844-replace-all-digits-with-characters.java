class Solution {
    public String replaceDigits(String s) {
        char [] arr = s.toCharArray();

        for(int i = 1 ; i < s.length() ; i+=2){
            char toChange = (char)(s.charAt(i - 1) + (s.charAt(i) - '0'));
            arr[i] = toChange;
        }

        return new String (arr);
    }
}