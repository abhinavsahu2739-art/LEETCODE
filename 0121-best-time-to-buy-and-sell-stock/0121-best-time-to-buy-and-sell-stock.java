
class Solution {
    public int maxProfit(int[] prices) {
       int minPrice=prices[0];
       int maxProfit=0;

       int i=0;
       while(i<prices.length){
           int profit=prices[i]-minPrice;

           if (profit>maxProfit){
            maxProfit=profit;
           }
           else if(prices[i]<minPrice){
            minPrice=prices[i];
           }

           i++;
       }
  return maxProfit;

    }
}

 