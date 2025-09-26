package practice;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;


public class AString implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3257314636660145033L;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String word= "abcbca";
		Set<Character> charwords =new HashSet<Character>();
		HashMap<Character, Integer> charoccur= new HashMap<Character, Integer>();
		for (char c:word.toCharArray())
		{
			//System.out.println(c);
			charwords.add(c);
		}
		
		System.out.println(charwords.toString());
		
		for(int i=0;i<=word.length();i++)
		{
			
		}
	}

}
