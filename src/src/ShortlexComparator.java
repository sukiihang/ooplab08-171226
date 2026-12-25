import java.util.Comparator;

public class ShortlexComparator implements Comparator<String> {
    @Override
    public int compare(String s1, String s2) {
        int lenCmp = Integer.compare(s1.length(), s2.length());
        if (lenCmp != 0) {
            return lenCmp;
        }
        return s1.compareToIgnoreCase(s2);
    }
}