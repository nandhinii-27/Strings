class Solution {
    public int findMinimumOperations(String s1, String s2, String s3) {
        int N1 = s1.length();
        int N2 = s2.length();
        int N3 = s3.length();
        int N = Math.min(N1,Math.min(N2,N3));
        int common = 0;
        for(int i=0;i<N;i++){
            if(s1.charAt(i)==s2.charAt(i) && s3.charAt(i)==s2.charAt(i)){
                common++;
            }
            else{
                break;
            }
        }
        if(common==0){
            return -1;
        }
        else{
            return (N1+N2+N3)-(3*common);
        }
    }
}