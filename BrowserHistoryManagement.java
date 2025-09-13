import java.util.*;

class BrowserHistoryManagement{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		Stack<String> history = new Stack<>();
		for(int i = 0; i < n; i++){
			history.push(sc.nextLine());
		}
		
		int back = sc.nextInt();
		
		for(int i = 0; i < back && !history.isEmpty(); i++){
			String delete = history.pop();
		}
		
		StringBuilder sb = new StringBuilder();
		for(String search: history){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(search);
		}
		
		System.out.println("Current history: " + sb.toString());
	}
}