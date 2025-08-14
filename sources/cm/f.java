package cm;

import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import kotlin.reflect.jvm.internal.impl.types.x;
import kotlin.reflect.jvm.internal.impl.types.y;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import sk.r;
import tm.c;

public final class f extends x {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41484a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                cm.c[] r0 = cm.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                cm.c r1 = cm.c.FLEXIBLE_LOWER_BOUND     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                cm.c r1 = cm.c.FLEXIBLE_UPPER_BOUND     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                cm.c r1 = cm.c.INFLEXIBLE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f41484a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: cm.f.a.<clinit>():void");
        }
    }

    @NotNull
    public j1 a(@NotNull f1 f1Var, @NotNull y yVar, @NotNull i1 i1Var, @NotNull g0 g0Var) {
        if (!(yVar instanceof a)) {
            return super.a(f1Var, yVar, i1Var, g0Var);
        }
        a aVar = (a) yVar;
        if (!aVar.i()) {
            aVar = aVar.l(c.INFLEXIBLE);
        }
        int i10 = a.f41484a[aVar.g().ordinal()];
        if (i10 == 1) {
            return new l1(v1.INVARIANT, g0Var);
        }
        if (i10 != 2 && i10 != 3) {
            throw new r();
        } else if (!f1Var.k().getAllowsOutPosition()) {
            return new l1(v1.INVARIANT, c.j(f1Var).H());
        } else {
            if (!g0Var.K0().getParameters().isEmpty()) {
                return new l1(v1.OUT_VARIANCE, g0Var);
            }
            return r1.t(f1Var, aVar);
        }
    }
}
