public class MaxProfit {
    public int maxProfit(int[] prices){
        int min=prices[0];
        int profit=0;
        for(int i=1;i<prices.length;i++){
            if(prices[i]<min){
                min=prices[i];
            }
            profit=Math.max(profit,prices[i]-min);
        }
        return profit;
    }
    public static void main(String[] args) {
        MaxProfit max=new MaxProfit();
        int[] prices={7,1,5,3,6,4};
        int result=max.maxProfit(prices);
        System.out.println("MaxProfit "+result);
    }
}

