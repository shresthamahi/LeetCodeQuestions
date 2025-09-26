package practice;

import java.util.Arrays;

public class MaximumProductofIntegers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//i am a winner, doesnt matter what my present situation is, i will rise up , rise up :)
		int[] numarr= {-710,-107,-851,657,-14,-859,278,-182,-749,718,-640,127,-930,-462,694,969,143,
				309,904,-651,160,451,-159,-316,844,-60,611,-169,-73,721,
				-902,338,-20,-890,-819,-644,107,404,150,-219,459,-324,-385,-118,-307,993,202,-147,62,
				-94,-976,-329,689,870,532,-686,371,-850,-186,87,878,989,-822,-350,-948,-412,161,-88,
				-509,836,-207,-60,771,516,-287,-366,-512,509,904,-459,683,-563,-766,-837,-333,93,893,303,
				908,532,-206,990,280,826,-13,115,-732,525,-939,-787};
		
		int product=maxProduct(numarr);
		System.out.println(product);
		
	}
		public static int maxProduct(int[] numarr)
		{
			int high=0,higher=0,highest=0;
			int low=0,lower=0,lowest=0;
			if(numarr.length==3)
			{
				
				high=numarr[0];
				higher=numarr[1];
				highest=numarr[2];
				
				return high*higher*highest;
			}
			
			Arrays.sort(numarr);
			int len=numarr.length;
			lowest=numarr[0];
			lower=numarr[1];
			low=numarr[2];
			high=numarr[len-3];
			higher=numarr[len-2];
			highest=numarr[len-1];
			
			
			System.out.println("Over here:::"+high+">>>"+higher+">>"+highest);
			System.out.println("Over here:::"+low+">>"+lower+">>>"+lowest);
			
			if((highest<0) && (higher<0) && (high<0))
			{
				return  higher*high*highest;
			}
			else if(lowest<0 && lower<0)
			{
				if(higher*high*highest>lowest*lower*highest)
				{
					return higher*high*highest;
				}
				else {
				return lowest*lower*highest;
				}
			}
			
			
			
			
			return higher*high*highest;
		}
		
	
	
	
	

}
