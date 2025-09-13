import java.util.*;

class GradeUpdateSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Map<String, Integer> students = new LinkedHashMap<>();
		for(int i = 0; i < n; i++){
			String name = sc.next();
			int marks = sc.nextInt();
			students.put(name, marks);
		}
		
		String updateName = sc.next();
		int newMarks = sc.nextInt();
		
		if(students.containsKey(updateName)){
			students.put(updateName, newMarks);
		}
		
		StringBuilder sb = new StringBuilder();
		for(Map.Entry<String, Integer> entry: students.entrySet()){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(entry.getKey()).append(":").append(entry.getValue());
		}
		
		System.out.println("Update Grade: " + sb.toString());
	}
}