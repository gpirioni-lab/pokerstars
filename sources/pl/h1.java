package pl;

import dn.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nm.f;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.y;

public abstract class h1<Type extends k> {
    private h1() {
    }

    public /* synthetic */ h1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract List<Pair<f, Type>> a();

    @NotNull
    public final <Other extends k> h1<Other> b(@NotNull Function1<? super Type, ? extends Other> function1) {
        if (this instanceof z) {
            z zVar = (z) this;
            return new z(zVar.c(), (k) function1.invoke(zVar.d()));
        } else if (this instanceof i0) {
            List<Pair> a10 = a();
            ArrayList arrayList = new ArrayList(s.u(a10, 10));
            for (Pair pair : a10) {
                arrayList.add(y.a((f) pair.a(), function1.invoke((k) pair.b())));
            }
            return new i0(arrayList);
        } else {
            throw new r();
        }
    }
}
