package im;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class n extends i.d<n> {

    /* renamed from: v  reason: collision with root package name */
    private static final n f42168v;

    /* renamed from: w  reason: collision with root package name */
    public static s<n> f42169w = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42170c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42171d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42172e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f42173f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f42174g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public q f42175h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f42176i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public List<s> f42177j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public q f42178k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f42179l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public List<q> f42180m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public List<Integer> f42181n;

    /* renamed from: o  reason: collision with root package name */
    private int f42182o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public u f42183p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f42184q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public int f42185r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public List<Integer> f42186s;

    /* renamed from: t  reason: collision with root package name */
    private byte f42187t;

    /* renamed from: u  reason: collision with root package name */
    private int f42188u;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<n> {
        a() {
        }

        /* renamed from: m */
        public n c(e eVar, g gVar) throws k {
            return new n(eVar, gVar);
        }
    }

    public static final class b extends i.c<n, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42189d;

        /* renamed from: e  reason: collision with root package name */
        private int f42190e = 518;

        /* renamed from: f  reason: collision with root package name */
        private int f42191f = 2054;

        /* renamed from: g  reason: collision with root package name */
        private int f42192g;

        /* renamed from: h  reason: collision with root package name */
        private q f42193h = q.S();

        /* renamed from: i  reason: collision with root package name */
        private int f42194i;

        /* renamed from: j  reason: collision with root package name */
        private List<s> f42195j = Collections.emptyList();

        /* renamed from: k  reason: collision with root package name */
        private q f42196k = q.S();

        /* renamed from: l  reason: collision with root package name */
        private int f42197l;

        /* renamed from: m  reason: collision with root package name */
        private List<q> f42198m = Collections.emptyList();

        /* renamed from: n  reason: collision with root package name */
        private List<Integer> f42199n = Collections.emptyList();

        /* renamed from: o  reason: collision with root package name */
        private u f42200o = u.D();

        /* renamed from: p  reason: collision with root package name */
        private int f42201p;

        /* renamed from: q  reason: collision with root package name */
        private int f42202q;

        /* renamed from: r  reason: collision with root package name */
        private List<Integer> f42203r = Collections.emptyList();

        private b() {
            w();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
            if ((this.f42189d & 512) != 512) {
                this.f42199n = new ArrayList(this.f42199n);
                this.f42189d |= 512;
            }
        }

        private void t() {
            if ((this.f42189d & 256) != 256) {
                this.f42198m = new ArrayList(this.f42198m);
                this.f42189d |= 256;
            }
        }

        private void u() {
            if ((this.f42189d & 32) != 32) {
                this.f42195j = new ArrayList(this.f42195j);
                this.f42189d |= 32;
            }
        }

        private void v() {
            if ((this.f42189d & 8192) != 8192) {
                this.f42203r = new ArrayList(this.f42203r);
                this.f42189d |= 8192;
            }
        }

        private void w() {
        }

        public b A(q qVar) {
            if ((this.f42189d & 8) != 8 || this.f42193h == q.S()) {
                this.f42193h = qVar;
            } else {
                this.f42193h = q.t0(this.f42193h).h(qVar).p();
            }
            this.f42189d |= 8;
            return this;
        }

        public b B(u uVar) {
            if ((this.f42189d & 1024) != 1024 || this.f42200o == u.D()) {
                this.f42200o = uVar;
            } else {
                this.f42200o = u.T(this.f42200o).h(uVar).p();
            }
            this.f42189d |= 1024;
            return this;
        }

        public b C(int i10) {
            this.f42189d |= 1;
            this.f42190e = i10;
            return this;
        }

        public b D(int i10) {
            this.f42189d |= 2048;
            this.f42201p = i10;
            return this;
        }

        public b E(int i10) {
            this.f42189d |= 4;
            this.f42192g = i10;
            return this;
        }

        public b F(int i10) {
            this.f42189d |= 2;
            this.f42191f = i10;
            return this;
        }

        public b G(int i10) {
            this.f42189d |= 128;
            this.f42197l = i10;
            return this;
        }

        public b H(int i10) {
            this.f42189d |= 16;
            this.f42194i = i10;
            return this;
        }

        public b I(int i10) {
            this.f42189d |= 4096;
            this.f42202q = i10;
            return this;
        }

        /* renamed from: o */
        public n build() {
            n p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public n p() {
            n nVar = new n((i.c) this);
            int i10 = this.f42189d;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            int unused = nVar.f42172e = this.f42190e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            int unused2 = nVar.f42173f = this.f42191f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            int unused3 = nVar.f42174g = this.f42192g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            q unused4 = nVar.f42175h = this.f42193h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            int unused5 = nVar.f42176i = this.f42194i;
            if ((this.f42189d & 32) == 32) {
                this.f42195j = Collections.unmodifiableList(this.f42195j);
                this.f42189d &= -33;
            }
            List unused6 = nVar.f42177j = this.f42195j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            q unused7 = nVar.f42178k = this.f42196k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            int unused8 = nVar.f42179l = this.f42197l;
            if ((this.f42189d & 256) == 256) {
                this.f42198m = Collections.unmodifiableList(this.f42198m);
                this.f42189d &= -257;
            }
            List unused9 = nVar.f42180m = this.f42198m;
            if ((this.f42189d & 512) == 512) {
                this.f42199n = Collections.unmodifiableList(this.f42199n);
                this.f42189d &= -513;
            }
            List unused10 = nVar.f42181n = this.f42199n;
            if ((i10 & 1024) == 1024) {
                i11 |= 128;
            }
            u unused11 = nVar.f42183p = this.f42200o;
            if ((i10 & 2048) == 2048) {
                i11 |= 256;
            }
            int unused12 = nVar.f42184q = this.f42201p;
            if ((i10 & 4096) == 4096) {
                i11 |= 512;
            }
            int unused13 = nVar.f42185r = this.f42202q;
            if ((this.f42189d & 8192) == 8192) {
                this.f42203r = Collections.unmodifiableList(this.f42203r);
                this.f42189d &= -8193;
            }
            List unused14 = nVar.f42186s = this.f42203r;
            int unused15 = nVar.f42171d = i11;
            return nVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        /* renamed from: x */
        public b h(n nVar) {
            if (nVar == n.T()) {
                return this;
            }
            if (nVar.j0()) {
                C(nVar.V());
            }
            if (nVar.m0()) {
                F(nVar.Y());
            }
            if (nVar.l0()) {
                E(nVar.X());
            }
            if (nVar.p0()) {
                A(nVar.b0());
            }
            if (nVar.q0()) {
                H(nVar.c0());
            }
            if (!nVar.f42177j.isEmpty()) {
                if (this.f42195j.isEmpty()) {
                    this.f42195j = nVar.f42177j;
                    this.f42189d &= -33;
                } else {
                    u();
                    this.f42195j.addAll(nVar.f42177j);
                }
            }
            if (nVar.n0()) {
                z(nVar.Z());
            }
            if (nVar.o0()) {
                G(nVar.a0());
            }
            if (!nVar.f42180m.isEmpty()) {
                if (this.f42198m.isEmpty()) {
                    this.f42198m = nVar.f42180m;
                    this.f42189d &= -257;
                } else {
                    t();
                    this.f42198m.addAll(nVar.f42180m);
                }
            }
            if (!nVar.f42181n.isEmpty()) {
                if (this.f42199n.isEmpty()) {
                    this.f42199n = nVar.f42181n;
                    this.f42189d &= -513;
                } else {
                    s();
                    this.f42199n.addAll(nVar.f42181n);
                }
            }
            if (nVar.s0()) {
                B(nVar.e0());
            }
            if (nVar.k0()) {
                D(nVar.W());
            }
            if (nVar.r0()) {
                I(nVar.d0());
            }
            if (!nVar.f42186s.isEmpty()) {
                if (this.f42203r.isEmpty()) {
                    this.f42203r = nVar.f42186s;
                    this.f42189d &= -8193;
                } else {
                    v();
                    this.f42203r.addAll(nVar.f42186s);
                }
            }
            m(nVar);
            i(f().c(nVar.f42170c));
            return this;
        }

        /* renamed from: y */
        public b g(e eVar, g gVar) throws IOException {
            n nVar;
            n nVar2 = null;
            try {
                n c10 = n.f42169w.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                nVar = (n) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                nVar2 = nVar;
            }
            if (nVar2 != null) {
                h(nVar2);
            }
            throw th;
        }

        public b z(q qVar) {
            if ((this.f42189d & 64) != 64 || this.f42196k == q.S()) {
                this.f42196k = qVar;
            } else {
                this.f42196k = q.t0(this.f42196k).h(qVar).p();
            }
            this.f42189d |= 64;
            return this;
        }
    }

    static {
        n nVar = new n(true);
        f42168v = nVar;
        nVar.t0();
    }

    public static n T() {
        return f42168v;
    }

    private void t0() {
        this.f42172e = 518;
        this.f42173f = 2054;
        this.f42174g = 0;
        this.f42175h = q.S();
        this.f42176i = 0;
        this.f42177j = Collections.emptyList();
        this.f42178k = q.S();
        this.f42179l = 0;
        this.f42180m = Collections.emptyList();
        this.f42181n = Collections.emptyList();
        this.f42183p = u.D();
        this.f42184q = 0;
        this.f42185r = 0;
        this.f42186s = Collections.emptyList();
    }

    public static b u0() {
        return b.r();
    }

    public static b v0(n nVar) {
        return u0().h(nVar);
    }

    public q P(int i10) {
        return this.f42180m.get(i10);
    }

    public int Q() {
        return this.f42180m.size();
    }

    public List<Integer> R() {
        return this.f42181n;
    }

    public List<q> S() {
        return this.f42180m;
    }

    /* renamed from: U */
    public n getDefaultInstanceForType() {
        return f42168v;
    }

    public int V() {
        return this.f42172e;
    }

    public int W() {
        return this.f42184q;
    }

    public int X() {
        return this.f42174g;
    }

    public int Y() {
        return this.f42173f;
    }

    public q Z() {
        return this.f42178k;
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42171d & 2) == 2) {
            fVar.a0(1, this.f42173f);
        }
        if ((this.f42171d & 4) == 4) {
            fVar.a0(2, this.f42174g);
        }
        if ((this.f42171d & 8) == 8) {
            fVar.d0(3, this.f42175h);
        }
        for (int i10 = 0; i10 < this.f42177j.size(); i10++) {
            fVar.d0(4, this.f42177j.get(i10));
        }
        if ((this.f42171d & 32) == 32) {
            fVar.d0(5, this.f42178k);
        }
        if ((this.f42171d & 128) == 128) {
            fVar.d0(6, this.f42183p);
        }
        if ((this.f42171d & 256) == 256) {
            fVar.a0(7, this.f42184q);
        }
        if ((this.f42171d & 512) == 512) {
            fVar.a0(8, this.f42185r);
        }
        if ((this.f42171d & 16) == 16) {
            fVar.a0(9, this.f42176i);
        }
        if ((this.f42171d & 64) == 64) {
            fVar.a0(10, this.f42179l);
        }
        if ((this.f42171d & 1) == 1) {
            fVar.a0(11, this.f42172e);
        }
        for (int i11 = 0; i11 < this.f42180m.size(); i11++) {
            fVar.d0(12, this.f42180m.get(i11));
        }
        if (R().size() > 0) {
            fVar.o0(106);
            fVar.o0(this.f42182o);
        }
        for (int i12 = 0; i12 < this.f42181n.size(); i12++) {
            fVar.b0(this.f42181n.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f42186s.size(); i13++) {
            fVar.a0(31, this.f42186s.get(i13).intValue());
        }
        t10.a(19000, fVar);
        fVar.i0(this.f42170c);
    }

    public int a0() {
        return this.f42179l;
    }

    public q b0() {
        return this.f42175h;
    }

    public int c0() {
        return this.f42176i;
    }

    public int d0() {
        return this.f42185r;
    }

    public u e0() {
        return this.f42183p;
    }

    public s f0(int i10) {
        return this.f42177j.get(i10);
    }

    public int g0() {
        return this.f42177j.size();
    }

    public s<n> getParserForType() {
        return f42169w;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42188u;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42171d & 2) == 2) {
            i10 = f.o(1, this.f42173f) + 0;
        } else {
            i10 = 0;
        }
        if ((this.f42171d & 4) == 4) {
            i10 += f.o(2, this.f42174g);
        }
        if ((this.f42171d & 8) == 8) {
            i10 += f.s(3, this.f42175h);
        }
        for (int i12 = 0; i12 < this.f42177j.size(); i12++) {
            i10 += f.s(4, this.f42177j.get(i12));
        }
        if ((this.f42171d & 32) == 32) {
            i10 += f.s(5, this.f42178k);
        }
        if ((this.f42171d & 128) == 128) {
            i10 += f.s(6, this.f42183p);
        }
        if ((this.f42171d & 256) == 256) {
            i10 += f.o(7, this.f42184q);
        }
        if ((this.f42171d & 512) == 512) {
            i10 += f.o(8, this.f42185r);
        }
        if ((this.f42171d & 16) == 16) {
            i10 += f.o(9, this.f42176i);
        }
        if ((this.f42171d & 64) == 64) {
            i10 += f.o(10, this.f42179l);
        }
        if ((this.f42171d & 1) == 1) {
            i10 += f.o(11, this.f42172e);
        }
        for (int i13 = 0; i13 < this.f42180m.size(); i13++) {
            i10 += f.s(12, this.f42180m.get(i13));
        }
        int i14 = 0;
        for (int i15 = 0; i15 < this.f42181n.size(); i15++) {
            i14 += f.p(this.f42181n.get(i15).intValue());
        }
        int i16 = i10 + i14;
        if (!R().isEmpty()) {
            i16 = i16 + 1 + f.p(i14);
        }
        this.f42182o = i14;
        int i17 = 0;
        for (int i18 = 0; i18 < this.f42186s.size(); i18++) {
            i17 += f.p(this.f42186s.get(i18).intValue());
        }
        int size = i16 + i17 + (i0().size() * 2) + o() + this.f42170c.size();
        this.f42188u = size;
        return size;
    }

    public List<s> h0() {
        return this.f42177j;
    }

    public List<Integer> i0() {
        return this.f42186s;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42187t;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!l0()) {
            this.f42187t = 0;
            return false;
        } else if (!p0() || b0().isInitialized()) {
            for (int i10 = 0; i10 < g0(); i10++) {
                if (!f0(i10).isInitialized()) {
                    this.f42187t = 0;
                    return false;
                }
            }
            if (!n0() || Z().isInitialized()) {
                for (int i11 = 0; i11 < Q(); i11++) {
                    if (!P(i11).isInitialized()) {
                        this.f42187t = 0;
                        return false;
                    }
                }
                if (s0() && !e0().isInitialized()) {
                    this.f42187t = 0;
                    return false;
                } else if (!n()) {
                    this.f42187t = 0;
                    return false;
                } else {
                    this.f42187t = 1;
                    return true;
                }
            } else {
                this.f42187t = 0;
                return false;
            }
        } else {
            this.f42187t = 0;
            return false;
        }
    }

    public boolean j0() {
        return (this.f42171d & 1) == 1;
    }

    public boolean k0() {
        return (this.f42171d & 256) == 256;
    }

    public boolean l0() {
        return (this.f42171d & 4) == 4;
    }

    public boolean m0() {
        return (this.f42171d & 2) == 2;
    }

    public boolean n0() {
        return (this.f42171d & 32) == 32;
    }

    public boolean o0() {
        return (this.f42171d & 64) == 64;
    }

    public boolean p0() {
        return (this.f42171d & 8) == 8;
    }

    public boolean q0() {
        return (this.f42171d & 16) == 16;
    }

    public boolean r0() {
        return (this.f42171d & 512) == 512;
    }

    public boolean s0() {
        return (this.f42171d & 128) == 128;
    }

    /* renamed from: w0 */
    public b newBuilderForType() {
        return u0();
    }

    /* renamed from: x0 */
    public b toBuilder() {
        return v0(this);
    }

    private n(i.c<n, ?> cVar) {
        super(cVar);
        this.f42182o = -1;
        this.f42187t = -1;
        this.f42188u = -1;
        this.f42170c = cVar.f();
    }

    private n(boolean z10) {
        this.f42182o = -1;
        this.f42187t = -1;
        this.f42188u = -1;
        this.f42170c = d.f42670a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: im.q$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: im.q$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: im.u$b} */
    /* JADX WARNING: type inference failed for: r10v0 */
    /* JADX WARNING: type inference failed for: r10v25 */
    /* JADX WARNING: type inference failed for: r10v26 */
    /* JADX WARNING: type inference failed for: r10v27 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private n(kotlin.reflect.jvm.internal.impl.protobuf.e r13, kotlin.reflect.jvm.internal.impl.protobuf.g r14) throws kotlin.reflect.jvm.internal.impl.protobuf.k {
        /*
            r12 = this;
            r12.<init>()
            r0 = -1
            r12.f42182o = r0
            r12.f42187t = r0
            r12.f42188u = r0
            r12.t0()
            kotlin.reflect.jvm.internal.impl.protobuf.d$b r0 = kotlin.reflect.jvm.internal.impl.protobuf.d.q()
            r1 = 1
            kotlin.reflect.jvm.internal.impl.protobuf.f r2 = kotlin.reflect.jvm.internal.impl.protobuf.f.J(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0018:
            r5 = 256(0x100, float:3.59E-43)
            r6 = 8192(0x2000, float:1.14794E-41)
            r7 = 32
            r8 = 512(0x200, float:7.175E-43)
            if (r3 != 0) goto L_0x023d
            int r9 = r13.K()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r10 = 0
            switch(r9) {
                case 0: goto L_0x01da;
                case 8: goto L_0x01cc;
                case 16: goto L_0x01be;
                case 26: goto L_0x0195;
                case 34: goto L_0x017b;
                case 42: goto L_0x0154;
                case 50: goto L_0x012b;
                case 56: goto L_0x011e;
                case 64: goto L_0x0111;
                case 72: goto L_0x0103;
                case 80: goto L_0x00f5;
                case 88: goto L_0x00e8;
                case 98: goto L_0x00ce;
                case 104: goto L_0x00b2;
                case 106: goto L_0x007e;
                case 248: goto L_0x0063;
                case 250: goto L_0x0030;
                default: goto L_0x002a;
            }     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
        L_0x002a:
            boolean r5 = r12.k(r13, r2, r14, r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x01dd
        L_0x0030:
            int r9 = r13.A()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.j(r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r10 = r4 & 8192(0x2000, float:1.14794E-41)
            if (r10 == r6) goto L_0x004b
            int r10 = r13.e()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            if (r10 <= 0) goto L_0x004b
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r10.<init>()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42186s = r10     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r4 = r4 | 8192(0x2000, float:1.14794E-41)
        L_0x004b:
            int r10 = r13.e()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            if (r10 <= 0) goto L_0x005f
            java.util.List<java.lang.Integer> r10 = r12.f42186s     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r11 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r10.add(r11)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x004b
        L_0x005f:
            r13.i(r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x0063:
            r9 = r4 & 8192(0x2000, float:1.14794E-41)
            if (r9 == r6) goto L_0x0070
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.<init>()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42186s = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r4 = r4 | 8192(0x2000, float:1.14794E-41)
        L_0x0070:
            java.util.List<java.lang.Integer> r9 = r12.f42186s     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r10 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.add(r10)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x007e:
            int r9 = r13.A()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.j(r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r10 = r4 & 512(0x200, float:7.175E-43)
            if (r10 == r8) goto L_0x0099
            int r10 = r13.e()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            if (r10 <= 0) goto L_0x0099
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r10.<init>()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42181n = r10     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r4 = r4 | 512(0x200, float:7.175E-43)
        L_0x0099:
            int r10 = r13.e()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            if (r10 <= 0) goto L_0x00ad
            java.util.List<java.lang.Integer> r10 = r12.f42181n     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r11 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r10.add(r11)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0099
        L_0x00ad:
            r13.i(r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x00b2:
            r9 = r4 & 512(0x200, float:7.175E-43)
            if (r9 == r8) goto L_0x00bf
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.<init>()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42181n = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r4 = r4 | 512(0x200, float:7.175E-43)
        L_0x00bf:
            java.util.List<java.lang.Integer> r9 = r12.f42181n     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r10 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.add(r10)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x00ce:
            r9 = r4 & 256(0x100, float:3.59E-43)
            if (r9 == r5) goto L_0x00db
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.<init>()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42180m = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r4 = r4 | 256(0x100, float:3.59E-43)
        L_0x00db:
            java.util.List<im.q> r9 = r12.f42180m     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.q> r10 = im.q.f42234v     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            kotlin.reflect.jvm.internal.impl.protobuf.q r10 = r13.u(r10, r14)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.add(r10)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x00e8:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | r1
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42172e = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x00f5:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | 64
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42179l = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x0103:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | 16
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42176i = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x0111:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | r8
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42185r = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x011e:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | r5
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42184q = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x012b:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r11 = 128(0x80, float:1.794E-43)
            r9 = r9 & r11
            if (r9 != r11) goto L_0x0138
            im.u r9 = r12.f42183p     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.u$b r10 = r9.toBuilder()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
        L_0x0138:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.u> r9 = im.u.f42338n     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            kotlin.reflect.jvm.internal.impl.protobuf.q r9 = r13.u(r9, r14)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.u r9 = (im.u) r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42183p = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            if (r10 == 0) goto L_0x014d
            r10.h(r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.u r9 = r10.p()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42183p = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
        L_0x014d:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | r11
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x0154:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 & r7
            if (r9 != r7) goto L_0x015f
            im.q r9 = r12.f42178k     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.q$c r10 = r9.toBuilder()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
        L_0x015f:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.q> r9 = im.q.f42234v     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            kotlin.reflect.jvm.internal.impl.protobuf.q r9 = r13.u(r9, r14)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.q r9 = (im.q) r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42178k = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            if (r10 == 0) goto L_0x0174
            r10.h(r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.q r9 = r10.p()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42178k = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
        L_0x0174:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | r7
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x017b:
            r9 = r4 & 32
            if (r9 == r7) goto L_0x0188
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.<init>()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42177j = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r4 = r4 | 32
        L_0x0188:
            java.util.List<im.s> r9 = r12.f42177j     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.s> r10 = im.s.f42307o     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            kotlin.reflect.jvm.internal.impl.protobuf.q r10 = r13.u(r10, r14)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9.add(r10)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x0195:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r11 = 8
            r9 = r9 & r11
            if (r9 != r11) goto L_0x01a2
            im.q r9 = r12.f42175h     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.q$c r10 = r9.toBuilder()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
        L_0x01a2:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.q> r9 = im.q.f42234v     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            kotlin.reflect.jvm.internal.impl.protobuf.q r9 = r13.u(r9, r14)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.q r9 = (im.q) r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42175h = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            if (r10 == 0) goto L_0x01b7
            r10.h(r9)     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            im.q r9 = r10.p()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42175h = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
        L_0x01b7:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | r11
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x01be:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | 4
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42174g = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x01cc:
            int r9 = r12.f42171d     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r9 = r9 | 2
            r12.f42171d = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            int r9 = r13.s()     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            r12.f42173f = r9     // Catch:{ k -> 0x01f1, IOException -> 0x01e2 }
            goto L_0x0018
        L_0x01da:
            r3 = 1
            goto L_0x0018
        L_0x01dd:
            if (r5 != 0) goto L_0x0018
            goto L_0x01da
        L_0x01e0:
            r13 = move-exception
            goto L_0x01f7
        L_0x01e2:
            r13 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r14 = new kotlin.reflect.jvm.internal.impl.protobuf.k     // Catch:{ all -> 0x01e0 }
            java.lang.String r13 = r13.getMessage()     // Catch:{ all -> 0x01e0 }
            r14.<init>(r13)     // Catch:{ all -> 0x01e0 }
            kotlin.reflect.jvm.internal.impl.protobuf.k r13 = r14.i(r12)     // Catch:{ all -> 0x01e0 }
            throw r13     // Catch:{ all -> 0x01e0 }
        L_0x01f1:
            r13 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r13 = r13.i(r12)     // Catch:{ all -> 0x01e0 }
            throw r13     // Catch:{ all -> 0x01e0 }
        L_0x01f7:
            r14 = r4 & 32
            if (r14 != r7) goto L_0x0203
            java.util.List<im.s> r14 = r12.f42177j
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r12.f42177j = r14
        L_0x0203:
            r14 = r4 & 256(0x100, float:3.59E-43)
            if (r14 != r5) goto L_0x020f
            java.util.List<im.q> r14 = r12.f42180m
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r12.f42180m = r14
        L_0x020f:
            r14 = r4 & 512(0x200, float:7.175E-43)
            if (r14 != r8) goto L_0x021b
            java.util.List<java.lang.Integer> r14 = r12.f42181n
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r12.f42181n = r14
        L_0x021b:
            r14 = r4 & 8192(0x2000, float:1.14794E-41)
            if (r14 != r6) goto L_0x0227
            java.util.List<java.lang.Integer> r14 = r12.f42186s
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r12.f42186s = r14
        L_0x0227:
            r2.I()     // Catch:{ IOException -> 0x022a, all -> 0x0231 }
        L_0x022a:
            kotlin.reflect.jvm.internal.impl.protobuf.d r14 = r0.m()
            r12.f42170c = r14
            goto L_0x0239
        L_0x0231:
            r13 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r14 = r0.m()
            r12.f42170c = r14
            throw r13
        L_0x0239:
            r12.h()
            throw r13
        L_0x023d:
            r13 = r4 & 32
            if (r13 != r7) goto L_0x0249
            java.util.List<im.s> r13 = r12.f42177j
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r12.f42177j = r13
        L_0x0249:
            r13 = r4 & 256(0x100, float:3.59E-43)
            if (r13 != r5) goto L_0x0255
            java.util.List<im.q> r13 = r12.f42180m
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r12.f42180m = r13
        L_0x0255:
            r13 = r4 & 512(0x200, float:7.175E-43)
            if (r13 != r8) goto L_0x0261
            java.util.List<java.lang.Integer> r13 = r12.f42181n
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r12.f42181n = r13
        L_0x0261:
            r13 = r4 & 8192(0x2000, float:1.14794E-41)
            if (r13 != r6) goto L_0x026d
            java.util.List<java.lang.Integer> r13 = r12.f42186s
            java.util.List r13 = java.util.Collections.unmodifiableList(r13)
            r12.f42186s = r13
        L_0x026d:
            r2.I()     // Catch:{ IOException -> 0x0270, all -> 0x0277 }
        L_0x0270:
            kotlin.reflect.jvm.internal.impl.protobuf.d r13 = r0.m()
            r12.f42170c = r13
            goto L_0x027f
        L_0x0277:
            r13 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r14 = r0.m()
            r12.f42170c = r14
            throw r13
        L_0x027f:
            r12.h()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: im.n.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.g):void");
    }
}
