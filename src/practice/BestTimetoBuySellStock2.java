package practice;

public class BestTimetoBuySellStock2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//int[] prices= {7,1,5,3,6,4};
		//int[] prices= {1,2,3,4,5};
		int[] prices= {7,6,4,3,1};
		int index=0;
		int profit=0;
		int buy=prices[0];
		for (int sell: prices){
			if(index!=0)
			{
				if(sell>buy)
				{
					profit=profit+(sell-buy);
					buy=sell;
				}
				else
				{ 
					buy=sell;
				}
			}
			index++;
		}
		
		System.out.println("Maximum profit gained is:"+profit);
	}

}
