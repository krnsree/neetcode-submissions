class Solution {
    public int maxProfit(int[] prices) {
        
        int l=0, r=1, maxProfit=0;

        while(r < prices.length){

            if(prices[l]< prices[r]){
                int currProfit=prices[r] - prices[l];
                maxProfit=Math.max(maxProfit, currProfit);
            }
            else
                l=r;
            
            r++;
        }

        return maxProfit;
    }
}
