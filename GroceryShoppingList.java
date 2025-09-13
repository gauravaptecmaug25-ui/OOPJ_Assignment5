import java.util.*;

class GroceryShoppingList{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		int items = sc.nextInt();
		sc.nextLine();
		List<String> list = new ArrayList<>();
		
		for(int i = 0; i < items; i++){
			String cart = sc.nextLine();
			list.add(cart);
		}
		
		String removeItem = sc.nextLine();
		list.remove(removeItem);
		
		System.out.println("Items to buy: " + String.join(", ", list));
		
		
	}
}