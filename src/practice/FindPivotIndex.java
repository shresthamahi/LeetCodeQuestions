package practice;

public class FindPivotIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] numarr= {0,0};
		//int[] numarr= {2,3,-1,8,4};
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
		
		
				
		for(int i=0;i<numarr.length;i++)
		{
			int midleftsum=0;
			int midrightsum=0;
			if (index!=0)
			{
				rightsum=rightsum+numarr[i];
			}
			
			
			
			if(index!=0)
			{
			
				for(int j=0;j<i;j++)
				{
					midleftsum=midleftsum+numarr[j]; 
					
				}
				for(int z=numarr.length-1;z>i;z--)
				{
					midrightsum= midrightsum+numarr[z];
					
				}
				
				
				if(midleftsum==midrightsum)
				{
					return i;
				}
			}	
			
			
			index++;
		}//main for loop
		
		if(rightsum==0)
		{
			return 0;
		}
		
		
		return -1;//if no mid index is found
	}

}
