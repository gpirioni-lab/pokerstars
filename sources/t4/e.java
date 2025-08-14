package t4;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Locale;
import l4.k;
import r4.j;
import r4.l;
import s4.c;
import s4.h;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final List<c> f15050a;

    /* renamed from: b  reason: collision with root package name */
    private final k f15051b;

    /* renamed from: c  reason: collision with root package name */
    private final String f15052c;

    /* renamed from: d  reason: collision with root package name */
    private final long f15053d;

    /* renamed from: e  reason: collision with root package name */
    private final a f15054e;

    /* renamed from: f  reason: collision with root package name */
    private final long f15055f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private final String f15056g;

    /* renamed from: h  reason: collision with root package name */
    private final List<h> f15057h;

    /* renamed from: i  reason: collision with root package name */
    private final l f15058i;

    /* renamed from: j  reason: collision with root package name */
    private final int f15059j;

    /* renamed from: k  reason: collision with root package name */
    private final int f15060k;

    /* renamed from: l  reason: collision with root package name */
    private final int f15061l;

    /* renamed from: m  reason: collision with root package name */
    private final float f15062m;

    /* renamed from: n  reason: collision with root package name */
    private final float f15063n;

    /* renamed from: o  reason: collision with root package name */
    private final float f15064o;

    /* renamed from: p  reason: collision with root package name */
    private final float f15065p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private final j f15066q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private final r4.k f15067r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private final r4.b f15068s;

    /* renamed from: t  reason: collision with root package name */
    private final List<y4.a<Float>> f15069t;

    /* renamed from: u  reason: collision with root package name */
    private final b f15070u;

    /* renamed from: v  reason: collision with root package name */
    private final boolean f15071v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private final s4.a f15072w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private final v4.j f15073x;

    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public e(List<c> list, k kVar, String str, long j10, a aVar, long j11, @Nullable String str2, List<h> list2, l lVar, int i10, int i11, int i12, float f10, float f11, float f12, float f13, @Nullable j jVar, @Nullable r4.k kVar2, List<y4.a<Float>> list3, b bVar, @Nullable r4.b bVar2, boolean z10, @Nullable s4.a aVar2, @Nullable v4.j jVar2) {
        this.f15050a = list;
        this.f15051b = kVar;
        this.f15052c = str;
        this.f15053d = j10;
        this.f15054e = aVar;
        this.f15055f = j11;
        this.f15056g = str2;
        this.f15057h = list2;
        this.f15058i = lVar;
        this.f15059j = i10;
        this.f15060k = i11;
        this.f15061l = i12;
        this.f15062m = f10;
        this.f15063n = f11;
        this.f15064o = f12;
        this.f15065p = f13;
        this.f15066q = jVar;
        this.f15067r = kVar2;
        this.f15069t = list3;
        this.f15070u = bVar;
        this.f15068s = bVar2;
        this.f15071v = z10;
        this.f15072w = aVar2;
        this.f15073x = jVar2;
    }

    @Nullable
    public s4.a a() {
        return this.f15072w;
    }

    /* access modifiers changed from: package-private */
    public k b() {
        return this.f15051b;
    }

    @Nullable
    public v4.j c() {
        return this.f15073x;
    }

    public long d() {
        return this.f15053d;
    }

    /* access modifiers changed from: package-private */
    public List<y4.a<Float>> e() {
        return this.f15069t;
    }

    public a f() {
        return this.f15054e;
    }

    /* access modifiers changed from: package-private */
    public List<h> g() {
        return this.f15057h;
    }

    /* access modifiers changed from: package-private */
    public b h() {
        return this.f15070u;
    }

    public String i() {
        return this.f15052c;
    }

    /* access modifiers changed from: package-private */
    public long j() {
        return this.f15055f;
    }

    /* access modifiers changed from: package-private */
    public float k() {
        return this.f15065p;
    }

    /* access modifiers changed from: package-private */
    public float l() {
        return this.f15064o;
    }

    @Nullable
    public String m() {
        return this.f15056g;
    }

    /* access modifiers changed from: package-private */
    public List<c> n() {
        return this.f15050a;
    }

    /* access modifiers changed from: package-private */
    public int o() {
        return this.f15061l;
    }

    /* access modifiers changed from: package-private */
    public int p() {
        return this.f15060k;
    }

    /* access modifiers changed from: package-private */
    public int q() {
        return this.f15059j;
    }

    /* access modifiers changed from: package-private */
    public float r() {
        return this.f15063n / this.f15051b.e();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public j s() {
        return this.f15066q;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public r4.k t() {
        return this.f15067r;
    }

    public String toString() {
        return y("");
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public r4.b u() {
        return this.f15068s;
    }

    /* access modifiers changed from: package-private */
    public float v() {
        return this.f15062m;
    }

    /* access modifiers changed from: package-private */
    public l w() {
        return this.f15058i;
    }

    public boolean x() {
        return this.f15071v;
    }

    public String y(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(i());
        sb2.append("\n");
        e t10 = this.f15051b.t(j());
        if (t10 != null) {
            sb2.append("\t\tParents: ");
            sb2.append(t10.i());
            e t11 = this.f15051b.t(t10.j());
            while (t11 != null) {
                sb2.append("->");
                sb2.append(t11.i());
                t11 = this.f15051b.t(t11.j());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!g().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(g().size());
            sb2.append("\n");
        }
        if (!(q() == 0 || p() == 0)) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", new Object[]{Integer.valueOf(q()), Integer.valueOf(p()), Integer.valueOf(o())}));
        }
        if (!this.f15050a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (c next : this.f15050a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(next);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
