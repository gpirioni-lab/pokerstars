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

public final class b extends i implements r {

    /* renamed from: h  reason: collision with root package name */
    private static final b f41936h;

    /* renamed from: i  reason: collision with root package name */
    public static s<b> f41937i = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final d f41938b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f41939c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f41940d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<C0762b> f41941e;

    /* renamed from: f  reason: collision with root package name */
    private byte f41942f;

    /* renamed from: g  reason: collision with root package name */
    private int f41943g;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<b> {
        a() {
        }

        /* renamed from: m */
        public b c(e eVar, g gVar) throws k {
            return new b(eVar, gVar);
        }
    }

    /* renamed from: im.b$b  reason: collision with other inner class name */
    public static final class C0762b extends i implements r {

        /* renamed from: h  reason: collision with root package name */
        private static final C0762b f41944h;

        /* renamed from: i  reason: collision with root package name */
        public static s<C0762b> f41945i = new a();
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final d f41946b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f41947c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f41948d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public c f41949e;

        /* renamed from: f  reason: collision with root package name */
        private byte f41950f;

        /* renamed from: g  reason: collision with root package name */
        private int f41951g;

        /* renamed from: im.b$b$a */
        static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<C0762b> {
            a() {
            }

            /* renamed from: m */
            public C0762b c(e eVar, g gVar) throws k {
                return new C0762b(eVar, gVar);
            }
        }

        /* renamed from: im.b$b$b  reason: collision with other inner class name */
        public static final class C0763b extends i.b<C0762b, C0763b> implements r {

            /* renamed from: b  reason: collision with root package name */
            private int f41952b;

            /* renamed from: c  reason: collision with root package name */
            private int f41953c;

            /* renamed from: d  reason: collision with root package name */
            private c f41954d = c.G();

            private C0763b() {
                o();
            }

            /* access modifiers changed from: private */
            public static C0763b n() {
                return new C0763b();
            }

            private void o() {
            }

            /* renamed from: k */
            public C0762b build() {
                C0762b l10 = l();
                if (l10.isInitialized()) {
                    return l10;
                }
                throw a.C0781a.c(l10);
            }

            public C0762b l() {
                C0762b bVar = new C0762b((i.b) this);
                int i10 = this.f41952b;
                int i11 = 1;
                if ((i10 & 1) != 1) {
                    i11 = 0;
                }
                int unused = bVar.f41948d = this.f41953c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                c unused2 = bVar.f41949e = this.f41954d;
                int unused3 = bVar.f41947c = i11;
                return bVar;
            }

            /* renamed from: m */
            public C0763b e() {
                return n().h(l());
            }

            /* renamed from: p */
            public C0763b h(C0762b bVar) {
                if (bVar == C0762b.q()) {
                    return this;
                }
                if (bVar.t()) {
                    s(bVar.r());
                }
                if (bVar.u()) {
                    r(bVar.s());
                }
                i(f().c(bVar.f41946b));
                return this;
            }

            /* renamed from: q */
            public C0763b g(e eVar, g gVar) throws IOException {
                C0762b bVar;
                C0762b bVar2 = null;
                try {
                    C0762b c10 = C0762b.f41945i.c(eVar, gVar);
                    if (c10 != null) {
                        h(c10);
                    }
                    return this;
                } catch (k e10) {
                    bVar = (C0762b) e10.a();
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

            public C0763b r(c cVar) {
                if ((this.f41952b & 2) != 2 || this.f41954d == c.G()) {
                    this.f41954d = cVar;
                } else {
                    this.f41954d = c.a0(this.f41954d).h(cVar).l();
                }
                this.f41952b |= 2;
                return this;
            }

            public C0763b s(int i10) {
                this.f41952b |= 1;
                this.f41953c = i10;
                return this;
            }
        }

        static {
            C0762b bVar = new C0762b(true);
            f41944h = bVar;
            bVar.v();
        }

        public static C0762b q() {
            return f41944h;
        }

        private void v() {
            this.f41948d = 0;
            this.f41949e = c.G();
        }

        public static C0763b w() {
            return C0763b.n();
        }

        public static C0763b x(C0762b bVar) {
            return w().h(bVar);
        }

        public void a(f fVar) throws IOException {
            getSerializedSize();
            if ((this.f41947c & 1) == 1) {
                fVar.a0(1, this.f41948d);
            }
            if ((this.f41947c & 2) == 2) {
                fVar.d0(2, this.f41949e);
            }
            fVar.i0(this.f41946b);
        }

        public s<C0762b> getParserForType() {
            return f41945i;
        }

        public int getSerializedSize() {
            int i10 = this.f41951g;
            if (i10 != -1) {
                return i10;
            }
            int i11 = 0;
            if ((this.f41947c & 1) == 1) {
                i11 = 0 + f.o(1, this.f41948d);
            }
            if ((this.f41947c & 2) == 2) {
                i11 += f.s(2, this.f41949e);
            }
            int size = i11 + this.f41946b.size();
            this.f41951g = size;
            return size;
        }

        public final boolean isInitialized() {
            byte b10 = this.f41950f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!t()) {
                this.f41950f = 0;
                return false;
            } else if (!u()) {
                this.f41950f = 0;
                return false;
            } else if (!s().isInitialized()) {
                this.f41950f = 0;
                return false;
            } else {
                this.f41950f = 1;
                return true;
            }
        }

        public int r() {
            return this.f41948d;
        }

        public c s() {
            return this.f41949e;
        }

        public boolean t() {
            return (this.f41947c & 1) == 1;
        }

        public boolean u() {
            return (this.f41947c & 2) == 2;
        }

        /* renamed from: y */
        public C0763b newBuilderForType() {
            return w();
        }

        /* renamed from: z */
        public C0763b toBuilder() {
            return x(this);
        }

        /* renamed from: im.b$b$c */
        public static final class c extends i implements r {

            /* renamed from: q  reason: collision with root package name */
            private static final c f41955q;

            /* renamed from: r  reason: collision with root package name */
            public static s<c> f41956r = new a();
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public final d f41957b;
            /* access modifiers changed from: private */

            /* renamed from: c  reason: collision with root package name */
            public int f41958c;
            /* access modifiers changed from: private */

            /* renamed from: d  reason: collision with root package name */
            public C0765c f41959d;
            /* access modifiers changed from: private */

            /* renamed from: e  reason: collision with root package name */
            public long f41960e;
            /* access modifiers changed from: private */

            /* renamed from: f  reason: collision with root package name */
            public float f41961f;
            /* access modifiers changed from: private */

            /* renamed from: g  reason: collision with root package name */
            public double f41962g;
            /* access modifiers changed from: private */

            /* renamed from: h  reason: collision with root package name */
            public int f41963h;
            /* access modifiers changed from: private */

            /* renamed from: i  reason: collision with root package name */
            public int f41964i;
            /* access modifiers changed from: private */

            /* renamed from: j  reason: collision with root package name */
            public int f41965j;
            /* access modifiers changed from: private */

            /* renamed from: k  reason: collision with root package name */
            public b f41966k;
            /* access modifiers changed from: private */

            /* renamed from: l  reason: collision with root package name */
            public List<c> f41967l;
            /* access modifiers changed from: private */

            /* renamed from: m  reason: collision with root package name */
            public int f41968m;
            /* access modifiers changed from: private */

            /* renamed from: n  reason: collision with root package name */
            public int f41969n;

            /* renamed from: o  reason: collision with root package name */
            private byte f41970o;

            /* renamed from: p  reason: collision with root package name */
            private int f41971p;

            /* renamed from: im.b$b$c$a */
            static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<c> {
                a() {
                }

                /* renamed from: m */
                public c c(e eVar, g gVar) throws k {
                    return new c(eVar, gVar);
                }
            }

            /* renamed from: im.b$b$c$b  reason: collision with other inner class name */
            public static final class C0764b extends i.b<c, C0764b> implements r {

                /* renamed from: b  reason: collision with root package name */
                private int f41972b;

                /* renamed from: c  reason: collision with root package name */
                private C0765c f41973c = C0765c.BYTE;

                /* renamed from: d  reason: collision with root package name */
                private long f41974d;

                /* renamed from: e  reason: collision with root package name */
                private float f41975e;

                /* renamed from: f  reason: collision with root package name */
                private double f41976f;

                /* renamed from: g  reason: collision with root package name */
                private int f41977g;

                /* renamed from: h  reason: collision with root package name */
                private int f41978h;

                /* renamed from: i  reason: collision with root package name */
                private int f41979i;

                /* renamed from: j  reason: collision with root package name */
                private b f41980j = b.u();

                /* renamed from: k  reason: collision with root package name */
                private List<c> f41981k = Collections.emptyList();

                /* renamed from: l  reason: collision with root package name */
                private int f41982l;

                /* renamed from: m  reason: collision with root package name */
                private int f41983m;

                private C0764b() {
                    p();
                }

                /* access modifiers changed from: private */
                public static C0764b n() {
                    return new C0764b();
                }

                private void o() {
                    if ((this.f41972b & 256) != 256) {
                        this.f41981k = new ArrayList(this.f41981k);
                        this.f41972b |= 256;
                    }
                }

                private void p() {
                }

                public C0764b A(int i10) {
                    this.f41972b |= 16;
                    this.f41977g = i10;
                    return this;
                }

                public C0764b B(C0765c cVar) {
                    cVar.getClass();
                    this.f41972b |= 1;
                    this.f41973c = cVar;
                    return this;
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
                    int i10 = this.f41972b;
                    int i11 = 1;
                    if ((i10 & 1) != 1) {
                        i11 = 0;
                    }
                    C0765c unused = cVar.f41959d = this.f41973c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    long unused2 = cVar.f41960e = this.f41974d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    float unused3 = cVar.f41961f = this.f41975e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    double unused4 = cVar.f41962g = this.f41976f;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    int unused5 = cVar.f41963h = this.f41977g;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    int unused6 = cVar.f41964i = this.f41978h;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    int unused7 = cVar.f41965j = this.f41979i;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    b unused8 = cVar.f41966k = this.f41980j;
                    if ((this.f41972b & 256) == 256) {
                        this.f41981k = Collections.unmodifiableList(this.f41981k);
                        this.f41972b &= -257;
                    }
                    List unused9 = cVar.f41967l = this.f41981k;
                    if ((i10 & 512) == 512) {
                        i11 |= 256;
                    }
                    int unused10 = cVar.f41968m = this.f41982l;
                    if ((i10 & 1024) == 1024) {
                        i11 |= 512;
                    }
                    int unused11 = cVar.f41969n = this.f41983m;
                    int unused12 = cVar.f41958c = i11;
                    return cVar;
                }

                /* renamed from: m */
                public C0764b e() {
                    return n().h(l());
                }

                public C0764b q(b bVar) {
                    if ((this.f41972b & 128) != 128 || this.f41980j == b.u()) {
                        this.f41980j = bVar;
                    } else {
                        this.f41980j = b.z(this.f41980j).h(bVar).l();
                    }
                    this.f41972b |= 128;
                    return this;
                }

                /* renamed from: r */
                public C0764b h(c cVar) {
                    if (cVar == c.G()) {
                        return this;
                    }
                    if (cVar.X()) {
                        B(cVar.N());
                    }
                    if (cVar.V()) {
                        z(cVar.L());
                    }
                    if (cVar.U()) {
                        y(cVar.K());
                    }
                    if (cVar.R()) {
                        v(cVar.H());
                    }
                    if (cVar.W()) {
                        A(cVar.M());
                    }
                    if (cVar.Q()) {
                        u(cVar.F());
                    }
                    if (cVar.S()) {
                        w(cVar.I());
                    }
                    if (cVar.O()) {
                        q(cVar.A());
                    }
                    if (!cVar.f41967l.isEmpty()) {
                        if (this.f41981k.isEmpty()) {
                            this.f41981k = cVar.f41967l;
                            this.f41972b &= -257;
                        } else {
                            o();
                            this.f41981k.addAll(cVar.f41967l);
                        }
                    }
                    if (cVar.P()) {
                        t(cVar.B());
                    }
                    if (cVar.T()) {
                        x(cVar.J());
                    }
                    i(f().c(cVar.f41957b));
                    return this;
                }

                /* renamed from: s */
                public C0764b g(e eVar, g gVar) throws IOException {
                    c cVar;
                    c cVar2 = null;
                    try {
                        c c10 = c.f41956r.c(eVar, gVar);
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

                public C0764b t(int i10) {
                    this.f41972b |= 512;
                    this.f41982l = i10;
                    return this;
                }

                public C0764b u(int i10) {
                    this.f41972b |= 32;
                    this.f41978h = i10;
                    return this;
                }

                public C0764b v(double d10) {
                    this.f41972b |= 8;
                    this.f41976f = d10;
                    return this;
                }

                public C0764b w(int i10) {
                    this.f41972b |= 64;
                    this.f41979i = i10;
                    return this;
                }

                public C0764b x(int i10) {
                    this.f41972b |= 1024;
                    this.f41983m = i10;
                    return this;
                }

                public C0764b y(float f10) {
                    this.f41972b |= 4;
                    this.f41975e = f10;
                    return this;
                }

                public C0764b z(long j10) {
                    this.f41972b |= 2;
                    this.f41974d = j10;
                    return this;
                }
            }

            /* renamed from: im.b$b$c$c  reason: collision with other inner class name */
            public enum C0765c implements j.a {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);
                
                private static j.b<C0765c> internalValueMap;
                private final int value;

                /* renamed from: im.b$b$c$c$a */
                static class a implements j.b<C0765c> {
                    a() {
                    }

                    /* renamed from: a */
                    public C0765c findValueByNumber(int i10) {
                        return C0765c.valueOf(i10);
                    }
                }

                static {
                    internalValueMap = new a();
                }

                private C0765c(int i10, int i11) {
                    this.value = i11;
                }

                public final int getNumber() {
                    return this.value;
                }

                public static C0765c valueOf(int i10) {
                    switch (i10) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }
            }

            static {
                c cVar = new c(true);
                f41955q = cVar;
                cVar.Y();
            }

            public static c G() {
                return f41955q;
            }

            private void Y() {
                this.f41959d = C0765c.BYTE;
                this.f41960e = 0;
                this.f41961f = 0.0f;
                this.f41962g = 0.0d;
                this.f41963h = 0;
                this.f41964i = 0;
                this.f41965j = 0;
                this.f41966k = b.u();
                this.f41967l = Collections.emptyList();
                this.f41968m = 0;
                this.f41969n = 0;
            }

            public static C0764b Z() {
                return C0764b.n();
            }

            public static C0764b a0(c cVar) {
                return Z().h(cVar);
            }

            public b A() {
                return this.f41966k;
            }

            public int B() {
                return this.f41968m;
            }

            public c C(int i10) {
                return this.f41967l.get(i10);
            }

            public int D() {
                return this.f41967l.size();
            }

            public List<c> E() {
                return this.f41967l;
            }

            public int F() {
                return this.f41964i;
            }

            public double H() {
                return this.f41962g;
            }

            public int I() {
                return this.f41965j;
            }

            public int J() {
                return this.f41969n;
            }

            public float K() {
                return this.f41961f;
            }

            public long L() {
                return this.f41960e;
            }

            public int M() {
                return this.f41963h;
            }

            public C0765c N() {
                return this.f41959d;
            }

            public boolean O() {
                return (this.f41958c & 128) == 128;
            }

            public boolean P() {
                return (this.f41958c & 256) == 256;
            }

            public boolean Q() {
                return (this.f41958c & 32) == 32;
            }

            public boolean R() {
                return (this.f41958c & 8) == 8;
            }

            public boolean S() {
                return (this.f41958c & 64) == 64;
            }

            public boolean T() {
                return (this.f41958c & 512) == 512;
            }

            public boolean U() {
                return (this.f41958c & 4) == 4;
            }

            public boolean V() {
                return (this.f41958c & 2) == 2;
            }

            public boolean W() {
                return (this.f41958c & 16) == 16;
            }

            public boolean X() {
                return (this.f41958c & 1) == 1;
            }

            public void a(f fVar) throws IOException {
                getSerializedSize();
                if ((this.f41958c & 1) == 1) {
                    fVar.S(1, this.f41959d.getNumber());
                }
                if ((this.f41958c & 2) == 2) {
                    fVar.t0(2, this.f41960e);
                }
                if ((this.f41958c & 4) == 4) {
                    fVar.W(3, this.f41961f);
                }
                if ((this.f41958c & 8) == 8) {
                    fVar.Q(4, this.f41962g);
                }
                if ((this.f41958c & 16) == 16) {
                    fVar.a0(5, this.f41963h);
                }
                if ((this.f41958c & 32) == 32) {
                    fVar.a0(6, this.f41964i);
                }
                if ((this.f41958c & 64) == 64) {
                    fVar.a0(7, this.f41965j);
                }
                if ((this.f41958c & 128) == 128) {
                    fVar.d0(8, this.f41966k);
                }
                for (int i10 = 0; i10 < this.f41967l.size(); i10++) {
                    fVar.d0(9, this.f41967l.get(i10));
                }
                if ((this.f41958c & 512) == 512) {
                    fVar.a0(10, this.f41969n);
                }
                if ((this.f41958c & 256) == 256) {
                    fVar.a0(11, this.f41968m);
                }
                fVar.i0(this.f41957b);
            }

            /* renamed from: b0 */
            public C0764b newBuilderForType() {
                return Z();
            }

            /* renamed from: c0 */
            public C0764b toBuilder() {
                return a0(this);
            }

            public s<c> getParserForType() {
                return f41956r;
            }

            public int getSerializedSize() {
                int i10;
                int i11 = this.f41971p;
                if (i11 != -1) {
                    return i11;
                }
                if ((this.f41958c & 1) == 1) {
                    i10 = f.h(1, this.f41959d.getNumber()) + 0;
                } else {
                    i10 = 0;
                }
                if ((this.f41958c & 2) == 2) {
                    i10 += f.A(2, this.f41960e);
                }
                if ((this.f41958c & 4) == 4) {
                    i10 += f.l(3, this.f41961f);
                }
                if ((this.f41958c & 8) == 8) {
                    i10 += f.f(4, this.f41962g);
                }
                if ((this.f41958c & 16) == 16) {
                    i10 += f.o(5, this.f41963h);
                }
                if ((this.f41958c & 32) == 32) {
                    i10 += f.o(6, this.f41964i);
                }
                if ((this.f41958c & 64) == 64) {
                    i10 += f.o(7, this.f41965j);
                }
                if ((this.f41958c & 128) == 128) {
                    i10 += f.s(8, this.f41966k);
                }
                for (int i12 = 0; i12 < this.f41967l.size(); i12++) {
                    i10 += f.s(9, this.f41967l.get(i12));
                }
                if ((this.f41958c & 512) == 512) {
                    i10 += f.o(10, this.f41969n);
                }
                if ((this.f41958c & 256) == 256) {
                    i10 += f.o(11, this.f41968m);
                }
                int size = i10 + this.f41957b.size();
                this.f41971p = size;
                return size;
            }

            public final boolean isInitialized() {
                byte b10 = this.f41970o;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (!O() || A().isInitialized()) {
                    for (int i10 = 0; i10 < D(); i10++) {
                        if (!C(i10).isInitialized()) {
                            this.f41970o = 0;
                            return false;
                        }
                    }
                    this.f41970o = 1;
                    return true;
                }
                this.f41970o = 0;
                return false;
            }

            private c(i.b bVar) {
                super(bVar);
                this.f41970o = -1;
                this.f41971p = -1;
                this.f41957b = bVar.f();
            }

            private c(boolean z10) {
                this.f41970o = -1;
                this.f41971p = -1;
                this.f41957b = d.f42670a;
            }

            private c(e eVar, g gVar) throws k {
                this.f41970o = -1;
                this.f41971p = -1;
                Y();
                d.b q10 = d.q();
                f J = f.J(q10, 1);
                boolean z10 = false;
                boolean z11 = false;
                while (!z10) {
                    try {
                        int K = eVar.K();
                        switch (K) {
                            case 0:
                                z10 = true;
                                break;
                            case 8:
                                int n10 = eVar.n();
                                C0765c valueOf = C0765c.valueOf(n10);
                                if (valueOf != null) {
                                    this.f41958c |= 1;
                                    this.f41959d = valueOf;
                                    break;
                                } else {
                                    J.o0(K);
                                    J.o0(n10);
                                    break;
                                }
                            case 16:
                                this.f41958c |= 2;
                                this.f41960e = eVar.H();
                                break;
                            case 29:
                                this.f41958c |= 4;
                                this.f41961f = eVar.q();
                                break;
                            case 33:
                                this.f41958c |= 8;
                                this.f41962g = eVar.m();
                                break;
                            case 40:
                                this.f41958c |= 16;
                                this.f41963h = eVar.s();
                                break;
                            case 48:
                                this.f41958c |= 32;
                                this.f41964i = eVar.s();
                                break;
                            case 56:
                                this.f41958c |= 64;
                                this.f41965j = eVar.s();
                                break;
                            case 66:
                                c B = (this.f41958c & 128) == 128 ? this.f41966k.toBuilder() : null;
                                b bVar = (b) eVar.u(b.f41937i, gVar);
                                this.f41966k = bVar;
                                if (B != null) {
                                    B.h(bVar);
                                    this.f41966k = B.l();
                                }
                                this.f41958c |= 128;
                                break;
                            case 74:
                                if (!(z11 & true)) {
                                    this.f41967l = new ArrayList();
                                    z11 |= true;
                                }
                                this.f41967l.add(eVar.u(f41956r, gVar));
                                break;
                            case 80:
                                this.f41958c |= 512;
                                this.f41969n = eVar.s();
                                break;
                            case 88:
                                this.f41958c |= 256;
                                this.f41968m = eVar.s();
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
                        if (z11 & true) {
                            this.f41967l = Collections.unmodifiableList(this.f41967l);
                        }
                        try {
                            J.I();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f41957b = q10.m();
                            throw th3;
                        }
                        this.f41957b = q10.m();
                        h();
                        throw th2;
                    }
                }
                if (z11 & true) {
                    this.f41967l = Collections.unmodifiableList(this.f41967l);
                }
                try {
                    J.I();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f41957b = q10.m();
                    throw th4;
                }
                this.f41957b = q10.m();
                h();
            }
        }

        private C0762b(i.b bVar) {
            super(bVar);
            this.f41950f = -1;
            this.f41951g = -1;
            this.f41946b = bVar.f();
        }

        private C0762b(boolean z10) {
            this.f41950f = -1;
            this.f41951g = -1;
            this.f41946b = d.f42670a;
        }

        private C0762b(e eVar, g gVar) throws k {
            this.f41950f = -1;
            this.f41951g = -1;
            v();
            d.b q10 = d.q();
            f J = f.J(q10, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    int K = eVar.K();
                    if (K != 0) {
                        if (K == 8) {
                            this.f41947c |= 1;
                            this.f41948d = eVar.s();
                        } else if (K == 18) {
                            c.C0764b c02 = (this.f41947c & 2) == 2 ? this.f41949e.toBuilder() : null;
                            c cVar = (c) eVar.u(c.f41956r, gVar);
                            this.f41949e = cVar;
                            if (c02 != null) {
                                c02.h(cVar);
                                this.f41949e = c02.l();
                            }
                            this.f41947c |= 2;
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
                        this.f41946b = q10.m();
                        throw th3;
                    }
                    this.f41946b = q10.m();
                    h();
                    throw th2;
                }
            }
            try {
                J.I();
            } catch (IOException unused2) {
            } catch (Throwable th4) {
                this.f41946b = q10.m();
                throw th4;
            }
            this.f41946b = q10.m();
            h();
        }
    }

    public static final class c extends i.b<b, c> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f41984b;

        /* renamed from: c  reason: collision with root package name */
        private int f41985c;

        /* renamed from: d  reason: collision with root package name */
        private List<C0762b> f41986d = Collections.emptyList();

        private c() {
            p();
        }

        /* access modifiers changed from: private */
        public static c n() {
            return new c();
        }

        private void o() {
            if ((this.f41984b & 2) != 2) {
                this.f41986d = new ArrayList(this.f41986d);
                this.f41984b |= 2;
            }
        }

        private void p() {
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
            int i10 = 1;
            if ((this.f41984b & 1) != 1) {
                i10 = 0;
            }
            int unused = bVar.f41940d = this.f41985c;
            if ((this.f41984b & 2) == 2) {
                this.f41986d = Collections.unmodifiableList(this.f41986d);
                this.f41984b &= -3;
            }
            List unused2 = bVar.f41941e = this.f41986d;
            int unused3 = bVar.f41939c = i10;
            return bVar;
        }

        /* renamed from: m */
        public c e() {
            return n().h(l());
        }

        /* renamed from: q */
        public c h(b bVar) {
            if (bVar == b.u()) {
                return this;
            }
            if (bVar.w()) {
                s(bVar.v());
            }
            if (!bVar.f41941e.isEmpty()) {
                if (this.f41986d.isEmpty()) {
                    this.f41986d = bVar.f41941e;
                    this.f41984b &= -3;
                } else {
                    o();
                    this.f41986d.addAll(bVar.f41941e);
                }
            }
            i(f().c(bVar.f41938b));
            return this;
        }

        /* renamed from: r */
        public c g(e eVar, g gVar) throws IOException {
            b bVar;
            b bVar2 = null;
            try {
                b c10 = b.f41937i.c(eVar, gVar);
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

        public c s(int i10) {
            this.f41984b |= 1;
            this.f41985c = i10;
            return this;
        }
    }

    static {
        b bVar = new b(true);
        f41936h = bVar;
        bVar.x();
    }

    public static b u() {
        return f41936h;
    }

    private void x() {
        this.f41940d = 0;
        this.f41941e = Collections.emptyList();
    }

    public static c y() {
        return c.n();
    }

    public static c z(b bVar) {
        return y().h(bVar);
    }

    /* renamed from: A */
    public c newBuilderForType() {
        return y();
    }

    /* renamed from: B */
    public c toBuilder() {
        return z(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        if ((this.f41939c & 1) == 1) {
            fVar.a0(1, this.f41940d);
        }
        for (int i10 = 0; i10 < this.f41941e.size(); i10++) {
            fVar.d0(2, this.f41941e.get(i10));
        }
        fVar.i0(this.f41938b);
    }

    public s<b> getParserForType() {
        return f41937i;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f41943g;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f41939c & 1) == 1) {
            i10 = f.o(1, this.f41940d) + 0;
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < this.f41941e.size(); i12++) {
            i10 += f.s(2, this.f41941e.get(i12));
        }
        int size = i10 + this.f41938b.size();
        this.f41943g = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f41942f;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!w()) {
            this.f41942f = 0;
            return false;
        }
        for (int i10 = 0; i10 < s(); i10++) {
            if (!r(i10).isInitialized()) {
                this.f41942f = 0;
                return false;
            }
        }
        this.f41942f = 1;
        return true;
    }

    public C0762b r(int i10) {
        return this.f41941e.get(i10);
    }

    public int s() {
        return this.f41941e.size();
    }

    public List<C0762b> t() {
        return this.f41941e;
    }

    public int v() {
        return this.f41940d;
    }

    public boolean w() {
        return (this.f41939c & 1) == 1;
    }

    private b(i.b bVar) {
        super(bVar);
        this.f41942f = -1;
        this.f41943g = -1;
        this.f41938b = bVar.f();
    }

    private b(boolean z10) {
        this.f41942f = -1;
        this.f41943g = -1;
        this.f41938b = d.f42670a;
    }

    private b(e eVar, g gVar) throws k {
        this.f41942f = -1;
        this.f41943g = -1;
        x();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 8) {
                        this.f41939c |= 1;
                        this.f41940d = eVar.s();
                    } else if (K == 18) {
                        if (!(z11 & true)) {
                            this.f41941e = new ArrayList();
                            z11 |= true;
                        }
                        this.f41941e.add(eVar.u(C0762b.f41945i, gVar));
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
                    this.f41941e = Collections.unmodifiableList(this.f41941e);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f41938b = q10.m();
                    throw th3;
                }
                this.f41938b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 & true) {
            this.f41941e = Collections.unmodifiableList(this.f41941e);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f41938b = q10.m();
            throw th4;
        }
        this.f41938b = q10.m();
        h();
    }
}
