class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int n = jewels.length();
        int m = stones.length();
        int count = 0;
        for(int i = 0;i<m;i++){
            for(int j = 0;j<n;j++){
                if(jewels.charAt(j)==stones.charAt(i)){
                    count++;
                }
            }
        }
        return count;
        
    }
}