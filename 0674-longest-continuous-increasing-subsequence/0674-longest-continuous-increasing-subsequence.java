class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int maxElement=1;
        int previousElement=0;
        int count=1;


        for(int i=1;i<nums.length;i++){
            if(nums[i-1]<nums[i] && nums[i]!=nums[i-1]){
                   count++;
            }else{
                count=1;
            }
            if(count>maxElement){
                maxElement=count;
            }

}
            return maxElement;
        
    
}}



