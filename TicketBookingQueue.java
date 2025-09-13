import java.util.*;

class TicketBookingQueue{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Queue<String> customers = new LinkedList<>();
		for(int i = 0; i < n; i++){
			customers.add(sc.next());
		}
		
		int serve = sc.nextInt();
		
		for(int i = 0; i < serve && !customers.isEmpty(); i++){
			String served = customers.poll();
			System.out.print("Serving: " + served);
		}
		
		StringBuilder sb = new StringBuilder();
		for(String customer: customers){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(customer);
		}
		
		System.out.println(", Queue: " + sb.toString());
	}
}