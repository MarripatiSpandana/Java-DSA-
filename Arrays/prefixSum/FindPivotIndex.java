//Leetcode 724:Find pivot index
//Approach: Prefix sum
//TC:O(n)
//SC:O(1)
class Solution {
    public int pivotIndex(int[] nums) {
        int sum=0;
        int leftsum;
        int rightsum;
        if(nums.length==1){
            return 0;
        }
        else{
            for(int i=0;i<nums.length;i++){
               nums[i]=nums[i]+sum;
               sum=nums[i];
            }
            int total=nums[nums.length-1];
            for(int j=0;j<nums.length;j++){
               if(j==0){
                leftsum=0;
               }
               else{
                leftsum=nums[j-1];
               }
               rightsum=total-nums[j];
               if(leftsum==rightsum){
                  return j;
               }
            }
            return -1;
        }
           
    }
}
