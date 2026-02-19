package inheritance;
//Parent class
class Member {
 String name;
 int age;
 long phoneNo;
 String address;
 double salary;

 void printDetails() {
     System.out.println("Name       : " + name);
     System.out.println("Age        : " + age);
     System.out.println("Phone No   : " + phoneNo);
     System.out.println("Address    : " + address);
     System.out.println("Salary     : " + salary);
 }
}

//Child class 1
class Employee extends Member {
 String specialization;
}

//Child class 2
class Manager extends Member {
 String department;
}

//Main class
public class taskHierarchicalInheritance {
	public static void main(String[] args) {

        // Employee object
        Employee emp = new Employee();
        emp.name = "Ravi";
        emp.age = 25;
        emp.phoneNo = 9876543210L;
        emp.address = "Chennai";
        emp.salary = 30000;
        emp.specialization = "Java Developer";

        System.out.println("Employee Details");
        emp.printDetails();
        System.out.println("Specialization: " + emp.specialization);

        System.out.println("-----------------------------");

        // Manager object
        Manager mgr = new Manager();
        mgr.name = "Priya";
        mgr.age = 35;
        mgr.phoneNo = 9123456780L;
        mgr.address = "Bangalore";
        mgr.salary = 60000;
        mgr.department = "IT";

        System.out.println("Manager Details");
        mgr.printDetails();
        System.out.println("Department   : " + mgr.department);
    }
}

