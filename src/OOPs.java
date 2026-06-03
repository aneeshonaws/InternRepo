
public class OOPs {
public static void main(String[] args)
{
	
	String x="##$$@@abdnbasbd8891";
	
	// Print the count of symbols in this string.
	int count=0;
	for(char ch : x.toCharArray())
	{
		if(!(Character.isLetterOrDigit(ch)))
			count++;
	}
	System.out.println(count);
}
//			int num=100; // 4 Byes 4 x 8 = 32 bits
//			
//			Integer i=new Integer(num);
//			
//	  System.out.println(i.doubleValue());
//	   System.out.println(i.MIN_VALUE);
//	   System.out.println(i.MAX_VALUE);
//	   
//	   		char ch='a'; 
//	   		char ch1='7';
//	   		System.out.println(Character.isAlphabetic(ch1));
//	   		System.out.println(Character.isDigit(ch1));
//	   		System.out.println(Character.isLetter(ch));
//	   		
//}
}
