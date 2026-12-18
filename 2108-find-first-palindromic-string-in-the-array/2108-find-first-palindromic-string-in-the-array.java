class Solution {
    public String firstPalindrome(String[] words) {
        int n = words.length;
        for(int i=0;i<n;i++){
            String rev = reverse(words[i]);
            if(words[i].equals(rev)){
                return words[i];
            }
        }
        return "";
    }
    public String reverse(String str){
        int n = str.length();
        int l = 0;
        int r = n-1;
        char [] s = str.toCharArray();
        while(l<r){
            char c = s[l];
            s[l] = s[r];
            s[r] = c;
            l++;
            r--;
        }
        return new String(s);
    }
}