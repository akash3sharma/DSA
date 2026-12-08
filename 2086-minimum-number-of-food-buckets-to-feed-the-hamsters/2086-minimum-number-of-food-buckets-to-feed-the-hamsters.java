class Solution {
    public int minimumBuckets(String h) {

        int n = h.length();

        if(n == 1 && h.charAt(0) == 'H')return -1;

        int ans = 0;

        char [] arr = h.toCharArray();

        for(int i = 0 ; i < n ; i++){
        if(arr[i] == 'H'){
            if(i == 0){
               if(arr[i + 1] == 'H')return -1;
               else{
                arr[i + 1] = '*';
                ans ++;
               }
            }

            else if(i == n - 1){
                if(arr [n - 2] == 'H')return -1;
                else{
                    if(arr[n - 2] == '*')continue;
                    else{
                        ans ++;
                    }
                }
            }else if(arr[i + 1] == 'H' && arr[i - 1] == 'H')return -1;
            
            else{
                if(arr[i - 1] == '*' || arr[i + 1] == '*')continue ;
                else{
                    if(arr[i + 1] == '.'){
                        arr[i + 1] = '*';
                        ans ++;
                    }
                    else{
                        arr[i - 1] = '*';
                        ans++;
                    }
                }
            }
        }
        }


        return ans;
        
    }
}