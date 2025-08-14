package s4;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import java.util.List;
import l4.j0;
import l4.k;
import n4.t;
import r4.d;

public class r implements c {

    /* renamed from: a  reason: collision with root package name */
    private final String f14865a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final r4.b f14866b;

    /* renamed from: c  reason: collision with root package name */
    private final List<r4.b> f14867c;

    /* renamed from: d  reason: collision with root package name */
    private final r4.a f14868d;

    /* renamed from: e  reason: collision with root package name */
    private final d f14869e;

    /* renamed from: f  reason: collision with root package name */
    private final r4.b f14870f;

    /* renamed from: g  reason: collision with root package name */
    private final b f14871g;

    /* renamed from: h  reason: collision with root package name */
    private final c f14872h;

    /* renamed from: i  reason: collision with root package name */
    private final float f14873i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f14874j;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14875a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f14876b;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        static {
            /*
                s4.r$c[] r0 = s4.r.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f14876b = r0
                r1 = 1
                s4.r$c r2 = s4.r.c.BEVEL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f14876b     // Catch:{ NoSuchFieldError -> 0x001d }
                s4.r$c r3 = s4.r.c.MITER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f14876b     // Catch:{ NoSuchFieldError -> 0x0028 }
                s4.r$c r4 = s4.r.c.ROUND     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                s4.r$b[] r3 = s4.r.b.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f14875a = r3
                s4.r$b r4 = s4.r.b.BUTT     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = f14875a     // Catch:{ NoSuchFieldError -> 0x0043 }
                s4.r$b r3 = s4.r.b.ROUND     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f14875a     // Catch:{ NoSuchFieldError -> 0x004d }
                s4.r$b r1 = s4.r.b.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: s4.r.a.<clinit>():void");
        }
    }

    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i10 = a.f14875a[ordinal()];
            if (i10 == 1) {
                return Paint.Cap.BUTT;
            }
            if (i10 != 2) {
                return Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }
    }

    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i10 = a.f14876b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public r(String str, @Nullable r4.b bVar, List<r4.b> list, r4.a aVar, d dVar, r4.b bVar2, b bVar3, c cVar, float f10, boolean z10) {
        this.f14865a = str;
        this.f14866b = bVar;
        this.f14867c = list;
        this.f14868d = aVar;
        this.f14869e = dVar;
        this.f14870f = bVar2;
        this.f14871g = bVar3;
        this.f14872h = cVar;
        this.f14873i = f10;
        this.f14874j = z10;
    }

    public n4.c a(j0 j0Var, k kVar, t4.b bVar) {
        return new t(j0Var, bVar, this);
    }

    public b b() {
        return this.f14871g;
    }

    public r4.a c() {
        return this.f14868d;
    }

    public r4.b d() {
        return this.f14866b;
    }

    public c e() {
        return this.f14872h;
    }

    public List<r4.b> f() {
        return this.f14867c;
    }

    public float g() {
        return this.f14873i;
    }

    public String h() {
        return this.f14865a;
    }

    public d i() {
        return this.f14869e;
    }

    public r4.b j() {
        return this.f14870f;
    }

    public boolean k() {
        return this.f14874j;
    }
}
