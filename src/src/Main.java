import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        mySet<String> set = new mySet<>();

        // 1. ทดสอบสถานะเริ่มต้น (isEmpty, size)
        IO.println("=== 1. Initial State ===");
        IO.println("isEmpty: " + set.isEmpty()); // true
        IO.println("size: " + set.size());       // 0

        // 2. ทดสอบ add() รวมถึงกรณีเพิ่มค่าซ้ำ
        IO.println("\n=== 2. add() ===");
        IO.println("add Apple: " + set.add("Apple"));     // true
        IO.println("add Banana: " + set.add("Banana"));   // true
        IO.println("add Cherry: " + set.add("Cherry"));   // true
        IO.println("add Apple ซ้ำ: " + set.add("Apple")); // false
        IO.println("Set: " + set);
        IO.println("size: " + set.size());                // 3
        IO.println("isEmpty: " + set.isEmpty());          // false

        // 3. ทดสอบ contains()
        IO.println("\n=== 3. contains() ===");
        IO.println("contains Banana: " + set.contains("Banana")); // true
        IO.println("contains Mango: " + set.contains("Mango"));   // false

        // 4. ทดสอบ iterator()
        IO.println("\n=== 4. iterator() ===");
        Iterator<String> it = set.iterator();
        IO.print("Elements: ");
        while (it.hasNext()) {
            IO.print(it.next() + " ");
        }
        IO.println();

        // 5. ทดสอบ remove()
        IO.println("\n=== 5. remove() ===");
        IO.println("remove Banana: " + set.remove("Banana")); // true
        IO.println("remove Mango: " + set.remove("Mango"));   // false
        IO.println("Set หลังลบ: " + set);

        // 6. ทดสอบ addAll()
        IO.println("\n=== 6. addAll() ===");
        List<String> moreFruits = Arrays.asList("Cherry", "Date", "Elderberry");
        IO.println("addAll [Cherry, Date, Elderberry]: " + set.addAll(moreFruits)); // true
        IO.println("Set: " + set);

        // 7. ทดสอบ containsAll()
        IO.println("\n=== 7. containsAll() ===");
        IO.println("containsAll [Apple, Date]: " + set.containsAll(Arrays.asList("Apple", "Date")));   // true
        IO.println("containsAll [Apple, Mango]: " + set.containsAll(Arrays.asList("Apple", "Mango"))); // false

        // 8. ทดสอบ retainAll() (เก็บไว้เฉพาะสมาชิกที่ซ้ำกัน)
        IO.println("\n=== 8. retainAll() ===");
        IO.println("retainAll [Apple, Cherry, Mango]: " + set.retainAll(Arrays.asList("Apple", "Cherry", "Mango"))); // true
        IO.println("Set หลัง retainAll: " + set); // [Apple, Cherry]

        // 9. ทดสอบ removeAll()
        IO.println("\n=== 9. removeAll() ===");
        IO.println("removeAll [Cherry, Mango]: " + set.removeAll(Arrays.asList("Cherry", "Mango"))); // true
        IO.println("Set หลัง removeAll: " + set); // [Apple]

        // 10. ทดสอบ clear()
        IO.println("\n=== 10. clear() ===");
        set.clear();
        IO.println("Set หลัง clear: " + set);   // []
        IO.println("isEmpty: " + set.isEmpty()); // true
        IO.println("size: " + set.size());       // 0
    }
}