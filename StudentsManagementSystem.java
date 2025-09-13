import java.util.*;

class StudentsManagementSystem{
	public static void main(String[] args){
		ArrayList<String> roster = new ArrayList<>();
		roster.add("Amit");
		roster.add("Priya");
		roster.add("Rohan");
		
		roster.remove("Priya");
		
		System.out.print("Students: ");
		for (String n: roster){
			System.out.print(n + " ");
		}
		
	}
}