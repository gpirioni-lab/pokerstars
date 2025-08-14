package mm;

import java.util.ArrayList;
import java.util.List;
import lm.a;
import org.jetbrains.annotations.NotNull;

public final class h {
    @NotNull
    public static final List<a.e.c> a(@NotNull List<a.e.c> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list.size());
        for (a.e.c next : list) {
            int A = next.A();
            for (int i10 = 0; i10 < A; i10++) {
                arrayList.add(next);
            }
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
