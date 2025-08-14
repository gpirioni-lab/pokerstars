package gm;

import gm.n;
import ml.i;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import sk.r;
import um.d;
import um.e;

final class p implements o<n> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final p f41703a = new p();

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f41704a;

        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|19) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0046 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                ml.i[] r0 = ml.i.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                ml.i r1 = ml.i.BOOLEAN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                ml.i r1 = ml.i.CHAR     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                ml.i r1 = ml.i.BYTE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                ml.i r1 = ml.i.SHORT     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                ml.i r1 = ml.i.INT     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                ml.i r1 = ml.i.FLOAT     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                ml.i r1 = ml.i.LONG     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                ml.i r1 = ml.i.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                f41704a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gm.p.a.<clinit>():void");
        }
    }

    private p() {
    }

    @NotNull
    /* renamed from: g */
    public n b(@NotNull n nVar) {
        if (!(nVar instanceof n.d)) {
            return nVar;
        }
        n.d dVar = (n.d) nVar;
        if (dVar.i() != null) {
            return e(d.c(dVar.i().getWrapperFqName()).f());
        }
        return nVar;
    }

    @NotNull
    /* renamed from: h */
    public n a(@NotNull String str) {
        e eVar;
        n cVar;
        boolean z10;
        str.length();
        char charAt = str.charAt(0);
        e[] values = e.values();
        int length = values.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                eVar = null;
                break;
            }
            eVar = values[i10];
            if (eVar.getDesc().charAt(0) == charAt) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                break;
            }
            i10++;
        }
        if (eVar != null) {
            return new n.d(eVar);
        }
        if (charAt == 'V') {
            return new n.d((e) null);
        }
        if (charAt == '[') {
            cVar = new n.a(a(str.substring(1)));
        } else {
            if (charAt == 'L') {
                boolean b02 = s.b0(str, ';', false, 2, (Object) null);
            }
            cVar = new n.c(str.substring(1, str.length() - 1));
        }
        return cVar;
    }

    @NotNull
    /* renamed from: i */
    public n.c e(@NotNull String str) {
        return new n.c(str);
    }

    @NotNull
    /* renamed from: j */
    public n d(@NotNull i iVar) {
        switch (a.f41704a[iVar.ordinal()]) {
            case 1:
                return n.f41691a.a();
            case 2:
                return n.f41691a.c();
            case 3:
                return n.f41691a.b();
            case 4:
                return n.f41691a.h();
            case 5:
                return n.f41691a.f();
            case 6:
                return n.f41691a.e();
            case 7:
                return n.f41691a.g();
            case 8:
                return n.f41691a.d();
            default:
                throw new r();
        }
    }

    @NotNull
    /* renamed from: k */
    public n f() {
        return e("java/lang/Class");
    }

    @NotNull
    /* renamed from: l */
    public String c(@NotNull n nVar) {
        String desc;
        if (nVar instanceof n.a) {
            return '[' + c(((n.a) nVar).i());
        } else if (nVar instanceof n.d) {
            e i10 = ((n.d) nVar).i();
            if (i10 == null || (desc = i10.getDesc()) == null) {
                return "V";
            }
            return desc;
        } else if (nVar instanceof n.c) {
            return Matrix.MATRIX_TYPE_RANDOM_LT + ((n.c) nVar).i() + ';';
        } else {
            throw new r();
        }
    }
}
