//Leetcode 238: Product of array except self
//Approach: prefix & suffix product
//TC:O(n)
//SC:O(1)
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] ans=new int[nums.length];
        ans[0]=1;
        for(int i=1;i<nums.length;i++){
            ans[i]=ans[i-1]*nums[i-1];
        }
        int suff=1;
        for(int j=nums.length-1;j>=0;j--){
            ans[j]=suff*ans[j];
            suff=suff*nums[j];
        }
        return ans;
    }
}
