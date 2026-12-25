import java.util.HashMap;
import java.util.Map;

public class HashMap_B {
	public static void main(String[] args) {

		System.out.println("\nHere is an Integer-String key-value HashMap.");
		
		HashMap<Integer, String> hashMap = new HashMap<>();

        hashMap.putIfAbsent(0, "Ch 0");
        hashMap.putIfAbsent(1, "Ch 1");
        hashMap.putIfAbsent(2, "Ch 2");
        hashMap.putIfAbsent(3, "Ch 3");
        hashMap.putIfAbsent(4, "quit");

        System.out.println("Printing all the key-value pairs.");
        for (Map.Entry<Integer, String> hm : hashMap.entrySet()) {
            System.out.println(hm.getKey() + " -> " + hm.getValue());
        }

        System.out.println("\nPrinting select key-value pairs.");
        System.out.println("Value for k-0" + ": " + hashMap.get(0));


        System.out.println("\nChanging key-value pairs.");
        hashMap.put(0, "quit");
        hashMap.put(4, "Ch 4");

        for (Map.Entry<Integer, String> hm : hashMap.entrySet()) {
            System.out.println(hm.getKey() + " -> " + hm.getValue());
        }

        System.out.println("\n");

	}
}