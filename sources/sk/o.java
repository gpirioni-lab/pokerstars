package sk;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

class o {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f39788a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                sk.q[] r0 = sk.q.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                sk.q r1 = sk.q.SYNCHRONIZED     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                sk.q r1 = sk.q.PUBLICATION     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                sk.q r1 = sk.q.NONE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f39788a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: sk.o.a.<clinit>():void");
        }
    }

    @NotNull
    public static <T> m<T> a(@NotNull Function0<? extends T> function0) {
        return new w(function0, (Object) null, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static <T> m<T> b(@NotNull q qVar, @NotNull Function0<? extends T> function0) {
        int i10 = a.f39788a[qVar.ordinal()];
        if (i10 == 1) {
            return new w(function0, (Object) null, 2, (DefaultConstructorMarker) null);
        }
        if (i10 == 2) {
            return new v(function0);
        }
        if (i10 == 3) {
            return new j0(function0);
        }
        throw new r();
    }
}
