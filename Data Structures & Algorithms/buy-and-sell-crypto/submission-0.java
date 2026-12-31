class Solution {
    public int maxProfit(int[] prices) {
      int maxprofit = 0;
      int minprize = prices[0];
      for(int i=1;i<prices.length;i++){
        if(minprize > prices[i]){
            minprize = prices[i];
        }else if(prices[i] - minprize > maxprofit){
            maxprofit = prices[i] - minprize;
         }
        }
      return maxprofit; 
    }
}
