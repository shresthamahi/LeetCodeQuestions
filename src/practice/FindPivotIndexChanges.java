package practice;

public class FindPivotIndexChanges {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//int[] numarr= {0,0};
		int[] numarr= {2,3,-1,8,4};
		//int[] numarr= {1,-1,3};
		int index=FindMidIndex(numarr);
		System.out.println("The middle index is:"+index);
	}
	
	public static int FindMidIndex(int[] numarr)
	{
		int rightsum=0;
		int leftsum=0;
		int length=numarr.length;
		int index=0;
		int totalsum=0;
		for(int num:numarr)
		{
			totalsum+=num;
		}
		
		
				
		for(int i=0;i<numarr.length;i++)
		{
						
			rightsum=totalsum-numarr[i]-leftsum;
			
				
				if(leftsum==rightsum)
				{
					return i;
				}
				
			
				leftsum=leftsum+numarr[i];
			
			index++;
		}//main for loop
		
		
		
		
		return -1;//if no mid index is found
	}

}
