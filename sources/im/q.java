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
import kotlin.reflect.jvm.internal.impl.protobuf.j;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class q extends i.d<q> {

    /* renamed from: u  reason: collision with root package name */
    private static final q f42233u;

    /* renamed from: v  reason: collision with root package name */
    public static s<q> f42234v = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42235c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42236d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<b> f42237e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public boolean f42238f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f42239g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public q f42240h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f42241i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f42242j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f42243k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f42244l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public int f42245m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public q f42246n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f42247o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public q f42248p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public int f42249q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public int f42250r;

    /* renamed from: s  reason: collision with root package name */
    private byte f42251s;

    /* renamed from: t  reason: collision with root package name */
    private int f42252t;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<q> {
        a() {
        }

        /* renamed from: m */
        public q c(e eVar, g gVar) throws k {
            return new q(eVar, gVar);
        }
    }

    public static final class c extends i.c<q, c> {

        /* renamed from: d  reason: collision with root package name */
        private int f42266d;

        /* renamed from: e  reason: collision with root package name */
        private List<b> f42267e = Collections.emptyList();

        /* renamed from: f  reason: collision with root package name */
        private boolean f42268f;

        /* renamed from: g  reason: collision with root package name */
        private int f42269g;

        /* renamed from: h  reason: collision with root package name */
        private q f42270h = q.S();

        /* renamed from: i  reason: collision with root package name */
        private int f42271i;

        /* renamed from: j  reason: collision with root package name */
        private int f42272j;

        /* renamed from: k  reason: collision with root package name */
        private int f42273k;

        /* renamed from: l  reason: collision with root package name */
        private int f42274l;

        /* renamed from: m  reason: collision with root package name */
        private int f42275m;

        /* renamed from: n  reason: collision with root package name */
        private q f42276n = q.S();

        /* renamed from: o  reason: collision with root package name */
        private int f42277o;

        /* renamed from: p  reason: collision with root package name */
        private q f42278p = q.S();

        /* renamed from: q  reason: collision with root package name */
        private int f42279q;

        /* renamed from: r  reason: collision with root package name */
        private int f42280r;

        private c() {
            t();
        }

        /* access modifiers changed from: private */
        public static c r() {
            return new c();
        }

        private void s() {
            if ((this.f42266d & 1) != 1) {
                this.f42267e = new ArrayList(this.f42267e);
                this.f42266d |= 1;
            }
        }

        private void t() {
        }

        public c A(int i10) {
            this.f42266d |= 32;
            this.f42272j = i10;
            return this;
        }

        public c B(int i10) {
            this.f42266d |= 8192;
            this.f42280r = i10;
            return this;
        }

        public c C(int i10) {
            this.f42266d |= 4;
            this.f42269g = i10;
            return this;
        }

        public c D(int i10) {
            this.f42266d |= 16;
            this.f42271i = i10;
            return this;
        }

        public c E(boolean z10) {
            this.f42266d |= 2;
            this.f42268f = z10;
            return this;
        }

        public c F(int i10) {
            this.f42266d |= 1024;
            this.f42277o = i10;
            return this;
        }

        public c G(int i10) {
            this.f42266d |= 256;
            this.f42275m = i10;
            return this;
        }

        public c H(int i10) {
            this.f42266d |= 64;
            this.f42273k = i10;
            return this;
        }

        public c I(int i10) {
            this.f42266d |= 128;
            this.f42274l = i10;
            return this;
        }

        /* renamed from: o */
        public q build() {
            q p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public q p() {
            q qVar = new q((i.c) this);
            int i10 = this.f42266d;
            int i11 = 1;
            if ((i10 & 1) == 1) {
                this.f42267e = Collections.unmodifiableList(this.f42267e);
                this.f42266d &= -2;
            }
            List unused = qVar.f42237e = this.f42267e;
            if ((i10 & 2) != 2) {
                i11 = 0;
            }
            boolean unused2 = qVar.f42238f = this.f42268f;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            int unused3 = qVar.f42239g = this.f42269g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            q unused4 = qVar.f42240h = this.f42270h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            int unused5 = qVar.f42241i = this.f42271i;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            int unused6 = qVar.f42242j = this.f42272j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            int unused7 = qVar.f42243k = this.f42273k;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            int unused8 = qVar.f42244l = this.f42274l;
            if ((i10 & 256) == 256) {
                i11 |= 128;
            }
            int unused9 = qVar.f42245m = this.f42275m;
            if ((i10 & 512) == 512) {
                i11 |= 256;
            }
            q unused10 = qVar.f42246n = this.f42276n;
            if ((i10 & 1024) == 1024) {
                i11 |= 512;
            }
            int unused11 = qVar.f42247o = this.f42277o;
            if ((i10 & 2048) == 2048) {
                i11 |= 1024;
            }
            q unused12 = qVar.f42248p = this.f42278p;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            int unused13 = qVar.f42249q = this.f42279q;
            if ((i10 & 8192) == 8192) {
                i11 |= 4096;
            }
            int unused14 = qVar.f42250r = this.f42280r;
            int unused15 = qVar.f42236d = i11;
            return qVar;
        }

        /* renamed from: q */
        public c e() {
            return r().h(p());
        }

        public c u(q qVar) {
            if ((this.f42266d & 2048) != 2048 || this.f42278p == q.S()) {
                this.f42278p = qVar;
            } else {
                this.f42278p = q.t0(this.f42278p).h(qVar).p();
            }
            this.f42266d |= 2048;
            return this;
        }

        public c v(q qVar) {
            if ((this.f42266d & 8) != 8 || this.f42270h == q.S()) {
                this.f42270h = qVar;
            } else {
                this.f42270h = q.t0(this.f42270h).h(qVar).p();
            }
            this.f42266d |= 8;
            return this;
        }

        /* renamed from: w */
        public c h(q qVar) {
            if (qVar == q.S()) {
                return this;
            }
            if (!qVar.f42237e.isEmpty()) {
                if (this.f42267e.isEmpty()) {
                    this.f42267e = qVar.f42237e;
                    this.f42266d &= -2;
                } else {
                    s();
                    this.f42267e.addAll(qVar.f42237e);
                }
            }
            if (qVar.l0()) {
                E(qVar.Y());
            }
            if (qVar.i0()) {
                C(qVar.V());
            }
            if (qVar.j0()) {
                v(qVar.W());
            }
            if (qVar.k0()) {
                D(qVar.X());
            }
            if (qVar.g0()) {
                A(qVar.R());
            }
            if (qVar.p0()) {
                H(qVar.c0());
            }
            if (qVar.q0()) {
                I(qVar.d0());
            }
            if (qVar.o0()) {
                G(qVar.b0());
            }
            if (qVar.m0()) {
                y(qVar.Z());
            }
            if (qVar.n0()) {
                F(qVar.a0());
            }
            if (qVar.e0()) {
                u(qVar.M());
            }
            if (qVar.f0()) {
                z(qVar.N());
            }
            if (qVar.h0()) {
                B(qVar.U());
            }
            m(qVar);
            i(f().c(qVar.f42235c));
            return this;
        }

        /* renamed from: x */
        public c g(e eVar, g gVar) throws IOException {
            q qVar;
            q qVar2 = null;
            try {
                q c10 = q.f42234v.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                qVar = (q) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                qVar2 = qVar;
            }
            if (qVar2 != null) {
                h(qVar2);
            }
            throw th;
        }

        public c y(q qVar) {
            if ((this.f42266d & 512) != 512 || this.f42276n == q.S()) {
                this.f42276n = qVar;
            } else {
                this.f42276n = q.t0(this.f42276n).h(qVar).p();
            }
            this.f42266d |= 512;
            return this;
        }

        public c z(int i10) {
            this.f42266d |= 4096;
            this.f42279q = i10;
            return this;
        }
    }

    static {
        q qVar = new q(true);
        f42233u = qVar;
        qVar.r0();
    }

    public static q S() {
        return f42233u;
    }

    private void r0() {
        this.f42237e = Collections.emptyList();
        this.f42238f = false;
        this.f42239g = 0;
        this.f42240h = S();
        this.f42241i = 0;
        this.f42242j = 0;
        this.f42243k = 0;
        this.f42244l = 0;
        this.f42245m = 0;
        this.f42246n = S();
        this.f42247o = 0;
        this.f42248p = S();
        this.f42249q = 0;
        this.f42250r = 0;
    }

    public static c s0() {
        return c.r();
    }

    public static c t0(q qVar) {
        return s0().h(qVar);
    }

    public q M() {
        return this.f42248p;
    }

    public int N() {
        return this.f42249q;
    }

    public b O(int i10) {
        return this.f42237e.get(i10);
    }

    public int P() {
        return this.f42237e.size();
    }

    public List<b> Q() {
        return this.f42237e;
    }

    public int R() {
        return this.f42242j;
    }

    /* renamed from: T */
    public q getDefaultInstanceForType() {
        return f42233u;
    }

    public int U() {
        return this.f42250r;
    }

    public int V() {
        return this.f42239g;
    }

    public q W() {
        return this.f42240h;
    }

    public int X() {
        return this.f42241i;
    }

    public boolean Y() {
        return this.f42238f;
    }

    public q Z() {
        return this.f42246n;
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42236d & 4096) == 4096) {
            fVar.a0(1, this.f42250r);
        }
        for (int i10 = 0; i10 < this.f42237e.size(); i10++) {
            fVar.d0(2, this.f42237e.get(i10));
        }
        if ((this.f42236d & 1) == 1) {
            fVar.L(3, this.f42238f);
        }
        if ((this.f42236d & 2) == 2) {
            fVar.a0(4, this.f42239g);
        }
        if ((this.f42236d & 4) == 4) {
            fVar.d0(5, this.f42240h);
        }
        if ((this.f42236d & 16) == 16) {
            fVar.a0(6, this.f42242j);
        }
        if ((this.f42236d & 32) == 32) {
            fVar.a0(7, this.f42243k);
        }
        if ((this.f42236d & 8) == 8) {
            fVar.a0(8, this.f42241i);
        }
        if ((this.f42236d & 64) == 64) {
            fVar.a0(9, this.f42244l);
        }
        if ((this.f42236d & 256) == 256) {
            fVar.d0(10, this.f42246n);
        }
        if ((this.f42236d & 512) == 512) {
            fVar.a0(11, this.f42247o);
        }
        if ((this.f42236d & 128) == 128) {
            fVar.a0(12, this.f42245m);
        }
        if ((this.f42236d & 1024) == 1024) {
            fVar.d0(13, this.f42248p);
        }
        if ((this.f42236d & 2048) == 2048) {
            fVar.a0(14, this.f42249q);
        }
        t10.a(200, fVar);
        fVar.i0(this.f42235c);
    }

    public int a0() {
        return this.f42247o;
    }

    public int b0() {
        return this.f42245m;
    }

    public int c0() {
        return this.f42243k;
    }

    public int d0() {
        return this.f42244l;
    }

    public boolean e0() {
        return (this.f42236d & 1024) == 1024;
    }

    public boolean f0() {
        return (this.f42236d & 2048) == 2048;
    }

    public boolean g0() {
        return (this.f42236d & 16) == 16;
    }

    public s<q> getParserForType() {
        return f42234v;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42252t;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42236d & 4096) == 4096) {
            i10 = f.o(1, this.f42250r) + 0;
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < this.f42237e.size(); i12++) {
            i10 += f.s(2, this.f42237e.get(i12));
        }
        if ((this.f42236d & 1) == 1) {
            i10 += f.a(3, this.f42238f);
        }
        if ((this.f42236d & 2) == 2) {
            i10 += f.o(4, this.f42239g);
        }
        if ((this.f42236d & 4) == 4) {
            i10 += f.s(5, this.f42240h);
        }
        if ((this.f42236d & 16) == 16) {
            i10 += f.o(6, this.f42242j);
        }
        if ((this.f42236d & 32) == 32) {
            i10 += f.o(7, this.f42243k);
        }
        if ((this.f42236d & 8) == 8) {
            i10 += f.o(8, this.f42241i);
        }
        if ((this.f42236d & 64) == 64) {
            i10 += f.o(9, this.f42244l);
        }
        if ((this.f42236d & 256) == 256) {
            i10 += f.s(10, this.f42246n);
        }
        if ((this.f42236d & 512) == 512) {
            i10 += f.o(11, this.f42247o);
        }
        if ((this.f42236d & 128) == 128) {
            i10 += f.o(12, this.f42245m);
        }
        if ((this.f42236d & 1024) == 1024) {
            i10 += f.s(13, this.f42248p);
        }
        if ((this.f42236d & 2048) == 2048) {
            i10 += f.o(14, this.f42249q);
        }
        int o10 = i10 + o() + this.f42235c.size();
        this.f42252t = o10;
        return o10;
    }

    public boolean h0() {
        return (this.f42236d & 4096) == 4096;
    }

    public boolean i0() {
        return (this.f42236d & 2) == 2;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42251s;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < P(); i10++) {
            if (!O(i10).isInitialized()) {
                this.f42251s = 0;
                return false;
            }
        }
        if (j0() && !W().isInitialized()) {
            this.f42251s = 0;
            return false;
        } else if (m0() && !Z().isInitialized()) {
            this.f42251s = 0;
            return false;
        } else if (e0() && !M().isInitialized()) {
            this.f42251s = 0;
            return false;
        } else if (!n()) {
            this.f42251s = 0;
            return false;
        } else {
            this.f42251s = 1;
            return true;
        }
    }

    public boolean j0() {
        return (this.f42236d & 4) == 4;
    }

    public boolean k0() {
        return (this.f42236d & 8) == 8;
    }

    public boolean l0() {
        return (this.f42236d & 1) == 1;
    }

    public boolean m0() {
        return (this.f42236d & 256) == 256;
    }

    public boolean n0() {
        return (this.f42236d & 512) == 512;
    }

    public boolean o0() {
        return (this.f42236d & 128) == 128;
    }

    public boolean p0() {
        return (this.f42236d & 32) == 32;
    }

    public boolean q0() {
        return (this.f42236d & 64) == 64;
    }

    /* renamed from: u0 */
    public c newBuilderForType() {
        return s0();
    }

    /* renamed from: v0 */
    public c toBuilder() {
        return t0(this);
    }

    public static final class b extends i implements r {

        /* renamed from: i  reason: collision with root package name */
        private static final b f42253i;

        /* renamed from: j  reason: collision with root package name */
        public static s<b> f42254j = new a();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final d f42255b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f42256c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public c f42257d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public q f42258e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f42259f;

        /* renamed from: g  reason: collision with root package name */
        private byte f42260g;

        /* renamed from: h  reason: collision with root package name */
        private int f42261h;

        static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<b> {
            a() {
            }

            /* renamed from: m */
            public b c(e eVar, g gVar) throws k {
                return new b(eVar, gVar);
            }
        }

        /* renamed from: im.q$b$b  reason: collision with other inner class name */
        public static final class C0768b extends i.b<b, C0768b> implements r {

            /* renamed from: b  reason: collision with root package name */
            private int f42262b;

            /* renamed from: c  reason: collision with root package name */
            private c f42263c = c.INV;

            /* renamed from: d  reason: collision with root package name */
            private q f42264d = q.S();

            /* renamed from: e  reason: collision with root package name */
            private int f42265e;

            private C0768b() {
                o();
            }

            /* access modifiers changed from: private */
            public static C0768b n() {
                return new C0768b();
            }

            private void o() {
            }

            /* renamed from: k */
            public b build() {
                b l10 = l();
                if (l10.isInitialized()) {
                    return l10;
                }
                throw a.C0781a.c(l10);
            }

            public b l() {
                b bVar = new b((i.b) this);
                int i10 = this.f42262b;
                int i11 = 1;
                if ((i10 & 1) != 1) {
                    i11 = 0;
                }
                c unused = bVar.f42257d = this.f42263c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                q unused2 = bVar.f42258e = this.f42264d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                int unused3 = bVar.f42259f = this.f42265e;
                int unused4 = bVar.f42256c = i11;
                return bVar;
            }

            /* renamed from: m */
            public C0768b e() {
                return n().h(l());
            }

            /* renamed from: p */
            public C0768b h(b bVar) {
                if (bVar == b.r()) {
                    return this;
                }
                if (bVar.v()) {
                    s(bVar.s());
                }
                if (bVar.w()) {
                    r(bVar.t());
                }
                if (bVar.x()) {
                    t(bVar.u());
                }
                i(f().c(bVar.f42255b));
                return this;
            }

            /* renamed from: q */
            public C0768b g(e eVar, g gVar) throws IOException {
                b bVar;
                b bVar2 = null;
                try {
                    b c10 = b.f42254j.c(eVar, gVar);
                    if (c10 != null) {
                        h(c10);
                    }
                    return this;
                } catch (k e10) {
                    bVar = (b) e10.a();
                    throw e10;
                } catch (Throwable th2) {
                    th = th2;
                    bVar2 = bVar;
                }
                if (bVar2 != null) {
                    h(bVar2);
                }
                throw th;
            }

            public C0768b r(q qVar) {
                if ((this.f42262b & 2) != 2 || this.f42264d == q.S()) {
                    this.f42264d = qVar;
                } else {
                    this.f42264d = q.t0(this.f42264d).h(qVar).p();
                }
                this.f42262b |= 2;
                return this;
            }

            public C0768b s(c cVar) {
                cVar.getClass();
                this.f42262b |= 1;
                this.f42263c = cVar;
                return this;
            }

            public C0768b t(int i10) {
                this.f42262b |= 4;
                this.f42265e = i10;
                return this;
            }
        }

        public enum c implements j.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);
            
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
                    return IN;
                }
                if (i10 == 1) {
                    return OUT;
                }
                if (i10 == 2) {
                    return INV;
                }
                if (i10 != 3) {
                    return null;
                }
                return STAR;
            }
        }

        static {
            b bVar = new b(true);
            f42253i = bVar;
            bVar.y();
        }

        public static C0768b A(b bVar) {
            return z().h(bVar);
        }

        public static b r() {
            return f42253i;
        }

        private void y() {
            this.f42257d = c.INV;
            this.f42258e = q.S();
            this.f42259f = 0;
        }

        public static C0768b z() {
            return C0768b.n();
        }

        /* renamed from: B */
        public C0768b newBuilderForType() {
            return z();
        }

        /* renamed from: C */
        public C0768b toBuilder() {
            return A(this);
        }

        public void a(f fVar) throws IOException {
            getSerializedSize();
            if ((this.f42256c & 1) == 1) {
                fVar.S(1, this.f42257d.getNumber());
            }
            if ((this.f42256c & 2) == 2) {
                fVar.d0(2, this.f42258e);
            }
            if ((this.f42256c & 4) == 4) {
                fVar.a0(3, this.f42259f);
            }
            fVar.i0(this.f42255b);
        }

        public s<b> getParserForType() {
            return f42254j;
        }

        public int getSerializedSize() {
            int i10 = this.f42261h;
            if (i10 != -1) {
                return i10;
            }
            int i11 = 0;
            if ((this.f42256c & 1) == 1) {
                i11 = 0 + f.h(1, this.f42257d.getNumber());
            }
            if ((this.f42256c & 2) == 2) {
                i11 += f.s(2, this.f42258e);
            }
            if ((this.f42256c & 4) == 4) {
                i11 += f.o(3, this.f42259f);
            }
            int size = i11 + this.f42255b.size();
            this.f42261h = size;
            return size;
        }

        public final boolean isInitialized() {
            byte b10 = this.f42260g;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!w() || t().isInitialized()) {
                this.f42260g = 1;
                return true;
            }
            this.f42260g = 0;
            return false;
        }

        public c s() {
            return this.f42257d;
        }

        public q t() {
            return this.f42258e;
        }

        public int u() {
            return this.f42259f;
        }

        public boolean v() {
            return (this.f42256c & 1) == 1;
        }

        public boolean w() {
            return (this.f42256c & 2) == 2;
        }

        public boolean x() {
            return (this.f42256c & 4) == 4;
        }

        private b(i.b bVar) {
            super(bVar);
            this.f42260g = -1;
            this.f42261h = -1;
            this.f42255b = bVar.f();
        }

        private b(boolean z10) {
            this.f42260g = -1;
            this.f42261h = -1;
            this.f42255b = d.f42670a;
        }

        private b(e eVar, g gVar) throws k {
            this.f42260g = -1;
            this.f42261h = -1;
            y();
            d.b q10 = d.q();
            f J = f.J(q10, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    int K = eVar.K();
                    if (K != 0) {
                        if (K == 8) {
                            int n10 = eVar.n();
                            c valueOf = c.valueOf(n10);
                            if (valueOf == null) {
                                J.o0(K);
                                J.o0(n10);
                            } else {
                                this.f42256c |= 1;
                                this.f42257d = valueOf;
                            }
                        } else if (K == 18) {
                            c v02 = (this.f42256c & 2) == 2 ? this.f42258e.toBuilder() : null;
                            q qVar = (q) eVar.u(q.f42234v, gVar);
                            this.f42258e = qVar;
                            if (v02 != null) {
                                v02.h(qVar);
                                this.f42258e = v02.p();
                            }
                            this.f42256c |= 2;
                        } else if (K == 24) {
                            this.f42256c |= 4;
                            this.f42259f = eVar.s();
                        } else if (!k(eVar, J, gVar, K)) {
                        }
                    }
                    z10 = true;
                } catch (k e10) {
                    throw e10.i(this);
                } catch (IOException e11) {
                    throw new k(e11.getMessage()).i(this);
                } catch (Throwable th2) {
                    try {
                        J.I();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f42255b = q10.m();
                        throw th3;
                    }
                    this.f42255b = q10.m();
                    h();
                    throw th2;
                }
            }
            try {
                J.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f42255b = q10.m();
                throw th4;
            }
            this.f42255b = q10.m();
            h();
        }
    }

    private q(i.c<q, ?> cVar) {
        super(cVar);
        this.f42251s = -1;
        this.f42252t = -1;
        this.f42235c = cVar.f();
    }

    private q(boolean z10) {
        this.f42251s = -1;
        this.f42252t = -1;
        this.f42235c = d.f42670a;
    }

    private q(e eVar, g gVar) throws k {
        this.f42251s = -1;
        this.f42252t = -1;
        r0();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                c cVar = null;
                switch (K) {
                    case 0:
                        z10 = true;
                        break;
                    case 8:
                        this.f42236d |= 4096;
                        this.f42250r = eVar.s();
                        break;
                    case 18:
                        if (!z11 || !true) {
                            this.f42237e = new ArrayList();
                            z11 |= true;
                        }
                        this.f42237e.add(eVar.u(b.f42254j, gVar));
                        break;
                    case 24:
                        this.f42236d |= 1;
                        this.f42238f = eVar.k();
                        break;
                    case 32:
                        this.f42236d |= 2;
                        this.f42239g = eVar.s();
                        break;
                    case 42:
                        cVar = (this.f42236d & 4) == 4 ? this.f42240h.toBuilder() : cVar;
                        q qVar = (q) eVar.u(f42234v, gVar);
                        this.f42240h = qVar;
                        if (cVar != null) {
                            cVar.h(qVar);
                            this.f42240h = cVar.p();
                        }
                        this.f42236d |= 4;
                        break;
                    case 48:
                        this.f42236d |= 16;
                        this.f42242j = eVar.s();
                        break;
                    case 56:
                        this.f42236d |= 32;
                        this.f42243k = eVar.s();
                        break;
                    case 64:
                        this.f42236d |= 8;
                        this.f42241i = eVar.s();
                        break;
                    case 72:
                        this.f42236d |= 64;
                        this.f42244l = eVar.s();
                        break;
                    case 82:
                        cVar = (this.f42236d & 256) == 256 ? this.f42246n.toBuilder() : cVar;
                        q qVar2 = (q) eVar.u(f42234v, gVar);
                        this.f42246n = qVar2;
                        if (cVar != null) {
                            cVar.h(qVar2);
                            this.f42246n = cVar.p();
                        }
                        this.f42236d |= 256;
                        break;
                    case 88:
                        this.f42236d |= 512;
                        this.f42247o = eVar.s();
                        break;
                    case 96:
                        this.f42236d |= 128;
                        this.f42245m = eVar.s();
                        break;
                    case 106:
                        cVar = (this.f42236d & 1024) == 1024 ? this.f42248p.toBuilder() : cVar;
                        q qVar3 = (q) eVar.u(f42234v, gVar);
                        this.f42248p = qVar3;
                        if (cVar != null) {
                            cVar.h(qVar3);
                            this.f42248p = cVar.p();
                        }
                        this.f42236d |= 1024;
                        break;
                    case 112:
                        this.f42236d |= 2048;
                        this.f42249q = eVar.s();
                        break;
                    default:
                        if (k(eVar, J, gVar, K)) {
                            break;
                        }
                        z10 = true;
                        break;
                }
            } catch (k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new k(e11.getMessage()).i(this);
            } catch (Throwable th2) {
                if (z11 && true) {
                    this.f42237e = Collections.unmodifiableList(this.f42237e);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42235c = q10.m();
                    throw th3;
                }
                this.f42235c = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 && true) {
            this.f42237e = Collections.unmodifiableList(this.f42237e);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42235c = q10.m();
            throw th4;
        }
        this.f42235c = q10.m();
        h();
    }
}
