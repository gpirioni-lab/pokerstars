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

public final class o extends i implements r {

    /* renamed from: f  reason: collision with root package name */
    private static final o f42204f;

    /* renamed from: g  reason: collision with root package name */
    public static s<o> f42205g = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final d f42206b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List<c> f42207c;

    /* renamed from: d  reason: collision with root package name */
    private byte f42208d;

    /* renamed from: e  reason: collision with root package name */
    private int f42209e;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<o> {
        a() {
        }

        /* renamed from: m */
        public o c(e eVar, g gVar) throws k {
            return new o(eVar, gVar);
        }
    }

    public static final class b extends i.b<o, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42210b;

        /* renamed from: c  reason: collision with root package name */
        private List<c> f42211c = Collections.emptyList();

        private b() {
            p();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
            if ((this.f42210b & 1) != 1) {
                this.f42211c = new ArrayList(this.f42211c);
                this.f42210b |= 1;
            }
        }

        private void p() {
        }

        /* renamed from: k */
        public o build() {
            o l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public o l() {
            o oVar = new o((i.b) this);
            if ((this.f42210b & 1) == 1) {
                this.f42211c = Collections.unmodifiableList(this.f42211c);
                this.f42210b &= -2;
            }
            List unused = oVar.f42207c = this.f42211c;
            return oVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        /* renamed from: q */
        public b h(o oVar) {
            if (oVar == o.p()) {
                return this;
            }
            if (!oVar.f42207c.isEmpty()) {
                if (this.f42211c.isEmpty()) {
                    this.f42211c = oVar.f42207c;
                    this.f42210b &= -2;
                } else {
                    o();
                    this.f42211c.addAll(oVar.f42207c);
                }
            }
            i(f().c(oVar.f42206b));
            return this;
        }

        /* renamed from: r */
        public b g(e eVar, g gVar) throws IOException {
            o oVar;
            o oVar2 = null;
            try {
                o c10 = o.f42205g.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                oVar = (o) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                oVar2 = oVar;
            }
            if (oVar2 != null) {
                h(oVar2);
            }
            throw th;
        }
    }

    static {
        o oVar = new o(true);
        f42204f = oVar;
        oVar.s();
    }

    public static o p() {
        return f42204f;
    }

    private void s() {
        this.f42207c = Collections.emptyList();
    }

    public static b t() {
        return b.n();
    }

    public static b u(o oVar) {
        return t().h(oVar);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f42207c.size(); i10++) {
            fVar.d0(1, this.f42207c.get(i10));
        }
        fVar.i0(this.f42206b);
    }

    public s<o> getParserForType() {
        return f42205g;
    }

    public int getSerializedSize() {
        int i10 = this.f42209e;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42207c.size(); i12++) {
            i11 += f.s(1, this.f42207c.get(i12));
        }
        int size = i11 + this.f42206b.size();
        this.f42209e = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42208d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < r(); i10++) {
            if (!q(i10).isInitialized()) {
                this.f42208d = 0;
                return false;
            }
        }
        this.f42208d = 1;
        return true;
    }

    public c q(int i10) {
        return this.f42207c.get(i10);
    }

    public int r() {
        return this.f42207c.size();
    }

    /* renamed from: v */
    public b newBuilderForType() {
        return t();
    }

    /* renamed from: w */
    public b toBuilder() {
        return u(this);
    }

    public static final class c extends i implements r {

        /* renamed from: i  reason: collision with root package name */
        private static final c f42212i;

        /* renamed from: j  reason: collision with root package name */
        public static s<c> f42213j = new a();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final d f42214b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f42215c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f42216d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f42217e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public C0767c f42218f;

        /* renamed from: g  reason: collision with root package name */
        private byte f42219g;

        /* renamed from: h  reason: collision with root package name */
        private int f42220h;

        static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
            a() {
            }

            /* renamed from: m */
            public c c(e eVar, g gVar) throws k {
                return new c(eVar, gVar);
            }
        }

        public static final class b extends i.b<c, b> implements r {

            /* renamed from: b  reason: collision with root package name */
            private int f42221b;

            /* renamed from: c  reason: collision with root package name */
            private int f42222c = -1;

            /* renamed from: d  reason: collision with root package name */
            private int f42223d;

            /* renamed from: e  reason: collision with root package name */
            private C0767c f42224e = C0767c.PACKAGE;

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
            public c build() {
                c l10 = l();
                if (l10.isInitialized()) {
                    return l10;
                }
                throw a.C0781a.c(l10);
            }

            public c l() {
                c cVar = new c((i.b) this);
                int i10 = this.f42221b;
                int i11 = 1;
                if ((i10 & 1) != 1) {
                    i11 = 0;
                }
                int unused = cVar.f42216d = this.f42222c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                int unused2 = cVar.f42217e = this.f42223d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                C0767c unused3 = cVar.f42218f = this.f42224e;
                int unused4 = cVar.f42215c = i11;
                return cVar;
            }

            /* renamed from: m */
            public b e() {
                return n().h(l());
            }

            /* renamed from: p */
            public b h(c cVar) {
                if (cVar == c.r()) {
                    return this;
                }
                if (cVar.w()) {
                    s(cVar.t());
                }
                if (cVar.x()) {
                    t(cVar.u());
                }
                if (cVar.v()) {
                    r(cVar.s());
                }
                i(f().c(cVar.f42214b));
                return this;
            }

            /* renamed from: q */
            public b g(e eVar, g gVar) throws IOException {
                c cVar;
                c cVar2 = null;
                try {
                    c c10 = c.f42213j.c(eVar, gVar);
                    if (c10 != null) {
                        h(c10);
                    }
                    return this;
                } catch (k e10) {
                    cVar = (c) e10.a();
                    throw e10;
                } catch (Throwable th2) {
                    th = th2;
                    cVar2 = cVar;
                }
                if (cVar2 != null) {
                    h(cVar2);
                }
                throw th;
            }

            public b r(C0767c cVar) {
                cVar.getClass();
                this.f42221b |= 4;
                this.f42224e = cVar;
                return this;
            }

            public b s(int i10) {
                this.f42221b |= 1;
                this.f42222c = i10;
                return this;
            }

            public b t(int i10) {
                this.f42221b |= 2;
                this.f42223d = i10;
                return this;
            }
        }

        /* renamed from: im.o$c$c  reason: collision with other inner class name */
        public enum C0767c implements j.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);
            
            private static j.b<C0767c> internalValueMap;
            private final int value;

            /* renamed from: im.o$c$c$a */
            static class a implements j.b<C0767c> {
                a() {
                }

                /* renamed from: a */
                public C0767c findValueByNumber(int i10) {
                    return C0767c.valueOf(i10);
                }
            }

            static {
                internalValueMap = new a();
            }

            private C0767c(int i10, int i11) {
                this.value = i11;
            }

            public final int getNumber() {
                return this.value;
            }

            public static C0767c valueOf(int i10) {
                if (i10 == 0) {
                    return CLASS;
                }
                if (i10 == 1) {
                    return PACKAGE;
                }
                if (i10 != 2) {
                    return null;
                }
                return LOCAL;
            }
        }

        static {
            c cVar = new c(true);
            f42212i = cVar;
            cVar.y();
        }

        public static b A(c cVar) {
            return z().h(cVar);
        }

        public static c r() {
            return f42212i;
        }

        private void y() {
            this.f42216d = -1;
            this.f42217e = 0;
            this.f42218f = C0767c.PACKAGE;
        }

        public static b z() {
            return b.n();
        }

        /* renamed from: B */
        public b newBuilderForType() {
            return z();
        }

        /* renamed from: C */
        public b toBuilder() {
            return A(this);
        }

        public void a(f fVar) throws IOException {
            getSerializedSize();
            if ((this.f42215c & 1) == 1) {
                fVar.a0(1, this.f42216d);
            }
            if ((this.f42215c & 2) == 2) {
                fVar.a0(2, this.f42217e);
            }
            if ((this.f42215c & 4) == 4) {
                fVar.S(3, this.f42218f.getNumber());
            }
            fVar.i0(this.f42214b);
        }

        public s<c> getParserForType() {
            return f42213j;
        }

        public int getSerializedSize() {
            int i10 = this.f42220h;
            if (i10 != -1) {
                return i10;
            }
            int i11 = 0;
            if ((this.f42215c & 1) == 1) {
                i11 = 0 + f.o(1, this.f42216d);
            }
            if ((this.f42215c & 2) == 2) {
                i11 += f.o(2, this.f42217e);
            }
            if ((this.f42215c & 4) == 4) {
                i11 += f.h(3, this.f42218f.getNumber());
            }
            int size = i11 + this.f42214b.size();
            this.f42220h = size;
            return size;
        }

        public final boolean isInitialized() {
            byte b10 = this.f42219g;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!x()) {
                this.f42219g = 0;
                return false;
            }
            this.f42219g = 1;
            return true;
        }

        public C0767c s() {
            return this.f42218f;
        }

        public int t() {
            return this.f42216d;
        }

        public int u() {
            return this.f42217e;
        }

        public boolean v() {
            return (this.f42215c & 4) == 4;
        }

        public boolean w() {
            return (this.f42215c & 1) == 1;
        }

        public boolean x() {
            return (this.f42215c & 2) == 2;
        }

        private c(i.b bVar) {
            super(bVar);
            this.f42219g = -1;
            this.f42220h = -1;
            this.f42214b = bVar.f();
        }

        private c(boolean z10) {
            this.f42219g = -1;
            this.f42220h = -1;
            this.f42214b = d.f42670a;
        }

        private c(e eVar, g gVar) throws k {
            this.f42219g = -1;
            this.f42220h = -1;
            y();
            d.b q10 = d.q();
            f J = f.J(q10, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    int K = eVar.K();
                    if (K != 0) {
                        if (K == 8) {
                            this.f42215c |= 1;
                            this.f42216d = eVar.s();
                        } else if (K == 16) {
                            this.f42215c |= 2;
                            this.f42217e = eVar.s();
                        } else if (K == 24) {
                            int n10 = eVar.n();
                            C0767c valueOf = C0767c.valueOf(n10);
                            if (valueOf == null) {
                                J.o0(K);
                                J.o0(n10);
                            } else {
                                this.f42215c |= 4;
                                this.f42218f = valueOf;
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
                        this.f42214b = q10.m();
                        throw th3;
                    }
                    this.f42214b = q10.m();
                    h();
                    throw th2;
                }
            }
            try {
                J.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f42214b = q10.m();
                throw th4;
            }
            this.f42214b = q10.m();
            h();
        }
    }

    private o(i.b bVar) {
        super(bVar);
        this.f42208d = -1;
        this.f42209e = -1;
        this.f42206b = bVar.f();
    }

    private o(boolean z10) {
        this.f42208d = -1;
        this.f42209e = -1;
        this.f42206b = d.f42670a;
    }

    private o(e eVar, g gVar) throws k {
        this.f42208d = -1;
        this.f42209e = -1;
        s();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 10) {
                        if (!z11 || !true) {
                            this.f42207c = new ArrayList();
                            z11 |= true;
                        }
                        this.f42207c.add(eVar.u(c.f42213j, gVar));
                    } else if (!k(eVar, J, gVar, K)) {
                    }
                }
                z10 = true;
            } catch (k e10) {
                throw e10.i(this);
            } catch (IOException e11) {
                throw new k(e11.getMessage()).i(this);
            } catch (Throwable th2) {
                if (z11 && true) {
                    this.f42207c = Collections.unmodifiableList(this.f42207c);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42206b = q10.m();
                    throw th3;
                }
                this.f42206b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 && true) {
            this.f42207c = Collections.unmodifiableList(this.f42207c);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42206b = q10.m();
            throw th4;
        }
        this.f42206b = q10.m();
        h();
    }
}
