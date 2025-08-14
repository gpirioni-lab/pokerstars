package ol;

import en.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.g1;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;

public final class l {
    @NotNull
    public static final g1 a(@NotNull e eVar, @NotNull e eVar2) {
        eVar.o().size();
        eVar2.o().size();
        g1.a aVar = g1.f43063c;
        List<f1> o10 = eVar.o();
        ArrayList arrayList = new ArrayList(s.u(o10, 10));
        for (f1 i10 : o10) {
            arrayList.add(i10.i());
        }
        List<f1> o11 = eVar2.o();
        ArrayList arrayList2 = new ArrayList(s.u(o11, 10));
        for (f1 n10 : o11) {
            arrayList2.add(a.a(n10.n()));
        }
        return g1.a.e(aVar, n0.t(z.a1(arrayList, arrayList2)), false, 2, (Object) null);
    }
}
