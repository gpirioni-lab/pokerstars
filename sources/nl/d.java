package nl;

import com.google.android.gms.ads.RequestConfiguration;
import gn.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.e0;
import pl.f1;
import pl.j1;
import pl.m;
import pl.t;
import pl.x0;
import pl.y;
import rl.g0;
import rl.l0;
import rl.p;

public final class d extends g0 {
    @NotNull
    public static final a E = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final j1 b(d dVar, int i10, f1 f1Var) {
            String str;
            String c10 = f1Var.getName().c();
            if (Intrinsics.a(c10, RequestConfiguration.MAX_AD_CONTENT_RATING_T)) {
                str = "instance";
            } else if (Intrinsics.a(c10, "E")) {
                str = "receiver";
            } else {
                str = c10.toLowerCase(Locale.ROOT);
            }
            return new l0(dVar, (j1) null, i10, g.W.b(), f.m(str), f1Var.n(), false, false, false, (kotlin.reflect.jvm.internal.impl.types.g0) null, a1.f45488a);
        }

        @NotNull
        public final d a(@NotNull FunctionClassDescriptor functionClassDescriptor, boolean z10) {
            boolean z11;
            List<f1> o10 = functionClassDescriptor.o();
            d dVar = new d(functionClassDescriptor, (d) null, b.a.DECLARATION, z10, (DefaultConstructorMarker) null);
            x0 G0 = functionClassDescriptor.G0();
            List j10 = r.j();
            List j11 = r.j();
            ArrayList arrayList = new ArrayList();
            for (T next : o10) {
                if (((f1) next).k() == v1.IN_VARIANCE) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    break;
                }
                arrayList.add(next);
            }
            Iterable<IndexedValue> Z0 = z.Z0(arrayList);
            ArrayList arrayList2 = new ArrayList(s.u(Z0, 10));
            for (IndexedValue indexedValue : Z0) {
                arrayList2.add(d.E.b(dVar, indexedValue.c(), (f1) indexedValue.d()));
            }
            dVar.P0((x0) null, G0, j10, j11, arrayList2, ((f1) z.t0(o10)).n(), e0.ABSTRACT, t.f45538e);
            dVar.X0(true);
            return dVar;
        }
    }

    private d(m mVar, d dVar, b.a aVar, boolean z10) {
        super(mVar, dVar, g.W.b(), q.f41764i, aVar, a1.f45488a);
        d1(true);
        f1(z10);
        W0(false);
    }

    public /* synthetic */ d(m mVar, d dVar, b.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(mVar, dVar, aVar, z10);
    }

    private final y n1(List<f> list) {
        boolean z10;
        f fVar;
        boolean z11;
        int size = h().size() - list.size();
        boolean z12 = true;
        if (size == 0) {
            List a12 = z.a1(list, h());
            if (!(a12 instanceof Collection) || !a12.isEmpty()) {
                Iterator it = a12.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) it.next();
                    if (!Intrinsics.a((f) pair.a(), ((j1) pair.b()).getName())) {
                        z11 = false;
                        break;
                    }
                }
            }
            z11 = true;
            if (z11) {
                return this;
            }
        }
        List<j1> h10 = h();
        ArrayList arrayList = new ArrayList(s.u(h10, 10));
        for (j1 j1Var : h10) {
            f name = j1Var.getName();
            int index = j1Var.getIndex();
            int i10 = index - size;
            if (i10 >= 0 && (fVar = list.get(i10)) != null) {
                name = fVar;
            }
            arrayList.add(j1Var.u(this, name, index));
        }
        p.c Q0 = Q0(o1.f43110b);
        if (!list.isEmpty()) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((f) it2.next()) == null) {
                    z10 = true;
                    continue;
                } else {
                    z10 = false;
                    continue;
                }
                if (z10) {
                    break;
                }
            }
            return super.K0(Q0.G(z12).b(arrayList).c(a()));
        }
        z12 = false;
        return super.K0(Q0.G(z12).b(arrayList).c(a()));
    }

    public boolean B() {
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public p J0(@NotNull m mVar, y yVar, @NotNull b.a aVar, f fVar, @NotNull g gVar, @NotNull a1 a1Var) {
        return new d(mVar, (d) yVar, aVar, isSuspend());
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public pl.y K0(@org.jetbrains.annotations.NotNull rl.p.c r5) {
        /*
            r4 = this;
            pl.y r5 = super.K0(r5)
            nl.d r5 = (nl.d) r5
            if (r5 != 0) goto L_0x000a
            r5 = 0
            return r5
        L_0x000a:
            java.util.List r0 = r5.h()
            boolean r1 = r0 instanceof java.util.Collection
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001c
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x001c
        L_0x001a:
            r2 = 1
            goto L_0x003b
        L_0x001c:
            java.util.Iterator r0 = r0.iterator()
        L_0x0020:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x001a
            java.lang.Object r1 = r0.next()
            pl.j1 r1 = (pl.j1) r1
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r1.getType()
            nm.f r1 = ml.g.d(r1)
            if (r1 == 0) goto L_0x0038
            r1 = 1
            goto L_0x0039
        L_0x0038:
            r1 = 0
        L_0x0039:
            if (r1 == 0) goto L_0x0020
        L_0x003b:
            if (r2 == 0) goto L_0x003e
            return r5
        L_0x003e:
            java.util.List r0 = r5.h()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0051:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0069
            java.lang.Object r2 = r0.next()
            pl.j1 r2 = (pl.j1) r2
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = r2.getType()
            nm.f r2 = ml.g.d(r2)
            r1.add(r2)
            goto L_0x0051
        L_0x0069:
            pl.y r5 = r5.n1(r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.d.K0(rl.p$c):pl.y");
    }

    public boolean isExternal() {
        return false;
    }

    public boolean isInline() {
        return false;
    }
}
