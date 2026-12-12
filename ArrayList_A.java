import java.util.ArrayList;

public class ArrayList_A {
	public static void main(String[] args) {
		
		ArrayList<Integer> values = new ArrayList<>();

		values.add(2);
		values.add(4);
		values.add(6);
		values.add(8);
		values.add(10);

		for (int value : values) {
			System.out.print(value + " ");
		}

		System.out.println();

		values.remove(0);

		for (int value : values) {
			System.out.print(value + " ");
		}

		System.out.println();

		for (int i = 0; i < values.size(); i++) {
			System.out.print(values.get(i) + " ");	
		}
		
		System.out.println();

		values.add(12);

		for (int i = 0; i < values.size(); i++) {
			System.out.print(values.get(i) + " ");	
		}
		
		System.out.println();



	}
}