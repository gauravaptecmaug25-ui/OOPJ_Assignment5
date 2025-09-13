import java.util.*;

class CourseRegistrationSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		
		Set<String> courses = new HashSet<>();
		for(int i = 0; i < n; i++){
			String s = sc.nextLine();
			courses.add(s);
		}
		
		StringBuilder sb = new StringBuilder();
		for(String course: courses){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(course);	
		}
		
		System.out.println("Registered Courses: " + sb.toString());
	}
}