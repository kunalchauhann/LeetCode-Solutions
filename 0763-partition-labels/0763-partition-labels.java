class Solution {
    public List<Integer> partitionLabels(String s) {
        ArrayList<Integer> al = new ArrayList<>();
        int l=0;
        int max=0;
        int start =0;
        while(l<s.length()){
            int r=s.length()-1;
            while(l<r){
                if(s.charAt(l)!=s.charAt(r)){
                    r--;
                }else{
                    break;
                }
            }
            max=Math.max(max,r);
            if(l==max){
                al.add(max-start+1); 
                start=l+1;
            }
            l++;
        }
        return al;
    }
}