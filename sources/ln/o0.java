package ln;

import kotlin.coroutines.d;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import rn.b;
import sk.r;

public enum o0 {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f43812a = null;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                ln.o0[] r0 = ln.o0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ln.o0 r1 = ln.o0.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ln.o0 r1 = ln.o0.ATOMIC     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ln.o0 r1 = ln.o0.UNDISPATCHED     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                ln.o0 r1 = ln.o0.LAZY     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f43812a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ln.o0.a.<clinit>():void");
        }
    }

    public final <T> void invoke(@NotNull Function1<? super d<? super T>, ? extends Object> function1, @NotNull d<? super T> dVar) {
        int i10 = a.f43812a[ordinal()];
        if (i10 == 1) {
            rn.a.c(function1, dVar);
        } else if (i10 == 2) {
            f.a(function1, dVar);
        } else if (i10 == 3) {
            b.a(function1, dVar);
        } else if (i10 != 4) {
            throw new r();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    public final <R, T> void invoke(@NotNull Function2<? super R, ? super d<? super T>, ? extends Object> function2, R r10, @NotNull d<? super T> dVar) {
        int i10 = a.f43812a[ordinal()];
        if (i10 == 1) {
            rn.a.e(function2, r10, dVar, (Function1) null, 4, (Object) null);
        } else if (i10 == 2) {
            f.b(function2, r10, dVar);
        } else if (i10 == 3) {
            b.b(function2, r10, dVar);
        } else if (i10 != 4) {
            throw new r();
        }
    }
}
