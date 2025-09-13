import java.util.*;

class TextEditorUndoSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		sc.nextLine();
		
		Stack<String> actions = new Stack<>();
		for(int i = 0; i < n; i++){
			actions.push(sc.nextLine());
		}
		
		if(!actions.isEmpty()){
			actions.pop();
		}		
		
		StringBuilder sb = new StringBuilder();
		for(String action: actions){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(action);
		}
		
		System.out.println("Recent Actions: " + sb.toString());
	}
}