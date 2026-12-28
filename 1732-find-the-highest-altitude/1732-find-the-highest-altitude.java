class Solution {
    public int largestAltitude(int[] gain) {
        int n=gain.length;
        int maxheight=0;
        for(int i=1;i<n;i++){
            gain[i]+=gain[i-1];
        }
  for(int i=0;i<n;i++){
        if(gain[i]>maxheight){
            maxheight=gain[i];
        }}
        return maxheight;
    }
}