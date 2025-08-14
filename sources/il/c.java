package il;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.e;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.v1;
import kotlin.reflect.jvm.internal.m;
import kotlin.reflect.jvm.internal.u;
import kotlin.reflect.jvm.internal.x;
import kotlin.reflect.p;
import kotlin.reflect.r;
import org.jetbrains.annotations.NotNull;
import pl.h;

public final class c {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f38851a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.r[] r0 = kotlin.reflect.r.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.r r1 = kotlin.reflect.r.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.r r1 = kotlin.reflect.r.IN     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.r r1 = kotlin.reflect.r.OUT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f38851a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: il.c.a.<clinit>():void");
        }
    }

    private static final o0 a(b1 b1Var, f1 f1Var, List<KTypeProjection> list, boolean z10) {
        g0 g0Var;
        int i10;
        Object obj;
        List<pl.f1> parameters = f1Var.getParameters();
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        int i11 = 0;
        for (T next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            KTypeProjection kTypeProjection = (KTypeProjection) next;
            u uVar = (u) kTypeProjection.c();
            if (uVar != null) {
                g0Var = uVar.m();
            } else {
                g0Var = null;
            }
            r d10 = kTypeProjection.d();
            if (d10 == null) {
                i10 = -1;
            } else {
                i10 = a.f38851a[d10.ordinal()];
            }
            if (i10 == -1) {
                obj = new StarProjectionImpl(parameters.get(i11));
            } else if (i10 == 1) {
                obj = new l1(v1.INVARIANT, g0Var);
            } else if (i10 == 2) {
                obj = new l1(v1.IN_VARIANCE, g0Var);
            } else if (i10 == 3) {
                obj = new l1(v1.OUT_VARIANCE, g0Var);
            } else {
                throw new sk.r();
            }
            arrayList.add(obj);
            i11 = i12;
        }
        return h0.j(b1Var, f1Var, arrayList, z10, (g) null, 16, (Object) null);
    }

    @NotNull
    public static final p b(@NotNull e eVar, @NotNull List<KTypeProjection> list, boolean z10, @NotNull List<? extends Annotation> list2) {
        m mVar;
        h descriptor;
        b1 b1Var;
        if (eVar instanceof m) {
            mVar = (m) eVar;
        } else {
            mVar = null;
        }
        if (mVar == null || (descriptor = mVar.getDescriptor()) == null) {
            throw new x("Cannot create type for an unsupported classifier: " + eVar + " (" + eVar.getClass() + ')');
        }
        f1 i10 = descriptor.i();
        List<pl.f1> parameters = i10.getParameters();
        if (parameters.size() == list.size()) {
            if (list2.isEmpty()) {
                b1Var = b1.f42936b.h();
            } else {
                b1Var = b1.f42936b.h();
            }
            return new u(a(b1Var, i10, list, z10), (Function0) null, 2, (DefaultConstructorMarker) null);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + list.size() + " were provided.");
    }
}
