
public class EmployeeTest {
	
	
	public static void main(String args[]){
		Employee e1 = new Employee();
		Employee e2 = new Employee("Faris", "AlRasheed", 30000);
		
		e1.readData();
		
		System.out.println(e1);
		System.out.println(e2);
	}
	
	
}
