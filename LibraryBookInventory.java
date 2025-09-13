import java.util.*;

class LibraryBookInventory{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		
		Map<String, Integer> books = new LinkedHashMap<>();
		for(int i = 0; i < n; i++){
			String name = sc.next();
			int copies = sc.nextInt();
			books.put(name, copies);
		}
		
		String borrowBooks = sc.next();
		int borrowCopies = sc.nextInt();
		
		if(books.containsKey(borrowBooks)){
			int current = books.get(borrowBooks);
			if(current >= borrowCopies){
				books.put(borrowBooks, current - borrowCopies);
			}else{
				System.out.println("Not enough copies of: " + borrowBooks);
				return;
			}
		}
		
		StringBuilder sb = new StringBuilder();
		for(Map.Entry<String, Integer> entry: books.entrySet()){
			if(sb.length() > 0){
				sb.append(", ");
			}
			sb.append(entry.getKey()).append(":").append(entry.getValue());
		}
		
		System.out.println("Current Inventory: " + sb.toString());
	}
}