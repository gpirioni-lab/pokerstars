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

public final class s extends i.d<s> {

    /* renamed from: n  reason: collision with root package name */
    private static final s f42306n;

    /* renamed from: o  reason: collision with root package name */
    public static kotlin.reflect.jvm.internal.impl.protobuf.s<s> f42307o = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42308c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42309d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42310e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f42311f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f42312g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public c f42313h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public List<q> f42314i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public List<Integer> f42315j;

    /* renamed from: k  reason: collision with root package name */
    private int f42316k;

    /* renamed from: l  reason: collision with root package name */
    private byte f42317l;

    /* renamed from: m  reason: collision with root package name */
    private int f42318m;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<s> {
        a() {
        }

        /* renamed from: m */
        public s c(e eVar, g gVar) throws k {
            return new s(eVar, gVar);
        }
    }

    public static final class b extends i.c<s, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42319d;

        /* renamed from: e  reason: collision with root package name */
        private int f42320e;

        /* renamed from: f  reason: collision with root package name */
        private int f42321f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f42322g;

        /* renamed from: h  reason: collision with root package name */
        private c f42323h = c.INV;

        /* renamed from: i  reason: collision with root package name */
        private List<q> f42324i = Collections.emptyList();

        /* renamed from: j  reason: collision with root package name */
        private List<Integer> f42325j = Collections.emptyList();

        private b() {
            u();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
            if ((this.f42319d & 32) != 32) {
                this.f42325j = new ArrayList(this.f42325j);
                this.f42319d |= 32;
            }
        }

        private void t() {
            if ((this.f42319d & 16) != 16) {
                this.f42324i = new ArrayList(this.f42324i);
                this.f42319d |= 16;
            }
        }

        private void u() {
        }

        public b A(c cVar) {
            cVar.getClass();
            this.f42319d |= 8;
            this.f42323h = cVar;
            return this;
        }

        /* renamed from: o */
        public s build() {
            s p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public s p() {
            s sVar = new s((i.c) this);
            int i10 = this.f42319d;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            int unused = sVar.f42310e = this.f42320e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            int unused2 = sVar.f42311f = this.f42321f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            boolean unused3 = sVar.f42312g = this.f42322g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c unused4 = sVar.f42313h = this.f42323h;
            if ((this.f42319d & 16) == 16) {
                this.f42324i = Collections.unmodifiableList(this.f42324i);
                this.f42319d &= -17;
            }
            List unused5 = sVar.f42314i = this.f42324i;
            if ((this.f42319d & 32) == 32) {
                this.f42325j = Collections.unmodifiableList(this.f42325j);
                this.f42319d &= -33;
            }
            List unused6 = sVar.f42315j = this.f42325j;
            int unused7 = sVar.f42309d = i11;
            return sVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        /* renamed from: v */
        public b h(s sVar) {
            if (sVar == s.F()) {
                return this;
            }
            if (sVar.P()) {
                x(sVar.H());
            }
            if (sVar.Q()) {
                y(sVar.I());
            }
            if (sVar.R()) {
                z(sVar.J());
            }
            if (sVar.S()) {
                A(sVar.O());
            }
            if (!sVar.f42314i.isEmpty()) {
                if (this.f42324i.isEmpty()) {
                    this.f42324i = sVar.f42314i;
                    this.f42319d &= -17;
                } else {
                    t();
                    this.f42324i.addAll(sVar.f42314i);
                }
            }
            if (!sVar.f42315j.isEmpty()) {
                if (this.f42325j.isEmpty()) {
                    this.f42325j = sVar.f42315j;
                    this.f42319d &= -33;
                } else {
                    s();
                    this.f42325j.addAll(sVar.f42315j);
                }
            }
            m(sVar);
            i(f().c(sVar.f42308c));
            return this;
        }

        /* renamed from: w */
        public b g(e eVar, g gVar) throws IOException {
            s sVar;
            s sVar2 = null;
            try {
                s c10 = s.f42307o.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                sVar = (s) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                sVar2 = sVar;
            }
            if (sVar2 != null) {
                h(sVar2);
            }
            throw th;
        }

        public b x(int i10) {
            this.f42319d |= 1;
            this.f42320e = i10;
            return this;
        }

        public b y(int i10) {
            this.f42319d |= 2;
            this.f42321f = i10;
            return this;
        }

        public b z(boolean z10) {
            this.f42319d |= 4;
            this.f42322g = z10;
            return this;
        }
    }

    public enum c implements j.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);
        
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
            if (i10 != 2) {
                return null;
            }
            return INV;
        }
    }

    static {
        s sVar = new s(true);
        f42306n = sVar;
        sVar.T();
    }

    public static s F() {
        return f42306n;
    }

    private void T() {
        this.f42310e = 0;
        this.f42311f = 0;
        this.f42312g = false;
        this.f42313h = c.INV;
        this.f42314i = Collections.emptyList();
        this.f42315j = Collections.emptyList();
    }

    public static b U() {
        return b.r();
    }

    public static b V(s sVar) {
        return U().h(sVar);
    }

    /* renamed from: G */
    public s getDefaultInstanceForType() {
        return f42306n;
    }

    public int H() {
        return this.f42310e;
    }

    public int I() {
        return this.f42311f;
    }

    public boolean J() {
        return this.f42312g;
    }

    public q K(int i10) {
        return this.f42314i.get(i10);
    }

    public int L() {
        return this.f42314i.size();
    }

    public List<Integer> M() {
        return this.f42315j;
    }

    public List<q> N() {
        return this.f42314i;
    }

    public c O() {
        return this.f42313h;
    }

    public boolean P() {
        return (this.f42309d & 1) == 1;
    }

    public boolean Q() {
        return (this.f42309d & 2) == 2;
    }

    public boolean R() {
        return (this.f42309d & 4) == 4;
    }

    public boolean S() {
        return (this.f42309d & 8) == 8;
    }

    /* renamed from: W */
    public b newBuilderForType() {
        return U();
    }

    /* renamed from: X */
    public b toBuilder() {
        return V(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42309d & 1) == 1) {
            fVar.a0(1, this.f42310e);
        }
        if ((this.f42309d & 2) == 2) {
            fVar.a0(2, this.f42311f);
        }
        if ((this.f42309d & 4) == 4) {
            fVar.L(3, this.f42312g);
        }
        if ((this.f42309d & 8) == 8) {
            fVar.S(4, this.f42313h.getNumber());
        }
        for (int i10 = 0; i10 < this.f42314i.size(); i10++) {
            fVar.d0(5, this.f42314i.get(i10));
        }
        if (M().size() > 0) {
            fVar.o0(50);
            fVar.o0(this.f42316k);
        }
        for (int i11 = 0; i11 < this.f42315j.size(); i11++) {
            fVar.b0(this.f42315j.get(i11).intValue());
        }
        t10.a(1000, fVar);
        fVar.i0(this.f42308c);
    }

    public kotlin.reflect.jvm.internal.impl.protobuf.s<s> getParserForType() {
        return f42307o;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42318m;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42309d & 1) == 1) {
            i10 = f.o(1, this.f42310e) + 0;
        } else {
            i10 = 0;
        }
        if ((this.f42309d & 2) == 2) {
            i10 += f.o(2, this.f42311f);
        }
        if ((this.f42309d & 4) == 4) {
            i10 += f.a(3, this.f42312g);
        }
        if ((this.f42309d & 8) == 8) {
            i10 += f.h(4, this.f42313h.getNumber());
        }
        for (int i12 = 0; i12 < this.f42314i.size(); i12++) {
            i10 += f.s(5, this.f42314i.get(i12));
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f42315j.size(); i14++) {
            i13 += f.p(this.f42315j.get(i14).intValue());
        }
        int i15 = i10 + i13;
        if (!M().isEmpty()) {
            i15 = i15 + 1 + f.p(i13);
        }
        this.f42316k = i13;
        int o10 = i15 + o() + this.f42308c.size();
        this.f42318m = o10;
        return o10;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42317l;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!P()) {
            this.f42317l = 0;
            return false;
        } else if (!Q()) {
            this.f42317l = 0;
            return false;
        } else {
            for (int i10 = 0; i10 < L(); i10++) {
                if (!K(i10).isInitialized()) {
                    this.f42317l = 0;
                    return false;
                }
            }
            if (!n()) {
                this.f42317l = 0;
                return false;
            }
            this.f42317l = 1;
            return true;
        }
    }

    private s(i.c<s, ?> cVar) {
        super(cVar);
        this.f42316k = -1;
        this.f42317l = -1;
        this.f42318m = -1;
        this.f42308c = cVar.f();
    }

    private s(boolean z10) {
        this.f42316k = -1;
        this.f42317l = -1;
        this.f42318m = -1;
        this.f42308c = d.f42670a;
    }

    private s(e eVar, g gVar) throws k {
        this.f42316k = -1;
        this.f42317l = -1;
        this.f42318m = -1;
        T();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 8) {
                        this.f42309d |= 1;
                        this.f42310e = eVar.s();
                    } else if (K == 16) {
                        this.f42309d |= 2;
                        this.f42311f = eVar.s();
                    } else if (K == 24) {
                        this.f42309d |= 4;
                        this.f42312g = eVar.k();
                    } else if (K == 32) {
                        int n10 = eVar.n();
                        c valueOf = c.valueOf(n10);
                        if (valueOf == null) {
                            J.o0(K);
                            J.o0(n10);
                        } else {
                            this.f42309d |= 8;
                            this.f42313h = valueOf;
                        }
                    } else if (K == 42) {
                        if (!(z11 & true)) {
                            this.f42314i = new ArrayList();
                            z11 |= true;
                        }
                        this.f42314i.add(eVar.u(q.f42234v, gVar));
                    } else if (K == 48) {
                        if (!(z11 & true)) {
                            this.f42315j = new ArrayList();
                            z11 |= true;
                        }
                        this.f42315j.add(Integer.valueOf(eVar.s()));
                    } else if (K == 50) {
                        int j10 = eVar.j(eVar.A());
                        if (!(z11 & true) && eVar.e() > 0) {
                            this.f42315j = new ArrayList();
                            z11 |= true;
                        }
                        while (eVar.e() > 0) {
                            this.f42315j.add(Integer.valueOf(eVar.s()));
                        }
                        eVar.i(j10);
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
                    this.f42314i = Collections.unmodifiableList(this.f42314i);
                }
                if (z11 & true) {
                    this.f42315j = Collections.unmodifiableList(this.f42315j);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42308c = q10.m();
                    throw th3;
                }
                this.f42308c = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 & true) {
            this.f42314i = Collections.unmodifiableList(this.f42314i);
        }
        if (z11 & true) {
            this.f42315j = Collections.unmodifiableList(this.f42315j);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42308c = q10.m();
            throw th4;
        }
        this.f42308c = q10.m();
        h();
    }
}
