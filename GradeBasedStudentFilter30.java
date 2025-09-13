import java.util.*;

class Student{
	String name;
	String grade;
	
	Student(String name, String grade){
		this.name = name;
		this.grade = grade;
	}
	
	@Override
	public String toString(){
		return name + ": " + grade;
	}
}

public class GradeBasedStudentFilter30{
	public static void main(String[] args){
		
		List<Student> students = new ArrayList<>();
		students.add(new Student("Amit", "A"));
		students.add(new Student("Priya", "C"));
		students.add(new Student("Rohan", "B"));
		
		students.removeIf(s -> s.grade.compareTo("B") > 0);
		
		System.out.print("Qualified Students: ");
		for(int i = 0; i < students.size(); i++){
			System.out.print(students.get(i));
			if(i < students.size()-1){
				System.out.print(", ");
			}
		}
		
	}
}