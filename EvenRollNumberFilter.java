import java.util.*;

class EvenRollNumberFilter{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		List<Integer> numbers = new ArrayList<>();
		for(int i = 0; i < n; i++){
			numbers.add(sc.nextInt());
		}
		
		numbers.removeIf(num -> num % 2 != 0);
		
		StringBuilder sb = new StringBuilder();
		for(int number: numbers){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(number);
		}
		System.out.println("Even Roll nos: " + sb.toString());
	}
}