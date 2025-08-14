package ym;

import im.j;
import im.x;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.t;
import pl.u;

public final class a0 {

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f46948a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f46949b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f46950c;

        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|20|21|22|(2:23|24)|25|27|28|29|30|31|32|33|34|35|36|37|38|39|41) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|27|28|29|30|31|32|33|34|35|36|37|38|39|41) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x003c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x004c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0065 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0075 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x007d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x0086 */
        static {
            /*
                im.j[] r0 = im.j.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                im.j r2 = im.j.DECLARATION     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                im.j r3 = im.j.FAKE_OVERRIDE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                im.j r4 = im.j.DELEGATION     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                im.j r5 = im.j.SYNTHESIZED     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f46948a = r0
                pl.b$a[] r0 = pl.b.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                pl.b$a r5 = pl.b.a.DECLARATION     // Catch:{ NoSuchFieldError -> 0x003c }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x003c }
                r0[r5] = r1     // Catch:{ NoSuchFieldError -> 0x003c }
            L_0x003c:
                pl.b$a r5 = pl.b.a.FAKE_OVERRIDE     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r0[r5] = r2     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                pl.b$a r5 = pl.b.a.DELEGATION     // Catch:{ NoSuchFieldError -> 0x004c }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004c }
                r0[r5] = r3     // Catch:{ NoSuchFieldError -> 0x004c }
            L_0x004c:
                pl.b$a r5 = pl.b.a.SYNTHESIZED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                f46949b = r0
                im.x[] r0 = im.x.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                im.x r5 = im.x.INTERNAL     // Catch:{ NoSuchFieldError -> 0x0065 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0065 }
                r0[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0065 }
            L_0x0065:
                im.x r1 = im.x.PRIVATE     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                im.x r1 = im.x.PRIVATE_TO_THIS     // Catch:{ NoSuchFieldError -> 0x0075 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0075 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0075 }
            L_0x0075:
                im.x r1 = im.x.PROTECTED     // Catch:{ NoSuchFieldError -> 0x007d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                im.x r1 = im.x.PUBLIC     // Catch:{ NoSuchFieldError -> 0x0086 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0086 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0086 }
            L_0x0086:
                im.x r1 = im.x.LOCAL     // Catch:{ NoSuchFieldError -> 0x008f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008f }
            L_0x008f:
                f46950c = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ym.a0.a.<clinit>():void");
        }
    }

    @NotNull
    public static final u a(@NotNull z zVar, x xVar) {
        int i10;
        if (xVar == null) {
            i10 = -1;
        } else {
            i10 = a.f46950c[xVar.ordinal()];
        }
        switch (i10) {
            case 1:
                return t.f45537d;
            case 2:
                return t.f45534a;
            case 3:
                return t.f45535b;
            case 4:
                return t.f45536c;
            case 5:
                return t.f45538e;
            case 6:
                return t.f45539f;
            default:
                return t.f45534a;
        }
    }

    @NotNull
    public static final b.a b(@NotNull z zVar, j jVar) {
        int i10;
        if (jVar == null) {
            i10 = -1;
        } else {
            i10 = a.f46948a[jVar.ordinal()];
        }
        if (i10 == 1) {
            return b.a.DECLARATION;
        }
        if (i10 == 2) {
            return b.a.FAKE_OVERRIDE;
        }
        if (i10 == 3) {
            return b.a.DELEGATION;
        }
        if (i10 != 4) {
            return b.a.DECLARATION;
        }
        return b.a.SYNTHESIZED;
    }
}
