import java.util.*;

class AttendenceTrackingSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Map<String, Integer> students = new HashMap<>();
		
		for(int i = 0; i < n; i++){
			String name = sc.next();
			int attendence = sc.nextInt();
			students.put(name, attendence);
		}
		
		StringBuilder sb = new StringBuilder();
		for(Map.Entry<String, Integer> entry: students.entrySet()){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(entry.getKey()).append(":").append(entry.getValue());
		}
		
		System.out.println("Attendence Report: " + sb.toString());
	}
}