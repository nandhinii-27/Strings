class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        List<Integer> l = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(Character.isDigit(s.charAt(i))){
               l.add(Character.getNumericValue(s.charAt(i)));
            }
        }
        if(l.size()<2){
            return -1;
        }
        int [] nums = new int[l.size()];
        int k=0;
        for(int num:l){
            nums[k++] = num;
        }
        int max = Integer.MIN_VALUE;
        int smax = Integer.MIN_VALUE;
        for(int i=0;i<l.size();i++){
            if(nums[i]>max){
                max = nums[i];
            }
        }
        for(int i=0;i<l.size();i++){
            if(nums[i]>smax && nums[i] != max){
                smax = nums[i];
            }
        }
        if(smax != Integer.MIN_VALUE){
            return smax;
        }
        else{
            return -1;
        }     
    }
}