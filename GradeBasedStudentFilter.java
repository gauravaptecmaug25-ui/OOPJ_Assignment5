import java.util.*;

class GradeBasedStudentFilter{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Map<String, Integer> students = new LinkedHashMap<>();
		for(int i = 0; i < n; i++){
			String name = sc.next();
			int grades = sc.nextInt();
			students.put(name, grades);
		}
		
		int threshold = sc.nextInt();
		
		students.entrySet().removeIf(entry -> entry.getValue() < threshold);
		
		StringBuilder sb = new StringBuilder();
		for(Map.Entry<String, Integer> entry: students.entrySet()){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(entry.getKey()).append(":").append(entry.getValue());
		}
		
		System.out.println("Honor Roll: " + sb.toString());
	}
}