class Solution {
    public int[][] findFarmland(int[][] land) {

        List <List<Integer>> temp = new ArrayList <>();

        for(int i = 0 ; i < land.length ; i++){
            for(int j = 0 ; j < land[0].length ; j++){
                if(land[i][j] == 1){
                    int [] curr = solve(land , i ,j );
                    List <Integer> toAdd = new ArrayList<>();
                    toAdd.add(i);
                    toAdd.add(j);
                    toAdd.add(curr[0]);
                    toAdd.add(curr[1]);
                    temp.add(toAdd);
                }
            }
        }

        int [] [] ans = new int [temp.size()][4];

        for(int i = 0 ; i < temp.size() ; i++){
            List <Integer> formed = temp.get(i);
            ans[i][0] = formed.get(0);
            ans[i][1] = formed.get(1);
            ans[i][2] = formed.get(2);
            ans[i][3] = formed.get(3);
        }


        return ans;
        
    }int [] solve(int [][] arr , int i, int j){
        int temp = j;
        while(i < arr.length && j < arr[0].length && arr[i][j] == 1){
            int k = j;
            while(i < arr.length && k < arr[0].length && arr[i][k] == 1){
                arr[i][k] = 0;
                k++;
                temp = Math.max(k , temp);
            }
            i++;
        }
        

        return new int [] {i - 1 , temp - 1};

    }
}