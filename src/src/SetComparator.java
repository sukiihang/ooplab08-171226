import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class SetComparator<E> implements Comparator<Set<E>> {
    private final Comparator<E> cmp;

    public SetComparator(Comparator<E> cmp) {
        this.cmp = cmp;
    }

    public static <E> Comparator<Set<E>> setComparator(Comparator<E> cmp) {
        return new SetComparator<>(cmp);
    }

    @Override
    public int compare(Set<E> s1, Set<E> s2) {
        int sizeCmp = Integer.compare(s1.size(), s2.size());
        if (sizeCmp != 0) {
            return sizeCmp;
        }

        List<E> list1 = new ArrayList<>(s1);
        List<E> list2 = new ArrayList<>(s2);
        list1.sort(cmp);
        list2.sort(cmp);

        for (int i = 0; i < list1.size(); i++) {
            int elemCmp = cmp.compare(list1.get(i), list2.get(i));
            if (elemCmp != 0) {
                return elemCmp;
            }
        }
        return 0;
    }
}