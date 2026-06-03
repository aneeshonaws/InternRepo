import java.util.Scanner;

public class LabAssessment 
{
	static Scanner sc=new Scanner(System.in);
public static void main(String[] args) {
	System.out.println("***Product Management System***");
	System.out.println("\t1.New Product");
	System.out.println("\t2.Edit Product");
	System.out.println("\t3.Delete Product");
	System.out.println("\t4.Search Product");
	System.out.println("\t5.View All Products");
	System.out.println("\t0.Exit");
	System.out.println("Enter Your Choice:");
	
	int ch=sc.nextInt();
	switch (ch) {
	case 5: 
		{
			getProduct();
			break;
		
	}
	default:
		System.out.println("Invalid Choice !");
	}
}

private static void getProduct() 
{
//	System.out.print("Product ID :");
//	int ch=sc.nextInt();
	
//	System.out.println("Enter the type of Search");
//	System.out.println("1.By Product ID");
//	System.out.println("2.By Category");
//	System.out.println("3.By Price Range");
//	System.out.println("Enter Your Choice :");
//	int ch=sc.nextInt();
//	System.out.println("Enter  Price Range (Min and Max ):");
//	int chc=sc.nextInt();
//	int cch=sc.nextInt();
//	
	System.out.println("Product ID  Name     Category Price  Quantity");
	System.out.println("   1001     Fevicol     Gum      25      10");
	System.out.println("   1002     Reynolds    Pen      20      50");
	System.out.println("   1003     Gluestick   Gum      15      10");
	
	//char c12=sc.next().charAt(0);
	//System.out.println("Product Deleted.");
//	if(c12=='y')
//	{
//	System.out.print("Product Name :");
//	String name=sc.next();
//	System.out.print("Product Category :");
//	String name2=sc.next();
//	System.out.print("Product Price :");
//	int ch2=sc.nextInt();
//	System.out.print("Product Quantity :");
//	int ch3=sc.nextInt();
//	System.out.println("Product Saved");
//	}
}

}
