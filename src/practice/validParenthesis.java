package practice;

import java.util.HashMap;
import java.util.Stack;

public class validParenthesis {

	public static void main(String[] args) {
		HashMap <Character, Character> mapBrackets = new HashMap<>();
		Stack<Character> brackets= new Stack<Character>();
		
		String s="([]){";
		
		boolean validity =false;
		mapBrackets.put(')', '(');
		mapBrackets.put('}', '{');
		mapBrackets.put(']', '[');
		
		char[] chararr= s.toCharArray();
       
		for (char c:chararr)
		{
			
			brackets.push(c);
			System.out.println("Bracket size is:"+brackets.size());
			if(mapBrackets.containsKey(c) && brackets.size()>1)
			{
				System.out.println("Over here");
				int stacknum= brackets.size();
				
				if((brackets.get(stacknum-2)== mapBrackets.get(c)))
					{
						
					 brackets.pop();
					 brackets.pop();
					 validity=true;
					}
				else
				{
					validity =false;
					break;
				}
			}
			else {
				
				if(mapBrackets.containsValue(c))//as long as it has opening brackets continue looping
				{
					continue;
				}
				else {
					validity=false;
					break;
				}
				
			}
			
		}
        
		 if (!brackets.isEmpty()) {
	            validity = false;
	        }
		
		System.out.println("Validity is:"+validity);
		
		
	}

}
