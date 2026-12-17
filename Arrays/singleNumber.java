//Leetcode:136 Single Number
//Approach: Bit Manipulation
//TC:O(n)
//SC:O(1)
class Solution {
    public int singleNumber(int[] nums) {
        int ini=0;
        for(int i=0;i<nums.length;i++){
            ini=ini^nums[i];
        }
        return ini;
        
    }
}
