package im;

import im.q;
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
import kotlin.reflect.jvm.internal.impl.protobuf.j;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class h extends i implements r {

    /* renamed from: m  reason: collision with root package name */
    private static final h f42079m;

    /* renamed from: n  reason: collision with root package name */
    public static s<h> f42080n = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final d f42081b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f42082c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42083d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42084e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public c f42085f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public q f42086g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f42087h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public List<h> f42088i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public List<h> f42089j;

    /* renamed from: k  reason: collision with root package name */
    private byte f42090k;

    /* renamed from: l  reason: collision with root package name */
    private int f42091l;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<h> {
        a() {
        }

        /* renamed from: m */
        public h c(e eVar, g gVar) throws k {
            return new h(eVar, gVar);
        }
    }

    public static final class b extends i.b<h, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42092b;

        /* renamed from: c  reason: collision with root package name */
        private int f42093c;

        /* renamed from: d  reason: collision with root package name */
        private int f42094d;

        /* renamed from: e  reason: collision with root package name */
        private c f42095e = c.TRUE;

        /* renamed from: f  reason: collision with root package name */
        private q f42096f = q.S();

        /* renamed from: g  reason: collision with root package name */
        private int f42097g;

        /* renamed from: h  reason: collision with root package name */
        private List<h> f42098h = Collections.emptyList();

        /* renamed from: i  reason: collision with root package name */
        private List<h> f42099i = Collections.emptyList();

        private b() {
            q();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
            if ((this.f42092b & 32) != 32) {
                this.f42098h = new ArrayList(this.f42098h);
                this.f42092b |= 32;
            }
        }

        private void p() {
            if ((this.f42092b & 64) != 64) {
                this.f42099i = new ArrayList(this.f42099i);
                this.f42092b |= 64;
            }
        }

        private void q() {
        }

        /* renamed from: k */
        public h build() {
            h l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public h l() {
            h hVar = new h((i.b) this);
            int i10 = this.f42092b;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            int unused = hVar.f42083d = this.f42093c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            int unused2 = hVar.f42084e = this.f42094d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c unused3 = hVar.f42085f = this.f42095e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            q unused4 = hVar.f42086g = this.f42096f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            int unused5 = hVar.f42087h = this.f42097g;
            if ((this.f42092b & 32) == 32) {
                this.f42098h = Collections.unmodifiableList(this.f42098h);
                this.f42092b &= -33;
            }
            List unused6 = hVar.f42088i = this.f42098h;
            if ((this.f42092b & 64) == 64) {
                this.f42099i = Collections.unmodifiableList(this.f42099i);
                this.f42092b &= -65;
            }
            List unused7 = hVar.f42089j = this.f42099i;
            int unused8 = hVar.f42082c = i11;
            return hVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        /* renamed from: r */
        public b h(h hVar) {
            if (hVar == h.A()) {
                return this;
            }
            if (hVar.I()) {
                v(hVar.B());
            }
            if (hVar.L()) {
                x(hVar.G());
            }
            if (hVar.H()) {
                u(hVar.z());
            }
            if (hVar.J()) {
                t(hVar.C());
            }
            if (hVar.K()) {
                w(hVar.D());
            }
            if (!hVar.f42088i.isEmpty()) {
                if (this.f42098h.isEmpty()) {
                    this.f42098h = hVar.f42088i;
                    this.f42092b &= -33;
                } else {
                    o();
                    this.f42098h.addAll(hVar.f42088i);
                }
            }
            if (!hVar.f42089j.isEmpty()) {
                if (this.f42099i.isEmpty()) {
                    this.f42099i = hVar.f42089j;
                    this.f42092b &= -65;
                } else {
                    p();
                    this.f42099i.addAll(hVar.f42089j);
                }
            }
            i(f().c(hVar.f42081b));
            return this;
        }

        /* renamed from: s */
        public b g(e eVar, g gVar) throws IOException {
            h hVar;
            h hVar2 = null;
            try {
                h c10 = h.f42080n.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                hVar = (h) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                hVar2 = hVar;
            }
            if (hVar2 != null) {
                h(hVar2);
            }
            throw th;
        }

        public b t(q qVar) {
            if ((this.f42092b & 8) != 8 || this.f42096f == q.S()) {
                this.f42096f = qVar;
            } else {
                this.f42096f = q.t0(this.f42096f).h(qVar).p();
            }
            this.f42092b |= 8;
            return this;
        }

        public b u(c cVar) {
            cVar.getClass();
            this.f42092b |= 4;
            this.f42095e = cVar;
            return this;
        }

        public b v(int i10) {
            this.f42092b |= 1;
            this.f42093c = i10;
            return this;
        }

        public b w(int i10) {
            this.f42092b |= 16;
            this.f42097g = i10;
            return this;
        }

        public b x(int i10) {
            this.f42092b |= 2;
            this.f42094d = i10;
            return this;
        }
    }

    public enum c implements j.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);
        
        private static j.b<c> internalValueMap;
        private final int value;

        static class a implements j.b<c> {
            a() {
            }

            /* renamed from: a */
            public c findValueByNumber(int i10) {
                return c.valueOf(i10);
            }
        }

        static {
            internalValueMap = new a();
        }

        private c(int i10, int i11) {
            this.value = i11;
        }

        public final int getNumber() {
            return this.value;
        }

        public static c valueOf(int i10) {
            if (i10 == 0) {
                return TRUE;
            }
            if (i10 == 1) {
                return FALSE;
            }
            if (i10 != 2) {
                return null;
            }
            return NULL;
        }
    }

    static {
        h hVar = new h(true);
        f42079m = hVar;
        hVar.M();
    }

    public static h A() {
        return f42079m;
    }

    private void M() {
        this.f42083d = 0;
        this.f42084e = 0;
        this.f42085f = c.TRUE;
        this.f42086g = q.S();
        this.f42087h = 0;
        this.f42088i = Collections.emptyList();
        this.f42089j = Collections.emptyList();
    }

    public static b N() {
        return b.n();
    }

    public static b O(h hVar) {
        return N().h(hVar);
    }

    public int B() {
        return this.f42083d;
    }

    public q C() {
        return this.f42086g;
    }

    public int D() {
        return this.f42087h;
    }

    public h E(int i10) {
        return this.f42089j.get(i10);
    }

    public int F() {
        return this.f42089j.size();
    }

    public int G() {
        return this.f42084e;
    }

    public boolean H() {
        return (this.f42082c & 4) == 4;
    }

    public boolean I() {
        return (this.f42082c & 1) == 1;
    }

    public boolean J() {
        return (this.f42082c & 8) == 8;
    }

    public boolean K() {
        return (this.f42082c & 16) == 16;
    }

    public boolean L() {
        return (this.f42082c & 2) == 2;
    }

    /* renamed from: P */
    public b newBuilderForType() {
        return N();
    }

    /* renamed from: Q */
    public b toBuilder() {
        return O(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        if ((this.f42082c & 1) == 1) {
            fVar.a0(1, this.f42083d);
        }
        if ((this.f42082c & 2) == 2) {
            fVar.a0(2, this.f42084e);
        }
        if ((this.f42082c & 4) == 4) {
            fVar.S(3, this.f42085f.getNumber());
        }
        if ((this.f42082c & 8) == 8) {
            fVar.d0(4, this.f42086g);
        }
        if ((this.f42082c & 16) == 16) {
            fVar.a0(5, this.f42087h);
        }
        for (int i10 = 0; i10 < this.f42088i.size(); i10++) {
            fVar.d0(6, this.f42088i.get(i10));
        }
        for (int i11 = 0; i11 < this.f42089j.size(); i11++) {
            fVar.d0(7, this.f42089j.get(i11));
        }
        fVar.i0(this.f42081b);
    }

    public s<h> getParserForType() {
        return f42080n;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42091l;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42082c & 1) == 1) {
            i10 = f.o(1, this.f42083d) + 0;
        } else {
            i10 = 0;
        }
        if ((this.f42082c & 2) == 2) {
            i10 += f.o(2, this.f42084e);
        }
        if ((this.f42082c & 4) == 4) {
            i10 += f.h(3, this.f42085f.getNumber());
        }
        if ((this.f42082c & 8) == 8) {
            i10 += f.s(4, this.f42086g);
        }
        if ((this.f42082c & 16) == 16) {
            i10 += f.o(5, this.f42087h);
        }
        for (int i12 = 0; i12 < this.f42088i.size(); i12++) {
            i10 += f.s(6, this.f42088i.get(i12));
        }
        for (int i13 = 0; i13 < this.f42089j.size(); i13++) {
            i10 += f.s(7, this.f42089j.get(i13));
        }
        int size = i10 + this.f42081b.size();
        this.f42091l = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42090k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!J() || C().isInitialized()) {
            for (int i10 = 0; i10 < y(); i10++) {
                if (!x(i10).isInitialized()) {
                    this.f42090k = 0;
                    return false;
                }
            }
            for (int i11 = 0; i11 < F(); i11++) {
                if (!E(i11).isInitialized()) {
                    this.f42090k = 0;
                    return false;
                }
            }
            this.f42090k = 1;
            return true;
        }
        this.f42090k = 0;
        return false;
    }

    public h x(int i10) {
        return this.f42088i.get(i10);
    }

    public int y() {
        return this.f42088i.size();
    }

    public c z() {
        return this.f42085f;
    }

    private h(i.b bVar) {
        super(bVar);
        this.f42090k = -1;
        this.f42091l = -1;
        this.f42081b = bVar.f();
    }

    private h(boolean z10) {
        this.f42090k = -1;
        this.f42091l = -1;
        this.f42081b = d.f42670a;
    }

    private h(e eVar, g gVar) throws k {
        this.f42090k = -1;
        this.f42091l = -1;
        M();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 8) {
                        this.f42082c |= 1;
                        this.f42083d = eVar.s();
                    } else if (K == 16) {
                        this.f42082c |= 2;
                        this.f42084e = eVar.s();
                    } else if (K == 24) {
                        int n10 = eVar.n();
                        c valueOf = c.valueOf(n10);
                        if (valueOf == null) {
                            J.o0(K);
                            J.o0(n10);
                        } else {
                            this.f42082c |= 4;
                            this.f42085f = valueOf;
                        }
                    } else if (K == 34) {
                        q.c v02 = (this.f42082c & 8) == 8 ? this.f42086g.toBuilder() : null;
                        q qVar = (q) eVar.u(q.f42234v, gVar);
                        this.f42086g = qVar;
                        if (v02 != null) {
                            v02.h(qVar);
                            this.f42086g = v02.p();
                        }
                        this.f42082c |= 8;
                    } else if (K == 40) {
                        this.f42082c |= 16;
                        this.f42087h = eVar.s();
                    } else if (K == 50) {
                        if (!(z11 & true)) {
                            this.f42088i = new ArrayList();
                            z11 |= true;
                        }
                        this.f42088i.add(eVar.u(f42080n, gVar));
                    } else if (K == 58) {
                        if (!(z11 & true)) {
                            this.f42089j = new ArrayList();
                            z11 |= true;
                        }
                        this.f42089j.add(eVar.u(f42080n, gVar));
                    } else if (!k(eVar, J, gVar, K)) {
                    }
                }
                z10 = true;
            } catch (k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new k(e11.getMessage()).i(this);
            } catch (Throwable th2) {
                if (z11 & true) {
                    this.f42088i = Collections.unmodifiableList(this.f42088i);
                }
                if (z11 & true) {
                    this.f42089j = Collections.unmodifiableList(this.f42089j);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42081b = q10.m();
                    throw th3;
                }
                this.f42081b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 & true) {
            this.f42088i = Collections.unmodifiableList(this.f42088i);
        }
        if (z11 & true) {
            this.f42089j = Collections.unmodifiableList(this.f42089j);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42081b = q10.m();
            throw th4;
        }
        this.f42081b = q10.m();
        h();
    }
}
