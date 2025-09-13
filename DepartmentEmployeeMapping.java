import java.util.*;

class DepartmentEmployeeMapping{
	public static void main(String[] args){
		
		Map<String, List<String>> departments = new LinkedHashMap<>();
		
		departments.put("IT", Arrays.asList("Amit", "Rohan"));
		departments.put("HR", Arrays.asList("Priya"));
		
		System.out.print("Department Structure: ");
		int deptCount = 0;
		for(Map.Entry<String, List<String>> entry : departments.entrySet()){
			System.out.print(entry.getKey() + ": ");
			List<String> employees = entry.getValue();
			
			for(int i = 0; i < employees.size(); i++){
				System.out.print(employees.get(i));
				if(i < employees.size()-1){
					System.out.print(", ");
				}
			}	
			deptCount++;
			if(deptCount < departments.size()){
				System.out.print("; ");
			}
		}
		
		
	}
}