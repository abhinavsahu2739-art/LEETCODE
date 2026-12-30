class Solution {
    public int removeElement(int[] nums, int val) {
    
    int left=0;
    int right=0;

    while(left<nums.length){
        
    if(nums[left]!=val){
          nums[right]=nums[left];
          right++;
    }
      left++;
        
    }
 return right;
}
}






















        // int k = 0;

        // for (int i = 0; i < nums.length; i++) {
        //     if (nums[i] != val) {
        //         nums[k] = nums[i];
        //         k++;
        //     }
        // }

        // return k;


        // ArrayList <Integer> list =new ArrayList<>();
        //  for (int i=0;i<nums.length;i++){
        //     if(nums[i]!=val){
        //         list.add(nums[i]);
        //     }
        //  }

        //  for(int i=0;i<list.size();i++){
        //     nums[i]=list.get(i);

        //  }

        //  return list.size();






















