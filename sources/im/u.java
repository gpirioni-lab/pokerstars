package im;

import im.q;
import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class u extends i.d<u> {

    /* renamed from: m  reason: collision with root package name */
    private static final u f42337m;

    /* renamed from: n  reason: collision with root package name */
    public static s<u> f42338n = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42339c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42340d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42341e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f42342f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public q f42343g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f42344h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public q f42345i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f42346j;

    /* renamed from: k  reason: collision with root package name */
    private byte f42347k;

    /* renamed from: l  reason: collision with root package name */
    private int f42348l;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<u> {
        a() {
        }

        /* renamed from: m */
        public u c(e eVar, g gVar) throws k {
            return new u(eVar, gVar);
        }
    }

    public static final class b extends i.c<u, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42349d;

        /* renamed from: e  reason: collision with root package name */
        private int f42350e;

        /* renamed from: f  reason: collision with root package name */
        private int f42351f;

        /* renamed from: g  reason: collision with root package name */
        private q f42352g = q.S();

        /* renamed from: h  reason: collision with root package name */
        private int f42353h;

        /* renamed from: i  reason: collision with root package name */
        private q f42354i = q.S();

        /* renamed from: j  reason: collision with root package name */
        private int f42355j;

        private b() {
            s();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
        }

        public b A(int i10) {
            this.f42349d |= 32;
            this.f42355j = i10;
            return this;
        }

        /* renamed from: o */
        public u build() {
            u p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public u p() {
            u uVar = new u((i.c) this);
            int i10 = this.f42349d;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            int unused = uVar.f42341e = this.f42350e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            int unused2 = uVar.f42342f = this.f42351f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            q unused3 = uVar.f42343g = this.f42352g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            int unused4 = uVar.f42344h = this.f42353h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            q unused5 = uVar.f42345i = this.f42354i;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            int unused6 = uVar.f42346j = this.f42355j;
            int unused7 = uVar.f42340d = i11;
            return uVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        /* renamed from: t */
        public b h(u uVar) {
            if (uVar == u.D()) {
                return this;
            }
            if (uVar.L()) {
                x(uVar.F());
            }
            if (uVar.M()) {
                y(uVar.G());
            }
            if (uVar.N()) {
                v(uVar.H());
            }
            if (uVar.O()) {
                z(uVar.I());
            }
            if (uVar.P()) {
                w(uVar.J());
            }
            if (uVar.Q()) {
                A(uVar.K());
            }
            m(uVar);
            i(f().c(uVar.f42339c));
            return this;
        }

        /* renamed from: u */
        public b g(e eVar, g gVar) throws IOException {
            u uVar;
            u uVar2 = null;
            try {
                u c10 = u.f42338n.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                uVar = (u) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                uVar2 = uVar;
            }
            if (uVar2 != null) {
                h(uVar2);
            }
            throw th;
        }

        public b v(q qVar) {
            if ((this.f42349d & 4) != 4 || this.f42352g == q.S()) {
                this.f42352g = qVar;
            } else {
                this.f42352g = q.t0(this.f42352g).h(qVar).p();
            }
            this.f42349d |= 4;
            return this;
        }

        public b w(q qVar) {
            if ((this.f42349d & 16) != 16 || this.f42354i == q.S()) {
                this.f42354i = qVar;
            } else {
                this.f42354i = q.t0(this.f42354i).h(qVar).p();
            }
            this.f42349d |= 16;
            return this;
        }

        public b x(int i10) {
            this.f42349d |= 1;
            this.f42350e = i10;
            return this;
        }

        public b y(int i10) {
            this.f42349d |= 2;
            this.f42351f = i10;
            return this;
        }

        public b z(int i10) {
            this.f42349d |= 8;
            this.f42353h = i10;
            return this;
        }
    }

    static {
        u uVar = new u(true);
        f42337m = uVar;
        uVar.R();
    }

    public static u D() {
        return f42337m;
    }

    private void R() {
        this.f42341e = 0;
        this.f42342f = 0;
        this.f42343g = q.S();
        this.f42344h = 0;
        this.f42345i = q.S();
        this.f42346j = 0;
    }

    public static b S() {
        return b.r();
    }

    public static b T(u uVar) {
        return S().h(uVar);
    }

    /* renamed from: E */
    public u getDefaultInstanceForType() {
        return f42337m;
    }

    public int F() {
        return this.f42341e;
    }

    public int G() {
        return this.f42342f;
    }

    public q H() {
        return this.f42343g;
    }

    public int I() {
        return this.f42344h;
    }

    public q J() {
        return this.f42345i;
    }

    public int K() {
        return this.f42346j;
    }

    public boolean L() {
        return (this.f42340d & 1) == 1;
    }

    public boolean M() {
        return (this.f42340d & 2) == 2;
    }

    public boolean N() {
        return (this.f42340d & 4) == 4;
    }

    public boolean O() {
        return (this.f42340d & 8) == 8;
    }

    public boolean P() {
        return (this.f42340d & 16) == 16;
    }

    public boolean Q() {
        return (this.f42340d & 32) == 32;
    }

    /* renamed from: U */
    public b newBuilderForType() {
        return S();
    }

    /* renamed from: V */
    public b toBuilder() {
        return T(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42340d & 1) == 1) {
            fVar.a0(1, this.f42341e);
        }
        if ((this.f42340d & 2) == 2) {
            fVar.a0(2, this.f42342f);
        }
        if ((this.f42340d & 4) == 4) {
            fVar.d0(3, this.f42343g);
        }
        if ((this.f42340d & 16) == 16) {
            fVar.d0(4, this.f42345i);
        }
        if ((this.f42340d & 8) == 8) {
            fVar.a0(5, this.f42344h);
        }
        if ((this.f42340d & 32) == 32) {
            fVar.a0(6, this.f42346j);
        }
        t10.a(200, fVar);
        fVar.i0(this.f42339c);
    }

    public s<u> getParserForType() {
        return f42338n;
    }

    public int getSerializedSize() {
        int i10 = this.f42348l;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        if ((this.f42340d & 1) == 1) {
            i11 = 0 + f.o(1, this.f42341e);
        }
        if ((this.f42340d & 2) == 2) {
            i11 += f.o(2, this.f42342f);
        }
        if ((this.f42340d & 4) == 4) {
            i11 += f.s(3, this.f42343g);
        }
        if ((this.f42340d & 16) == 16) {
            i11 += f.s(4, this.f42345i);
        }
        if ((this.f42340d & 8) == 8) {
            i11 += f.o(5, this.f42344h);
        }
        if ((this.f42340d & 32) == 32) {
            i11 += f.o(6, this.f42346j);
        }
        int o10 = i11 + o() + this.f42339c.size();
        this.f42348l = o10;
        return o10;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42347k;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!M()) {
            this.f42347k = 0;
            return false;
        } else if (N() && !H().isInitialized()) {
            this.f42347k = 0;
            return false;
        } else if (P() && !J().isInitialized()) {
            this.f42347k = 0;
            return false;
        } else if (!n()) {
            this.f42347k = 0;
            return false;
        } else {
            this.f42347k = 1;
            return true;
        }
    }

    private u(i.c<u, ?> cVar) {
        super(cVar);
        this.f42347k = -1;
        this.f42348l = -1;
        this.f42339c = cVar.f();
    }

    private u(boolean z10) {
        this.f42347k = -1;
        this.f42348l = -1;
        this.f42339c = d.f42670a;
    }

    private u(e eVar, g gVar) throws k {
        this.f42347k = -1;
        this.f42348l = -1;
        R();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 8) {
                        this.f42340d |= 1;
                        this.f42341e = eVar.s();
                    } else if (K != 16) {
                        q.c cVar = null;
                        if (K == 26) {
                            cVar = (this.f42340d & 4) == 4 ? this.f42343g.toBuilder() : cVar;
                            q qVar = (q) eVar.u(q.f42234v, gVar);
                            this.f42343g = qVar;
                            if (cVar != null) {
                                cVar.h(qVar);
                                this.f42343g = cVar.p();
                            }
                            this.f42340d |= 4;
                        } else if (K == 34) {
                            cVar = (this.f42340d & 16) == 16 ? this.f42345i.toBuilder() : cVar;
                            q qVar2 = (q) eVar.u(q.f42234v, gVar);
                            this.f42345i = qVar2;
                            if (cVar != null) {
                                cVar.h(qVar2);
                                this.f42345i = cVar.p();
                            }
                            this.f42340d |= 16;
                        } else if (K == 40) {
                            this.f42340d |= 8;
                            this.f42344h = eVar.s();
                        } else if (K == 48) {
                            this.f42340d |= 32;
                            this.f42346j = eVar.s();
                        } else if (!k(eVar, J, gVar, K)) {
                        }
                    } else {
                        this.f42340d |= 2;
                        this.f42342f = eVar.s();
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
                    this.f42339c = q10.m();
                    throw th3;
                }
                this.f42339c = q10.m();
                h();
                throw th2;
            }
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42339c = q10.m();
            throw th4;
        }
        this.f42339c = q10.m();
        h();
    }
}
