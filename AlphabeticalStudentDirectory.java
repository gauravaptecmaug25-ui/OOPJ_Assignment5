import java.util.*;

class AlphabeticalStudentDirectory{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		
		List<String> names = new ArrayList<>();
		for(int i = 0; i < n; i++){
			String s = sc.nextLine();
			names.add(s);
		}
		
		Collections.sort(names);
		
		System.out.println("Students: " + String.join(", ", names));
	}
}