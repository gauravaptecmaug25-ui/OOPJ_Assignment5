import java.util.*;

class Employee{
	String name;
	int salary;
	
	Employee(String name, int salary){
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public String toString(){
		return name + ":" + salary;
	}
}

public class EmployeeSortingSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		List<Employee> employees = new ArrayList<>();
		employees.add(new Employee("Amit", 50000));
		employees.add(new Employee("Priya", 60000));
		employees.add(new Employee("Rohan", 45000));
		
		Collections.sort(employees, Comparator.comparingDouble(e -> e.salary));
		
		System.out.print("Sorted by Salary: ");
		for(int i = 0; i < employees.size(); i++){
			System.out.print(employees.get(i));
			if(i < employees.size() - 1){
				System.out.print(", ");
			}
		}
		
	}
}