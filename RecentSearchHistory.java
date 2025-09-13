import java.util.*;

class RecentSearchHistory{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		Queue<String> searches = new LinkedList<>();
		int limit = n - 1;
		
		for(int i = 0; i < n; i++){
			String s = sc.nextLine();
			searches.offer(s);
			
			if(searches.size() > limit){
				searches.poll();
			}
		}
		
		System.out.println("Recent Searches: " + String.join(", ", searches));
		
	}
}