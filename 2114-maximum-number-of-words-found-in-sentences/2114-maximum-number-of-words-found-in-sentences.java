class Solution {
    public int mostWordsFound(String[] sentences) {
        int n = sentences.length;
        int maxLen = 0;
        for(int i=0;i<n;i++){
            String [] arr = sentences[i].split(" ");
            int len = arr.length;
            maxLen  = Math.max(len,maxLen);
        }
        return maxLen;
        
    }
}