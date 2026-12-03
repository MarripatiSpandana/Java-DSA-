//Leetcode 75 : sort colors
//Approach:Fast and slow Two pointer
//TC:O(n)
//SC:O(1)
class Solution {
    public void sortColors(int[] nums) {
        int slow=0;
        for(int idx=0;idx<3;idx++){
            int fast=0;
            while(fast<nums.length){
                if(nums[fast]==idx){
                    int temp=nums[slow];
                    nums[slow]=nums[fast];
                    nums[fast]=temp;
                    slow++;
                }
                fast++;

            }

        }
        
    }
}
