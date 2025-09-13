import java.util.*;

class ElectronicVotingSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Set<Integer> voterId = new LinkedHashSet<>();
		for(int i = 0; i < n; i++){
			int num = sc.nextInt();
			voterId.add(num);
		}
		
		System.out.println("Total Voters: " + voterId.size());
	}
}