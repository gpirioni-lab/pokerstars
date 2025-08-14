package s9;

import java.util.ArrayList;
import java.util.Collection;

public class f {

    public interface a<T> {
        boolean test(T t10);
    }

    public static <T> ArrayList<T> a(Collection<T> collection, a<T> aVar) {
        ArrayList<T> arrayList = new ArrayList<>();
        for (T next : collection) {
            if (aVar.test(next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
