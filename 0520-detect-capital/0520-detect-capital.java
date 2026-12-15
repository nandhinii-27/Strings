class Solution {
    public boolean detectCapitalUse(String word) {
        int n = word.length();
        int c1 = 0;
        if(n==1) return true;
        if(Character.isUpperCase(word.charAt(0))){
            c1 = 1;
            if(Character.isLowerCase(word.charAt(1))){
                c1 = 0;
            }
        }
        else{
            c1 = 0;
        }
        if(c1==1){
            for(int i=1;i<n;i++){
               if(Character.isLowerCase(word.charAt(i))){
                return false;
               }
            }
            return true;
        }
        else{
            for(int i=1;i<n;i++){
               if(Character.isUpperCase(word.charAt(i))){
                return false;
               }
            }
            return true;
        }
    }
}