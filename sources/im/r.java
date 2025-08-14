package im;

import im.q;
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

public final class r extends i.d<r> {

    /* renamed from: p  reason: collision with root package name */
    private static final r f42281p;

    /* renamed from: q  reason: collision with root package name */
    public static s<r> f42282q = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42283c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42284d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42285e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f42286f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public List<s> f42287g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public q f42288h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public int f42289i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public q f42290j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f42291k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public List<b> f42292l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public List<Integer> f42293m;

    /* renamed from: n  reason: collision with root package name */
    private byte f42294n;

    /* renamed from: o  reason: collision with root package name */
    private int f42295o;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<r> {
        a() {
        }

        /* renamed from: m */
        public r c(e eVar, g gVar) throws k {
            return new r(eVar, gVar);
        }
    }

    public static final class b extends i.c<r, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42296d;

        /* renamed from: e  reason: collision with root package name */
        private int f42297e = 6;

        /* renamed from: f  reason: collision with root package name */
        private int f42298f;

        /* renamed from: g  reason: collision with root package name */
        private List<s> f42299g = Collections.emptyList();

        /* renamed from: h  reason: collision with root package name */
        private q f42300h = q.S();

        /* renamed from: i  reason: collision with root package name */
        private int f42301i;

        /* renamed from: j  reason: collision with root package name */
        private q f42302j = q.S();

        /* renamed from: k  reason: collision with root package name */
        private int f42303k;

        /* renamed from: l  reason: collision with root package name */
        private List<b> f42304l = Collections.emptyList();

        /* renamed from: m  reason: collision with root package name */
        private List<Integer> f42305m = Collections.emptyList();

        private b() {
            v();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
            if ((this.f42296d & 128) != 128) {
                this.f42304l = new ArrayList(this.f42304l);
                this.f42296d |= 128;
            }
        }

        private void t() {
            if ((this.f42296d & 4) != 4) {
                this.f42299g = new ArrayList(this.f42299g);
                this.f42296d |= 4;
            }
        }

        private void u() {
            if ((this.f42296d & 256) != 256) {
                this.f42305m = new ArrayList(this.f42305m);
                this.f42296d |= 256;
            }
        }

        private void v() {
        }

        public b A(int i10) {
            this.f42296d |= 64;
            this.f42303k = i10;
            return this;
        }

        public b B(int i10) {
            this.f42296d |= 1;
            this.f42297e = i10;
            return this;
        }

        public b C(int i10) {
            this.f42296d |= 2;
            this.f42298f = i10;
            return this;
        }

        public b D(int i10) {
            this.f42296d |= 16;
            this.f42301i = i10;
            return this;
        }

        /* renamed from: o */
        public r build() {
            r p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public r p() {
            r rVar = new r((i.c) this);
            int i10 = this.f42296d;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            int unused = rVar.f42285e = this.f42297e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            int unused2 = rVar.f42286f = this.f42298f;
            if ((this.f42296d & 4) == 4) {
                this.f42299g = Collections.unmodifiableList(this.f42299g);
                this.f42296d &= -5;
            }
            List unused3 = rVar.f42287g = this.f42299g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            q unused4 = rVar.f42288h = this.f42300h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            int unused5 = rVar.f42289i = this.f42301i;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            q unused6 = rVar.f42290j = this.f42302j;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            int unused7 = rVar.f42291k = this.f42303k;
            if ((this.f42296d & 128) == 128) {
                this.f42304l = Collections.unmodifiableList(this.f42304l);
                this.f42296d &= -129;
            }
            List unused8 = rVar.f42292l = this.f42304l;
            if ((this.f42296d & 256) == 256) {
                this.f42305m = Collections.unmodifiableList(this.f42305m);
                this.f42296d &= -257;
            }
            List unused9 = rVar.f42293m = this.f42305m;
            int unused10 = rVar.f42284d = i11;
            return rVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        public b w(q qVar) {
            if ((this.f42296d & 32) != 32 || this.f42302j == q.S()) {
                this.f42302j = qVar;
            } else {
                this.f42302j = q.t0(this.f42302j).h(qVar).p();
            }
            this.f42296d |= 32;
            return this;
        }

        /* renamed from: x */
        public b h(r rVar) {
            if (rVar == r.M()) {
                return this;
            }
            if (rVar.a0()) {
                B(rVar.Q());
            }
            if (rVar.b0()) {
                C(rVar.R());
            }
            if (!rVar.f42287g.isEmpty()) {
                if (this.f42299g.isEmpty()) {
                    this.f42299g = rVar.f42287g;
                    this.f42296d &= -5;
                } else {
                    t();
                    this.f42299g.addAll(rVar.f42287g);
                }
            }
            if (rVar.c0()) {
                z(rVar.V());
            }
            if (rVar.d0()) {
                D(rVar.W());
            }
            if (rVar.Y()) {
                w(rVar.O());
            }
            if (rVar.Z()) {
                A(rVar.P());
            }
            if (!rVar.f42292l.isEmpty()) {
                if (this.f42304l.isEmpty()) {
                    this.f42304l = rVar.f42292l;
                    this.f42296d &= -129;
                } else {
                    s();
                    this.f42304l.addAll(rVar.f42292l);
                }
            }
            if (!rVar.f42293m.isEmpty()) {
                if (this.f42305m.isEmpty()) {
                    this.f42305m = rVar.f42293m;
                    this.f42296d &= -257;
                } else {
                    u();
                    this.f42305m.addAll(rVar.f42293m);
                }
            }
            m(rVar);
            i(f().c(rVar.f42283c));
            return this;
        }

        /* renamed from: y */
        public b g(e eVar, g gVar) throws IOException {
            r rVar;
            r rVar2 = null;
            try {
                r c10 = r.f42282q.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                rVar = (r) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                rVar2 = rVar;
            }
            if (rVar2 != null) {
                h(rVar2);
            }
            throw th;
        }

        public b z(q qVar) {
            if ((this.f42296d & 8) != 8 || this.f42300h == q.S()) {
                this.f42300h = qVar;
            } else {
                this.f42300h = q.t0(this.f42300h).h(qVar).p();
            }
            this.f42296d |= 8;
            return this;
        }
    }

    static {
        r rVar = new r(true);
        f42281p = rVar;
        rVar.e0();
    }

    public static r M() {
        return f42281p;
    }

    private void e0() {
        this.f42285e = 6;
        this.f42286f = 0;
        this.f42287g = Collections.emptyList();
        this.f42288h = q.S();
        this.f42289i = 0;
        this.f42290j = q.S();
        this.f42291k = 0;
        this.f42292l = Collections.emptyList();
        this.f42293m = Collections.emptyList();
    }

    public static b f0() {
        return b.r();
    }

    public static b g0(r rVar) {
        return f0().h(rVar);
    }

    public static r i0(InputStream inputStream, g gVar) throws IOException {
        return f42282q.d(inputStream, gVar);
    }

    public b J(int i10) {
        return this.f42292l.get(i10);
    }

    public int K() {
        return this.f42292l.size();
    }

    public List<b> L() {
        return this.f42292l;
    }

    /* renamed from: N */
    public r getDefaultInstanceForType() {
        return f42281p;
    }

    public q O() {
        return this.f42290j;
    }

    public int P() {
        return this.f42291k;
    }

    public int Q() {
        return this.f42285e;
    }

    public int R() {
        return this.f42286f;
    }

    public s S(int i10) {
        return this.f42287g.get(i10);
    }

    public int T() {
        return this.f42287g.size();
    }

    public List<s> U() {
        return this.f42287g;
    }

    public q V() {
        return this.f42288h;
    }

    public int W() {
        return this.f42289i;
    }

    public List<Integer> X() {
        return this.f42293m;
    }

    public boolean Y() {
        return (this.f42284d & 16) == 16;
    }

    public boolean Z() {
        return (this.f42284d & 32) == 32;
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42284d & 1) == 1) {
            fVar.a0(1, this.f42285e);
        }
        if ((this.f42284d & 2) == 2) {
            fVar.a0(2, this.f42286f);
        }
        for (int i10 = 0; i10 < this.f42287g.size(); i10++) {
            fVar.d0(3, this.f42287g.get(i10));
        }
        if ((this.f42284d & 4) == 4) {
            fVar.d0(4, this.f42288h);
        }
        if ((this.f42284d & 8) == 8) {
            fVar.a0(5, this.f42289i);
        }
        if ((this.f42284d & 16) == 16) {
            fVar.d0(6, this.f42290j);
        }
        if ((this.f42284d & 32) == 32) {
            fVar.a0(7, this.f42291k);
        }
        for (int i11 = 0; i11 < this.f42292l.size(); i11++) {
            fVar.d0(8, this.f42292l.get(i11));
        }
        for (int i12 = 0; i12 < this.f42293m.size(); i12++) {
            fVar.a0(31, this.f42293m.get(i12).intValue());
        }
        t10.a(200, fVar);
        fVar.i0(this.f42283c);
    }

    public boolean a0() {
        return (this.f42284d & 1) == 1;
    }

    public boolean b0() {
        return (this.f42284d & 2) == 2;
    }

    public boolean c0() {
        return (this.f42284d & 4) == 4;
    }

    public boolean d0() {
        return (this.f42284d & 8) == 8;
    }

    public s<r> getParserForType() {
        return f42282q;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42295o;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42284d & 1) == 1) {
            i10 = f.o(1, this.f42285e) + 0;
        } else {
            i10 = 0;
        }
        if ((this.f42284d & 2) == 2) {
            i10 += f.o(2, this.f42286f);
        }
        for (int i12 = 0; i12 < this.f42287g.size(); i12++) {
            i10 += f.s(3, this.f42287g.get(i12));
        }
        if ((this.f42284d & 4) == 4) {
            i10 += f.s(4, this.f42288h);
        }
        if ((this.f42284d & 8) == 8) {
            i10 += f.o(5, this.f42289i);
        }
        if ((this.f42284d & 16) == 16) {
            i10 += f.s(6, this.f42290j);
        }
        if ((this.f42284d & 32) == 32) {
            i10 += f.o(7, this.f42291k);
        }
        for (int i13 = 0; i13 < this.f42292l.size(); i13++) {
            i10 += f.s(8, this.f42292l.get(i13));
        }
        int i14 = 0;
        for (int i15 = 0; i15 < this.f42293m.size(); i15++) {
            i14 += f.p(this.f42293m.get(i15).intValue());
        }
        int size = i10 + i14 + (X().size() * 2) + o() + this.f42283c.size();
        this.f42295o = size;
        return size;
    }

    /* renamed from: h0 */
    public b newBuilderForType() {
        return f0();
    }

    public final boolean isInitialized() {
        byte b10 = this.f42294n;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!b0()) {
            this.f42294n = 0;
            return false;
        }
        for (int i10 = 0; i10 < T(); i10++) {
            if (!S(i10).isInitialized()) {
                this.f42294n = 0;
                return false;
            }
        }
        if (c0() && !V().isInitialized()) {
            this.f42294n = 0;
            return false;
        } else if (!Y() || O().isInitialized()) {
            for (int i11 = 0; i11 < K(); i11++) {
                if (!J(i11).isInitialized()) {
                    this.f42294n = 0;
                    return false;
                }
            }
            if (!n()) {
                this.f42294n = 0;
                return false;
            }
            this.f42294n = 1;
            return true;
        } else {
            this.f42294n = 0;
            return false;
        }
    }

    /* renamed from: j0 */
    public b toBuilder() {
        return g0(this);
    }

    private r(i.c<r, ?> cVar) {
        super(cVar);
        this.f42294n = -1;
        this.f42295o = -1;
        this.f42283c = cVar.f();
    }

    private r(boolean z10) {
        this.f42294n = -1;
        this.f42295o = -1;
        this.f42283c = d.f42670a;
    }

    private r(e eVar, g gVar) throws k {
        this.f42294n = -1;
        this.f42295o = -1;
        e0();
        d.b q10 = d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                q.c cVar = null;
                switch (K) {
                    case 0:
                        z10 = true;
                        break;
                    case 8:
                        this.f42284d |= 1;
                        this.f42285e = eVar.s();
                        break;
                    case 16:
                        this.f42284d |= 2;
                        this.f42286f = eVar.s();
                        break;
                    case 26:
                        if (!(z11 & true)) {
                            this.f42287g = new ArrayList();
                            z11 |= true;
                        }
                        this.f42287g.add(eVar.u(s.f42307o, gVar));
                        break;
                    case 34:
                        cVar = (this.f42284d & 4) == 4 ? this.f42288h.toBuilder() : cVar;
                        q qVar = (q) eVar.u(q.f42234v, gVar);
                        this.f42288h = qVar;
                        if (cVar != null) {
                            cVar.h(qVar);
                            this.f42288h = cVar.p();
                        }
                        this.f42284d |= 4;
                        break;
                    case 40:
                        this.f42284d |= 8;
                        this.f42289i = eVar.s();
                        break;
                    case 50:
                        cVar = (this.f42284d & 16) == 16 ? this.f42290j.toBuilder() : cVar;
                        q qVar2 = (q) eVar.u(q.f42234v, gVar);
                        this.f42290j = qVar2;
                        if (cVar != null) {
                            cVar.h(qVar2);
                            this.f42290j = cVar.p();
                        }
                        this.f42284d |= 16;
                        break;
                    case 56:
                        this.f42284d |= 32;
                        this.f42291k = eVar.s();
                        break;
                    case 66:
                        if (!(z11 & true)) {
                            this.f42292l = new ArrayList();
                            z11 |= true;
                        }
                        this.f42292l.add(eVar.u(b.f41937i, gVar));
                        break;
                    case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_INSTITUTION_TRANSFER_VALUE:
                        if (!(z11 & true)) {
                            this.f42293m = new ArrayList();
                            z11 |= true;
                        }
                        this.f42293m.add(Integer.valueOf(eVar.s()));
                        break;
                    case SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_ROUTING_NUMBER_SEARCH_VALUE:
                        int j10 = eVar.j(eVar.A());
                        if (!(z11 & true) && eVar.e() > 0) {
                            this.f42293m = new ArrayList();
                            z11 |= true;
                        }
                        while (eVar.e() > 0) {
                            this.f42293m.add(Integer.valueOf(eVar.s()));
                        }
                        eVar.i(j10);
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
                    this.f42287g = Collections.unmodifiableList(this.f42287g);
                }
                if (z11 & true) {
                    this.f42292l = Collections.unmodifiableList(this.f42292l);
                }
                if (z11 & true) {
                    this.f42293m = Collections.unmodifiableList(this.f42293m);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42283c = q10.m();
                    throw th3;
                }
                this.f42283c = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 & true) {
            this.f42287g = Collections.unmodifiableList(this.f42287g);
        }
        if (z11 & true) {
            this.f42292l = Collections.unmodifiableList(this.f42292l);
        }
        if (z11 & true) {
            this.f42293m = Collections.unmodifiableList(this.f42293m);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42283c = q10.m();
            throw th4;
        }
        this.f42283c = q10.m();
        h();
    }
}
