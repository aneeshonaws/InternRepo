import java.util.Set;
import java.util.TreeSet;

public class TreeDemo {

	public static void main(String[] args) {
		
		TreeSet<Integer> trs=new TreeSet<Integer>();
		trs.add(5);
		trs.add(3);
		trs.add(7);
		trs.add(5);
		trs.add(8);
		System.out.println(trs);
		System.out.println(trs.ceiling(6)); // 7 Largest Near Element
		System.out.println(trs.floor(6)); // 5  Smaller Near Element
		
		System.out.println(trs.first());
		System.out.println(trs.last());
		System.out.println(trs.headSet(6));
		System.out.println(trs.tailSet(6));
		
		System.out.println(trs.contains(7)); // CHecks for 7
		trs.remove(5); // Removes the element
		trs.clear();  // Format the tree 
	}

}
