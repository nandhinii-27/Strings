class Solution {
    public String[] findOcurrences(String text, String first, String second) {
        String [] t = text.split("\\s+");
        int n = t.length;
        List<String> ans = new ArrayList<>();
        for(int i=0;i<n-2;i++){
            if(t[i].equals(first) && t[i+1].equals(second)){
                ans.add(t[i+2]);
            }
        }
        return ans.toArray(new String[0]);
    }
}