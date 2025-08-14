package km;

import im.q;
import im.t;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<q> f42517a;

    public g(@NotNull t tVar) {
        List<q> v10 = tVar.v();
        if (tVar.w()) {
            int s10 = tVar.s();
            List<q> v11 = tVar.v();
            ArrayList arrayList = new ArrayList(s.u(v11, 10));
            int i10 = 0;
            for (T next : v11) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                q qVar = (q) next;
                if (i10 >= s10) {
                    qVar = qVar.toBuilder().E(true).build();
                }
                arrayList.add(qVar);
                i10 = i11;
            }
            v10 = arrayList;
        }
        this.f42517a = v10;
    }

    @NotNull
    public final q a(int i10) {
        return this.f42517a.get(i10);
    }
}
