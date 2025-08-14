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
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class d extends i.d<d> {

    /* renamed from: j  reason: collision with root package name */
    private static final d f42034j;

    /* renamed from: k  reason: collision with root package name */
    public static s<d> f42035k = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.protobuf.d f42036c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42037d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42038e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public List<u> f42039f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public List<Integer> f42040g;

    /* renamed from: h  reason: collision with root package name */
    private byte f42041h;

    /* renamed from: i  reason: collision with root package name */
    private int f42042i;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<d> {
        a() {
        }

        /* renamed from: m */
        public d c(e eVar, g gVar) throws k {
            return new d(eVar, gVar);
        }
    }

    public static final class b extends i.c<d, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42043d;

        /* renamed from: e  reason: collision with root package name */
        private int f42044e = 6;

        /* renamed from: f  reason: collision with root package name */
        private List<u> f42045f = Collections.emptyList();

        /* renamed from: g  reason: collision with root package name */
        private List<Integer> f42046g = Collections.emptyList();

        private b() {
            u();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
            if ((this.f42043d & 2) != 2) {
                this.f42045f = new ArrayList(this.f42045f);
                this.f42043d |= 2;
            }
        }

        private void t() {
            if ((this.f42043d & 4) != 4) {
                this.f42046g = new ArrayList(this.f42046g);
                this.f42043d |= 4;
            }
        }

        private void u() {
        }

        /* renamed from: o */
        public d build() {
            d p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public d p() {
            d dVar = new d((i.c) this);
            int i10 = 1;
            if ((this.f42043d & 1) != 1) {
                i10 = 0;
            }
            int unused = dVar.f42038e = this.f42044e;
            if ((this.f42043d & 2) == 2) {
                this.f42045f = Collections.unmodifiableList(this.f42045f);
                this.f42043d &= -3;
            }
            List unused2 = dVar.f42039f = this.f42045f;
            if ((this.f42043d & 4) == 4) {
                this.f42046g = Collections.unmodifiableList(this.f42046g);
                this.f42043d &= -5;
            }
            List unused3 = dVar.f42040g = this.f42046g;
            int unused4 = dVar.f42037d = i10;
            return dVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        /* renamed from: v */
        public b h(d dVar) {
            if (dVar == d.C()) {
                return this;
            }
            if (dVar.J()) {
                x(dVar.E());
            }
            if (!dVar.f42039f.isEmpty()) {
                if (this.f42045f.isEmpty()) {
                    this.f42045f = dVar.f42039f;
                    this.f42043d &= -3;
                } else {
                    s();
                    this.f42045f.addAll(dVar.f42039f);
                }
            }
            if (!dVar.f42040g.isEmpty()) {
                if (this.f42046g.isEmpty()) {
                    this.f42046g = dVar.f42040g;
                    this.f42043d &= -5;
                } else {
                    t();
                    this.f42046g.addAll(dVar.f42040g);
                }
            }
            m(dVar);
            i(f().c(dVar.f42036c));
            return this;
        }

        /* renamed from: w */
        public b g(e eVar, g gVar) throws IOException {
            d dVar;
            d dVar2 = null;
            try {
                d c10 = d.f42035k.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                dVar = (d) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                dVar2 = dVar;
            }
            if (dVar2 != null) {
                h(dVar2);
            }
            throw th;
        }

        public b x(int i10) {
            this.f42043d |= 1;
            this.f42044e = i10;
            return this;
        }
    }

    static {
        d dVar = new d(true);
        f42034j = dVar;
        dVar.K();
    }

    public static d C() {
        return f42034j;
    }

    private void K() {
        this.f42038e = 6;
        this.f42039f = Collections.emptyList();
        this.f42040g = Collections.emptyList();
    }

    public static b L() {
        return b.r();
    }

    public static b M(d dVar) {
        return L().h(dVar);
    }

    /* renamed from: D */
    public d getDefaultInstanceForType() {
        return f42034j;
    }

    public int E() {
        return this.f42038e;
    }

    public u F(int i10) {
        return this.f42039f.get(i10);
    }

    public int G() {
        return this.f42039f.size();
    }

    public List<u> H() {
        return this.f42039f;
    }

    public List<Integer> I() {
        return this.f42040g;
    }

    public boolean J() {
        return (this.f42037d & 1) == 1;
    }

    /* renamed from: N */
    public b newBuilderForType() {
        return L();
    }

    /* renamed from: O */
    public b toBuilder() {
        return M(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42037d & 1) == 1) {
            fVar.a0(1, this.f42038e);
        }
        for (int i10 = 0; i10 < this.f42039f.size(); i10++) {
            fVar.d0(2, this.f42039f.get(i10));
        }
        for (int i11 = 0; i11 < this.f42040g.size(); i11++) {
            fVar.a0(31, this.f42040g.get(i11).intValue());
        }
        t10.a(19000, fVar);
        fVar.i0(this.f42036c);
    }

    public s<d> getParserForType() {
        return f42035k;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42042i;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42037d & 1) == 1) {
            i10 = f.o(1, this.f42038e) + 0;
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < this.f42039f.size(); i12++) {
            i10 += f.s(2, this.f42039f.get(i12));
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f42040g.size(); i14++) {
            i13 += f.p(this.f42040g.get(i14).intValue());
        }
        int size = i10 + i13 + (I().size() * 2) + o() + this.f42036c.size();
        this.f42042i = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42041h;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < G(); i10++) {
            if (!F(i10).isInitialized()) {
                this.f42041h = 0;
                return false;
            }
        }
        if (!n()) {
            this.f42041h = 0;
            return false;
        }
        this.f42041h = 1;
        return true;
    }

    private d(i.c<d, ?> cVar) {
        super(cVar);
        this.f42041h = -1;
        this.f42042i = -1;
        this.f42036c = cVar.f();
    }

    private d(boolean z10) {
        this.f42041h = -1;
        this.f42042i = -1;
        this.f42036c = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
    }

    private d(e eVar, g gVar) throws k {
        this.f42041h = -1;
        this.f42042i = -1;
        K();
        d.b q10 = kotlin.reflect.jvm.internal.impl.protobuf.d.q();
        f J = f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                int K = eVar.K();
                if (K != 0) {
                    if (K == 8) {
                        this.f42037d |= 1;
                        this.f42038e = eVar.s();
                    } else if (K == 18) {
                        if (!(z11 & true)) {
                            this.f42039f = new ArrayList();
                            z11 |= true;
                        }
                        this.f42039f.add(eVar.u(u.f42338n, gVar));
                    } else if (K == 248) {
                        if (!(z11 & true)) {
                            this.f42040g = new ArrayList();
                            z11 |= true;
                        }
                        this.f42040g.add(Integer.valueOf(eVar.s()));
                    } else if (K == 250) {
                        int j10 = eVar.j(eVar.A());
                        if (!(z11 & true) && eVar.e() > 0) {
                            this.f42040g = new ArrayList();
                            z11 |= true;
                        }
                        while (eVar.e() > 0) {
                            this.f42040g.add(Integer.valueOf(eVar.s()));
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
                    this.f42039f = Collections.unmodifiableList(this.f42039f);
                }
                if (z11 & true) {
                    this.f42040g = Collections.unmodifiableList(this.f42040g);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42036c = q10.m();
                    throw th3;
                }
                this.f42036c = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 & true) {
            this.f42039f = Collections.unmodifiableList(this.f42039f);
        }
        if (z11 & true) {
            this.f42040g = Collections.unmodifiableList(this.f42040g);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42036c = q10.m();
            throw th4;
        }
        this.f42036c = q10.m();
        h();
    }
}
