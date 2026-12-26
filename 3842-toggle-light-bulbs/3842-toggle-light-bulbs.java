class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet <Integer> hs = new HashSet <>();

        for(int i : bulbs){
            if(hs.contains(i))hs.remove(i);
            else{
                hs.add(i);
            }
        }
        List <Integer> temp = new ArrayList <> (hs);
        Collections.sort(temp);
        return temp;
    }
}