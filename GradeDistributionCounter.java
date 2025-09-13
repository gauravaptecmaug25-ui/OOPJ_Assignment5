import java.util.*;

class GradeDistributionCounter{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Map<String, Integer> gradeCount = new LinkedHashMap<>();
		for(int i = 0; i < n; i++){
			String grade = sc.next();
			gradeCount.put(grade, gradeCount.getOrDefault(grade, 0) + 1);
		}
		
		StringBuilder sb = new StringBuilder();
		for(Map.Entry<String, Integer> entry: gradeCount.entrySet()){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(entry.getKey()).append("=").append(entry.getValue());			
		}
		System.out.println("Grade Distribution: " + sb.toString());
	}
}