class Solution {
    public int buyChoco(int[] prices, int money) {
        int res=-1;
        int n=prices.length();
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(prices[i]+prices[j]<=money){
                    res=Math.max(res,money-prices[i]-prices[j]);
                }
            }
        }
        return res==-1?money:res;
    }
}