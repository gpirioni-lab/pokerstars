package dn;

import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class q {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41499a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                kotlin.reflect.jvm.internal.impl.types.v1[] r0 = kotlin.reflect.jvm.internal.impl.types.v1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.IN_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.OUT_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f41499a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: dn.q.a.<clinit>():void");
        }
    }

    @NotNull
    public static final u a(@NotNull v1 v1Var) {
        int i10 = a.f41499a[v1Var.ordinal()];
        if (i10 == 1) {
            return u.INV;
        }
        if (i10 == 2) {
            return u.IN;
        }
        if (i10 == 3) {
            return u.OUT;
        }
        throw new r();
    }
}
