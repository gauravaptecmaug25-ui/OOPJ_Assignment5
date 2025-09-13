import java.util.*;

class JobQueueManager{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Queue<String> jobs = new LinkedList<>();
		for(int i = 0; i < n; i++){
			jobs.offer(sc.next());
		}
		
		int print = sc.nextInt();
		for(int i = 0; i < print && !jobs.isEmpty(); i++){
			String current = jobs.poll();
			System.out.print("Printing: " + current);
		}
		
		StringBuilder sb = new StringBuilder();
		for(String job : jobs){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(job);
		}
		
		System.out.println(", Oueue: " + sb.toString());
	}
}