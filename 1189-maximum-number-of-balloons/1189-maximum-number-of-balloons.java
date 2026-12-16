class Solution {
    public int maxNumberOfBalloons(String text) {
        int n = text.length();
        int [] freq = new int[26];
        int ans;
        for(int i=0;i<n;i++){
            freq[text.charAt(i)-'a']++;
        }
        if(freq[0]==0||freq[1]==0||freq[11]<2||freq[14]<2||freq[13]==0){
            return 0;
        }
        else{
            ans = Math.min(freq[0],Math.min(freq[1],Math.min(freq[11]/2,Math.min(freq[14]/2,freq[13]))));
            return ans;
        }
    }
}