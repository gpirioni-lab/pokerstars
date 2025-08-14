package im;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class g extends i.d<g> {

    /* renamed from: h  reason: collision with root package name */
    private static final g f42070h;

    /* renamed from: i  reason: collision with root package name */
    public static s<g> f42071i = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42072c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42073d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42074e;

    /* renamed from: f  reason: collision with root package name */
    private byte f42075f;

    /* renamed from: g  reason: collision with root package name */
    private int f42076g;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<g> {
        a() {
        }

        /* renamed from: m */
        public g c(e eVar, kotlin.reflect.jvm.internal.impl.protobuf.g gVar) throws k {
            return new g(eVar, gVar);
        }
    }

    public static final class b extends i.c<g, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42077d;

        /* renamed from: e  reason: collision with root package name */
        private int f42078e;

        private b() {
            s();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
        }

        /* renamed from: o */
        public g build() {
            g p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public g p() {
            g gVar = new g((i.c) this);
            int i10 = 1;
            if ((this.f42077d & 1) != 1) {
                i10 = 0;
            }
            int unused = gVar.f42074e = this.f42078e;
            int unused2 = gVar.f42073d = i10;
            return gVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        /* renamed from: t */
        public b h(g gVar) {
            if (gVar == g.y()) {
                return this;
            }
            if (gVar.B()) {
                v(gVar.A());
            }
            m(gVar);
            i(f().c(gVar.f42072c));
            return this;
        }

        /* renamed from: u */
        public b g(e eVar, kotlin.reflect.jvm.internal.impl.protobuf.g gVar) throws IOException {
            g gVar2;
            g gVar3 = null;
            try {
                g c10 = g.f42071i.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                gVar2 = (g) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                gVar3 = gVar2;
            }
            if (gVar3 != null) {
                h(gVar3);
            }
            throw th;
        }

        public b v(int i10) {
            this.f42077d |= 1;
            this.f42078e = i10;
            return this;
        }
    }

    static {
        g gVar = new g(true);
        f42070h = gVar;
        gVar.C();
    }

    private void C() {
        this.f42074e = 0;
    }

    public static b D() {
        return b.r();
    }

    public static b E(g gVar) {
        return D().h(gVar);
    }

    public static g y() {
        return f42070h;
    }

    public int A() {
        return this.f42074e;
    }

    public boolean B() {
        return (this.f42073d & 1) == 1;
    }

    /* renamed from: F */
    public b newBuilderForType() {
        return D();
    }

    /* renamed from: G */
    public b toBuilder() {
        return E(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42073d & 1) == 1) {
            fVar.a0(1, this.f42074e);
        }
        t10.a(200, fVar);
        fVar.i0(this.f42072c);
    }

    public s<g> getParserForType() {
        return f42071i;
    }

    public int getSerializedSize() {
        int i10 = this.f42076g;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        if ((this.f42073d & 1) == 1) {
            i11 = 0 + f.o(1, this.f42074e);
        }
        int o10 = i11 + o() + this.f42072c.size();
        this.f42076g = o10;
        return o10;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42075f;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!n()) {
            this.f42075f = 0;
            return false;
        }
        this.f42075f = 1;
        return true;
    }

    /* renamed from: z */
    public g getDefaultInstanceForType() {
        return f42070h;
    }

    private g(i.c<g, ?> cVar) {
        super(cVar);
        this.f42075f = -1;
        this.f42076g = -1;
        this.f42072c = cVar.f();
    }

    private g(boolean z10) {
        this.f42075f = -1;
        this.f42076g = -1;
        this.f42072c = d.f42670a;
    }

    private g(e eVar, kotlin.reflect.jvm.internal.impl.protobuf.g gVar) throws k {
        this.f42075f = -1;
        this.f42076g = -1;
        C();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 8) {
                        this.f42073d |= 1;
                        this.f42074e = eVar.s();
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
                    this.f42072c = q10.m();
                    throw th3;
                }
                this.f42072c = q10.m();
                h();
                throw th2;
            }
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42072c = q10.m();
            throw th4;
        }
        this.f42072c = q10.m();
        h();
    }
}
