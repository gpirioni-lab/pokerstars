package bj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.i;
import cj.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

class p implements i.b {

    /* renamed from: a  reason: collision with root package name */
    private final List<i> f29308a;

    /* renamed from: b  reason: collision with root package name */
    private final List<i> f29309b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<i> f29310c = new HashSet(3);

    p(@NonNull List<i> list) {
        this.f29308a = list;
        this.f29309b = new ArrayList(list.size());
    }

    private void b(@NonNull i iVar) {
        if (this.f29309b.contains(iVar)) {
            return;
        }
        if (!this.f29310c.contains(iVar)) {
            this.f29310c.add(iVar);
            iVar.configure(this);
            this.f29310c.remove(iVar);
            if (this.f29309b.contains(iVar)) {
                return;
            }
            if (a.class.isAssignableFrom(iVar.getClass())) {
                this.f29309b.add(0, iVar);
            } else {
                this.f29309b.add(iVar);
            }
        } else {
            throw new IllegalStateException("Cyclic dependency chain found: " + this.f29310c);
        }
    }

    @Nullable
    private static <P extends i> P c(@NonNull List<i> list, @NonNull Class<P> cls) {
        Iterator<i> it = list.iterator();
        while (it.hasNext()) {
            P p10 = (i) it.next();
            if (cls.isAssignableFrom(p10.getClass())) {
                return p10;
            }
        }
        return null;
    }

    @NonNull
    private <P extends i> P d(@NonNull Class<P> cls) {
        P c10 = c(this.f29309b, cls);
        if (c10 == null) {
            c10 = c(this.f29308a, cls);
            if (c10 != null) {
                b(c10);
            } else {
                throw new IllegalStateException("Requested plugin is not added: " + cls.getName() + ", plugins: " + this.f29308a);
            }
        }
        return c10;
    }

    public <P extends i> void a(@NonNull Class<P> cls, @NonNull i.a<? super P> aVar) {
        aVar.a(d(cls));
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<i> e() {
        for (i b10 : this.f29308a) {
            b(b10);
        }
        return this.f29309b;
    }
}
