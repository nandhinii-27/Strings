class Solution {
    public int minDeletion(String s, int k) {
        int n = s.length();
        int [] freq = new int [26];
        for(int i=0;i<n;i++){
            freq[s.charAt(i)-'a']++;
        }
        int count = 0;
        for(int i=0;i<26;i++){
            if(freq[i]>0){
                count++;
            }
        }
        if(count==k || count<k) return 0;
        else{
            int del = count-k;
            int ans = 0;
            while(del>0){
                int minidx = -1;
                int min = Integer.MAX_VALUE;
                for(int i=0;i<26;i++){
                    if(freq[i]>0 && freq[i]<min){
                        min = freq[i];
                        minidx = i;
                    }
                }
                del--;
                ans += freq[minidx];
                freq[minidx] = 0;
            }
            
            return ans;
        }
        
    }
}