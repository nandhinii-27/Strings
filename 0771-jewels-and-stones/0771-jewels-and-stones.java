class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int n1 = jewels.length();
        int n2 = stones.length();
        int count = 0;
        for(int i=0;i<n1;i++){
            char c = jewels.charAt(i);
            for(int j=0;j<n2;j++){
                if(c==stones.charAt(j)){
                    count++;
                }
            }
        }
        return count;
    }
}