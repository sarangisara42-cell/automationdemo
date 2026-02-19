package objectClass;

public class Employee {
	int empId;
	String empName;
	int salary;
	String empDesg;

	public static void main(String[] args) {
		 // Object 1
        Employee ob1 = new Employee();
        ob1.empId = 101;
        ob1.empName = "ABC";
        ob1.salary = 20000;
        ob1.empDesg = "Tester";
        ob1.empDetails();

        // Object 2
        Employee ob2 = new Employee();
        ob2.empId = 102;
        ob2.empName = "XYZ";
        ob2.salary = 25000;
        ob2.empDesg = "Developer";
        ob2.empDetails();

        // Object 3
        Employee ob3 = new Employee();
        ob3.empId = 103;
        ob3.empName = "PQR";
        ob3.salary = 30000;
        ob3.empDesg = "Manager";
        ob3.empDetails();
        
	}

        // Display data
      public void empDetails() {
      System.out.println(empId);
      System.out.println(empName);
      System.out.println(empDesg);
    }
}