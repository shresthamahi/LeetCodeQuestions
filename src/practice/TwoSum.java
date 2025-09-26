package practice;

import java.util.HashMap;

public class TwoSum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//hi
		
		int arr[]= {3,3};
		int target=6;
		int ans[]=HashMapTwoSums(arr,target);
		System.out.println("The answer is:"+ans[0]+"---"+ans[1]);
	}
	
	public static int[] TwoSums(int[] arr, int target)
	{
		int len=arr.length;
		int[] ans= new int[2];
		for(int i=0;i<len;i++)
		{
			for(int j=0;j<len;j++)
			{
				
				if(i!=j)
				{
					System.out.println("i is"+i+" and j is"+j);
					if(arr[i]+arr[j]==target)
					{
						ans[0]=i;
						ans[1]=j;
						return ans;
					}
				}
			}
		}
		
		return ans;
	}
	
	public static int[] TwoSumsImp(int[] arr, int target)
	{
		int len=arr.length;
		int[] ans= new int[2];
		for(int i=0;i<len;i++)
		{
			for(int j=i+1;j<len;j++)
			{
				
					
					if(arr[i]+arr[j]==target)
					{
						ans[0]=i;
						ans[1]=j;
						return ans;
					}
				
			}
		}
		
		return ans;
	}

	
	public static int[] HashMapTwoSums(int[] arr,int target)
	{
		HashMap<Integer, Integer> maps= new HashMap<Integer,Integer>();
		
		for(int i=0; i<arr.length;i++)
		{
			int ans = target-arr[i];//here we dont have to check if ans and arr[i] is of the same value as 
			if(maps.containsKey(ans))//question says it has only 1 solution and obviously it cannot be the ans
			{
				return (new int[] {maps.get(ans),i});
			}
			else {
				maps.put(arr[i], i);
			}
		}
		return new int[] {-1,-1};
	}
	
}
