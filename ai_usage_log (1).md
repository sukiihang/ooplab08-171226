# AI Usage Log

- **Model:** Gemini 3.1 Pro
- **Topic:** Implementing a Set using `HashMap` in Java

---

## Turn 1

### Prompt

ถ้าจะเขียน set โดยใช้ hashmap ใน java ควรมีฟังก์ชันอะไรบ้าง

### Answer

การสร้าง Set โดยใช้ `HashMap` ใน Java (ซึ่งเป็นวิธีเดียวกับที่ `java.util.HashSet` ของ Java ใช้งานจริง) มีแนวคิดหลักคือ **นำสมาชิกของ Set ไปเก็บไว้เป็น Key ของ HashMap** เพื่อการันตีว่าข้อมูลจะไม่ซ้ำกัน ส่วน **Value** จะใช้ตัวแปร Dummy Object เพียงตัวเดียวร่วมกันทั้งคลาสเพื่อประหยัดหน่วยความจำ

ฟังก์ชันที่ควรมีสามารถแบ่งออกเป็น 4 กลุ่มหลักดังนี้

#### 1. ฟังก์ชันหลัก (Core Operations)

| ฟังก์ชัน            | การทำงานภายใน (Map)         | ค่าที่คืนกลับ (Return)                                          |
| :------------------ | :-------------------------- | :-------------------------------------------------------------- |
| `add(element)`      | `map.put(element, PRESENT)` | `boolean` (`true` ถ้าเพิ่มสำเร็จ / `false` ถ้ามีค่านี้อยู่แล้ว) |
| `remove(element)`   | `map.remove(element)`       | `boolean` (`true` ถ้าลบสำเร็จ / `false` ถ้าไม่พบค่านี้)         |
| `contains(element)` | `map.containsKey(element)`  | `boolean` (`true` ถ้ามีสมาชิกนี้อยู่ใน Set)                     |

#### 2. ฟังก์ชันจัดการสถานะและวนลูป (Utility & Iteration)

- **`size()`**: คืนค่าจำนวนสมาชิกทั้งหมด (`map.size()`)
- **`isEmpty()`**: ตรวจสอบว่า Set ว่างอยู่หรือไม่ (`map.isEmpty()`)
- **`clear()`**: ลบสมาชิกทั้งหมดใน Set (`map.clear()`)
- **`iterator()`**: คืนค่า `Iterator` จาก `map.keySet().iterator()` (ควรให้คลาส `implements Iterable` เพื่อให้ใช้กับลูป `for-each` ได้)

#### 3. ฟังก์ชันจัดการแบบกลุ่ม (Set Operations)

- **`addAll(otherSet)` (Union)**: เพิ่มสมาชิกทั้งหมดจากอีก Set หนึ่งเข้ามา
- **`retainAll(otherSet)` (Intersection)**: เก็บไว้เฉพาะสมาชิกที่มีซ้ำกันในทั้งสอง Set
- **`removeAll(otherSet)` (Difference)**: ลบสมาชิกทั้งหมดที่มีอยู่ในอีก Set หนึ่งออก
- **`containsAll(otherSet)` (Subset)**: ตรวจสอบว่า Set นี้มีสมาชิกครบทุกตัวของอีก Set หรือไม่

#### 4. ฟังก์ชันพื้นฐานของ Java Object

- **`toString()`**: แปลงข้อมูลเป็นข้อความ (`map.keySet().toString()`)
- **`equals(Object o)` และ `hashCode()`**: ใช้เปรียบเทียบว่า Set สองตัวมีสมาชิกเหมือนกันทุกตัวหรือไม่ (`map.keySet().equals(...)` และ `map.keySet().hashCode()`)

#### ตัวอย่างโครงสร้างโค้ดเบื้องต้น

```java
import java.util.HashMap;
import java.util.Iterator;

public class MyHashSet<E> implements Iterable<E> {
    private final HashMap<E, Object> map;
    private static final Object PRESENT = new Object();

    public MyHashSet() {
        this.map = new HashMap<>();
    }

    public boolean add(E element) {
        return map.put(element, PRESENT) == null;
    }

    public boolean remove(Object element) {
        return map.remove(element) == PRESENT;
    }

    public boolean contains(Object element) {
        return map.containsKey(element);
    }

    public int size() {
        return map.size();
    }

    public boolean isEmpty() {
        return map.isEmpty();
    }

    public void clear() {
        map.clear();
    }

    @Override
    public Iterator<E> iterator() {
        return map.keySet().iterator();
    }

    public void addAll(MyHashSet<E> other) {
        for (E item : other) {
            this.add(item);
        }
    }

    @Override
    public String toString() {
        return map.keySet().toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MyHashSet<?> other)) return false;
        return this.map.keySet().equals(other.map.keySet());
    }

    @Override
    public int hashCode() {
        return map.keySet().hashCode();
    }
}
```

---

## Turn 2

### Prompt

ถ้าใช้ hashmap มีวิธีอื่นมั้ย

### Answer

มีอีกหลายวิธีในการใช้ `HashMap` มาสร้าง Set โดยแต่ละวิธีจะต่างกันที่ **สิ่งที่เก็บไว้ในฝั่ง Value** และ **โครงสร้างคลาส**

1. **ใช้ `Collections.newSetFromMap()`**: แปลง `Map` ว่างให้เป็น `Set` ได้ทันที โดยภายในใช้ `Boolean.TRUE` เป็น Value
2. **เก็บสมาชิกเป็นทั้ง Key และ Value (Canonicalizing Set / `LookupSet`)**: ใส่ตัวข้อมูลลงไปเป็นทั้ง Key และ Value (`map.put(element, element)`) ทำให้สามารถเพิ่มเมธอด `get(element)` เพื่อดึง Object ต้นฉบับออกมาได้ใน $O(1)$
3. **ใช้ `null` เป็น Value แทน Dummy Object**: ใช้ `HashMap<E, Void>` และใส่ `null` เป็น Value แต่ต้องเช็ก `containsKey()` ก่อนทุกครั้งใน `add()` และ `remove()`
4. **สืบทอดจาก `AbstractSet`**: `extends AbstractSet` เพื่อลดการเขียนเมธอดพื้นฐานอย่าง `equals()`, `hashCode()`, `toString()`, `addAll()`, `removeAll()` เองทั้งหมด

| วิธี                            | สิ่งที่เก็บใน Value     | จุดเด่น                                               | ข้อจำกัด                                    |
| :------------------------------ | :---------------------- | :---------------------------------------------------- | :------------------------------------------ |
| **Wrapper + Dummy Object**      | `static Object PRESENT` | ค้นหา/เพิ่ม/ลบ แค่รอบเดียว $O(1)$ และรองรับค่า `null` | ต้องเขียนเมธอดพื้นฐานเองทั้งหมด             |
| **`Collections.newSetFromMap`** | `Boolean.TRUE`          | โค้ดบรรทัดเดียว เปลี่ยนชนิด Map ง่าย                  | เพิ่มเมธอดพิเศษของตัวเองไม่ได้              |
| **Key และ Value ตัวเดียวกัน**   | ตัว `element` เอง       | เพิ่มเมธอด `get()` ดึง Object เดิมกลับมาได้           | จัดการค่า `null` ซับซ้อนกว่า                |
| **ใช้ `null` เป็น Value**       | `null`                  | ไม่ต้องประกาศตัวแปร Dummy                             | ต้องค้นหา 2 รอบใน `add` และ `remove`        |
| **`extends AbstractSet`**       | `Object` หรือ `Boolean` | ได้เมธอดกลุ่ม Set และ `equals`/`hashCode` ฟรี         | ต้องไม่ลืม Override `contains` และ `remove` |

---

## Turn 3

### Prompt

ถ้า import แค่ set hashmap และ interface

### Answer

หากจำกัดการ `import` และไม่ใช้ `AbstractSet` หรือ `Collections` สามารถเขียนคลาสที่ `implements Set<E>` และส่งต่องาน (Delegate) เมธอดส่วนใหญ่ไปที่ `map.keySet()` ได้โดยตรง ยกเว้น `addAll` ที่ต้องวนลูปเรียก `add(e)` เอง (และจำเป็นต้อง `import java.util.Collection;` และ `java.util.Iterator;` ตามข้อกำหนดของ `interface Set<E>`)

```java
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class MyHashSet<E> implements Set<E> {
    private final HashMap<E, Object> map = new HashMap<>();
    private static final Object PRESENT = new Object();

    @Override public int size() { return map.size(); }
    @Override public boolean isEmpty() { return map.isEmpty(); }
    @Override public boolean contains(Object o) { return map.containsKey(o); }
    @Override public Iterator<E> iterator() { return map.keySet().iterator(); }
    @Override public Object[] toArray() { return map.keySet().toArray(); }
    @Override public <T> T[] toArray(T[] a) { return map.keySet().toArray(a); }
    @Override public boolean add(E e) { return map.put(e, PRESENT) == null; }
    @Override public boolean remove(Object o) { return map.remove(o) == PRESENT; }
    @Override public boolean containsAll(Collection<?> c) { return map.keySet().containsAll(c); }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            if (add(e)) modified = true;
        }
        return modified;
    }

    @Override public boolean retainAll(Collection<?> c) { return map.keySet().retainAll(c); }
    @Override public boolean removeAll(Collection<?> c) { return map.keySet().removeAll(c); }
    @Override public void clear() { map.clear(); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Set<?> other)) return false;
        return map.keySet().equals(other);
    }

    @Override public int hashCode() { return map.keySet().hashCode(); }
    @Override public String toString() { return map.keySet().toString(); }
}
```

---

## Turn 4

### Prompt

มีวิธีอื่นมั้ยที่เข้าใจง่ายกว่านี้

### Answer

วิธีที่เข้าใจง่ายที่สุดคือ **สร้าง `interface` ของตัวเอง (`MySet<E>`)** เพื่อตัดเมธอดที่ไม่จำเป็นของ `java.util.Set` ออก และใช้ `HashMap<E, Boolean>` คู่กับ `if (map.containsKey(item))` แบบตรงไปตรงมา

```java
public interface MySet<E> {
    boolean add(E item);
    boolean remove(E item);
    boolean contains(E item);
    int size();
    boolean isEmpty();
    void clear();
}
```

```java
import java.util.HashMap;

public class SimpleHashSet<E> implements MySet<E> {
    private HashMap<E, Boolean> map = new HashMap<>();

    @Override
    public boolean add(E item) {
        if (map.containsKey(item)) return false;
        map.put(item, true);
        return true;
    }

    @Override
    public boolean remove(E item) {
        if (!map.containsKey(item)) return false;
        map.remove(item);
        return true;
    }

    @Override public boolean contains(E item) { return map.containsKey(item); }
    @Override public int size() { return map.size(); }
    @Override public boolean isEmpty() { return map.isEmpty(); }
    @Override public void clear() { map.clear(); }
    @Override public String toString() { return map.keySet().toString(); }
}
```

---

## Turn 5

### Prompt

เขียนวิธีที่ 2 แบบเต็ม

### Answer

โค้ดแบบเต็มสำหรับ **วิธีที่ 2 (`LookupSet<E>`)** ที่เก็บสมาชิกเป็นทั้ง Key และ Value พร้อม `implements Set<E>` และเมธอดพิเศษ `get()` กับ `intern()`

#### `LookupSet.java`

```java
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class LookupSet<E> implements Set<E> {
    private final HashMap<E, E> map;

    public LookupSet() {
        this.map = new HashMap<>();
    }

    public E get(E element) {
        return map.get(element);
    }

    public E intern(E element) {
        if (element == null) {
            map.put(null, null);
            return null;
        }
        E existing = map.putIfAbsent(element, element);
        return (existing != null) ? existing : element;
    }

    @Override
    public boolean add(E e) {
        if (map.containsKey(e)) return false;
        map.put(e, e);
        return true;
    }

    @Override
    public boolean remove(Object o) {
        if (!map.containsKey(o)) return false;
        map.remove(o);
        return true;
    }

    @Override public boolean contains(Object o) { return map.containsKey(o); }
    @Override public int size() { return map.size(); }
    @Override public boolean isEmpty() { return map.isEmpty(); }
    @Override public void clear() { map.clear(); }
    @Override public Iterator<E> iterator() { return map.keySet().iterator(); }
    @Override public Object[] toArray() { return map.keySet().toArray(); }
    @Override public <T> T[] toArray(T[] a) { return map.keySet().toArray(a); }
    @Override public boolean containsAll(Collection<?> c) { return map.keySet().containsAll(c); }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            if (add(e)) modified = true;
        }
        return modified;
    }

    @Override public boolean retainAll(Collection<?> c) { return map.keySet().retainAll(c); }
    @Override public boolean removeAll(Collection<?> c) { return map.keySet().removeAll(c); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Set)) return false;
        return map.keySet().equals(o);
    }

    @Override public int hashCode() { return map.keySet().hashCode(); }
    @Override public String toString() { return map.keySet().toString(); }
}
```

#### `Main.java`

```java
import java.util.Objects;

class User {
    int id;
    String name;

    User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User other = (User) o;
        return this.id == other.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "'}";
    }
}

public class Main {
    public static void main(String[] args) {
        LookupSet<User> users = new LookupSet<>();

        users.add(new User(1, "Somchai"));
        users.add(new User(2, "Suda"));
        users.add(new User(1, "Duplicate"));

        User found = users.get(new User(1, ""));
        System.out.println("Found: " + found);

        User canonical = users.intern(new User(1, "OtherName"));
        System.out.println("Same reference? " + (found == canonical));

        for (User u : users) {
            System.out.println(u);
        }
    }
}
```
