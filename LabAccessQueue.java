import java.util.*;

class LabAccessQueue{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		sc.nextLine();
		Queue<String> students = new LinkedList<>();
		for(int i = 0; i < n; i++){
			String name = sc.nextLine();
			students.offer(name);
		}
		
		int removeName = sc.nextInt();
		for(int i = 0; i < removeName; i++){
			students.poll();	
		}
		
		System.out.println(students);
		
	}
}
