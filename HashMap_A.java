import java.util.HashMap;
import java.util.Map;

public class HashMap_A {
	public static void main(String[] args) {

		System.out.println("Here is a String-String key-value HashMap.");
		
		HashMap<String, String> stringStringHashMap = new HashMap<>();

        stringStringHashMap.putIfAbsent("Circle", "All equidistant points from a fixed point called the center.");
        stringStringHashMap.putIfAbsent("Center", "Point from which the circle is measured.");
        stringStringHashMap.putIfAbsent("Point", "A coordinate denoting both an x and y position.");
        stringStringHashMap.putIfAbsent("Radius", "Distance from center to point on circle.");
        stringStringHashMap.putIfAbsent("Diameter", "A chord passing through center, twice the size of radius.");
        stringStringHashMap.putIfAbsent("Chord", "Line segment between two points on a circle.  Diameter is a chord.");
        stringStringHashMap.putIfAbsent("Secant", "A line passing between two points on a circle.");
        stringStringHashMap.putIfAbsent("Tangent", "A line touching one point on a circle.");
        stringStringHashMap.putIfAbsent("Circumference", "Perimeter of circle.");
        stringStringHashMap.putIfAbsent("Segment", "An area of part of circle, from center to two points on circle.");
        stringStringHashMap.putIfAbsent("Major Arc", "Larger segment from on point on circle to another.");
        stringStringHashMap.putIfAbsent("Minor Arc", "Smaller segment from on point on circle to another.");

        for (Map.Entry<String, String> stringEntry : stringStringHashMap.entrySet()) {

            System.out.println(stringEntry.getKey() + " -> " + stringEntry.getValue());
            
        }

	}
}