import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // 1. สร้างและใช้งาน mySet พื้นฐาน
        Set<String> setA = new mySet<>();
        setA.add("banana");
        setA.add("cat");
        setA.add("cat"); // ค่าซ้ำ จะไม่ถูกเพิ่มเข้าไป

        Set<String> setB = new mySet<>();
        setB.addAll(Arrays.asList("apple", "dog"));

        Set<String> setC = new mySet<>();
        setC.addAll(Arrays.asList("ant", "bat", "cow"));

        Set<String> setD = new mySet<>();
        setD.addAll(Arrays.asList("Cat", "banana"));

        Set<String> setE = new mySet<>();
        setE.add("zebra");

        System.out.println("=== 1. ทดสอบ mySet พื้นฐาน ===");
        System.out.println("setA: " + setA + " (size = " + setA.size() + ")");
        System.out.println("setA มี 'cat' หรือไม่: " + setA.contains("cat"));
        System.out.println("setA.equals(setD): " + setA.equals(setD)); // false เพราะ "cat" != "Cat"

        // ตัวอย่าง Union (รวมเซต)
        Set<String> union = new mySet<>();
        union.addAll(setA);
        union.addAll(setB);
        System.out.println("setA U setB: " + union);

        // 2. ทดสอบ ShortlexComparator เดี่ยวๆ
        System.out.println("\n=== 2. ทดสอบ ShortlexComparator ===");
        Comparator<String> shortlex = new ShortlexComparator();
        List<String> words = new ArrayList<>(Arrays.asList("banana", "Dog", "cat", "a", "apple", "ant"));
        words.sort(shortlex);
        System.out.println("เรียงคำด้วย Shortlex: " + words);

        // 3. ทดสอบ SetComparator ร่วมกับ ShortlexComparator
        System.out.println("\n=== 3. ทดสอบ SetComparator ===");
        Comparator<Set<String>> setCmp = mySet.setComparator(shortlex);

        // เปรียบเทียบทีละคู่
        System.out.println("compare(setE, setA) [size 1 vs 2]: " + setCmp.compare(setE, setA));
        System.out.println("compare(setA, setB) [size 2 เท่ากัน]: " + setCmp.compare(setA, setB));
        System.out.println("compare(setA, setD) [cat vs Cat]: " + setCmp.compare(setA, setD));

        // นำเซตหลายๆ ตัวมาเรียงลำดับด้วย SetComparator
        List<Set<String>> listOfSets = new ArrayList<>(Arrays.asList(setC, setB, setA, setE));
        listOfSets.sort(setCmp);

        System.out.println("\nลำดับของเซตหลังเรียงด้วย SetComparator + Shortlex:");
        for (Set<String> s : listOfSets) {
            System.out.println("  size=" + s.size() + " -> " + s);
        }
    }
}