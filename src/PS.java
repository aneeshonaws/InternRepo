import java.util.ArrayDeque;
import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class PS {
	
	
	public String remDups(String input)
	{
		String output="";
		Set<Character> st=new TreeSet<>();
		for(char k : input.toCharArray())
			st.add(k);
		for(char s : st)
			output+=s;
		
		return output;
	}
	

	public static void main(String[] args) {
	
		// WAP to remove the duplicate letters in a string
		// Use Set to remove the duplicate letters
		//  AMANDA - > ADMN   // SPARTA -> APRST 
		
		String input="AMMAA";
		System.out.println(new PS().remDups(input));
		//input.charAt(0);
		//char []chars=input.toCharArray();
		
		
		
	}

}
