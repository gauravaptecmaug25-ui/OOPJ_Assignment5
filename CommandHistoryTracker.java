import java.util.*;

class CommandHistoryTracker{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		Queue<String> commands = new LinkedList<>();
		for(int i = 0; i < n; i++){
			commands.offer(sc.next());
		}
		
		int limit = sc.nextInt();
		
		if(commands.size() > limit){
			commands.poll();
		}
		
		StringBuilder sb = new StringBuilder();
		for(String command: commands){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(command);
		}
		
		System.out.println("Recent Commands: " + sb.toString());
	}
}