import java.util.*;

class UniqueRollNumberValidator{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		Set<Integer> rollNo = new LinkedHashSet<>();
		for(int i = 0; i < n; i++){
			int num = sc.nextInt();
			rollNo.add(num);
		}
		
		StringBuilder sb = new StringBuilder();
		for(int roll: rollNo){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(roll);
		}
		System.out.println("Unique rollNos are: " + sb.toString());
	}
}