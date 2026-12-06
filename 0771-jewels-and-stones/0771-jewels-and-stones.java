class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int r=0, n=stones.length();
        for(int i=0;i<n;i++){
            if(jewels.indexOf(stones.charAt(i))!=-1){
                r+=1;
            }
        }
        return r;
    }
}