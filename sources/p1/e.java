package p1;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p1.d;
import q1.c;
import q1.f;
import q1.l;
import q1.n;
import q1.p;

public class e {
    public static float K0 = 0.5f;
    public int A = 0;
    int A0;
    public float B = 1.0f;
    boolean B0;
    public int C = 0;
    boolean C0;
    public int D = 0;
    public float[] D0;
    public float E = 1.0f;
    protected e[] E0;
    int F = -1;
    protected e[] F0;
    float G = 1.0f;
    e G0;
    private int[] H = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    e H0;
    private float I = 0.0f;
    public int I0;
    private boolean J = false;
    public int J0;
    private boolean K;
    private boolean L = false;
    private int M = 0;
    private int N = 0;
    public d O = new d(this, d.b.LEFT);
    public d P = new d(this, d.b.TOP);
    public d Q = new d(this, d.b.RIGHT);
    public d R = new d(this, d.b.BOTTOM);
    public d S = new d(this, d.b.BASELINE);
    d T = new d(this, d.b.CENTER_X);
    d U = new d(this, d.b.CENTER_Y);
    public d V;
    public d[] W;
    protected ArrayList<d> X;
    private boolean[] Y;
    public b[] Z;

    /* renamed from: a  reason: collision with root package name */
    public boolean f13394a = false;

    /* renamed from: a0  reason: collision with root package name */
    public e f13395a0;

    /* renamed from: b  reason: collision with root package name */
    public p[] f13396b = new p[2];

    /* renamed from: b0  reason: collision with root package name */
    int f13397b0;

    /* renamed from: c  reason: collision with root package name */
    public c f13398c;

    /* renamed from: c0  reason: collision with root package name */
    int f13399c0;

    /* renamed from: d  reason: collision with root package name */
    public c f13400d;

    /* renamed from: d0  reason: collision with root package name */
    public float f13401d0;

    /* renamed from: e  reason: collision with root package name */
    public l f13402e = null;

    /* renamed from: e0  reason: collision with root package name */
    protected int f13403e0;

    /* renamed from: f  reason: collision with root package name */
    public n f13404f = null;

    /* renamed from: f0  reason: collision with root package name */
    protected int f13405f0;

    /* renamed from: g  reason: collision with root package name */
    public boolean[] f13406g = {true, true};

    /* renamed from: g0  reason: collision with root package name */
    protected int f13407g0;

    /* renamed from: h  reason: collision with root package name */
    boolean f13408h = false;

    /* renamed from: h0  reason: collision with root package name */
    int f13409h0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f13410i = true;

    /* renamed from: i0  reason: collision with root package name */
    int f13411i0;

    /* renamed from: j  reason: collision with root package name */
    private boolean f13412j = false;

    /* renamed from: j0  reason: collision with root package name */
    protected int f13413j0;

    /* renamed from: k  reason: collision with root package name */
    private boolean f13414k = true;

    /* renamed from: k0  reason: collision with root package name */
    protected int f13415k0;

    /* renamed from: l  reason: collision with root package name */
    private int f13416l = -1;

    /* renamed from: l0  reason: collision with root package name */
    int f13417l0;

    /* renamed from: m  reason: collision with root package name */
    private int f13418m = -1;

    /* renamed from: m0  reason: collision with root package name */
    protected int f13419m0;

    /* renamed from: n  reason: collision with root package name */
    public o1.a f13420n = new o1.a(this);

    /* renamed from: n0  reason: collision with root package name */
    protected int f13421n0;

    /* renamed from: o  reason: collision with root package name */
    public String f13422o;

    /* renamed from: o0  reason: collision with root package name */
    float f13423o0;

    /* renamed from: p  reason: collision with root package name */
    private boolean f13424p = false;

    /* renamed from: p0  reason: collision with root package name */
    float f13425p0;

    /* renamed from: q  reason: collision with root package name */
    private boolean f13426q = false;

    /* renamed from: q0  reason: collision with root package name */
    private Object f13427q0;

    /* renamed from: r  reason: collision with root package name */
    private boolean f13428r = false;

    /* renamed from: r0  reason: collision with root package name */
    private int f13429r0;

    /* renamed from: s  reason: collision with root package name */
    private boolean f13430s = false;

    /* renamed from: s0  reason: collision with root package name */
    private int f13431s0;

    /* renamed from: t  reason: collision with root package name */
    public int f13432t = -1;

    /* renamed from: t0  reason: collision with root package name */
    private boolean f13433t0;

    /* renamed from: u  reason: collision with root package name */
    public int f13434u = -1;

    /* renamed from: u0  reason: collision with root package name */
    private String f13435u0;

    /* renamed from: v  reason: collision with root package name */
    private int f13436v = 0;

    /* renamed from: v0  reason: collision with root package name */
    private String f13437v0;

    /* renamed from: w  reason: collision with root package name */
    public int f13438w = 0;

    /* renamed from: w0  reason: collision with root package name */
    boolean f13439w0;

    /* renamed from: x  reason: collision with root package name */
    public int f13440x = 0;

    /* renamed from: x0  reason: collision with root package name */
    boolean f13441x0;

    /* renamed from: y  reason: collision with root package name */
    public int[] f13442y = new int[2];

    /* renamed from: y0  reason: collision with root package name */
    boolean f13443y0;

    /* renamed from: z  reason: collision with root package name */
    public int f13444z = 0;

    /* renamed from: z0  reason: collision with root package name */
    int f13445z0;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f13446a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f13447b;

        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Can't wrap try/catch for region: R(31:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0083 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x008f */
        static {
            /*
                p1.e$b[] r0 = p1.e.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f13447b = r0
                r1 = 1
                p1.e$b r2 = p1.e.b.FIXED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f13447b     // Catch:{ NoSuchFieldError -> 0x001d }
                p1.e$b r3 = p1.e.b.WRAP_CONTENT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f13447b     // Catch:{ NoSuchFieldError -> 0x0028 }
                p1.e$b r4 = p1.e.b.MATCH_PARENT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f13447b     // Catch:{ NoSuchFieldError -> 0x0033 }
                p1.e$b r5 = p1.e.b.MATCH_CONSTRAINT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                p1.d$b[] r4 = p1.d.b.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f13446a = r4
                p1.d$b r5 = p1.d.b.LEFT     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f13446a     // Catch:{ NoSuchFieldError -> 0x004e }
                p1.d$b r4 = p1.d.b.TOP     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f13446a     // Catch:{ NoSuchFieldError -> 0x0058 }
                p1.d$b r1 = p1.d.b.RIGHT     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f13446a     // Catch:{ NoSuchFieldError -> 0x0062 }
                p1.d$b r1 = p1.d.b.BOTTOM     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = f13446a     // Catch:{ NoSuchFieldError -> 0x006d }
                p1.d$b r1 = p1.d.b.BASELINE     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f13446a     // Catch:{ NoSuchFieldError -> 0x0078 }
                p1.d$b r1 = p1.d.b.CENTER     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f13446a     // Catch:{ NoSuchFieldError -> 0x0083 }
                p1.d$b r1 = p1.d.b.CENTER_X     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                int[] r0 = f13446a     // Catch:{ NoSuchFieldError -> 0x008f }
                p1.d$b r1 = p1.d.b.CENTER_Y     // Catch:{ NoSuchFieldError -> 0x008f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008f }
            L_0x008f:
                int[] r0 = f13446a     // Catch:{ NoSuchFieldError -> 0x009b }
                p1.d$b r1 = p1.d.b.NONE     // Catch:{ NoSuchFieldError -> 0x009b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009b }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009b }
            L_0x009b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p1.e.a.<clinit>():void");
        }
    }

    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public e() {
        d dVar = new d(this, d.b.CENTER);
        this.V = dVar;
        this.W = new d[]{this.O, this.Q, this.P, this.R, this.S, dVar};
        this.X = new ArrayList<>();
        this.Y = new boolean[2];
        b bVar = b.FIXED;
        this.Z = new b[]{bVar, bVar};
        this.f13395a0 = null;
        this.f13397b0 = 0;
        this.f13399c0 = 0;
        this.f13401d0 = 0.0f;
        this.f13403e0 = -1;
        this.f13405f0 = 0;
        this.f13407g0 = 0;
        this.f13409h0 = 0;
        this.f13411i0 = 0;
        this.f13413j0 = 0;
        this.f13415k0 = 0;
        this.f13417l0 = 0;
        float f10 = K0;
        this.f13423o0 = f10;
        this.f13425p0 = f10;
        this.f13429r0 = 0;
        this.f13431s0 = 0;
        this.f13433t0 = false;
        this.f13435u0 = null;
        this.f13437v0 = null;
        this.f13443y0 = false;
        this.f13445z0 = 0;
        this.A0 = 0;
        this.D0 = new float[]{-1.0f, -1.0f};
        this.E0 = new e[]{null, null};
        this.F0 = new e[]{null, null};
        this.G0 = null;
        this.H0 = null;
        this.I0 = -1;
        this.J0 = -1;
        d();
    }

    private void P(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, int i15, float f10, float f11) {
        sb2.append(str);
        sb2.append(" :  {\n");
        y0(sb2, "      size", i10, 0);
        y0(sb2, "      min", i11, 0);
        y0(sb2, "      max", i12, Integer.MAX_VALUE);
        y0(sb2, "      matchMin", i14, 0);
        y0(sb2, "      matchDef", i15, 0);
        x0(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    private void Q(StringBuilder sb2, String str, d dVar) {
        if (dVar.f13389f != null) {
            sb2.append("    ");
            sb2.append(str);
            sb2.append(" : [ '");
            sb2.append(dVar.f13389f);
            sb2.append("'");
            if (!(dVar.f13391h == Integer.MIN_VALUE && dVar.f13390g == 0)) {
                sb2.append(",");
                sb2.append(dVar.f13390g);
                if (dVar.f13391h != Integer.MIN_VALUE) {
                    sb2.append(",");
                    sb2.append(dVar.f13391h);
                    sb2.append(",");
                }
            }
            sb2.append(" ] ,\n");
        }
    }

    private void d() {
        this.X.add(this.O);
        this.X.add(this.P);
        this.X.add(this.Q);
        this.X.add(this.R);
        this.X.add(this.T);
        this.X.add(this.U);
        this.X.add(this.V);
        this.X.add(this.S);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r5 = r0[r5 + 1];
        r0 = r5.f13389f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean f0(int r5) {
        /*
            r4 = this;
            int r5 = r5 * 2
            p1.d[] r0 = r4.W
            r1 = r0[r5]
            p1.d r2 = r1.f13389f
            r3 = 1
            if (r2 == 0) goto L_0x001b
            p1.d r2 = r2.f13389f
            if (r2 == r1) goto L_0x001b
            int r5 = r5 + r3
            r5 = r0[r5]
            p1.d r0 = r5.f13389f
            if (r0 == 0) goto L_0x001b
            p1.d r0 = r0.f13389f
            if (r0 != r5) goto L_0x001b
            goto L_0x001c
        L_0x001b:
            r3 = 0
        L_0x001c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.e.f0(int):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:262:0x046d, code lost:
        if ((r4 instanceof p1.a) != false) goto L_0x0472;
     */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:198:0x032e  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0332  */
    /* JADX WARNING: Removed duplicated region for block: B:240:0x03f6  */
    /* JADX WARNING: Removed duplicated region for block: B:248:0x043a  */
    /* JADX WARNING: Removed duplicated region for block: B:253:0x0458 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:254:0x0459  */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x04b0  */
    /* JADX WARNING: Removed duplicated region for block: B:311:0x04f9  */
    /* JADX WARNING: Removed duplicated region for block: B:325:0x0517  */
    /* JADX WARNING: Removed duplicated region for block: B:326:0x051c  */
    /* JADX WARNING: Removed duplicated region for block: B:330:0x0527 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:349:0x055e A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0096  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:377:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:381:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i(m1.d r37, boolean r38, boolean r39, boolean r40, boolean r41, m1.i r42, m1.i r43, p1.e.b r44, boolean r45, p1.d r46, p1.d r47, int r48, int r49, int r50, int r51, float r52, boolean r53, boolean r54, boolean r55, boolean r56, boolean r57, int r58, int r59, int r60, int r61, float r62, boolean r63) {
        /*
            r36 = this;
            r0 = r36
            r10 = r37
            r11 = r42
            r12 = r43
            r13 = r46
            r14 = r47
            r15 = r50
            r1 = r51
            r2 = r59
            r3 = r60
            r4 = r61
            m1.i r9 = r10.q(r13)
            m1.i r8 = r10.q(r14)
            p1.d r5 = r46.j()
            m1.i r7 = r10.q(r5)
            p1.d r5 = r47.j()
            m1.i r6 = r10.q(r5)
            m1.d.x()
            boolean r16 = r46.o()
            boolean r17 = r47.o()
            p1.d r5 = r0.V
            boolean r18 = r5.o()
            if (r17 == 0) goto L_0x0044
            int r5 = r16 + 1
            goto L_0x0046
        L_0x0044:
            r5 = r16
        L_0x0046:
            if (r18 == 0) goto L_0x004a
            int r5 = r5 + 1
        L_0x004a:
            if (r53 == 0) goto L_0x004f
            r19 = 3
            goto L_0x0051
        L_0x004f:
            r19 = r58
        L_0x0051:
            int[] r20 = p1.e.a.f13447b
            int r21 = r44.ordinal()
            r12 = r20[r21]
            r2 = 1
            if (r12 == r2) goto L_0x0065
            r2 = 2
            if (r12 == r2) goto L_0x0065
            r2 = 3
            if (r12 == r2) goto L_0x0065
            r2 = 4
            if (r12 == r2) goto L_0x006a
        L_0x0065:
            r12 = r19
        L_0x0067:
            r19 = 0
            goto L_0x0070
        L_0x006a:
            r12 = r19
            if (r12 == r2) goto L_0x0067
            r19 = 1
        L_0x0070:
            int r2 = r0.f13416l
            r14 = -1
            if (r2 == r14) goto L_0x007d
            if (r38 == 0) goto L_0x007d
            r0.f13416l = r14
            r49 = r2
            r19 = 0
        L_0x007d:
            int r2 = r0.f13418m
            if (r2 == r14) goto L_0x0088
            if (r38 != 0) goto L_0x0088
            r0.f13418m = r14
            r19 = 0
            goto L_0x008a
        L_0x0088:
            r2 = r49
        L_0x008a:
            int r14 = r0.f13431s0
            r49 = r2
            r2 = 8
            if (r14 != r2) goto L_0x0096
            r14 = 0
            r19 = 0
            goto L_0x0098
        L_0x0096:
            r14 = r49
        L_0x0098:
            if (r63 == 0) goto L_0x00b6
            if (r16 != 0) goto L_0x00a6
            if (r17 != 0) goto L_0x00a6
            if (r18 != 0) goto L_0x00a6
            r2 = r48
            r10.f(r9, r2)
            goto L_0x00b6
        L_0x00a6:
            if (r16 == 0) goto L_0x00b6
            if (r17 != 0) goto L_0x00b6
            int r2 = r46.f()
            r24 = r6
            r6 = 8
            r10.e(r9, r7, r2, r6)
            goto L_0x00ba
        L_0x00b6:
            r24 = r6
            r6 = 8
        L_0x00ba:
            if (r19 != 0) goto L_0x00e5
            if (r45 == 0) goto L_0x00d3
            r2 = 3
            r6 = 0
            r10.e(r8, r9, r6, r2)
            r2 = 8
            if (r15 <= 0) goto L_0x00ca
            r10.h(r8, r9, r15, r2)
        L_0x00ca:
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r1 >= r6) goto L_0x00d8
            r10.j(r8, r9, r1, r2)
            goto L_0x00d8
        L_0x00d3:
            r2 = 8
            r10.e(r8, r9, r14, r2)
        L_0x00d8:
            r1 = r5
            r2 = r7
            r14 = r8
            r25 = r19
            r15 = r24
            r19 = r41
        L_0x00e1:
            r24 = r3
            goto L_0x01e3
        L_0x00e5:
            r1 = 2
            if (r5 == r1) goto L_0x0108
            if (r53 != 0) goto L_0x0108
            r1 = 1
            if (r12 == r1) goto L_0x00ef
            if (r12 != 0) goto L_0x0108
        L_0x00ef:
            int r1 = java.lang.Math.max(r3, r14)
            if (r4 <= 0) goto L_0x00f9
            int r1 = java.lang.Math.min(r4, r1)
        L_0x00f9:
            r2 = 8
            r10.e(r8, r9, r1, r2)
            r19 = r41
            r1 = r5
            r2 = r7
            r14 = r8
            r15 = r24
            r25 = 0
            goto L_0x00e1
        L_0x0108:
            r1 = -2
            if (r3 != r1) goto L_0x010d
            r2 = r14
            goto L_0x010e
        L_0x010d:
            r2 = r3
        L_0x010e:
            if (r4 != r1) goto L_0x0112
            r1 = r14
            goto L_0x0113
        L_0x0112:
            r1 = r4
        L_0x0113:
            if (r14 <= 0) goto L_0x0119
            r3 = 1
            if (r12 == r3) goto L_0x0119
            r14 = 0
        L_0x0119:
            if (r2 <= 0) goto L_0x0124
            r3 = 8
            r10.h(r8, r9, r2, r3)
            int r14 = java.lang.Math.max(r14, r2)
        L_0x0124:
            if (r1 <= 0) goto L_0x013d
            if (r39 == 0) goto L_0x012d
            r3 = 1
            if (r12 != r3) goto L_0x012d
            r3 = 0
            goto L_0x012e
        L_0x012d:
            r3 = 1
        L_0x012e:
            if (r3 == 0) goto L_0x0136
            r3 = 8
            r10.j(r8, r9, r1, r3)
            goto L_0x0138
        L_0x0136:
            r3 = 8
        L_0x0138:
            int r14 = java.lang.Math.min(r14, r1)
            goto L_0x013f
        L_0x013d:
            r3 = 8
        L_0x013f:
            r4 = 1
            if (r12 != r4) goto L_0x0167
            if (r39 == 0) goto L_0x0148
            r10.e(r8, r9, r14, r3)
            goto L_0x0159
        L_0x0148:
            if (r55 == 0) goto L_0x0152
            r4 = 5
            r10.e(r8, r9, r14, r4)
            r10.j(r8, r9, r14, r3)
            goto L_0x0159
        L_0x0152:
            r4 = 5
            r10.e(r8, r9, r14, r4)
            r10.j(r8, r9, r14, r3)
        L_0x0159:
            r4 = r1
            r1 = r5
            r14 = r8
            r25 = r19
            r15 = r24
            r19 = r41
            r24 = r2
            r2 = r7
            goto L_0x01e3
        L_0x0167:
            r3 = 2
            if (r12 != r3) goto L_0x01d2
            p1.d$b r3 = r46.k()
            p1.d$b r4 = p1.d.b.TOP
            if (r3 == r4) goto L_0x0194
            p1.d$b r3 = r46.k()
            p1.d$b r6 = p1.d.b.BOTTOM
            if (r3 != r6) goto L_0x017b
            goto L_0x0194
        L_0x017b:
            p1.e r3 = r0.f13395a0
            p1.d$b r4 = p1.d.b.LEFT
            p1.d r3 = r3.o(r4)
            m1.i r3 = r10.q(r3)
            p1.e r4 = r0.f13395a0
            p1.d$b r6 = p1.d.b.RIGHT
            p1.d r4 = r4.o(r6)
            m1.i r4 = r10.q(r4)
            goto L_0x01aa
        L_0x0194:
            p1.e r3 = r0.f13395a0
            p1.d r3 = r3.o(r4)
            m1.i r3 = r10.q(r3)
            p1.e r4 = r0.f13395a0
            p1.d$b r6 = p1.d.b.BOTTOM
            p1.d r4 = r4.o(r6)
            m1.i r4 = r10.q(r4)
        L_0x01aa:
            r14 = r3
            r6 = r4
            m1.b r3 = r37.r()
            r4 = r8
            r45 = r1
            r1 = r5
            r5 = r9
            r15 = r24
            r51 = r2
            r2 = r7
            r7 = r14
            r14 = r8
            r8 = r62
            m1.b r3 = r3.k(r4, r5, r6, r7, r8)
            r10.d(r3)
            if (r39 == 0) goto L_0x01c9
            r19 = 0
        L_0x01c9:
            r4 = r45
            r24 = r51
            r25 = r19
            r19 = r41
            goto L_0x01e3
        L_0x01d2:
            r45 = r1
            r51 = r2
            r1 = r5
            r2 = r7
            r14 = r8
            r15 = r24
            r4 = r45
            r24 = r51
            r25 = r19
            r19 = 1
        L_0x01e3:
            if (r63 == 0) goto L_0x0553
            if (r55 == 0) goto L_0x01e9
            goto L_0x0553
        L_0x01e9:
            if (r16 != 0) goto L_0x01f4
            if (r17 != 0) goto L_0x01f4
            if (r18 != 0) goto L_0x01f4
        L_0x01ef:
            r2 = r15
            r1 = 5
            r3 = 0
            goto L_0x0523
        L_0x01f4:
            if (r16 == 0) goto L_0x020d
            if (r17 != 0) goto L_0x020d
            p1.d r1 = r13.f13389f
            p1.e r1 = r1.f13387d
            if (r39 == 0) goto L_0x0205
            boolean r1 = r1 instanceof p1.a
            if (r1 == 0) goto L_0x0205
            r2 = 8
            goto L_0x0206
        L_0x0205:
            r2 = 5
        L_0x0206:
            r20 = r39
            r1 = r2
        L_0x0209:
            r2 = r15
        L_0x020a:
            r3 = 0
            goto L_0x0525
        L_0x020d:
            if (r16 != 0) goto L_0x023d
            if (r17 == 0) goto L_0x023d
            int r1 = r47.f()
            int r1 = -r1
            r2 = 8
            r10.e(r14, r15, r1, r2)
            if (r39 == 0) goto L_0x01ef
            boolean r1 = r0.f13412j
            if (r1 == 0) goto L_0x0235
            boolean r1 = r9.f12295g
            if (r1 == 0) goto L_0x0235
            p1.e r1 = r0.f13395a0
            if (r1 == 0) goto L_0x0235
            p1.f r1 = (p1.f) r1
            if (r38 == 0) goto L_0x0231
            r1.z1(r13)
            goto L_0x01ef
        L_0x0231:
            r1.E1(r13)
            goto L_0x01ef
        L_0x0235:
            r1 = 5
            r3 = 0
            r10.h(r9, r11, r3, r1)
            r2 = r15
            goto L_0x0523
        L_0x023d:
            r3 = 0
            if (r16 == 0) goto L_0x0521
            if (r17 == 0) goto L_0x0521
            p1.d r1 = r13.f13389f
            p1.e r8 = r1.f13387d
            r6 = r47
            r7 = 0
            p1.d r1 = r6.f13389f
            p1.e r5 = r1.f13387d
            p1.e r3 = r36.K()
            r16 = 6
            if (r25 == 0) goto L_0x0393
            if (r12 != 0) goto L_0x02be
            if (r4 != 0) goto L_0x0282
            if (r24 != 0) goto L_0x0282
            boolean r1 = r2.f12295g
            if (r1 == 0) goto L_0x0275
            boolean r1 = r15.f12295g
            if (r1 == 0) goto L_0x0275
            int r1 = r46.f()
            r4 = 8
            r10.e(r9, r2, r1, r4)
            int r1 = r47.f()
            int r1 = -r1
            r10.e(r14, r15, r1, r4)
            return
        L_0x0275:
            r4 = 8
            r1 = 8
            r17 = 8
            r18 = 0
            r21 = 1
            r23 = 0
            goto L_0x028d
        L_0x0282:
            r4 = 8
            r1 = 5
            r17 = 5
            r18 = 1
            r21 = 0
            r23 = 1
        L_0x028d:
            boolean r4 = r8 instanceof p1.a
            if (r4 != 0) goto L_0x02a8
            boolean r4 = r5 instanceof p1.a
            if (r4 == 0) goto L_0x0296
            goto L_0x02a8
        L_0x0296:
            r4 = r43
            r22 = r17
            r27 = r18
            r28 = r21
            r26 = r23
            r7 = 1
            r17 = 8
            r18 = 5
            r20 = 6
            goto L_0x02b9
        L_0x02a8:
            r4 = r43
            r27 = r18
            r28 = r21
            r26 = r23
            r7 = 1
            r17 = 8
            r18 = 5
            r20 = 6
            r22 = 4
        L_0x02b9:
            r23 = r1
            r1 = 3
            goto L_0x03e7
        L_0x02be:
            r1 = 2
            r17 = 8
            if (r12 != r1) goto L_0x02e0
            boolean r1 = r8 instanceof p1.a
            if (r1 != 0) goto L_0x02d8
            boolean r1 = r5 instanceof p1.a
            if (r1 == 0) goto L_0x02cc
            goto L_0x02d8
        L_0x02cc:
            r4 = r43
            r1 = 3
            r7 = 1
            r18 = 5
            r20 = 6
            r22 = 5
            goto L_0x03df
        L_0x02d8:
            r4 = r43
            r1 = 3
            r7 = 1
        L_0x02dc:
            r18 = 5
            goto L_0x03db
        L_0x02e0:
            r1 = 1
            if (r12 != r1) goto L_0x02f1
            r4 = r43
            r1 = 3
            r7 = 1
            r18 = 5
            r20 = 6
            r22 = 4
            r23 = 8
            goto L_0x03e1
        L_0x02f1:
            r1 = 3
            if (r12 != r1) goto L_0x0383
            int r1 = r0.F
            r7 = -1
            if (r1 != r7) goto L_0x031d
            if (r56 == 0) goto L_0x0309
            r4 = r43
            r1 = 3
            r7 = 1
            r18 = 5
            if (r39 == 0) goto L_0x0306
            r20 = 5
            goto L_0x0311
        L_0x0306:
            r20 = 4
            goto L_0x0311
        L_0x0309:
            r4 = r43
            r1 = 3
            r7 = 1
            r18 = 5
            r20 = 8
        L_0x0311:
            r22 = 5
            r23 = 8
        L_0x0315:
            r26 = 1
            r27 = 1
            r28 = 1
            goto L_0x03e7
        L_0x031d:
            if (r53 == 0) goto L_0x0347
            r1 = r59
            r7 = 2
            if (r1 == r7) goto L_0x032a
            r7 = 1
            if (r1 != r7) goto L_0x0328
            goto L_0x032b
        L_0x0328:
            r1 = 0
            goto L_0x032c
        L_0x032a:
            r7 = 1
        L_0x032b:
            r1 = 1
        L_0x032c:
            if (r1 != 0) goto L_0x0332
            r1 = 8
            r4 = 5
            goto L_0x0334
        L_0x0332:
            r1 = 5
            r4 = 4
        L_0x0334:
            r23 = r1
            r22 = r4
            r1 = 3
            r18 = 5
            r20 = 6
            r26 = 1
            r27 = 1
            r28 = 1
            r4 = r43
            goto L_0x03e7
        L_0x0347:
            r7 = 1
            if (r4 <= 0) goto L_0x0354
            r4 = r43
            r1 = 3
            r18 = 5
            r20 = 6
            r22 = 5
            goto L_0x0380
        L_0x0354:
            if (r4 != 0) goto L_0x0377
            if (r24 != 0) goto L_0x0377
            if (r56 != 0) goto L_0x0364
            r4 = r43
            r1 = 3
            r18 = 5
            r20 = 6
            r22 = 8
            goto L_0x0380
        L_0x0364:
            if (r8 == r3) goto L_0x036a
            if (r5 == r3) goto L_0x036a
            r1 = 4
            goto L_0x036b
        L_0x036a:
            r1 = 5
        L_0x036b:
            r4 = r43
            r23 = r1
            r1 = 3
            r18 = 5
            r20 = 6
            r22 = 4
            goto L_0x0315
        L_0x0377:
            r4 = r43
            r1 = 3
            r18 = 5
            r20 = 6
            r22 = 4
        L_0x0380:
            r23 = 5
            goto L_0x0315
        L_0x0383:
            r7 = 1
            r4 = r43
            r18 = 5
            r20 = 6
            r22 = 4
            r23 = 5
            r26 = 0
            r27 = 0
            goto L_0x03e5
        L_0x0393:
            r7 = 1
            r17 = 8
            boolean r1 = r2.f12295g
            if (r1 == 0) goto L_0x03d6
            boolean r1 = r15.f12295g
            if (r1 == 0) goto L_0x03d6
            int r1 = r46.f()
            int r3 = r47.f()
            r4 = 8
            r53 = r37
            r54 = r9
            r55 = r2
            r56 = r1
            r57 = r52
            r58 = r15
            r59 = r14
            r60 = r3
            r61 = r4
            r53.c(r54, r55, r56, r57, r58, r59, r60, r61)
            if (r39 == 0) goto L_0x03d5
            if (r19 == 0) goto L_0x03d5
            p1.d r1 = r6.f13389f
            if (r1 == 0) goto L_0x03cc
            int r1 = r47.f()
            r4 = r43
            goto L_0x03cf
        L_0x03cc:
            r4 = r43
            r1 = 0
        L_0x03cf:
            if (r15 == r4) goto L_0x03d5
            r2 = 5
            r10.h(r4, r14, r1, r2)
        L_0x03d5:
            return
        L_0x03d6:
            r4 = r43
            r1 = 3
            goto L_0x02dc
        L_0x03db:
            r20 = 6
            r22 = 4
        L_0x03df:
            r23 = 5
        L_0x03e1:
            r26 = 1
            r27 = 1
        L_0x03e5:
            r28 = 0
        L_0x03e7:
            if (r26 == 0) goto L_0x03f2
            if (r2 != r15) goto L_0x03f2
            if (r8 == r3) goto L_0x03f2
            r26 = 0
            r29 = 0
            goto L_0x03f4
        L_0x03f2:
            r29 = 1
        L_0x03f4:
            if (r27 == 0) goto L_0x043a
            if (r25 != 0) goto L_0x0409
            if (r54 != 0) goto L_0x0409
            if (r56 != 0) goto L_0x0409
            if (r2 != r11) goto L_0x0409
            if (r15 != r4) goto L_0x0409
            r20 = 0
            r23 = 8
            r27 = 8
            r29 = 0
            goto L_0x040d
        L_0x0409:
            r27 = r20
            r20 = r39
        L_0x040d:
            int r30 = r46.f()
            int r31 = r47.f()
            r13 = 3
            r1 = r37
            r41 = r2
            r7 = 5
            r13 = 8
            r17 = 4
            r18 = 1
            r2 = r9
            r32 = r3
            r3 = r41
            r4 = r30
            r33 = r5
            r5 = r52
            r6 = r15
            r7 = r14
            r34 = r8
            r8 = r31
            r35 = r9
            r9 = r27
            r1.c(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x044c
        L_0x043a:
            r41 = r2
            r32 = r3
            r33 = r5
            r34 = r8
            r35 = r9
            r13 = 8
            r17 = 4
            r18 = 1
            r20 = r39
        L_0x044c:
            r2 = r29
            int r1 = r0.f13431s0
            if (r1 != r13) goto L_0x0459
            boolean r1 = r47.m()
            if (r1 != 0) goto L_0x0459
            return
        L_0x0459:
            r1 = r41
            if (r26 == 0) goto L_0x048e
            if (r20 == 0) goto L_0x0474
            if (r1 == r15) goto L_0x0474
            if (r25 != 0) goto L_0x0474
            r3 = r34
            boolean r4 = r3 instanceof p1.a
            if (r4 != 0) goto L_0x0470
            r4 = r33
            boolean r5 = r4 instanceof p1.a
            if (r5 == 0) goto L_0x0478
            goto L_0x0472
        L_0x0470:
            r4 = r33
        L_0x0472:
            r5 = 6
            goto L_0x047a
        L_0x0474:
            r4 = r33
            r3 = r34
        L_0x0478:
            r5 = r23
        L_0x047a:
            int r6 = r46.f()
            r8 = r35
            r10.h(r8, r1, r6, r5)
            int r6 = r47.f()
            int r6 = -r6
            r10.j(r14, r15, r6, r5)
            r23 = r5
            goto L_0x0494
        L_0x048e:
            r4 = r33
            r3 = r34
            r8 = r35
        L_0x0494:
            if (r20 == 0) goto L_0x04a8
            if (r57 == 0) goto L_0x04a8
            boolean r5 = r3 instanceof p1.a
            if (r5 != 0) goto L_0x04a8
            boolean r5 = r4 instanceof p1.a
            if (r5 != 0) goto L_0x04a8
            r5 = r32
            if (r4 == r5) goto L_0x04aa
            r2 = 1
            r6 = 6
            r7 = 6
            goto L_0x04ae
        L_0x04a8:
            r5 = r32
        L_0x04aa:
            r6 = r22
            r7 = r23
        L_0x04ae:
            if (r2 == 0) goto L_0x04f7
            if (r28 == 0) goto L_0x04d8
            if (r56 == 0) goto L_0x04b6
            if (r40 == 0) goto L_0x04d8
        L_0x04b6:
            if (r3 == r5) goto L_0x04bd
            if (r4 != r5) goto L_0x04bb
            goto L_0x04bd
        L_0x04bb:
            r2 = r6
            goto L_0x04be
        L_0x04bd:
            r2 = 6
        L_0x04be:
            boolean r9 = r3 instanceof p1.h
            if (r9 != 0) goto L_0x04c6
            boolean r9 = r4 instanceof p1.h
            if (r9 == 0) goto L_0x04c7
        L_0x04c6:
            r2 = 5
        L_0x04c7:
            boolean r9 = r3 instanceof p1.a
            if (r9 != 0) goto L_0x04cf
            boolean r9 = r4 instanceof p1.a
            if (r9 == 0) goto L_0x04d0
        L_0x04cf:
            r2 = 5
        L_0x04d0:
            if (r56 == 0) goto L_0x04d3
            r2 = 5
        L_0x04d3:
            int r2 = java.lang.Math.max(r2, r6)
            goto L_0x04d9
        L_0x04d8:
            r2 = r6
        L_0x04d9:
            if (r20 == 0) goto L_0x04e8
            int r2 = java.lang.Math.min(r7, r2)
            if (r53 == 0) goto L_0x04e8
            if (r56 != 0) goto L_0x04e8
            if (r3 == r5) goto L_0x04e7
            if (r4 != r5) goto L_0x04e8
        L_0x04e7:
            r2 = 4
        L_0x04e8:
            int r3 = r46.f()
            r10.e(r8, r1, r3, r2)
            int r3 = r47.f()
            int r3 = -r3
            r10.e(r14, r15, r3, r2)
        L_0x04f7:
            if (r20 == 0) goto L_0x0508
            if (r11 != r1) goto L_0x0500
            int r2 = r46.f()
            goto L_0x0501
        L_0x0500:
            r2 = 0
        L_0x0501:
            if (r1 == r11) goto L_0x0508
            r1 = 5
            r10.h(r8, r11, r2, r1)
            goto L_0x0509
        L_0x0508:
            r1 = 5
        L_0x0509:
            if (r20 == 0) goto L_0x0209
            if (r25 == 0) goto L_0x0209
            r2 = r15
            if (r50 != 0) goto L_0x020a
            if (r24 != 0) goto L_0x020a
            if (r25 == 0) goto L_0x051c
            r3 = 3
            if (r12 != r3) goto L_0x051c
            r3 = 0
            r10.h(r14, r8, r3, r13)
            goto L_0x0525
        L_0x051c:
            r3 = 0
            r10.h(r14, r8, r3, r1)
            goto L_0x0525
        L_0x0521:
            r2 = r15
            r1 = 5
        L_0x0523:
            r20 = r39
        L_0x0525:
            if (r20 == 0) goto L_0x0552
            if (r19 == 0) goto L_0x0552
            r4 = r47
            p1.d r5 = r4.f13389f
            if (r5 == 0) goto L_0x0533
            int r3 = r47.f()
        L_0x0533:
            r5 = r43
            if (r2 == r5) goto L_0x0552
            boolean r2 = r0.f13412j
            if (r2 == 0) goto L_0x054f
            boolean r2 = r14.f12295g
            if (r2 == 0) goto L_0x054f
            p1.e r2 = r0.f13395a0
            if (r2 == 0) goto L_0x054f
            p1.f r2 = (p1.f) r2
            if (r38 == 0) goto L_0x054b
            r2.y1(r4)
            goto L_0x054e
        L_0x054b:
            r2.D1(r4)
        L_0x054e:
            return
        L_0x054f:
            r10.h(r5, r14, r3, r1)
        L_0x0552:
            return
        L_0x0553:
            r5 = r43
            r8 = r9
            r3 = 0
            r7 = 2
            r13 = 8
            r18 = 1
            if (r1 >= r7) goto L_0x0596
            if (r39 == 0) goto L_0x0596
            if (r19 == 0) goto L_0x0596
            r10.h(r8, r11, r3, r13)
            if (r38 != 0) goto L_0x0570
            p1.d r1 = r0.S
            p1.d r1 = r1.f13389f
            if (r1 != 0) goto L_0x056e
            goto L_0x0570
        L_0x056e:
            r2 = 0
            goto L_0x0571
        L_0x0570:
            r2 = 1
        L_0x0571:
            if (r38 != 0) goto L_0x0591
            p1.d r1 = r0.S
            p1.d r1 = r1.f13389f
            if (r1 == 0) goto L_0x0591
            p1.e r1 = r1.f13387d
            float r2 = r1.f13401d0
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x0590
            p1.e$b[] r1 = r1.Z
            r2 = r1[r3]
            p1.e$b r4 = p1.e.b.MATCH_CONSTRAINT
            if (r2 != r4) goto L_0x0590
            r1 = r1[r18]
            if (r1 != r4) goto L_0x0590
            r2 = 1
            goto L_0x0591
        L_0x0590:
            r2 = 0
        L_0x0591:
            if (r2 == 0) goto L_0x0596
            r10.h(r5, r14, r3, r13)
        L_0x0596:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.e.i(m1.d, boolean, boolean, boolean, boolean, m1.i, m1.i, p1.e$b, boolean, p1.d, p1.d, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    private void x0(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 != f11) {
            sb2.append(str);
            sb2.append(" :   ");
            sb2.append(f10);
            sb2.append(",\n");
        }
    }

    private void y0(StringBuilder sb2, String str, int i10, int i11) {
        if (i10 != i11) {
            sb2.append(str);
            sb2.append(" :   ");
            sb2.append(i10);
            sb2.append(",\n");
        }
    }

    private void z0(StringBuilder sb2, String str, float f10, int i10) {
        if (f10 != 0.0f) {
            sb2.append(str);
            sb2.append(" :  [");
            sb2.append(f10);
            sb2.append(",");
            sb2.append(i10);
            sb2.append("");
            sb2.append("],\n");
        }
    }

    public b A() {
        return this.Z[0];
    }

    public void A0(int i10) {
        boolean z10;
        this.f13417l0 = i10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.J = z10;
    }

    public int B() {
        d dVar = this.O;
        int i10 = 0;
        if (dVar != null) {
            i10 = 0 + dVar.f13390g;
        }
        d dVar2 = this.Q;
        if (dVar2 != null) {
            return i10 + dVar2.f13390g;
        }
        return i10;
    }

    public void B0(Object obj) {
        this.f13427q0 = obj;
    }

    public int C() {
        return this.M;
    }

    public void C0(String str) {
        this.f13435u0 = str;
    }

    public int D() {
        return this.N;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D0(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L_0x008f
            int r1 = r9.length()
            if (r1 != 0) goto L_0x000b
            goto L_0x008f
        L_0x000b:
            r1 = -1
            int r2 = r9.length()
            r3 = 44
            int r3 = r9.indexOf(r3)
            r4 = 0
            r5 = 1
            if (r3 <= 0) goto L_0x0037
            int r6 = r2 + -1
            if (r3 >= r6) goto L_0x0037
            java.lang.String r6 = r9.substring(r4, r3)
            java.lang.String r7 = "W"
            boolean r7 = r6.equalsIgnoreCase(r7)
            if (r7 == 0) goto L_0x002c
            r1 = 0
            goto L_0x0035
        L_0x002c:
            java.lang.String r4 = "H"
            boolean r4 = r6.equalsIgnoreCase(r4)
            if (r4 == 0) goto L_0x0035
            r1 = 1
        L_0x0035:
            int r4 = r3 + 1
        L_0x0037:
            r3 = 58
            int r3 = r9.indexOf(r3)
            if (r3 < 0) goto L_0x0075
            int r2 = r2 - r5
            if (r3 >= r2) goto L_0x0075
            java.lang.String r2 = r9.substring(r4, r3)
            int r3 = r3 + r5
            java.lang.String r9 = r9.substring(r3)
            int r3 = r2.length()
            if (r3 <= 0) goto L_0x0085
            int r3 = r9.length()
            if (r3 <= 0) goto L_0x0085
            float r2 = java.lang.Float.parseFloat(r2)     // Catch:{ NumberFormatException -> 0x0084 }
            float r9 = java.lang.Float.parseFloat(r9)     // Catch:{ NumberFormatException -> 0x0084 }
            int r3 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r3 <= 0) goto L_0x0085
            int r3 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r3 <= 0) goto L_0x0085
            if (r1 != r5) goto L_0x006f
            float r9 = r9 / r2
            float r9 = java.lang.Math.abs(r9)     // Catch:{ NumberFormatException -> 0x0084 }
            goto L_0x0086
        L_0x006f:
            float r2 = r2 / r9
            float r9 = java.lang.Math.abs(r2)     // Catch:{ NumberFormatException -> 0x0084 }
            goto L_0x0086
        L_0x0075:
            java.lang.String r9 = r9.substring(r4)
            int r2 = r9.length()
            if (r2 <= 0) goto L_0x0085
            float r9 = java.lang.Float.parseFloat(r9)     // Catch:{ NumberFormatException -> 0x0084 }
            goto L_0x0086
        L_0x0084:
        L_0x0085:
            r9 = 0
        L_0x0086:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x008e
            r8.f13401d0 = r9
            r8.f13403e0 = r1
        L_0x008e:
            return
        L_0x008f:
            r8.f13401d0 = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.e.D0(java.lang.String):void");
    }

    public int E(int i10) {
        if (i10 == 0) {
            return W();
        }
        if (i10 == 1) {
            return x();
        }
        return 0;
    }

    public void E0(int i10) {
        if (this.J) {
            int i11 = i10 - this.f13417l0;
            int i12 = this.f13399c0 + i11;
            this.f13407g0 = i11;
            this.P.t(i11);
            this.R.t(i12);
            this.S.t(i10);
            this.f13426q = true;
        }
    }

    public int F() {
        return this.H[1];
    }

    public void F0(int i10, int i11) {
        if (!this.f13424p) {
            this.O.t(i10);
            this.Q.t(i11);
            this.f13405f0 = i10;
            this.f13397b0 = i11 - i10;
            this.f13424p = true;
        }
    }

    public int G() {
        return this.H[0];
    }

    public void G0(int i10) {
        this.O.t(i10);
        this.f13405f0 = i10;
    }

    public int H() {
        return this.f13421n0;
    }

    public void H0(int i10) {
        this.P.t(i10);
        this.f13407g0 = i10;
    }

    public int I() {
        return this.f13419m0;
    }

    public void I0(int i10, int i11) {
        if (!this.f13426q) {
            this.P.t(i10);
            this.R.t(i11);
            this.f13407g0 = i10;
            this.f13399c0 = i11 - i10;
            if (this.J) {
                this.S.t(i10 + this.f13417l0);
            }
            this.f13426q = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        r3 = r2.R;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p1.e J(int r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x000f
            p1.d r3 = r2.Q
            p1.d r0 = r3.f13389f
            if (r0 == 0) goto L_0x001f
            p1.d r1 = r0.f13389f
            if (r1 != r3) goto L_0x001f
            p1.e r3 = r0.f13387d
            return r3
        L_0x000f:
            r0 = 1
            if (r3 != r0) goto L_0x001f
            p1.d r3 = r2.R
            p1.d r0 = r3.f13389f
            if (r0 == 0) goto L_0x001f
            p1.d r1 = r0.f13389f
            if (r1 != r3) goto L_0x001f
            p1.e r3 = r0.f13387d
            return r3
        L_0x001f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.e.J(int):p1.e");
    }

    public void J0(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16 = i12 - i10;
        int i17 = i13 - i11;
        this.f13405f0 = i10;
        this.f13407g0 = i11;
        if (this.f13431s0 == 8) {
            this.f13397b0 = 0;
            this.f13399c0 = 0;
            return;
        }
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i16 < (i15 = this.f13397b0)) {
            i16 = i15;
        }
        if (bVarArr[1] == bVar2 && i17 < (i14 = this.f13399c0)) {
            i17 = i14;
        }
        this.f13397b0 = i16;
        this.f13399c0 = i17;
        int i18 = this.f13421n0;
        if (i17 < i18) {
            this.f13399c0 = i18;
        }
        int i19 = this.f13419m0;
        if (i16 < i19) {
            this.f13397b0 = i19;
        }
        int i20 = this.A;
        if (i20 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.f13397b0 = Math.min(this.f13397b0, i20);
        }
        int i21 = this.D;
        if (i21 > 0 && this.Z[1] == b.MATCH_CONSTRAINT) {
            this.f13399c0 = Math.min(this.f13399c0, i21);
        }
        int i22 = this.f13397b0;
        if (i16 != i22) {
            this.f13416l = i22;
        }
        int i23 = this.f13399c0;
        if (i17 != i23) {
            this.f13418m = i23;
        }
    }

    public e K() {
        return this.f13395a0;
    }

    public void K0(boolean z10) {
        this.J = z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        r3 = r2.P;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public p1.e L(int r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x000f
            p1.d r3 = r2.O
            p1.d r0 = r3.f13389f
            if (r0 == 0) goto L_0x001f
            p1.d r1 = r0.f13389f
            if (r1 != r3) goto L_0x001f
            p1.e r3 = r0.f13387d
            return r3
        L_0x000f:
            r0 = 1
            if (r3 != r0) goto L_0x001f
            p1.d r3 = r2.P
            p1.d r0 = r3.f13389f
            if (r0 == 0) goto L_0x001f
            p1.d r1 = r0.f13389f
            if (r1 != r3) goto L_0x001f
            p1.e r3 = r0.f13387d
            return r3
        L_0x001f:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.e.L(int):p1.e");
    }

    public void L0(int i10) {
        this.f13399c0 = i10;
        int i11 = this.f13421n0;
        if (i10 < i11) {
            this.f13399c0 = i11;
        }
    }

    public int M() {
        return X() + this.f13397b0;
    }

    public void M0(float f10) {
        this.f13423o0 = f10;
    }

    public p N(int i10) {
        if (i10 == 0) {
            return this.f13402e;
        }
        if (i10 == 1) {
            return this.f13404f;
        }
        return null;
    }

    public void N0(int i10) {
        this.f13445z0 = i10;
    }

    public void O(StringBuilder sb2) {
        sb2.append("  " + this.f13422o + ":{\n");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("    actualWidth:");
        sb3.append(this.f13397b0);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.f13399c0);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f13405f0);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f13407g0);
        sb2.append("\n");
        Q(sb2, TtmlNode.LEFT, this.O);
        Q(sb2, "top", this.P);
        Q(sb2, TtmlNode.RIGHT, this.Q);
        Q(sb2, "bottom", this.R);
        Q(sb2, "baseline", this.S);
        Q(sb2, "centerX", this.T);
        Q(sb2, "centerY", this.U);
        P(sb2, "    width", this.f13397b0, this.f13419m0, this.H[0], this.f13416l, this.f13444z, this.f13438w, this.B, this.D0[0]);
        P(sb2, "    height", this.f13399c0, this.f13421n0, this.H[1], this.f13418m, this.C, this.f13440x, this.E, this.D0[1]);
        z0(sb2, "    dimensionRatio", this.f13401d0, this.f13403e0);
        x0(sb2, "    horizontalBias", this.f13423o0, K0);
        x0(sb2, "    verticalBias", this.f13425p0, K0);
        y0(sb2, "    horizontalChainStyle", this.f13445z0, 0);
        y0(sb2, "    verticalChainStyle", this.A0, 0);
        sb2.append("  }");
    }

    public void O0(int i10, int i11) {
        this.f13405f0 = i10;
        int i12 = i11 - i10;
        this.f13397b0 = i12;
        int i13 = this.f13419m0;
        if (i12 < i13) {
            this.f13397b0 = i13;
        }
    }

    public void P0(b bVar) {
        this.Z[0] = bVar;
    }

    public void Q0(int i10, int i11, int i12, float f10) {
        this.f13438w = i10;
        this.f13444z = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.A = i12;
        this.B = f10;
        if (f10 > 0.0f && f10 < 1.0f && i10 == 0) {
            this.f13438w = 2;
        }
    }

    public float R() {
        return this.f13425p0;
    }

    public void R0(float f10) {
        this.D0[0] = f10;
    }

    public int S() {
        return this.A0;
    }

    /* access modifiers changed from: protected */
    public void S0(int i10, boolean z10) {
        this.Y[i10] = z10;
    }

    public b T() {
        return this.Z[1];
    }

    public void T0(boolean z10) {
        this.K = z10;
    }

    public int U() {
        int i10 = 0;
        if (this.O != null) {
            i10 = 0 + this.P.f13390g;
        }
        if (this.Q != null) {
            return i10 + this.R.f13390g;
        }
        return i10;
    }

    public void U0(boolean z10) {
        this.L = z10;
    }

    public int V() {
        return this.f13431s0;
    }

    public void V0(int i10, int i11) {
        this.M = i10;
        this.N = i11;
        Y0(false);
    }

    public int W() {
        if (this.f13431s0 == 8) {
            return 0;
        }
        return this.f13397b0;
    }

    public void W0(int i10) {
        this.H[1] = i10;
    }

    public int X() {
        e eVar = this.f13395a0;
        if (eVar == null || !(eVar instanceof f)) {
            return this.f13405f0;
        }
        return ((f) eVar).S0 + this.f13405f0;
    }

    public void X0(int i10) {
        this.H[0] = i10;
    }

    public int Y() {
        e eVar = this.f13395a0;
        if (eVar == null || !(eVar instanceof f)) {
            return this.f13407g0;
        }
        return ((f) eVar).T0 + this.f13407g0;
    }

    public void Y0(boolean z10) {
        this.f13410i = z10;
    }

    public boolean Z() {
        return this.J;
    }

    public void Z0(int i10) {
        if (i10 < 0) {
            this.f13421n0 = 0;
        } else {
            this.f13421n0 = i10;
        }
    }

    public boolean a0(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (i10 == 0) {
            if (this.O.f13389f != null) {
                i14 = 1;
            } else {
                i14 = 0;
            }
            if (this.Q.f13389f != null) {
                i15 = 1;
            } else {
                i15 = 0;
            }
            if (i14 + i15 < 2) {
                return true;
            }
            return false;
        }
        if (this.P.f13389f != null) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (this.R.f13389f != null) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        int i16 = i11 + i12;
        if (this.S.f13389f != null) {
            i13 = 1;
        } else {
            i13 = 0;
        }
        if (i16 + i13 < 2) {
            return true;
        }
        return false;
    }

    public void a1(int i10) {
        if (i10 < 0) {
            this.f13419m0 = 0;
        } else {
            this.f13419m0 = i10;
        }
    }

    public boolean b0() {
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.X.get(i10).m()) {
                return true;
            }
        }
        return false;
    }

    public void b1(int i10, int i11) {
        this.f13405f0 = i10;
        this.f13407g0 = i11;
    }

    public boolean c0() {
        return (this.f13416l == -1 && this.f13418m == -1) ? false : true;
    }

    public void c1(e eVar) {
        this.f13395a0 = eVar;
    }

    public boolean d0(int i10, int i11) {
        d dVar;
        d dVar2;
        if (i10 == 0) {
            d dVar3 = this.O.f13389f;
            if (dVar3 == null || !dVar3.n() || (dVar2 = this.Q.f13389f) == null || !dVar2.n() || (this.Q.f13389f.e() - this.Q.f()) - (this.O.f13389f.e() + this.O.f()) < i11) {
                return false;
            }
            return true;
        }
        d dVar4 = this.P.f13389f;
        if (dVar4 == null || !dVar4.n() || (dVar = this.R.f13389f) == null || !dVar.n() || (this.R.f13389f.e() - this.R.f()) - (this.P.f13389f.e() + this.P.f()) < i11) {
            return false;
        }
        return true;
        return false;
    }

    public void d1(float f10) {
        this.f13425p0 = f10;
    }

    public void e(f fVar, m1.d dVar, HashSet<e> hashSet, int i10, boolean z10) {
        if (z10) {
            if (hashSet.contains(this)) {
                k.a(fVar, dVar, this);
                hashSet.remove(this);
                g(dVar, fVar.U1(64));
            } else {
                return;
            }
        }
        if (i10 == 0) {
            HashSet<d> d10 = this.O.d();
            if (d10 != null) {
                Iterator<d> it = d10.iterator();
                while (it.hasNext()) {
                    it.next().f13387d.e(fVar, dVar, hashSet, i10, true);
                }
            }
            HashSet<d> d11 = this.Q.d();
            if (d11 != null) {
                Iterator<d> it2 = d11.iterator();
                while (it2.hasNext()) {
                    it2.next().f13387d.e(fVar, dVar, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet<d> d12 = this.P.d();
        if (d12 != null) {
            Iterator<d> it3 = d12.iterator();
            while (it3.hasNext()) {
                it3.next().f13387d.e(fVar, dVar, hashSet, i10, true);
            }
        }
        HashSet<d> d13 = this.R.d();
        if (d13 != null) {
            Iterator<d> it4 = d13.iterator();
            while (it4.hasNext()) {
                it4.next().f13387d.e(fVar, dVar, hashSet, i10, true);
            }
        }
        HashSet<d> d14 = this.S.d();
        if (d14 != null) {
            Iterator<d> it5 = d14.iterator();
            while (it5.hasNext()) {
                it5.next().f13387d.e(fVar, dVar, hashSet, i10, true);
            }
        }
    }

    public void e0(d.b bVar, e eVar, d.b bVar2, int i10, int i11) {
        o(bVar).b(eVar.o(bVar2), i10, i11, true);
    }

    public void e1(int i10) {
        this.A0 = i10;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return (this instanceof l) || (this instanceof h);
    }

    public void f1(int i10, int i11) {
        this.f13407g0 = i10;
        int i12 = i11 - i10;
        this.f13399c0 = i12;
        int i13 = this.f13421n0;
        if (i12 < i13) {
            this.f13399c0 = i13;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:193:0x02df  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x02e1  */
    /* JADX WARNING: Removed duplicated region for block: B:196:0x02e4  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x0319  */
    /* JADX WARNING: Removed duplicated region for block: B:219:0x0363  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0426  */
    /* JADX WARNING: Removed duplicated region for block: B:252:0x048a  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x049e  */
    /* JADX WARNING: Removed duplicated region for block: B:257:0x04a0  */
    /* JADX WARNING: Removed duplicated region for block: B:261:0x04a7  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x053e  */
    /* JADX WARNING: Removed duplicated region for block: B:295:0x0541  */
    /* JADX WARNING: Removed duplicated region for block: B:297:0x0581  */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x0587  */
    /* JADX WARNING: Removed duplicated region for block: B:303:0x05b2  */
    /* JADX WARNING: Removed duplicated region for block: B:306:0x05bc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(m1.d r54, boolean r55) {
        /*
            r53 = this;
            r15 = r53
            r14 = r54
            p1.d r0 = r15.O
            m1.i r13 = r14.q(r0)
            p1.d r0 = r15.Q
            m1.i r12 = r14.q(r0)
            p1.d r0 = r15.P
            m1.i r11 = r14.q(r0)
            p1.d r0 = r15.R
            m1.i r10 = r14.q(r0)
            p1.d r0 = r15.S
            m1.i r9 = r14.q(r0)
            p1.e r0 = r15.f13395a0
            r8 = 2
            r1 = 3
            r7 = 1
            r6 = 0
            if (r0 == 0) goto L_0x0054
            if (r0 == 0) goto L_0x0036
            p1.e$b[] r2 = r0.Z
            r2 = r2[r6]
            p1.e$b r3 = p1.e.b.WRAP_CONTENT
            if (r2 != r3) goto L_0x0036
            r2 = 1
            goto L_0x0037
        L_0x0036:
            r2 = 0
        L_0x0037:
            if (r0 == 0) goto L_0x0043
            p1.e$b[] r0 = r0.Z
            r0 = r0[r7]
            p1.e$b r3 = p1.e.b.WRAP_CONTENT
            if (r0 != r3) goto L_0x0043
            r0 = 1
            goto L_0x0044
        L_0x0043:
            r0 = 0
        L_0x0044:
            int r3 = r15.f13436v
            if (r3 == r7) goto L_0x0052
            if (r3 == r8) goto L_0x004f
            if (r3 == r1) goto L_0x0054
            r5 = r0
            r4 = r2
            goto L_0x0056
        L_0x004f:
            r5 = r0
            r4 = 0
            goto L_0x0056
        L_0x0052:
            r4 = r2
            goto L_0x0055
        L_0x0054:
            r4 = 0
        L_0x0055:
            r5 = 0
        L_0x0056:
            int r0 = r15.f13431s0
            r3 = 8
            if (r0 != r3) goto L_0x0071
            boolean r0 = r15.f13433t0
            if (r0 != 0) goto L_0x0071
            boolean r0 = r53.b0()
            if (r0 != 0) goto L_0x0071
            boolean[] r0 = r15.Y
            boolean r2 = r0[r6]
            if (r2 != 0) goto L_0x0071
            boolean r0 = r0[r7]
            if (r0 != 0) goto L_0x0071
            return
        L_0x0071:
            boolean r0 = r15.f13424p
            r2 = 5
            if (r0 != 0) goto L_0x007a
            boolean r8 = r15.f13426q
            if (r8 == 0) goto L_0x00f7
        L_0x007a:
            if (r0 == 0) goto L_0x00a9
            int r0 = r15.f13405f0
            r14.f(r13, r0)
            int r0 = r15.f13405f0
            int r8 = r15.f13397b0
            int r0 = r0 + r8
            r14.f(r12, r0)
            if (r4 == 0) goto L_0x00a9
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x00a9
            boolean r8 = r15.f13414k
            if (r8 == 0) goto L_0x00a0
            p1.f r0 = (p1.f) r0
            p1.d r8 = r15.O
            r0.z1(r8)
            p1.d r8 = r15.Q
            r0.y1(r8)
            goto L_0x00a9
        L_0x00a0:
            p1.d r0 = r0.Q
            m1.i r0 = r14.q(r0)
            r14.h(r0, r12, r6, r2)
        L_0x00a9:
            boolean r0 = r15.f13426q
            if (r0 == 0) goto L_0x00ea
            int r0 = r15.f13407g0
            r14.f(r11, r0)
            int r0 = r15.f13407g0
            int r8 = r15.f13399c0
            int r0 = r0 + r8
            r14.f(r10, r0)
            p1.d r0 = r15.S
            boolean r0 = r0.m()
            if (r0 == 0) goto L_0x00ca
            int r0 = r15.f13407g0
            int r8 = r15.f13417l0
            int r0 = r0 + r8
            r14.f(r9, r0)
        L_0x00ca:
            if (r5 == 0) goto L_0x00ea
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x00ea
            boolean r8 = r15.f13414k
            if (r8 == 0) goto L_0x00e1
            p1.f r0 = (p1.f) r0
            p1.d r8 = r15.P
            r0.E1(r8)
            p1.d r8 = r15.R
            r0.D1(r8)
            goto L_0x00ea
        L_0x00e1:
            p1.d r0 = r0.R
            m1.i r0 = r14.q(r0)
            r14.h(r0, r10, r6, r2)
        L_0x00ea:
            boolean r0 = r15.f13424p
            if (r0 == 0) goto L_0x00f7
            boolean r0 = r15.f13426q
            if (r0 == 0) goto L_0x00f7
            r15.f13424p = r6
            r15.f13426q = r6
            return
        L_0x00f7:
            boolean r0 = m1.d.f12250r
            if (r55 == 0) goto L_0x017f
            q1.l r0 = r15.f13402e
            if (r0 == 0) goto L_0x017f
            q1.n r8 = r15.f13404f
            if (r8 == 0) goto L_0x017f
            q1.f r2 = r0.f13854h
            boolean r1 = r2.f13812j
            if (r1 == 0) goto L_0x017f
            q1.f r0 = r0.f13855i
            boolean r0 = r0.f13812j
            if (r0 == 0) goto L_0x017f
            q1.f r0 = r8.f13854h
            boolean r0 = r0.f13812j
            if (r0 == 0) goto L_0x017f
            q1.f r0 = r8.f13855i
            boolean r0 = r0.f13812j
            if (r0 == 0) goto L_0x017f
            int r0 = r2.f13809g
            r14.f(r13, r0)
            q1.l r0 = r15.f13402e
            q1.f r0 = r0.f13855i
            int r0 = r0.f13809g
            r14.f(r12, r0)
            q1.n r0 = r15.f13404f
            q1.f r0 = r0.f13854h
            int r0 = r0.f13809g
            r14.f(r11, r0)
            q1.n r0 = r15.f13404f
            q1.f r0 = r0.f13855i
            int r0 = r0.f13809g
            r14.f(r10, r0)
            q1.n r0 = r15.f13404f
            q1.f r0 = r0.f13829k
            int r0 = r0.f13809g
            r14.f(r9, r0)
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x017a
            if (r4 == 0) goto L_0x0161
            boolean[] r0 = r15.f13406g
            boolean r0 = r0[r6]
            if (r0 == 0) goto L_0x0161
            boolean r0 = r53.i0()
            if (r0 != 0) goto L_0x0161
            p1.e r0 = r15.f13395a0
            p1.d r0 = r0.Q
            m1.i r0 = r14.q(r0)
            r14.h(r0, r12, r6, r3)
        L_0x0161:
            if (r5 == 0) goto L_0x017a
            boolean[] r0 = r15.f13406g
            boolean r0 = r0[r7]
            if (r0 == 0) goto L_0x017a
            boolean r0 = r53.k0()
            if (r0 != 0) goto L_0x017a
            p1.e r0 = r15.f13395a0
            p1.d r0 = r0.R
            m1.i r0 = r14.q(r0)
            r14.h(r0, r10, r6, r3)
        L_0x017a:
            r15.f13424p = r6
            r15.f13426q = r6
            return
        L_0x017f:
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x01f0
            boolean r0 = r15.f0(r6)
            if (r0 == 0) goto L_0x0192
            p1.e r0 = r15.f13395a0
            p1.f r0 = (p1.f) r0
            r0.v1(r15, r6)
            r0 = 1
            goto L_0x0196
        L_0x0192:
            boolean r0 = r53.i0()
        L_0x0196:
            boolean r1 = r15.f0(r7)
            if (r1 == 0) goto L_0x01a5
            p1.e r1 = r15.f13395a0
            p1.f r1 = (p1.f) r1
            r1.v1(r15, r7)
            r1 = 1
            goto L_0x01a9
        L_0x01a5:
            boolean r1 = r53.k0()
        L_0x01a9:
            if (r0 != 0) goto L_0x01c8
            if (r4 == 0) goto L_0x01c8
            int r2 = r15.f13431s0
            if (r2 == r3) goto L_0x01c8
            p1.d r2 = r15.O
            p1.d r2 = r2.f13389f
            if (r2 != 0) goto L_0x01c8
            p1.d r2 = r15.Q
            p1.d r2 = r2.f13389f
            if (r2 != 0) goto L_0x01c8
            p1.e r2 = r15.f13395a0
            p1.d r2 = r2.Q
            m1.i r2 = r14.q(r2)
            r14.h(r2, r12, r6, r7)
        L_0x01c8:
            if (r1 != 0) goto L_0x01eb
            if (r5 == 0) goto L_0x01eb
            int r2 = r15.f13431s0
            if (r2 == r3) goto L_0x01eb
            p1.d r2 = r15.P
            p1.d r2 = r2.f13389f
            if (r2 != 0) goto L_0x01eb
            p1.d r2 = r15.R
            p1.d r2 = r2.f13389f
            if (r2 != 0) goto L_0x01eb
            p1.d r2 = r15.S
            if (r2 != 0) goto L_0x01eb
            p1.e r2 = r15.f13395a0
            p1.d r2 = r2.R
            m1.i r2 = r14.q(r2)
            r14.h(r2, r10, r6, r7)
        L_0x01eb:
            r29 = r0
            r28 = r1
            goto L_0x01f4
        L_0x01f0:
            r28 = 0
            r29 = 0
        L_0x01f4:
            int r0 = r15.f13397b0
            int r1 = r15.f13419m0
            if (r0 >= r1) goto L_0x01fb
            goto L_0x01fc
        L_0x01fb:
            r1 = r0
        L_0x01fc:
            int r2 = r15.f13399c0
            int r8 = r15.f13421n0
            if (r2 >= r8) goto L_0x0203
            goto L_0x0204
        L_0x0203:
            r8 = r2
        L_0x0204:
            p1.e$b[] r3 = r15.Z
            r7 = r3[r6]
            p1.e$b r6 = p1.e.b.MATCH_CONSTRAINT
            r22 = r1
            if (r7 == r6) goto L_0x0210
            r1 = 1
            goto L_0x0211
        L_0x0210:
            r1 = 0
        L_0x0211:
            r20 = 1
            r3 = r3[r20]
            r23 = r8
            r27 = r9
            if (r3 == r6) goto L_0x021d
            r8 = 1
            goto L_0x021e
        L_0x021d:
            r8 = 0
        L_0x021e:
            int r9 = r15.f13403e0
            r15.F = r9
            r30 = r10
            float r10 = r15.f13401d0
            r15.G = r10
            r31 = r11
            int r11 = r15.f13438w
            r32 = r12
            int r12 = r15.f13440x
            r24 = 0
            r25 = 4
            r33 = r13
            int r24 = (r10 > r24 ? 1 : (r10 == r24 ? 0 : -1))
            if (r24 <= 0) goto L_0x02a2
            int r13 = r15.f13431s0
            r14 = 8
            if (r13 == r14) goto L_0x02a2
            if (r7 != r6) goto L_0x0245
            if (r11 != 0) goto L_0x0245
            r11 = 3
        L_0x0245:
            if (r3 != r6) goto L_0x024a
            if (r12 != 0) goto L_0x024a
            r12 = 3
        L_0x024a:
            if (r7 != r6) goto L_0x0257
            if (r3 != r6) goto L_0x0257
            r13 = 3
            if (r11 != r13) goto L_0x0258
            if (r12 != r13) goto L_0x0258
            r15.o1(r4, r5, r1, r8)
            goto L_0x0298
        L_0x0257:
            r13 = 3
        L_0x0258:
            if (r7 != r6) goto L_0x0272
            if (r11 != r13) goto L_0x0272
            r1 = 0
            r15.F = r1
            float r0 = (float) r2
            float r10 = r10 * r0
            int r1 = (int) r10
            if (r3 == r6) goto L_0x026d
            r35 = r12
            r34 = r23
            r14 = 0
            r36 = 4
            goto L_0x02ab
        L_0x026d:
            r36 = r11
            r35 = r12
            goto L_0x029e
        L_0x0272:
            if (r3 != r6) goto L_0x0298
            if (r12 != r13) goto L_0x0298
            r1 = 1
            r15.F = r1
            r1 = -1
            if (r9 != r1) goto L_0x0281
            r1 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 / r10
            r15.G = r1
        L_0x0281:
            float r1 = r15.G
            float r0 = (float) r0
            float r1 = r1 * r0
            int r8 = (int) r1
            r34 = r8
            r36 = r11
            if (r7 == r6) goto L_0x0293
            r1 = r22
            r14 = 0
            r35 = 4
            goto L_0x02ab
        L_0x0293:
            r35 = r12
            r1 = r22
            goto L_0x02a0
        L_0x0298:
            r36 = r11
            r35 = r12
            r1 = r22
        L_0x029e:
            r34 = r23
        L_0x02a0:
            r14 = 1
            goto L_0x02ab
        L_0x02a2:
            r36 = r11
            r35 = r12
            r1 = r22
            r34 = r23
            r14 = 0
        L_0x02ab:
            int[] r0 = r15.f13442y
            r2 = 0
            r0[r2] = r36
            r2 = 1
            r0[r2] = r35
            r15.f13408h = r14
            if (r14 == 0) goto L_0x02c1
            int r0 = r15.F
            r2 = -1
            if (r0 == 0) goto L_0x02be
            if (r0 != r2) goto L_0x02c2
        L_0x02be:
            r18 = 1
            goto L_0x02c4
        L_0x02c1:
            r2 = -1
        L_0x02c2:
            r18 = 0
        L_0x02c4:
            if (r14 == 0) goto L_0x02d0
            int r0 = r15.F
            r3 = 1
            if (r0 == r3) goto L_0x02cd
            if (r0 != r2) goto L_0x02d0
        L_0x02cd:
            r37 = 1
            goto L_0x02d2
        L_0x02d0:
            r37 = 0
        L_0x02d2:
            p1.e$b[] r0 = r15.Z
            r2 = 0
            r0 = r0[r2]
            p1.e$b r13 = p1.e.b.WRAP_CONTENT
            if (r0 != r13) goto L_0x02e1
            boolean r0 = r15 instanceof p1.f
            if (r0 == 0) goto L_0x02e1
            r9 = 1
            goto L_0x02e2
        L_0x02e1:
            r9 = 0
        L_0x02e2:
            if (r9 == 0) goto L_0x02e7
            r22 = 0
            goto L_0x02e9
        L_0x02e7:
            r22 = r1
        L_0x02e9:
            p1.d r0 = r15.V
            boolean r0 = r0.o()
            r1 = 1
            r38 = r0 ^ 1
            boolean[] r0 = r15.Y
            r2 = 0
            boolean r23 = r0[r2]
            boolean r39 = r0[r1]
            int r0 = r15.f13432t
            r40 = 0
            r8 = 2
            if (r0 == r8) goto L_0x0410
            boolean r0 = r15.f13424p
            if (r0 != 0) goto L_0x0410
            if (r55 == 0) goto L_0x0367
            q1.l r0 = r15.f13402e
            if (r0 == 0) goto L_0x0367
            q1.f r1 = r0.f13854h
            boolean r2 = r1.f13812j
            if (r2 == 0) goto L_0x0367
            q1.f r0 = r0.f13855i
            boolean r0 = r0.f13812j
            if (r0 != 0) goto L_0x0317
            goto L_0x0367
        L_0x0317:
            if (r55 == 0) goto L_0x0363
            int r0 = r1.f13809g
            r12 = r54
            r11 = r33
            r12.f(r11, r0)
            q1.l r0 = r15.f13402e
            q1.f r0 = r0.f13855i
            int r0 = r0.f13809g
            r10 = r32
            r12.f(r10, r0)
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x034d
            if (r4 == 0) goto L_0x034d
            boolean[] r0 = r15.f13406g
            r1 = 0
            boolean r0 = r0[r1]
            if (r0 == 0) goto L_0x034d
            boolean r0 = r53.i0()
            if (r0 != 0) goto L_0x034d
            p1.e r0 = r15.f13395a0
            p1.d r0 = r0.Q
            m1.i r0 = r12.q(r0)
            r3 = 8
            r12.h(r0, r10, r1, r3)
        L_0x034d:
            r43 = r4
            r47 = r5
            r48 = r6
            r52 = r13
            r32 = r14
            r49 = r27
            r50 = r30
            r51 = r31
            r30 = r10
            r31 = r11
            goto L_0x0424
        L_0x0363:
            r12 = r54
            goto L_0x0410
        L_0x0367:
            r12 = r54
            r10 = r32
            r11 = r33
            r3 = 8
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x037b
            p1.d r0 = r0.Q
            m1.i r0 = r12.q(r0)
            r7 = r0
            goto L_0x037d
        L_0x037b:
            r7 = r40
        L_0x037d:
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x038a
            p1.d r0 = r0.O
            m1.i r0 = r12.q(r0)
            r16 = r0
            goto L_0x038c
        L_0x038a:
            r16 = r40
        L_0x038c:
            boolean[] r0 = r15.f13406g
            r19 = 0
            boolean r21 = r0[r19]
            p1.e$b[] r0 = r15.Z
            r32 = r0[r19]
            p1.d r1 = r15.O
            p1.d r2 = r15.Q
            r41 = r2
            int r2 = r15.f13405f0
            r42 = r2
            int r2 = r15.f13419m0
            int[] r3 = r15.H
            r44 = r3[r19]
            float r3 = r15.f13423o0
            r20 = 1
            r0 = r0[r20]
            if (r0 != r6) goto L_0x03b1
            r45 = 1
            goto L_0x03b3
        L_0x03b1:
            r45 = 0
        L_0x03b3:
            int r0 = r15.f13444z
            r24 = r0
            int r0 = r15.A
            r25 = r0
            float r0 = r15.B
            r26 = r0
            r0 = r53
            r46 = r1
            r1 = r54
            r17 = r41
            r33 = r42
            r41 = r2
            r2 = 1
            r42 = r3
            r3 = r4
            r43 = r4
            r4 = r5
            r47 = r5
            r5 = r21
            r48 = r6
            r6 = r16
            r8 = r32
            r49 = r27
            r16 = r10
            r50 = r30
            r10 = r46
            r19 = r11
            r51 = r31
            r11 = r17
            r30 = r16
            r12 = r33
            r52 = r13
            r31 = r19
            r13 = r22
            r32 = r14
            r14 = r41
            r15 = r44
            r16 = r42
            r17 = r18
            r18 = r45
            r19 = r29
            r20 = r28
            r21 = r23
            r22 = r36
            r23 = r35
            r27 = r38
            r0.i(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            goto L_0x0424
        L_0x0410:
            r43 = r4
            r47 = r5
            r48 = r6
            r52 = r13
            r49 = r27
            r50 = r30
            r51 = r31
            r30 = r32
            r31 = r33
            r32 = r14
        L_0x0424:
            if (r55 == 0) goto L_0x048a
            r15 = r53
            q1.n r0 = r15.f13404f
            if (r0 == 0) goto L_0x047d
            q1.f r1 = r0.f13854h
            boolean r2 = r1.f13812j
            if (r2 == 0) goto L_0x047d
            q1.f r0 = r0.f13855i
            boolean r0 = r0.f13812j
            if (r0 == 0) goto L_0x047d
            int r0 = r1.f13809g
            r14 = r54
            r13 = r51
            r14.f(r13, r0)
            q1.n r0 = r15.f13404f
            q1.f r0 = r0.f13855i
            int r0 = r0.f13809g
            r12 = r50
            r14.f(r12, r0)
            q1.n r0 = r15.f13404f
            q1.f r0 = r0.f13829k
            int r0 = r0.f13809g
            r1 = r49
            r14.f(r1, r0)
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x0477
            if (r28 != 0) goto L_0x0477
            if (r47 == 0) goto L_0x0477
            boolean[] r2 = r15.f13406g
            r11 = 1
            boolean r2 = r2[r11]
            if (r2 == 0) goto L_0x0473
            p1.d r0 = r0.R
            m1.i r0 = r14.q(r0)
            r2 = 8
            r10 = 0
            r14.h(r0, r12, r10, r2)
            goto L_0x047b
        L_0x0473:
            r2 = 8
            r10 = 0
            goto L_0x047b
        L_0x0477:
            r2 = 8
            r10 = 0
            r11 = 1
        L_0x047b:
            r7 = 0
            goto L_0x0499
        L_0x047d:
            r14 = r54
            r1 = r49
            r12 = r50
            r13 = r51
            r2 = 8
            r10 = 0
            r11 = 1
            goto L_0x0498
        L_0x048a:
            r2 = 8
            r10 = 0
            r11 = 1
            r15 = r53
            r14 = r54
            r1 = r49
            r12 = r50
            r13 = r51
        L_0x0498:
            r7 = 1
        L_0x0499:
            int r0 = r15.f13434u
            r3 = 2
            if (r0 != r3) goto L_0x04a0
            r6 = 0
            goto L_0x04a1
        L_0x04a0:
            r6 = r7
        L_0x04a1:
            if (r6 == 0) goto L_0x0581
            boolean r0 = r15.f13426q
            if (r0 != 0) goto L_0x0581
            p1.e$b[] r0 = r15.Z
            r0 = r0[r11]
            r3 = r52
            if (r0 != r3) goto L_0x04b5
            boolean r0 = r15 instanceof p1.f
            if (r0 == 0) goto L_0x04b5
            r9 = 1
            goto L_0x04b6
        L_0x04b5:
            r9 = 0
        L_0x04b6:
            if (r9 == 0) goto L_0x04ba
            r34 = 0
        L_0x04ba:
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x04c6
            p1.d r0 = r0.R
            m1.i r0 = r14.q(r0)
            r7 = r0
            goto L_0x04c8
        L_0x04c6:
            r7 = r40
        L_0x04c8:
            p1.e r0 = r15.f13395a0
            if (r0 == 0) goto L_0x04d4
            p1.d r0 = r0.P
            m1.i r0 = r14.q(r0)
            r6 = r0
            goto L_0x04d6
        L_0x04d4:
            r6 = r40
        L_0x04d6:
            int r0 = r15.f13417l0
            if (r0 > 0) goto L_0x04de
            int r0 = r15.f13431s0
            if (r0 != r2) goto L_0x051e
        L_0x04de:
            p1.d r0 = r15.S
            p1.d r3 = r0.f13389f
            if (r3 == 0) goto L_0x050b
            int r0 = r53.p()
            r14.e(r1, r13, r0, r2)
            p1.d r0 = r15.S
            p1.d r0 = r0.f13389f
            m1.i r0 = r14.q(r0)
            p1.d r3 = r15.S
            int r3 = r3.f()
            r14.e(r1, r0, r3, r2)
            if (r47 == 0) goto L_0x0508
            p1.d r0 = r15.R
            m1.i r0 = r14.q(r0)
            r1 = 5
            r14.h(r7, r0, r10, r1)
        L_0x0508:
            r27 = 0
            goto L_0x0520
        L_0x050b:
            int r3 = r15.f13431s0
            if (r3 != r2) goto L_0x0517
            int r0 = r0.f()
            r14.e(r1, r13, r0, r2)
            goto L_0x051e
        L_0x0517:
            int r0 = r53.p()
            r14.e(r1, r13, r0, r2)
        L_0x051e:
            r27 = r38
        L_0x0520:
            boolean[] r0 = r15.f13406g
            boolean r5 = r0[r11]
            p1.e$b[] r0 = r15.Z
            r8 = r0[r11]
            p1.d r4 = r15.P
            p1.d r3 = r15.R
            int r1 = r15.f13407g0
            int r2 = r15.f13421n0
            int[] r10 = r15.H
            r16 = r10[r11]
            float r10 = r15.f13425p0
            r17 = 0
            r0 = r0[r17]
            r11 = r48
            if (r0 != r11) goto L_0x0541
            r18 = 1
            goto L_0x0543
        L_0x0541:
            r18 = 0
        L_0x0543:
            int r0 = r15.C
            r24 = r0
            int r0 = r15.D
            r25 = r0
            float r0 = r15.E
            r26 = r0
            r0 = r53
            r19 = r1
            r1 = r54
            r20 = r2
            r2 = 0
            r11 = r3
            r3 = r47
            r21 = r4
            r4 = r43
            r17 = r10
            r10 = r21
            r33 = r12
            r12 = r19
            r38 = r13
            r13 = r34
            r14 = r20
            r15 = r16
            r16 = r17
            r17 = r37
            r19 = r28
            r20 = r29
            r21 = r39
            r22 = r35
            r23 = r36
            r0.i(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            goto L_0x0585
        L_0x0581:
            r33 = r12
            r38 = r13
        L_0x0585:
            if (r32 == 0) goto L_0x05b2
            r6 = 8
            r7 = r53
            int r0 = r7.F
            r1 = 1
            if (r0 != r1) goto L_0x05a0
            float r5 = r7.G
            r0 = r54
            r1 = r33
            r2 = r38
            r3 = r30
            r4 = r31
            r0.k(r1, r2, r3, r4, r5, r6)
            goto L_0x05b4
        L_0x05a0:
            float r5 = r7.G
            r6 = 8
            r0 = r54
            r1 = r30
            r2 = r31
            r3 = r33
            r4 = r38
            r0.k(r1, r2, r3, r4, r5, r6)
            goto L_0x05b4
        L_0x05b2:
            r7 = r53
        L_0x05b4:
            p1.d r0 = r7.V
            boolean r0 = r0.o()
            if (r0 == 0) goto L_0x05dc
            p1.d r0 = r7.V
            p1.d r0 = r0.j()
            p1.e r0 = r0.h()
            float r1 = r7.I
            r2 = 1119092736(0x42b40000, float:90.0)
            float r1 = r1 + r2
            double r1 = (double) r1
            double r1 = java.lang.Math.toRadians(r1)
            float r1 = (float) r1
            p1.d r2 = r7.V
            int r2 = r2.f()
            r3 = r54
            r3.b(r7, r0, r1, r2)
        L_0x05dc:
            r0 = 0
            r7.f13424p = r0
            r7.f13426q = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.e.g(m1.d, boolean):void");
    }

    public boolean g0() {
        return this.f13428r;
    }

    public void g1(b bVar) {
        this.Z[1] = bVar;
    }

    public boolean h() {
        return this.f13431s0 != 8;
    }

    public boolean h0(int i10) {
        return this.Y[i10];
    }

    public void h1(int i10, int i11, int i12, float f10) {
        this.f13440x = i10;
        this.C = i11;
        if (i12 == Integer.MAX_VALUE) {
            i12 = 0;
        }
        this.D = i12;
        this.E = f10;
        if (f10 > 0.0f && f10 < 1.0f && i10 == 0) {
            this.f13440x = 2;
        }
    }

    public boolean i0() {
        d dVar = this.O;
        d dVar2 = dVar.f13389f;
        if (dVar2 != null && dVar2.f13389f == dVar) {
            return true;
        }
        d dVar3 = this.Q;
        d dVar4 = dVar3.f13389f;
        return dVar4 != null && dVar4.f13389f == dVar3;
    }

    public void i1(float f10) {
        this.D0[1] = f10;
    }

    public void j(d.b bVar, e eVar, d.b bVar2, int i10) {
        d.b bVar3;
        d.b bVar4;
        boolean z10;
        d.b bVar5 = d.b.CENTER;
        if (bVar != bVar5) {
            d.b bVar6 = d.b.CENTER_X;
            if (bVar == bVar6 && (bVar2 == (bVar4 = d.b.LEFT) || bVar2 == d.b.RIGHT)) {
                d o10 = o(bVar4);
                d o11 = eVar.o(bVar2);
                d o12 = o(d.b.RIGHT);
                o10.a(o11, 0);
                o12.a(o11, 0);
                o(bVar6).a(o11, 0);
                return;
            }
            d.b bVar7 = d.b.CENTER_Y;
            if (bVar == bVar7 && (bVar2 == (bVar3 = d.b.TOP) || bVar2 == d.b.BOTTOM)) {
                d o13 = eVar.o(bVar2);
                o(bVar3).a(o13, 0);
                o(d.b.BOTTOM).a(o13, 0);
                o(bVar7).a(o13, 0);
            } else if (bVar == bVar6 && bVar2 == bVar6) {
                d.b bVar8 = d.b.LEFT;
                o(bVar8).a(eVar.o(bVar8), 0);
                d.b bVar9 = d.b.RIGHT;
                o(bVar9).a(eVar.o(bVar9), 0);
                o(bVar6).a(eVar.o(bVar2), 0);
            } else if (bVar == bVar7 && bVar2 == bVar7) {
                d.b bVar10 = d.b.TOP;
                o(bVar10).a(eVar.o(bVar10), 0);
                d.b bVar11 = d.b.BOTTOM;
                o(bVar11).a(eVar.o(bVar11), 0);
                o(bVar7).a(eVar.o(bVar2), 0);
            } else {
                d o14 = o(bVar);
                d o15 = eVar.o(bVar2);
                if (o14.p(o15)) {
                    d.b bVar12 = d.b.BASELINE;
                    if (bVar == bVar12) {
                        d o16 = o(d.b.TOP);
                        d o17 = o(d.b.BOTTOM);
                        if (o16 != null) {
                            o16.q();
                        }
                        if (o17 != null) {
                            o17.q();
                        }
                    } else if (bVar == d.b.TOP || bVar == d.b.BOTTOM) {
                        d o18 = o(bVar12);
                        if (o18 != null) {
                            o18.q();
                        }
                        d o19 = o(bVar5);
                        if (o19.j() != o15) {
                            o19.q();
                        }
                        d g10 = o(bVar).g();
                        d o20 = o(bVar7);
                        if (o20.o()) {
                            g10.q();
                            o20.q();
                        }
                    } else if (bVar == d.b.LEFT || bVar == d.b.RIGHT) {
                        d o21 = o(bVar5);
                        if (o21.j() != o15) {
                            o21.q();
                        }
                        d g11 = o(bVar).g();
                        d o22 = o(bVar6);
                        if (o22.o()) {
                            g11.q();
                            o22.q();
                        }
                    }
                    o14.a(o15, i10);
                }
            }
        } else if (bVar2 == bVar5) {
            d.b bVar13 = d.b.LEFT;
            d o23 = o(bVar13);
            d.b bVar14 = d.b.RIGHT;
            d o24 = o(bVar14);
            d.b bVar15 = d.b.TOP;
            d o25 = o(bVar15);
            d.b bVar16 = d.b.BOTTOM;
            d o26 = o(bVar16);
            boolean z11 = true;
            if ((o23 == null || !o23.o()) && (o24 == null || !o24.o())) {
                j(bVar13, eVar, bVar13, 0);
                j(bVar14, eVar, bVar14, 0);
                z10 = true;
            } else {
                z10 = false;
            }
            if ((o25 == null || !o25.o()) && (o26 == null || !o26.o())) {
                j(bVar15, eVar, bVar15, 0);
                j(bVar16, eVar, bVar16, 0);
            } else {
                z11 = false;
            }
            if (z10 && z11) {
                o(bVar5).a(eVar.o(bVar5), 0);
            } else if (z10) {
                d.b bVar17 = d.b.CENTER_X;
                o(bVar17).a(eVar.o(bVar17), 0);
            } else if (z11) {
                d.b bVar18 = d.b.CENTER_Y;
                o(bVar18).a(eVar.o(bVar18), 0);
            }
        } else {
            d.b bVar19 = d.b.LEFT;
            if (bVar2 == bVar19 || bVar2 == d.b.RIGHT) {
                j(bVar19, eVar, bVar2, 0);
                j(d.b.RIGHT, eVar, bVar2, 0);
                o(bVar5).a(eVar.o(bVar2), 0);
                return;
            }
            d.b bVar20 = d.b.TOP;
            if (bVar2 == bVar20 || bVar2 == d.b.BOTTOM) {
                j(bVar20, eVar, bVar2, 0);
                j(d.b.BOTTOM, eVar, bVar2, 0);
                o(bVar5).a(eVar.o(bVar2), 0);
            }
        }
    }

    public boolean j0() {
        return this.K;
    }

    public void j1(int i10) {
        this.f13431s0 = i10;
    }

    public void k(d dVar, d dVar2, int i10) {
        if (dVar.h() == this) {
            j(dVar.k(), dVar2.h(), dVar2.k(), i10);
        }
    }

    public boolean k0() {
        d dVar = this.P;
        d dVar2 = dVar.f13389f;
        if (dVar2 != null && dVar2.f13389f == dVar) {
            return true;
        }
        d dVar3 = this.R;
        d dVar4 = dVar3.f13389f;
        return dVar4 != null && dVar4.f13389f == dVar3;
    }

    public void k1(int i10) {
        this.f13397b0 = i10;
        int i11 = this.f13419m0;
        if (i10 < i11) {
            this.f13397b0 = i11;
        }
    }

    public void l(e eVar, float f10, int i10) {
        d.b bVar = d.b.CENTER;
        e0(bVar, eVar, bVar, i10, 0);
        this.I = f10;
    }

    public boolean l0() {
        return this.L;
    }

    public void l1(int i10) {
        if (i10 >= 0 && i10 <= 3) {
            this.f13436v = i10;
        }
    }

    public void m(m1.d dVar) {
        dVar.q(this.O);
        dVar.q(this.P);
        dVar.q(this.Q);
        dVar.q(this.R);
        if (this.f13417l0 > 0) {
            dVar.q(this.S);
        }
    }

    public boolean m0() {
        return this.f13410i && this.f13431s0 != 8;
    }

    public void m1(int i10) {
        this.f13405f0 = i10;
    }

    public void n() {
        if (this.f13402e == null) {
            this.f13402e = new l(this);
        }
        if (this.f13404f == null) {
            this.f13404f = new n(this);
        }
    }

    public boolean n0() {
        return this.f13424p || (this.O.n() && this.Q.n());
    }

    public void n1(int i10) {
        this.f13407g0 = i10;
    }

    public d o(d.b bVar) {
        switch (a.f13446a[bVar.ordinal()]) {
            case 1:
                return this.O;
            case 2:
                return this.P;
            case 3:
                return this.Q;
            case 4:
                return this.R;
            case 5:
                return this.S;
            case 6:
                return this.V;
            case 7:
                return this.T;
            case 8:
                return this.U;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public boolean o0() {
        return this.f13426q || (this.P.n() && this.R.n());
    }

    public void o1(boolean z10, boolean z11, boolean z12, boolean z13) {
        if (this.F == -1) {
            if (z12 && !z13) {
                this.F = 0;
            } else if (!z12 && z13) {
                this.F = 1;
                if (this.f13403e0 == -1) {
                    this.G = 1.0f / this.G;
                }
            }
        }
        if (this.F == 0 && (!this.P.o() || !this.R.o())) {
            this.F = 1;
        } else if (this.F == 1 && (!this.O.o() || !this.Q.o())) {
            this.F = 0;
        }
        if (this.F == -1 && (!this.P.o() || !this.R.o() || !this.O.o() || !this.Q.o())) {
            if (this.P.o() && this.R.o()) {
                this.F = 0;
            } else if (this.O.o() && this.Q.o()) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
        if (this.F == -1) {
            int i10 = this.f13444z;
            if (i10 > 0 && this.C == 0) {
                this.F = 0;
            } else if (i10 == 0 && this.C > 0) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
    }

    public int p() {
        return this.f13417l0;
    }

    public boolean p0() {
        return this.f13430s;
    }

    public void p1(boolean z10, boolean z11) {
        int i10;
        int i11;
        boolean k10 = z10 & this.f13402e.k();
        boolean k11 = z11 & this.f13404f.k();
        l lVar = this.f13402e;
        int i12 = lVar.f13854h.f13809g;
        n nVar = this.f13404f;
        int i13 = nVar.f13854h.f13809g;
        int i14 = lVar.f13855i.f13809g;
        int i15 = nVar.f13855i.f13809g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i12 = 0;
            i15 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (k10) {
            this.f13405f0 = i12;
        }
        if (k11) {
            this.f13407g0 = i13;
        }
        if (this.f13431s0 == 8) {
            this.f13397b0 = 0;
            this.f13399c0 = 0;
            return;
        }
        if (k10) {
            if (this.Z[0] == b.FIXED && i17 < (i11 = this.f13397b0)) {
                i17 = i11;
            }
            this.f13397b0 = i17;
            int i19 = this.f13419m0;
            if (i17 < i19) {
                this.f13397b0 = i19;
            }
        }
        if (k11) {
            if (this.Z[1] == b.FIXED && i18 < (i10 = this.f13399c0)) {
                i18 = i10;
            }
            this.f13399c0 = i18;
            int i20 = this.f13421n0;
            if (i18 < i20) {
                this.f13399c0 = i20;
            }
        }
    }

    public float q(int i10) {
        if (i10 == 0) {
            return this.f13423o0;
        }
        if (i10 == 1) {
            return this.f13425p0;
        }
        return -1.0f;
    }

    public void q0() {
        this.f13428r = true;
    }

    public void q1(m1.d dVar, boolean z10) {
        n nVar;
        l lVar;
        int y10 = dVar.y(this.O);
        int y11 = dVar.y(this.P);
        int y12 = dVar.y(this.Q);
        int y13 = dVar.y(this.R);
        if (z10 && (lVar = this.f13402e) != null) {
            f fVar = lVar.f13854h;
            if (fVar.f13812j) {
                f fVar2 = lVar.f13855i;
                if (fVar2.f13812j) {
                    y10 = fVar.f13809g;
                    y12 = fVar2.f13809g;
                }
            }
        }
        if (z10 && (nVar = this.f13404f) != null) {
            f fVar3 = nVar.f13854h;
            if (fVar3.f13812j) {
                f fVar4 = nVar.f13855i;
                if (fVar4.f13812j) {
                    y11 = fVar3.f13809g;
                    y13 = fVar4.f13809g;
                }
            }
        }
        int i10 = y13 - y11;
        if (y12 - y10 < 0 || i10 < 0 || y10 == Integer.MIN_VALUE || y10 == Integer.MAX_VALUE || y11 == Integer.MIN_VALUE || y11 == Integer.MAX_VALUE || y12 == Integer.MIN_VALUE || y12 == Integer.MAX_VALUE || y13 == Integer.MIN_VALUE || y13 == Integer.MAX_VALUE) {
            y13 = 0;
            y10 = 0;
            y11 = 0;
            y12 = 0;
        }
        J0(y10, y11, y12, y13);
    }

    public int r() {
        return Y() + this.f13399c0;
    }

    public void r0() {
        this.f13430s = true;
    }

    public Object s() {
        return this.f13427q0;
    }

    public boolean s0() {
        b[] bVarArr = this.Z;
        b bVar = bVarArr[0];
        b bVar2 = b.MATCH_CONSTRAINT;
        return bVar == bVar2 && bVarArr[1] == bVar2;
    }

    public String t() {
        return this.f13435u0;
    }

    public void t0() {
        this.O.q();
        this.P.q();
        this.Q.q();
        this.R.q();
        this.S.q();
        this.T.q();
        this.U.q();
        this.V.q();
        this.f13395a0 = null;
        this.I = 0.0f;
        this.f13397b0 = 0;
        this.f13399c0 = 0;
        this.f13401d0 = 0.0f;
        this.f13403e0 = -1;
        this.f13405f0 = 0;
        this.f13407g0 = 0;
        this.f13413j0 = 0;
        this.f13415k0 = 0;
        this.f13417l0 = 0;
        this.f13419m0 = 0;
        this.f13421n0 = 0;
        float f10 = K0;
        this.f13423o0 = f10;
        this.f13425p0 = f10;
        b[] bVarArr = this.Z;
        b bVar = b.FIXED;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f13427q0 = null;
        this.f13429r0 = 0;
        this.f13431s0 = 0;
        this.f13437v0 = null;
        this.f13439w0 = false;
        this.f13441x0 = false;
        this.f13445z0 = 0;
        this.A0 = 0;
        this.B0 = false;
        this.C0 = false;
        float[] fArr = this.D0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f13432t = -1;
        this.f13434u = -1;
        int[] iArr = this.H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f13438w = 0;
        this.f13440x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.f13444z = 0;
        this.C = 0;
        this.f13408h = false;
        this.F = -1;
        this.G = 1.0f;
        this.f13443y0 = false;
        boolean[] zArr = this.f13406g;
        zArr[0] = true;
        zArr[1] = true;
        this.L = false;
        boolean[] zArr2 = this.Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f13410i = true;
        int[] iArr2 = this.f13442y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f13416l = -1;
        this.f13418m = -1;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f13437v0 != null) {
            str = "type: " + this.f13437v0 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        } else {
            str = str2;
        }
        sb2.append(str);
        if (this.f13435u0 != null) {
            str2 = "id: " + this.f13435u0 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX;
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f13405f0);
        sb2.append(", ");
        sb2.append(this.f13407g0);
        sb2.append(") - (");
        sb2.append(this.f13397b0);
        sb2.append(" x ");
        sb2.append(this.f13399c0);
        sb2.append(")");
        return sb2.toString();
    }

    public b u(int i10) {
        if (i10 == 0) {
            return A();
        }
        if (i10 == 1) {
            return T();
        }
        return null;
    }

    public void u0() {
        e K2 = K();
        if (K2 == null || !(K2 instanceof f) || !((f) K()).M1()) {
            int size = this.X.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.X.get(i10).q();
            }
        }
    }

    public float v() {
        return this.f13401d0;
    }

    public void v0() {
        this.f13424p = false;
        this.f13426q = false;
        this.f13428r = false;
        this.f13430s = false;
        int size = this.X.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.X.get(i10).r();
        }
    }

    public int w() {
        return this.f13403e0;
    }

    public void w0(m1.c cVar) {
        this.O.s(cVar);
        this.P.s(cVar);
        this.Q.s(cVar);
        this.R.s(cVar);
        this.S.s(cVar);
        this.V.s(cVar);
        this.T.s(cVar);
        this.U.s(cVar);
    }

    public int x() {
        if (this.f13431s0 == 8) {
            return 0;
        }
        return this.f13399c0;
    }

    public float y() {
        return this.f13423o0;
    }

    public int z() {
        return this.f13445z0;
    }
}
