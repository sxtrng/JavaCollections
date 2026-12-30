import java.util.LinkedList;

public class LinkedList_A {
	public static void main(String[] args) {
		
		LinkedList<String> stringList = new LinkedList<>();

		stringList.add("First Addition");
		stringList.add("Second Addition");
		stringList.add("Third Addition");

		for (String string : stringList) {
			System.out.println(string);
		}

	}
}