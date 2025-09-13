import java.util.*;

class DailyTaskTracker{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		int task = sc.nextInt();
		sc.nextLine();
		ArrayList<String> tasks = new ArrayList<>();
		for(int i = 0; i < task; i++){
			String t = sc.nextLine();
			tasks.add(t);
		}
		
		String taskDone = sc.nextLine();
		if(tasks.contains(taskDone)){
			tasks.remove(taskDone);
		}
		
		System.out.println("Remaining tasks: " + String.join(", ", tasks));
	}
}