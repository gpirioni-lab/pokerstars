package im;

import java.io.IOException;
import java.io.InputStream;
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

public final class i extends i.d<i> {

    /* renamed from: v  reason: collision with root package name */
    private static final i f42100v;

    /* renamed from: w  reason: collision with root package name */
    public static s<i> f42101w = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42102c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42103d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42104e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f42105f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f42106g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public q f42107h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f42108i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public List<s> f42109j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public q f42110k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f42111l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public List<q> f42112m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public List<Integer> f42113n;

    /* renamed from: o  reason: collision with root package name */
    private int f42114o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public List<u> f42115p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public t f42116q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public List<Integer> f42117r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public e f42118s;

    /* renamed from: t  reason: collision with root package name */
    private byte f42119t;

    /* renamed from: u  reason: collision with root package name */
    private int f42120u;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<i> {
        a() {
        }

        /* renamed from: m */
        public i c(e eVar, g gVar) throws k {
            return new i(eVar, gVar);
        }
    }

    public static final class b extends i.c<i, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42121d;

        /* renamed from: e  reason: collision with root package name */
        private int f42122e = 6;

        /* renamed from: f  reason: collision with root package name */
        private int f42123f = 6;

        /* renamed from: g  reason: collision with root package name */
        private int f42124g;

        /* renamed from: h  reason: collision with root package name */
        private q f42125h = q.S();

        /* renamed from: i  reason: collision with root package name */
        private int f42126i;

        /* renamed from: j  reason: collision with root package name */
        private List<s> f42127j = Collections.emptyList();

        /* renamed from: k  reason: collision with root package name */
        private q f42128k = q.S();

        /* renamed from: l  reason: collision with root package name */
        private int f42129l;

        /* renamed from: m  reason: collision with root package name */
        private List<q> f42130m = Collections.emptyList();

        /* renamed from: n  reason: collision with root package name */
        private List<Integer> f42131n = Collections.emptyList();

        /* renamed from: o  reason: collision with root package name */
        private List<u> f42132o = Collections.emptyList();

        /* renamed from: p  reason: collision with root package name */
        private t f42133p = t.r();

        /* renamed from: q  reason: collision with root package name */
        private List<Integer> f42134q = Collections.emptyList();

        /* renamed from: r  reason: collision with root package name */
        private e f42135r = e.p();

        private b() {
            x();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
            if ((this.f42121d & 512) != 512) {
                this.f42131n = new ArrayList(this.f42131n);
                this.f42121d |= 512;
            }
        }

        private void t() {
            if ((this.f42121d & 256) != 256) {
                this.f42130m = new ArrayList(this.f42130m);
                this.f42121d |= 256;
            }
        }

        private void u() {
            if ((this.f42121d & 32) != 32) {
                this.f42127j = new ArrayList(this.f42127j);
                this.f42121d |= 32;
            }
        }

        private void v() {
            if ((this.f42121d & 1024) != 1024) {
                this.f42132o = new ArrayList(this.f42132o);
                this.f42121d |= 1024;
            }
        }

        private void w() {
            if ((this.f42121d & 4096) != 4096) {
                this.f42134q = new ArrayList(this.f42134q);
                this.f42121d |= 4096;
            }
        }

        private void x() {
        }

        /* renamed from: A */
        public b g(e eVar, g gVar) throws IOException {
            i iVar;
            i iVar2 = null;
            try {
                i c10 = i.f42101w.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                iVar = (i) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                iVar2 = iVar;
            }
            if (iVar2 != null) {
                h(iVar2);
            }
            throw th;
        }

        public b B(q qVar) {
            if ((this.f42121d & 64) != 64 || this.f42128k == q.S()) {
                this.f42128k = qVar;
            } else {
                this.f42128k = q.t0(this.f42128k).h(qVar).p();
            }
            this.f42121d |= 64;
            return this;
        }

        public b C(q qVar) {
            if ((this.f42121d & 8) != 8 || this.f42125h == q.S()) {
                this.f42125h = qVar;
            } else {
                this.f42125h = q.t0(this.f42125h).h(qVar).p();
            }
            this.f42121d |= 8;
            return this;
        }

        public b D(t tVar) {
            if ((this.f42121d & 2048) != 2048 || this.f42133p == t.r()) {
                this.f42133p = tVar;
            } else {
                this.f42133p = t.z(this.f42133p).h(tVar).l();
            }
            this.f42121d |= 2048;
            return this;
        }

        public b E(int i10) {
            this.f42121d |= 1;
            this.f42122e = i10;
            return this;
        }

        public b F(int i10) {
            this.f42121d |= 4;
            this.f42124g = i10;
            return this;
        }

        public b G(int i10) {
            this.f42121d |= 2;
            this.f42123f = i10;
            return this;
        }

        public b H(int i10) {
            this.f42121d |= 128;
            this.f42129l = i10;
            return this;
        }

        public b I(int i10) {
            this.f42121d |= 16;
            this.f42126i = i10;
            return this;
        }

        /* renamed from: o */
        public i build() {
            i p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public i p() {
            i iVar = new i((i.c) this);
            int i10 = this.f42121d;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            int unused = iVar.f42104e = this.f42122e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            int unused2 = iVar.f42105f = this.f42123f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            int unused3 = iVar.f42106g = this.f42124g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            q unused4 = iVar.f42107h = this.f42125h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            int unused5 = iVar.f42108i = this.f42126i;
            if ((this.f42121d & 32) == 32) {
                this.f42127j = Collections.unmodifiableList(this.f42127j);
                this.f42121d &= -33;
            }
            List unused6 = iVar.f42109j = this.f42127j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            q unused7 = iVar.f42110k = this.f42128k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            int unused8 = iVar.f42111l = this.f42129l;
            if ((this.f42121d & 256) == 256) {
                this.f42130m = Collections.unmodifiableList(this.f42130m);
                this.f42121d &= -257;
            }
            List unused9 = iVar.f42112m = this.f42130m;
            if ((this.f42121d & 512) == 512) {
                this.f42131n = Collections.unmodifiableList(this.f42131n);
                this.f42121d &= -513;
            }
            List unused10 = iVar.f42113n = this.f42131n;
            if ((this.f42121d & 1024) == 1024) {
                this.f42132o = Collections.unmodifiableList(this.f42132o);
                this.f42121d &= -1025;
            }
            List unused11 = iVar.f42115p = this.f42132o;
            if ((i10 & 2048) == 2048) {
                i11 |= 128;
            }
            t unused12 = iVar.f42116q = this.f42133p;
            if ((this.f42121d & 4096) == 4096) {
                this.f42134q = Collections.unmodifiableList(this.f42134q);
                this.f42121d &= -4097;
            }
            List unused13 = iVar.f42117r = this.f42134q;
            if ((i10 & 8192) == 8192) {
                i11 |= 256;
            }
            e unused14 = iVar.f42118s = this.f42135r;
            int unused15 = iVar.f42103d = i11;
            return iVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        public b y(e eVar) {
            if ((this.f42121d & 8192) != 8192 || this.f42135r == e.p()) {
                this.f42135r = eVar;
            } else {
                this.f42135r = e.u(this.f42135r).h(eVar).l();
            }
            this.f42121d |= 8192;
            return this;
        }

        /* renamed from: z */
        public b h(i iVar) {
            if (iVar == i.V()) {
                return this;
            }
            if (iVar.n0()) {
                E(iVar.X());
            }
            if (iVar.p0()) {
                G(iVar.Z());
            }
            if (iVar.o0()) {
                F(iVar.Y());
            }
            if (iVar.s0()) {
                C(iVar.c0());
            }
            if (iVar.t0()) {
                I(iVar.d0());
            }
            if (!iVar.f42109j.isEmpty()) {
                if (this.f42127j.isEmpty()) {
                    this.f42127j = iVar.f42109j;
                    this.f42121d &= -33;
                } else {
                    u();
                    this.f42127j.addAll(iVar.f42109j);
                }
            }
            if (iVar.q0()) {
                B(iVar.a0());
            }
            if (iVar.r0()) {
                H(iVar.b0());
            }
            if (!iVar.f42112m.isEmpty()) {
                if (this.f42130m.isEmpty()) {
                    this.f42130m = iVar.f42112m;
                    this.f42121d &= -257;
                } else {
                    t();
                    this.f42130m.addAll(iVar.f42112m);
                }
            }
            if (!iVar.f42113n.isEmpty()) {
                if (this.f42131n.isEmpty()) {
                    this.f42131n = iVar.f42113n;
                    this.f42121d &= -513;
                } else {
                    s();
                    this.f42131n.addAll(iVar.f42113n);
                }
            }
            if (!iVar.f42115p.isEmpty()) {
                if (this.f42132o.isEmpty()) {
                    this.f42132o = iVar.f42115p;
                    this.f42121d &= -1025;
                } else {
                    v();
                    this.f42132o.addAll(iVar.f42115p);
                }
            }
            if (iVar.u0()) {
                D(iVar.h0());
            }
            if (!iVar.f42117r.isEmpty()) {
                if (this.f42134q.isEmpty()) {
                    this.f42134q = iVar.f42117r;
                    this.f42121d &= -4097;
                } else {
                    w();
                    this.f42134q.addAll(iVar.f42117r);
                }
            }
            if (iVar.m0()) {
                y(iVar.U());
            }
            m(iVar);
            i(f().c(iVar.f42102c));
            return this;
        }
    }

    static {
        i iVar = new i(true);
        f42100v = iVar;
        iVar.v0();
    }

    public static i V() {
        return f42100v;
    }

    private void v0() {
        this.f42104e = 6;
        this.f42105f = 6;
        this.f42106g = 0;
        this.f42107h = q.S();
        this.f42108i = 0;
        this.f42109j = Collections.emptyList();
        this.f42110k = q.S();
        this.f42111l = 0;
        this.f42112m = Collections.emptyList();
        this.f42113n = Collections.emptyList();
        this.f42115p = Collections.emptyList();
        this.f42116q = t.r();
        this.f42117r = Collections.emptyList();
        this.f42118s = e.p();
    }

    public static b w0() {
        return b.r();
    }

    public static b x0(i iVar) {
        return w0().h(iVar);
    }

    public static i z0(InputStream inputStream, g gVar) throws IOException {
        return f42101w.a(inputStream, gVar);
    }

    /* renamed from: A0 */
    public b toBuilder() {
        return x0(this);
    }

    public q Q(int i10) {
        return this.f42112m.get(i10);
    }

    public int R() {
        return this.f42112m.size();
    }

    public List<Integer> S() {
        return this.f42113n;
    }

    public List<q> T() {
        return this.f42112m;
    }

    public e U() {
        return this.f42118s;
    }

    /* renamed from: W */
    public i getDefaultInstanceForType() {
        return f42100v;
    }

    public int X() {
        return this.f42104e;
    }

    public int Y() {
        return this.f42106g;
    }

    public int Z() {
        return this.f42105f;
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42103d & 2) == 2) {
            fVar.a0(1, this.f42105f);
        }
        if ((this.f42103d & 4) == 4) {
            fVar.a0(2, this.f42106g);
        }
        if ((this.f42103d & 8) == 8) {
            fVar.d0(3, this.f42107h);
        }
        for (int i10 = 0; i10 < this.f42109j.size(); i10++) {
            fVar.d0(4, this.f42109j.get(i10));
        }
        if ((this.f42103d & 32) == 32) {
            fVar.d0(5, this.f42110k);
        }
        for (int i11 = 0; i11 < this.f42115p.size(); i11++) {
            fVar.d0(6, this.f42115p.get(i11));
        }
        if ((this.f42103d & 16) == 16) {
            fVar.a0(7, this.f42108i);
        }
        if ((this.f42103d & 64) == 64) {
            fVar.a0(8, this.f42111l);
        }
        if ((this.f42103d & 1) == 1) {
            fVar.a0(9, this.f42104e);
        }
        for (int i12 = 0; i12 < this.f42112m.size(); i12++) {
            fVar.d0(10, this.f42112m.get(i12));
        }
        if (S().size() > 0) {
            fVar.o0(90);
            fVar.o0(this.f42114o);
        }
        for (int i13 = 0; i13 < this.f42113n.size(); i13++) {
            fVar.b0(this.f42113n.get(i13).intValue());
        }
        if ((this.f42103d & 128) == 128) {
            fVar.d0(30, this.f42116q);
        }
        for (int i14 = 0; i14 < this.f42117r.size(); i14++) {
            fVar.a0(31, this.f42117r.get(i14).intValue());
        }
        if ((this.f42103d & 256) == 256) {
            fVar.d0(32, this.f42118s);
        }
        t10.a(19000, fVar);
        fVar.i0(this.f42102c);
    }

    public q a0() {
        return this.f42110k;
    }

    public int b0() {
        return this.f42111l;
    }

    public q c0() {
        return this.f42107h;
    }

    public int d0() {
        return this.f42108i;
    }

    public s e0(int i10) {
        return this.f42109j.get(i10);
    }

    public int f0() {
        return this.f42109j.size();
    }

    public List<s> g0() {
        return this.f42109j;
    }

    public s<i> getParserForType() {
        return f42101w;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42120u;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42103d & 2) == 2) {
            i10 = f.o(1, this.f42105f) + 0;
        } else {
            i10 = 0;
        }
        if ((this.f42103d & 4) == 4) {
            i10 += f.o(2, this.f42106g);
        }
        if ((this.f42103d & 8) == 8) {
            i10 += f.s(3, this.f42107h);
        }
        for (int i12 = 0; i12 < this.f42109j.size(); i12++) {
            i10 += f.s(4, this.f42109j.get(i12));
        }
        if ((this.f42103d & 32) == 32) {
            i10 += f.s(5, this.f42110k);
        }
        for (int i13 = 0; i13 < this.f42115p.size(); i13++) {
            i10 += f.s(6, this.f42115p.get(i13));
        }
        if ((this.f42103d & 16) == 16) {
            i10 += f.o(7, this.f42108i);
        }
        if ((this.f42103d & 64) == 64) {
            i10 += f.o(8, this.f42111l);
        }
        if ((this.f42103d & 1) == 1) {
            i10 += f.o(9, this.f42104e);
        }
        for (int i14 = 0; i14 < this.f42112m.size(); i14++) {
            i10 += f.s(10, this.f42112m.get(i14));
        }
        int i15 = 0;
        for (int i16 = 0; i16 < this.f42113n.size(); i16++) {
            i15 += f.p(this.f42113n.get(i16).intValue());
        }
        int i17 = i10 + i15;
        if (!S().isEmpty()) {
            i17 = i17 + 1 + f.p(i15);
        }
        this.f42114o = i15;
        if ((this.f42103d & 128) == 128) {
            i17 += f.s(30, this.f42116q);
        }
        int i18 = 0;
        for (int i19 = 0; i19 < this.f42117r.size(); i19++) {
            i18 += f.p(this.f42117r.get(i19).intValue());
        }
        int size = i17 + i18 + (l0().size() * 2);
        if ((this.f42103d & 256) == 256) {
            size += f.s(32, this.f42118s);
        }
        int o10 = size + o() + this.f42102c.size();
        this.f42120u = o10;
        return o10;
    }

    public t h0() {
        return this.f42116q;
    }

    public u i0(int i10) {
        return this.f42115p.get(i10);
    }

    public final boolean isInitialized() {
        byte b10 = this.f42119t;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!o0()) {
            this.f42119t = 0;
            return false;
        } else if (!s0() || c0().isInitialized()) {
            for (int i10 = 0; i10 < f0(); i10++) {
                if (!e0(i10).isInitialized()) {
                    this.f42119t = 0;
                    return false;
                }
            }
            if (!q0() || a0().isInitialized()) {
                for (int i11 = 0; i11 < R(); i11++) {
                    if (!Q(i11).isInitialized()) {
                        this.f42119t = 0;
                        return false;
                    }
                }
                for (int i12 = 0; i12 < j0(); i12++) {
                    if (!i0(i12).isInitialized()) {
                        this.f42119t = 0;
                        return false;
                    }
                }
                if (u0() && !h0().isInitialized()) {
                    this.f42119t = 0;
                    return false;
                } else if (m0() && !U().isInitialized()) {
                    this.f42119t = 0;
                    return false;
                } else if (!n()) {
                    this.f42119t = 0;
                    return false;
                } else {
                    this.f42119t = 1;
                    return true;
                }
            } else {
                this.f42119t = 0;
                return false;
            }
        } else {
            this.f42119t = 0;
            return false;
        }
    }

    public int j0() {
        return this.f42115p.size();
    }

    public List<u> k0() {
        return this.f42115p;
    }

    public List<Integer> l0() {
        return this.f42117r;
    }

    public boolean m0() {
        return (this.f42103d & 256) == 256;
    }

    public boolean n0() {
        return (this.f42103d & 1) == 1;
    }

    public boolean o0() {
        return (this.f42103d & 4) == 4;
    }

    public boolean p0() {
        return (this.f42103d & 2) == 2;
    }

    public boolean q0() {
        return (this.f42103d & 32) == 32;
    }

    public boolean r0() {
        return (this.f42103d & 64) == 64;
    }

    public boolean s0() {
        return (this.f42103d & 8) == 8;
    }

    public boolean t0() {
        return (this.f42103d & 16) == 16;
    }

    public boolean u0() {
        return (this.f42103d & 128) == 128;
    }

    /* renamed from: y0 */
    public b newBuilderForType() {
        return w0();
    }

    private i(i.c<i, ?> cVar) {
        super(cVar);
        this.f42114o = -1;
        this.f42119t = -1;
        this.f42120u = -1;
        this.f42102c = cVar.f();
    }

    private i(boolean z10) {
        this.f42114o = -1;
        this.f42119t = -1;
        this.f42120u = -1;
        this.f42102c = d.f42670a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: im.q$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: im.q$c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: im.t$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v27, resolved type: im.e$b} */
    /* JADX WARNING: type inference failed for: r11v0 */
    /* JADX WARNING: type inference failed for: r11v29 */
    /* JADX WARNING: type inference failed for: r11v30 */
    /* JADX WARNING: type inference failed for: r11v31 */
    /* JADX WARNING: type inference failed for: r11v32 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private i(kotlin.reflect.jvm.internal.impl.protobuf.e r14, kotlin.reflect.jvm.internal.impl.protobuf.g r15) throws kotlin.reflect.jvm.internal.impl.protobuf.k {
        /*
            r13 = this;
            r13.<init>()
            r0 = -1
            r13.f42114o = r0
            r13.f42119t = r0
            r13.f42120u = r0
            r13.v0()
            kotlin.reflect.jvm.internal.impl.protobuf.d$b r0 = kotlin.reflect.jvm.internal.impl.protobuf.d.q()
            r1 = 1
            kotlin.reflect.jvm.internal.impl.protobuf.f r2 = kotlin.reflect.jvm.internal.impl.protobuf.f.J(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0018:
            r5 = 1024(0x400, float:1.435E-42)
            r6 = 4096(0x1000, float:5.74E-42)
            r7 = 512(0x200, float:7.175E-43)
            r8 = 256(0x100, float:3.59E-43)
            r9 = 32
            if (r3 != 0) goto L_0x0272
            int r10 = r14.K()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r11 = 0
            switch(r10) {
                case 0: goto L_0x0203;
                case 8: goto L_0x01f5;
                case 16: goto L_0x01e7;
                case 26: goto L_0x01be;
                case 34: goto L_0x01a4;
                case 42: goto L_0x017d;
                case 50: goto L_0x0163;
                case 56: goto L_0x0155;
                case 64: goto L_0x0147;
                case 72: goto L_0x013a;
                case 82: goto L_0x0120;
                case 88: goto L_0x0104;
                case 90: goto L_0x00d0;
                case 242: goto L_0x00a7;
                case 248: goto L_0x008b;
                case 250: goto L_0x0058;
                case 258: goto L_0x0032;
                default: goto L_0x002c;
            }     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x002c:
            boolean r5 = r13.k(r14, r2, r15, r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0206
        L_0x0032:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 & r8
            if (r10 != r8) goto L_0x003d
            im.e r10 = r13.f42118s     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.e$b r11 = r10.toBuilder()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x003d:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.e> r10 = im.e.f42048g     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.q r10 = r14.u(r10, r15)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.e r10 = (im.e) r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42118s = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 == 0) goto L_0x0052
            r11.h(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.e r10 = r11.l()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42118s = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x0052:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | r8
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x0058:
            int r10 = r14.A()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r10 = r14.j(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r11 = r4 & 4096(0x1000, float:5.74E-42)
            if (r11 == r6) goto L_0x0073
            int r11 = r14.e()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 <= 0) goto L_0x0073
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r11.<init>()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42117r = r11     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r4 = r4 | 4096(0x1000, float:5.74E-42)
        L_0x0073:
            int r11 = r14.e()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 <= 0) goto L_0x0087
            java.util.List<java.lang.Integer> r11 = r13.f42117r     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r12 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r11.add(r12)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0073
        L_0x0087:
            r14.i(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x008b:
            r10 = r4 & 4096(0x1000, float:5.74E-42)
            if (r10 == r6) goto L_0x0098
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.<init>()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42117r = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r4 = r4 | 4096(0x1000, float:5.74E-42)
        L_0x0098:
            java.util.List<java.lang.Integer> r10 = r13.f42117r     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r11 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.add(r11)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x00a7:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r12 = 128(0x80, float:1.794E-43)
            r10 = r10 & r12
            if (r10 != r12) goto L_0x00b4
            im.t r10 = r13.f42116q     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.t$b r11 = r10.toBuilder()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x00b4:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.t> r10 = im.t.f42327i     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.q r10 = r14.u(r10, r15)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.t r10 = (im.t) r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42116q = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 == 0) goto L_0x00c9
            r11.h(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.t r10 = r11.l()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42116q = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x00c9:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | r12
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x00d0:
            int r10 = r14.A()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r10 = r14.j(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r11 = r4 & 512(0x200, float:7.175E-43)
            if (r11 == r7) goto L_0x00eb
            int r11 = r14.e()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 <= 0) goto L_0x00eb
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r11.<init>()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42113n = r11     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r4 = r4 | 512(0x200, float:7.175E-43)
        L_0x00eb:
            int r11 = r14.e()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 <= 0) goto L_0x00ff
            java.util.List<java.lang.Integer> r11 = r13.f42113n     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r12 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r11.add(r12)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x00eb
        L_0x00ff:
            r14.i(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x0104:
            r10 = r4 & 512(0x200, float:7.175E-43)
            if (r10 == r7) goto L_0x0111
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.<init>()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42113n = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r4 = r4 | 512(0x200, float:7.175E-43)
        L_0x0111:
            java.util.List<java.lang.Integer> r10 = r13.f42113n     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r11 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.add(r11)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x0120:
            r10 = r4 & 256(0x100, float:3.59E-43)
            if (r10 == r8) goto L_0x012d
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.<init>()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42112m = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r4 = r4 | 256(0x100, float:3.59E-43)
        L_0x012d:
            java.util.List<im.q> r10 = r13.f42112m     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.q> r11 = im.q.f42234v     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.q r11 = r14.u(r11, r15)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.add(r11)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x013a:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | r1
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r10 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42104e = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x0147:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | 64
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r10 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42111l = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x0155:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | 16
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r10 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42108i = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x0163:
            r10 = r4 & 1024(0x400, float:1.435E-42)
            if (r10 == r5) goto L_0x0170
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.<init>()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42115p = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r4 = r4 | 1024(0x400, float:1.435E-42)
        L_0x0170:
            java.util.List<im.u> r10 = r13.f42115p     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.u> r11 = im.u.f42338n     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.q r11 = r14.u(r11, r15)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.add(r11)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x017d:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 & r9
            if (r10 != r9) goto L_0x0188
            im.q r10 = r13.f42110k     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.q$c r11 = r10.toBuilder()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x0188:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.q> r10 = im.q.f42234v     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.q r10 = r14.u(r10, r15)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.q r10 = (im.q) r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42110k = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 == 0) goto L_0x019d
            r11.h(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.q r10 = r11.p()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42110k = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x019d:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | r9
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x01a4:
            r10 = r4 & 32
            if (r10 == r9) goto L_0x01b1
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.<init>()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42109j = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r4 = r4 | 32
        L_0x01b1:
            java.util.List<im.s> r10 = r13.f42109j     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.s> r11 = im.s.f42307o     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.q r11 = r14.u(r11, r15)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10.add(r11)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x01be:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r12 = 8
            r10 = r10 & r12
            if (r10 != r12) goto L_0x01cb
            im.q r10 = r13.f42107h     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.q$c r11 = r10.toBuilder()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x01cb:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.q> r10 = im.q.f42234v     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            kotlin.reflect.jvm.internal.impl.protobuf.q r10 = r14.u(r10, r15)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.q r10 = (im.q) r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42107h = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            if (r11 == 0) goto L_0x01e0
            r11.h(r10)     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            im.q r10 = r11.p()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42107h = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
        L_0x01e0:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | r12
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x01e7:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | 4
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r10 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42106g = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x01f5:
            int r10 = r13.f42103d     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r10 = r10 | 2
            r13.f42103d = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            int r10 = r14.s()     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            r13.f42105f = r10     // Catch:{ k -> 0x021a, IOException -> 0x020b }
            goto L_0x0018
        L_0x0203:
            r3 = 1
            goto L_0x0018
        L_0x0206:
            if (r5 != 0) goto L_0x0018
            goto L_0x0203
        L_0x0209:
            r14 = move-exception
            goto L_0x0220
        L_0x020b:
            r14 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r15 = new kotlin.reflect.jvm.internal.impl.protobuf.k     // Catch:{ all -> 0x0209 }
            java.lang.String r14 = r14.getMessage()     // Catch:{ all -> 0x0209 }
            r15.<init>(r14)     // Catch:{ all -> 0x0209 }
            kotlin.reflect.jvm.internal.impl.protobuf.k r14 = r15.i(r13)     // Catch:{ all -> 0x0209 }
            throw r14     // Catch:{ all -> 0x0209 }
        L_0x021a:
            r14 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r14 = r14.i(r13)     // Catch:{ all -> 0x0209 }
            throw r14     // Catch:{ all -> 0x0209 }
        L_0x0220:
            r15 = r4 & 32
            if (r15 != r9) goto L_0x022c
            java.util.List<im.s> r15 = r13.f42109j
            java.util.List r15 = java.util.Collections.unmodifiableList(r15)
            r13.f42109j = r15
        L_0x022c:
            r15 = r4 & 1024(0x400, float:1.435E-42)
            if (r15 != r5) goto L_0x0238
            java.util.List<im.u> r15 = r13.f42115p
            java.util.List r15 = java.util.Collections.unmodifiableList(r15)
            r13.f42115p = r15
        L_0x0238:
            r15 = r4 & 256(0x100, float:3.59E-43)
            if (r15 != r8) goto L_0x0244
            java.util.List<im.q> r15 = r13.f42112m
            java.util.List r15 = java.util.Collections.unmodifiableList(r15)
            r13.f42112m = r15
        L_0x0244:
            r15 = r4 & 512(0x200, float:7.175E-43)
            if (r15 != r7) goto L_0x0250
            java.util.List<java.lang.Integer> r15 = r13.f42113n
            java.util.List r15 = java.util.Collections.unmodifiableList(r15)
            r13.f42113n = r15
        L_0x0250:
            r15 = r4 & 4096(0x1000, float:5.74E-42)
            if (r15 != r6) goto L_0x025c
            java.util.List<java.lang.Integer> r15 = r13.f42117r
            java.util.List r15 = java.util.Collections.unmodifiableList(r15)
            r13.f42117r = r15
        L_0x025c:
            r2.I()     // Catch:{ IOException -> 0x025f, all -> 0x0266 }
        L_0x025f:
            kotlin.reflect.jvm.internal.impl.protobuf.d r15 = r0.m()
            r13.f42102c = r15
            goto L_0x026e
        L_0x0266:
            r14 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r15 = r0.m()
            r13.f42102c = r15
            throw r14
        L_0x026e:
            r13.h()
            throw r14
        L_0x0272:
            r14 = r4 & 32
            if (r14 != r9) goto L_0x027e
            java.util.List<im.s> r14 = r13.f42109j
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r13.f42109j = r14
        L_0x027e:
            r14 = r4 & 1024(0x400, float:1.435E-42)
            if (r14 != r5) goto L_0x028a
            java.util.List<im.u> r14 = r13.f42115p
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r13.f42115p = r14
        L_0x028a:
            r14 = r4 & 256(0x100, float:3.59E-43)
            if (r14 != r8) goto L_0x0296
            java.util.List<im.q> r14 = r13.f42112m
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r13.f42112m = r14
        L_0x0296:
            r14 = r4 & 512(0x200, float:7.175E-43)
            if (r14 != r7) goto L_0x02a2
            java.util.List<java.lang.Integer> r14 = r13.f42113n
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r13.f42113n = r14
        L_0x02a2:
            r14 = r4 & 4096(0x1000, float:5.74E-42)
            if (r14 != r6) goto L_0x02ae
            java.util.List<java.lang.Integer> r14 = r13.f42117r
            java.util.List r14 = java.util.Collections.unmodifiableList(r14)
            r13.f42117r = r14
        L_0x02ae:
            r2.I()     // Catch:{ IOException -> 0x02b1, all -> 0x02b8 }
        L_0x02b1:
            kotlin.reflect.jvm.internal.impl.protobuf.d r14 = r0.m()
            r13.f42102c = r14
            goto L_0x02c0
        L_0x02b8:
            r14 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r15 = r0.m()
            r13.f42102c = r15
            throw r14
        L_0x02c0:
            r13.h()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: im.i.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.g):void");
    }
}
