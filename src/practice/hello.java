package practice;

import java.util.ArrayList;

public class hello {

    public static void main(String[] args) {
        // You can call the methods here
        
    	int single_student_number = 0;
		int[] student_list={2,4,5,4,2};
		ArrayList<Integer> team_count = new ArrayList<>();
		
		for(int i=0;i<student_list.length;i++)
		{
			//team_count[i]=student_list[i];
			if(!team_count.contains(student_list[i]))
			{
				team_count.add(student_list[i]);
			}
			else
			{
				team_count.remove(student_list[i]);
			}
		}
		
		 if (!team_count.isEmpty()) {
            single_student_number = team_count.get(0);
        }
    }

  
}
