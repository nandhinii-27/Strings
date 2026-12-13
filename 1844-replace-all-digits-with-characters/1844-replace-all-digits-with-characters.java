class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder("");
        int t;
        sb.append(s.charAt(0));
        for(int i=1;i<n;i++){
           if(i%2==0) sb.append(s.charAt(i));
           else{
              t = s.charAt(i-1)+(s.charAt(i)-'0');
              sb.append((char)t);
           }
        }
        return sb.toString();
    }
}