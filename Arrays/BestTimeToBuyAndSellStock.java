//Leetcode 121: Best Time To Buy And Sell Stock
//Approach: One pass
//TC:O(n)
//SC: O(1)
class Solution {
    public int maxProfit(int[] prices) {
        int min=0;
        int p=0;
        int cp;
        for(int i=0;i<prices.length;i++){
            if(prices[i]<prices[min]){
                min=i;
            }
            cp=prices[i]-prices[min];
            if(cp>p){
                p=cp;
            }
            
        }
        return p;
        
    }
}
