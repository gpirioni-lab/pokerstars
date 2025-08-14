package fm;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.k;
import kotlin.reflect.jvm.internal.impl.types.checker.p;
import kotlin.reflect.jvm.internal.impl.types.g0;
import ol.d;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h;
import xl.b0;

public final class r {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final g f41590a = new c(b0.f46777u);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final c f41591b = new c(b0.f46778v);

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41592a;

        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        static {
            /*
                fm.h[] r0 = fm.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                fm.h r1 = fm.h.NULLABLE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                fm.h r1 = fm.h.NOT_NULL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                f41592a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: fm.r.a.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public static final g e(List<? extends g> list) {
        int size = list.size();
        if (size == 0) {
            throw new IllegalStateException("At least one Annotations object expected".toString());
        } else if (size != 1) {
            return new k((List<? extends g>) z.T0(list));
        } else {
            return (g) z.H0(list);
        }
    }

    /* access modifiers changed from: private */
    public static final h f(h hVar, e eVar, o oVar) {
        d dVar = d.f44310a;
        if (!p.a(oVar) || !(hVar instanceof e)) {
            return null;
        }
        if (eVar.c() == f.READ_ONLY && oVar == o.FLEXIBLE_LOWER) {
            e eVar2 = (e) hVar;
            if (dVar.c(eVar2)) {
                return dVar.a(eVar2);
            }
        }
        if (eVar.c() != f.MUTABLE || oVar != o.FLEXIBLE_UPPER) {
            return null;
        }
        e eVar3 = (e) hVar;
        if (dVar.d(eVar3)) {
            return dVar.b(eVar3);
        }
        return null;
    }

    @NotNull
    public static final g g() {
        return f41590a;
    }

    /* access modifiers changed from: private */
    public static final Boolean h(e eVar, o oVar) {
        int i10;
        if (!p.a(oVar)) {
            return null;
        }
        h d10 = eVar.d();
        if (d10 == null) {
            i10 = -1;
        } else {
            i10 = a.f41592a[d10.ordinal()];
        }
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static final boolean i(@NotNull g0 g0Var) {
        return s.c(p.f42970a, g0Var);
    }
}
