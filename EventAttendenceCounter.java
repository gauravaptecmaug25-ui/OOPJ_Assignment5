import java.util.*;

class EventAttendenceCounter{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		
		Set<String> names = new LinkedHashSet<>();
		for(int i = 0; i < n; i++){
			String s = sc.nextLine();
			names.add(s);
		}
		
		System.out.println("Total Unique attendees: " + names.size());
		
	}
}