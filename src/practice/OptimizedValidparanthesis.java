package practice;

import java.util.HashMap;
import java.util.Stack;

public class OptimizedValidparanthesis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s="())";
		//boolean validity = checkValidity(s);
		boolean validity = checkValidity(s);
		System.out.println("The validity is:"+validity);

	}
	
	public static boolean checkValidity(String s)
	{
		Stack<Character> brackets= new Stack<Character>();
		HashMap<Character, Character> mapBrackets= new HashMap<Character, Character>();
		mapBrackets.put(')', '(');
		mapBrackets.put('}', '{');
		mapBrackets.put(']', '[');
		
		
		char[] charArr= s.toCharArray();
		for(char c:charArr)
		{
			if(!mapBrackets.containsKey(c))
			{
				//if opening bracket
				
				brackets.push(c);
			}
			else 
			{
				//if closingbrackets
				
				
				if(brackets.isEmpty() || brackets.pop()!= mapBrackets.get(c))
				{
					//match bhaena or stack empty cha bhane
					
					
					return false;
				}
			}
		}
		
		
		
		return brackets.isEmpty();
	}

	 public static boolean isValid(String s) {
	        HashMap<Character, Character> mapBrackets = new HashMap<>();
	        mapBrackets.put(')', '(');
	        mapBrackets.put('}', '{');
	        mapBrackets.put(']', '[');

	        Stack<Character> stack = new Stack<>();

	        for (char c : s.toCharArray()) {
	            if (mapBrackets.containsKey(c)) {
	                // c is a closing bracket
	                if (stack.isEmpty() || stack.pop() != mapBrackets.get(c)) {
	                    return false;
	                }
	            } else {
	                // c is an opening bracket
	                stack.push(c);
	            }
	        }

	        // valid only if no unmatched brackets remain
	        return stack.isEmpty();
	    }
	 
	 public void FindMidIndex(int[] numarr)
		{
			
		} 
}
