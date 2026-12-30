// class Solution {
//     public void moveZeroes(int[] nums) {
//         int left=0;
//         int right=nums.length-1;

//         while(left<right){
//             if(nums[left]!=0){
//             left++;
//             }
//             right--;

//             int temp=nums[right];
//             nums[right]=nums[left];
//             nums[left]=temp;
//         }
//     }
// }

class Solution {
    public void moveZeroes(int[] nums) {

        int j = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] != 0) {

                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;

                j++;
            }
        }
    }
}