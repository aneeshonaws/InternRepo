import java.util.ArrayList;
import java.util.Scanner;

public class Prog {
	static Scanner sc=new Scanner(System.in);
	
	static ArrayList<Employee> mylist=new ArrayList<Employee>();
	
	
public static void main(String[] args) {
	while(true)
	{
	System.out.println("***Product Management System***");
	System.out.println("\t1.New Employee");
	System.out.println("\t2.Edit Product");
	System.out.println("\t3.Delete Product");
	System.out.println("\t4.Search Product");
	System.out.println("\t5.View All Products");
	System.out.println("\t0.Exit");
	System.out.println("Enter Your Choice:");
	
	int ch=sc.nextInt();
	switch(ch)
	{
	case 1:
			getEmployee();
			break;
	case 5:
			displayAll();
			break;
	}
	}
}


private static void displayAll() {
	
	for(Employee e: mylist)
		System.out.println(e);
	
}


private static void getEmployee() 
{
	System.out.println("Enter Employee ID,Name & Age");
	int id=sc.nextInt();
	String name=sc.next();
	int age=sc.nextInt();
	Employee e=new Employee(id, name, age);
	mylist.add(e);
}
}
