package im;

import java.io.IOException;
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

public final class v extends i implements r {

    /* renamed from: l  reason: collision with root package name */
    private static final v f42356l;

    /* renamed from: m  reason: collision with root package name */
    public static s<v> f42357m = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.protobuf.d f42358b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f42359c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42360d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42361e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public c f42362f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public int f42363g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public int f42364h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public d f42365i;

    /* renamed from: j  reason: collision with root package name */
    private byte f42366j;

    /* renamed from: k  reason: collision with root package name */
    private int f42367k;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<v> {
        a() {
        }

        /* renamed from: m */
        public v c(e eVar, g gVar) throws k {
            return new v(eVar, gVar);
        }
    }

    public static final class b extends i.b<v, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42368b;

        /* renamed from: c  reason: collision with root package name */
        private int f42369c;

        /* renamed from: d  reason: collision with root package name */
        private int f42370d;

        /* renamed from: e  reason: collision with root package name */
        private c f42371e = c.ERROR;

        /* renamed from: f  reason: collision with root package name */
        private int f42372f;

        /* renamed from: g  reason: collision with root package name */
        private int f42373g;

        /* renamed from: h  reason: collision with root package name */
        private d f42374h = d.LANGUAGE_VERSION;

        private b() {
            o();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
        }

        /* renamed from: k */
        public v build() {
            v l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public v l() {
            v vVar = new v((i.b) this);
            int i10 = this.f42368b;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            int unused = vVar.f42360d = this.f42369c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            int unused2 = vVar.f42361e = this.f42370d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c unused3 = vVar.f42362f = this.f42371e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            int unused4 = vVar.f42363g = this.f42372f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            int unused5 = vVar.f42364h = this.f42373g;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            d unused6 = vVar.f42365i = this.f42374h;
            int unused7 = vVar.f42359c = i11;
            return vVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        /* renamed from: p */
        public b h(v vVar) {
            if (vVar == v.u()) {
                return this;
            }
            if (vVar.E()) {
                u(vVar.y());
            }
            if (vVar.F()) {
                v(vVar.z());
            }
            if (vVar.C()) {
                s(vVar.w());
            }
            if (vVar.B()) {
                r(vVar.v());
            }
            if (vVar.D()) {
                t(vVar.x());
            }
            if (vVar.G()) {
                w(vVar.A());
            }
            i(f().c(vVar.f42358b));
            return this;
        }

        /* renamed from: q */
        public b g(e eVar, g gVar) throws IOException {
            v vVar;
            v vVar2 = null;
            try {
                v c10 = v.f42357m.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                vVar = (v) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                vVar2 = vVar;
            }
            if (vVar2 != null) {
                h(vVar2);
            }
            throw th;
        }

        public b r(int i10) {
            this.f42368b |= 8;
            this.f42372f = i10;
            return this;
        }

        public b s(c cVar) {
            cVar.getClass();
            this.f42368b |= 4;
            this.f42371e = cVar;
            return this;
        }

        public b t(int i10) {
            this.f42368b |= 16;
            this.f42373g = i10;
            return this;
        }

        public b u(int i10) {
            this.f42368b |= 1;
            this.f42369c = i10;
            return this;
        }

        public b v(int i10) {
            this.f42368b |= 2;
            this.f42370d = i10;
            return this;
        }

        public b w(d dVar) {
            dVar.getClass();
            this.f42368b |= 32;
            this.f42374h = dVar;
            return this;
        }
    }

    public enum c implements j.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);
        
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
                return WARNING;
            }
            if (i10 == 1) {
                return ERROR;
            }
            if (i10 != 2) {
                return null;
            }
            return HIDDEN;
        }
    }

    public enum d implements j.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);
        
        private static j.b<d> internalValueMap;
        private final int value;

        static class a implements j.b<d> {
            a() {
            }

            /* renamed from: a */
            public d findValueByNumber(int i10) {
                return d.valueOf(i10);
            }
        }

        static {
            internalValueMap = new a();
        }

        private d(int i10, int i11) {
            this.value = i11;
        }

        public final int getNumber() {
            return this.value;
        }

        public static d valueOf(int i10) {
            if (i10 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i10 == 1) {
                return COMPILER_VERSION;
            }
            if (i10 != 2) {
                return null;
            }
            return API_VERSION;
        }
    }

    static {
        v vVar = new v(true);
        f42356l = vVar;
        vVar.H();
    }

    private void H() {
        this.f42360d = 0;
        this.f42361e = 0;
        this.f42362f = c.ERROR;
        this.f42363g = 0;
        this.f42364h = 0;
        this.f42365i = d.LANGUAGE_VERSION;
    }

    public static b I() {
        return b.n();
    }

    public static b J(v vVar) {
        return I().h(vVar);
    }

    public static v u() {
        return f42356l;
    }

    public d A() {
        return this.f42365i;
    }

    public boolean B() {
        return (this.f42359c & 8) == 8;
    }

    public boolean C() {
        return (this.f42359c & 4) == 4;
    }

    public boolean D() {
        return (this.f42359c & 16) == 16;
    }

    public boolean E() {
        return (this.f42359c & 1) == 1;
    }

    public boolean F() {
        return (this.f42359c & 2) == 2;
    }

    public boolean G() {
        return (this.f42359c & 32) == 32;
    }

    /* renamed from: K */
    public b newBuilderForType() {
        return I();
    }

    /* renamed from: L */
    public b toBuilder() {
        return J(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        if ((this.f42359c & 1) == 1) {
            fVar.a0(1, this.f42360d);
        }
        if ((this.f42359c & 2) == 2) {
            fVar.a0(2, this.f42361e);
        }
        if ((this.f42359c & 4) == 4) {
            fVar.S(3, this.f42362f.getNumber());
        }
        if ((this.f42359c & 8) == 8) {
            fVar.a0(4, this.f42363g);
        }
        if ((this.f42359c & 16) == 16) {
            fVar.a0(5, this.f42364h);
        }
        if ((this.f42359c & 32) == 32) {
            fVar.S(6, this.f42365i.getNumber());
        }
        fVar.i0(this.f42358b);
    }

    public s<v> getParserForType() {
        return f42357m;
    }

    public int getSerializedSize() {
        int i10 = this.f42367k;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        if ((this.f42359c & 1) == 1) {
            i11 = 0 + f.o(1, this.f42360d);
        }
        if ((this.f42359c & 2) == 2) {
            i11 += f.o(2, this.f42361e);
        }
        if ((this.f42359c & 4) == 4) {
            i11 += f.h(3, this.f42362f.getNumber());
        }
        if ((this.f42359c & 8) == 8) {
            i11 += f.o(4, this.f42363g);
        }
        if ((this.f42359c & 16) == 16) {
            i11 += f.o(5, this.f42364h);
        }
        if ((this.f42359c & 32) == 32) {
            i11 += f.h(6, this.f42365i.getNumber());
        }
        int size = i11 + this.f42358b.size();
        this.f42367k = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42366j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f42366j = 1;
        return true;
    }

    public int v() {
        return this.f42363g;
    }

    public c w() {
        return this.f42362f;
    }

    public int x() {
        return this.f42364h;
    }

    public int y() {
        return this.f42360d;
    }

    public int z() {
        return this.f42361e;
    }

    private v(i.b bVar) {
        super(bVar);
        this.f42366j = -1;
        this.f42367k = -1;
        this.f42358b = bVar.f();
    }

    private v(boolean z10) {
        this.f42366j = -1;
        this.f42367k = -1;
        this.f42358b = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
    }

    private v(e eVar, g gVar) throws k {
        this.f42366j = -1;
        this.f42367k = -1;
        H();
        d.b q10 = kotlin.reflect.jvm.internal.impl.protobuf.d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 8) {
                        this.f42359c |= 1;
                        this.f42360d = eVar.s();
                    } else if (K == 16) {
                        this.f42359c |= 2;
                        this.f42361e = eVar.s();
                    } else if (K == 24) {
                        int n10 = eVar.n();
                        c valueOf = c.valueOf(n10);
                        if (valueOf == null) {
                            J.o0(K);
                            J.o0(n10);
                        } else {
                            this.f42359c |= 4;
                            this.f42362f = valueOf;
                        }
                    } else if (K == 32) {
                        this.f42359c |= 8;
                        this.f42363g = eVar.s();
                    } else if (K == 40) {
                        this.f42359c |= 16;
                        this.f42364h = eVar.s();
                    } else if (K == 48) {
                        int n11 = eVar.n();
                        d valueOf2 = d.valueOf(n11);
                        if (valueOf2 == null) {
                            J.o0(K);
                            J.o0(n11);
                        } else {
                            this.f42359c |= 32;
                            this.f42365i = valueOf2;
                        }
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
                    this.f42358b = q10.m();
                    throw th3;
                }
                this.f42358b = q10.m();
                h();
                throw th2;
            }
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42358b = q10.m();
            throw th4;
        }
        this.f42358b = q10.m();
        h();
    }
}
