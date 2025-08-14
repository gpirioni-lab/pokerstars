package rl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import nm.c;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.l0;
import pl.m0;
import pl.o0;
import pl.p0;

public final class i implements p0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final List<m0> f46218a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f46219b;

    public i(@NotNull List<? extends m0> list, @NotNull String str) {
        this.f46218a = list;
        this.f46219b = str;
        list.size();
        z.X0(list).size();
    }

    public void a(@NotNull c cVar, @NotNull Collection<l0> collection) {
        for (m0 a10 : this.f46218a) {
            o0.a(a10, cVar, collection);
        }
    }

    @NotNull
    public List<l0> b(@NotNull c cVar) {
        ArrayList arrayList = new ArrayList();
        for (m0 a10 : this.f46218a) {
            o0.a(a10, cVar, arrayList);
        }
        return z.T0(arrayList);
    }

    public boolean c(@NotNull c cVar) {
        List<m0> list = this.f46218a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        for (m0 b10 : list) {
            if (!o0.b(b10, cVar)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public Collection<c> p(@NotNull c cVar, @NotNull Function1<? super f, Boolean> function1) {
        HashSet hashSet = new HashSet();
        for (m0 p10 : this.f46218a) {
            hashSet.addAll(p10.p(cVar, function1));
        }
        return hashSet;
    }

    @NotNull
    public String toString() {
        return this.f46219b;
    }
}
