import java.util.*;

class BatchMergerSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		Set<String> students = new LinkedHashSet<>();
		for(int i = 0; i < m; i++){
			students.add(sc.next());
		}
		
		
		int e = sc.nextInt();
		for(int i = 0; i < e; i++){
			students.add(sc.next());
		}
		
		StringBuilder sb = new StringBuilder();
		for(String name: students){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(name);
		}
		
		System.out.println("Combined batches: " + sb.toString());
	}
}