package Constructor;

public class Employee1 {
	int empId;
	String empName;
	int age;
	String qualifi;
	static String institutename="Luminar" ; 
	
	public Employee1(int empId,String empName,int age,String qualifi) {
		this.empId=empId;
		this.empName=empName;
		this.age=age;
		this.qualifi=qualifi;
		
	}
	
	public void printDetails() {
		System.out.println("Employee id= " + empId);
		System.out.println("Employee Name= " + empName);
		System.out.println("Employee Age= " + age);
		System.out.println("Employee Qualification= " + qualifi);
		System.out.println("inst Name= " + institutename);
	}

	public static void main(String[] args) {
	Employee1 ob1=new Employee1 (101,"saran",28,"Msc");	
ob1.printDetails();
Employee1 ob2=new Employee1 (102,"vimal",28,"MCA");	
ob2.printDetails();
	}

}
