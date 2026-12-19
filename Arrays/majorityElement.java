//Leetcode 169: Majority element
//Approach : HashMap
//TC: O(n)
//SC: O(n)
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map=new HashMap<>();
        int n=nums.length;
        int majority=n/2;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);

        }
        for (Map.Entry<Integer, Integer> e : map.entrySet()){
            if(e.getValue()>majority){
                return e.getKey();
            }
        }
        return -1;
    }
}
