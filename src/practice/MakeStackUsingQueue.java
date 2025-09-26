package practice;

import java.util.LinkedList;
import java.util.Queue;

public class MakeStackUsingQueue {
	private static Queue<Integer> q1;
	 private static Queue<Integer> q2;
	
	 public MakeStackUsingQueue() {
	        //constructor
		  q1= new LinkedList<Integer>();
		  q2=new LinkedList<Integer>();
		 
	    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		MakeStackUsingQueue myStack = new MakeStackUsingQueue(); //this is now a custom data structure
		 myStack.push(4);
	        myStack.push(6);
	        myStack.push(8);
	        System.out.println(myStack.top());   // 8
	        System.out.println(myStack.pop());   // 8
	        System.out.println(myStack.top());   // 6
	        System.out.println(myStack.empty()); // false
		
	}

	 public void push(int x) {
	        q1.add(x);
	    }
	    
	    public int pop() {
	    	int len=q1.size();
	    	for(int i=0;i<len-1;i++)
	    	{
	    		//its in my hands to change the fate of my family
	    		q2.add(q1.poll());
	    		
	    	}
	    	int popped=q1.poll();
	    	swap();
	    	
	        return popped;
	    }
	    
	    public int top() {
	     
	    	
	    	int len=q1.size();
	    	for(int i=0;i<len-1;i++)
	    	{
	    		
	    		q2.add(q1.poll());
	    		
	    	}
	    	
	    	int peeked=q1.peek();
	    	q2.add(q1.poll());
	    	swap();
	        return peeked;
	    }
	    
	    public boolean empty() {
	        return q1.isEmpty();
	    }
	    
	    
	    public void swap() {
	    	///every time pop or top is called, you need to exchange q1 and q2
			Queue<Integer> temp = new LinkedList<Integer>();
			temp=q1;
			q1=q2;
			q2=temp;
	    }
}
