package kotlin.jvm.internal;

import kotlin.reflect.q;
import org.jetbrains.annotations.NotNull;

public final class u0 implements q {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f39157a = new a((DefaultConstructorMarker) null);

    public static final class a {

        /* renamed from: kotlin.jvm.internal.u0$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0682a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f39158a;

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
                    f39158a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.u0.a.C0682a.<clinit>():void");
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a(@NotNull q qVar) {
            StringBuilder sb2 = new StringBuilder();
            int i10 = C0682a.f39158a[qVar.k().ordinal()];
            if (i10 == 2) {
                sb2.append("in ");
            } else if (i10 == 3) {
                sb2.append("out ");
            }
            sb2.append(qVar.getName());
            return sb2.toString();
        }
    }
}
