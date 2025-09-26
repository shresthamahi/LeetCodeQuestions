package practice;

public class BestTimetoBuySellStock {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int[] prices= {7,6,4,3,1};
		int[] prices= {7,1,5,3,6,4};
		//int[] prices= {2,1,2,1,0,1,2};
		int val=maxProfit(prices);
		System.out.println("Maximum profit>>"+val);
	}
	
	public static int maxProfit(int[] prices)
	{
		
		int profit=0;
		int buy=prices[0];
		int index=0;
		for (int sell: prices) {
			if (index!=0)
			{
				System.out.println("Buy:"+buy);
				System.out.println("Sell:"+sell);
				if (sell>buy)
				{
					profit=Math.max(profit,(sell-buy));
					System.out.println(profit);
				}
				else
				{
					buy=sell;
				}
			}
			index++;
		}
		
		
		
		return profit;
	}
	

}
