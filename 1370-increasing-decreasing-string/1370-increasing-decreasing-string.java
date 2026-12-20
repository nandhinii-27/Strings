class Solution {
    public String sortString(String s) {
        int n = s.length();
        int [] freq = new int[26];
        for(int i=0;i<n;i++){
            int k = s.charAt(i)-'a';
            freq[k]++;
        }
        StringBuilder sb = new StringBuilder("");
        int c = 0;
        while(c<n){
            for(int i=0;i<26;i++){
                if(freq[i]>0){
                    sb.append((char)(i+'a'));
                    freq[i]--;
                    c++;
                }
            }
            for(int j=25;j>=0;j--){
                if(freq[j]>0){
                    sb.append((char)(j+'a'));
                    freq[j]--;
                    c++;
                }
            }
        }
        return sb.toString();
    }
}