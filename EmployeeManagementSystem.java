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

class EmployeeManagementSystem{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		
		List<Employee> employees = new ArrayList<>();
		employees.add(new Employee("Amit", 50000));
		employees.add(new Employee("Priya", 60000));
		
		System.out.print("Employees List: ");
		for(int i = 0; i < employees.size(); i++){
			System.out.print(employees.get(i));
			if(i < employees.size() - 1){
				System.out.print(", ");
			}
		}
	}
}