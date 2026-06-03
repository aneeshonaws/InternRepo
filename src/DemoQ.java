
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


class SortByName implements Comparator<Person>
{

	@Override
	public int compare(Person o1, Person o2) {
		return o1.getName().compareTo(o2.getName());
	}	
}
class SortByAge implements Comparator<Person>
{

	@Override
	public int compare(Person o1, Person o2) {
		// TODO Auto-generated method stub
		return o1.getAge()-o2.getAge();
	}
	
}

public class DemoQ {

	public static void main(String[] args) {
	
		List<Person> arr=new ArrayList<Person>();
		Person p1=new Person("Ramkumar", 21);
		Person p2=new Person("Ramesh",23);
		Person p3=new Person("Gowtham", 32);
		arr.add(p1); arr.add(p2); arr.add(p3);
		
		System.out.println(arr);
		Collections.sort(arr,new SortByAge());
		
		System.out.println(arr);
		
	}
}
