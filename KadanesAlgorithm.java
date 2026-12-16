package org.myexamples;

public class KadanesAlgorithm
{
    public int maxProfit(int[] prices) {
        int max_price = 0;
        int max_profit = 0;
        for (int i=prices.length-1; i>0; i--){
            max_price = Math.max(max_price, prices[i]);
            if (prices[i-1] < max_price) {
                max_profit = Math.max(max_profit, max_price - prices[i-1]);
            }
            else
            {
                max_price = prices[i-1];
            }
        }
        return max_profit;
    }
}

// NOTE: compare brute force below to Kadane's algorith above
// int max = 0;
// for (int i=0; i<prices.length-1; i++){ //try each index
//     for (int j=i+1; j < prices.length; j++){
//         if (prices[i] < prices[j]){
//             max = Math.max(max, prices[j]- prices[i]);
//         }
//     }
// }
// return max;

