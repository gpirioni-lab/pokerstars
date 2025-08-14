package wf;

import com.pokerstars.mf.z2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public class g implements x0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f40632a = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f40633b = z2.r("TXTMOB_Min_characters", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final String f40634c = z2.r("TXTMOB_Field_cannot_be_empty", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f40635a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                wf.b1[] r0 = wf.b1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                wf.b1 r1 = wf.b1.Valid     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                wf.b1 r1 = wf.b1.Empty     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                wf.b1 r1 = wf.b1.Min     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                wf.b1 r1 = wf.b1.Invalid     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f40635a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: wf.g.b.<clinit>():void");
        }
    }

    @NotNull
    public y0 a(@NotNull d1 d1Var, @NotNull b1 b1Var) {
        int i10 = b.f40635a[b1Var.ordinal()];
        if (i10 == 1) {
            return new y0(true, d1Var.m());
        }
        if (i10 == 2) {
            return new y0(false, f40634c);
        }
        if (i10 == 3) {
            String str = f40633b;
            int min = d1Var.o().getConfig().getMin();
            return new y0(false, str + ": " + min);
        } else if (i10 != 4) {
            return new y0(false, d1Var.m());
        } else {
            String m10 = d1Var.m();
            return new y0(false, "Invalid " + m10);
        }
    }
}
