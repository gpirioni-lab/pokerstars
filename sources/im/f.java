package im;

import im.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.j;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class f extends i implements r {

    /* renamed from: j  reason: collision with root package name */
    private static final f f42055j;

    /* renamed from: k  reason: collision with root package name */
    public static s<f> f42056k = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final kotlin.reflect.jvm.internal.impl.protobuf.d f42057b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f42058c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public c f42059d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<h> f42060e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public h f42061f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public d f42062g;

    /* renamed from: h  reason: collision with root package name */
    private byte f42063h;

    /* renamed from: i  reason: collision with root package name */
    private int f42064i;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<f> {
        a() {
        }

        /* renamed from: m */
        public f c(e eVar, g gVar) throws k {
            return new f(eVar, gVar);
        }
    }

    public static final class b extends i.b<f, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42065b;

        /* renamed from: c  reason: collision with root package name */
        private c f42066c = c.RETURNS_CONSTANT;

        /* renamed from: d  reason: collision with root package name */
        private List<h> f42067d = Collections.emptyList();

        /* renamed from: e  reason: collision with root package name */
        private h f42068e = h.A();

        /* renamed from: f  reason: collision with root package name */
        private d f42069f = d.AT_MOST_ONCE;

        private b() {
            p();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
            if ((this.f42065b & 2) != 2) {
                this.f42067d = new ArrayList(this.f42067d);
                this.f42065b |= 2;
            }
        }

        private void p() {
        }

        /* renamed from: k */
        public f build() {
            f l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public f l() {
            f fVar = new f((i.b) this);
            int i10 = this.f42065b;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            c unused = fVar.f42059d = this.f42066c;
            if ((this.f42065b & 2) == 2) {
                this.f42067d = Collections.unmodifiableList(this.f42067d);
                this.f42065b &= -3;
            }
            List unused2 = fVar.f42060e = this.f42067d;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            h unused3 = fVar.f42061f = this.f42068e;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            d unused4 = fVar.f42062g = this.f42069f;
            int unused5 = fVar.f42058c = i11;
            return fVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        public b q(h hVar) {
            if ((this.f42065b & 4) != 4 || this.f42068e == h.A()) {
                this.f42068e = hVar;
            } else {
                this.f42068e = h.O(this.f42068e).h(hVar).l();
            }
            this.f42065b |= 4;
            return this;
        }

        /* renamed from: r */
        public b h(f fVar) {
            if (fVar == f.u()) {
                return this;
            }
            if (fVar.A()) {
                t(fVar.x());
            }
            if (!fVar.f42060e.isEmpty()) {
                if (this.f42067d.isEmpty()) {
                    this.f42067d = fVar.f42060e;
                    this.f42065b &= -3;
                } else {
                    o();
                    this.f42067d.addAll(fVar.f42060e);
                }
            }
            if (fVar.z()) {
                q(fVar.t());
            }
            if (fVar.B()) {
                u(fVar.y());
            }
            i(f().c(fVar.f42057b));
            return this;
        }

        /* renamed from: s */
        public b g(e eVar, g gVar) throws IOException {
            f fVar;
            f fVar2 = null;
            try {
                f c10 = f.f42056k.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                fVar = (f) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                fVar2 = fVar;
            }
            if (fVar2 != null) {
                h(fVar2);
            }
            throw th;
        }

        public b t(c cVar) {
            cVar.getClass();
            this.f42065b |= 1;
            this.f42066c = cVar;
            return this;
        }

        public b u(d dVar) {
            dVar.getClass();
            this.f42065b |= 8;
            this.f42069f = dVar;
            return this;
        }
    }

    public enum c implements j.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);
        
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
                return RETURNS_CONSTANT;
            }
            if (i10 == 1) {
                return CALLS;
            }
            if (i10 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }
    }

    public enum d implements j.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);
        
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
                return AT_MOST_ONCE;
            }
            if (i10 == 1) {
                return EXACTLY_ONCE;
            }
            if (i10 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }
    }

    static {
        f fVar = new f(true);
        f42055j = fVar;
        fVar.C();
    }

    private void C() {
        this.f42059d = c.RETURNS_CONSTANT;
        this.f42060e = Collections.emptyList();
        this.f42061f = h.A();
        this.f42062g = d.AT_MOST_ONCE;
    }

    public static b D() {
        return b.n();
    }

    public static b E(f fVar) {
        return D().h(fVar);
    }

    public static f u() {
        return f42055j;
    }

    public boolean A() {
        return (this.f42058c & 1) == 1;
    }

    public boolean B() {
        return (this.f42058c & 4) == 4;
    }

    /* renamed from: F */
    public b newBuilderForType() {
        return D();
    }

    /* renamed from: G */
    public b toBuilder() {
        return E(this);
    }

    public void a(kotlin.reflect.jvm.internal.impl.protobuf.f fVar) throws IOException {
        getSerializedSize();
        if ((this.f42058c & 1) == 1) {
            fVar.S(1, this.f42059d.getNumber());
        }
        for (int i10 = 0; i10 < this.f42060e.size(); i10++) {
            fVar.d0(2, this.f42060e.get(i10));
        }
        if ((this.f42058c & 2) == 2) {
            fVar.d0(3, this.f42061f);
        }
        if ((this.f42058c & 4) == 4) {
            fVar.S(4, this.f42062g.getNumber());
        }
        fVar.i0(this.f42057b);
    }

    public s<f> getParserForType() {
        return f42056k;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42064i;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42058c & 1) == 1) {
            i10 = kotlin.reflect.jvm.internal.impl.protobuf.f.h(1, this.f42059d.getNumber()) + 0;
        } else {
            i10 = 0;
        }
        for (int i12 = 0; i12 < this.f42060e.size(); i12++) {
            i10 += kotlin.reflect.jvm.internal.impl.protobuf.f.s(2, this.f42060e.get(i12));
        }
        if ((this.f42058c & 2) == 2) {
            i10 += kotlin.reflect.jvm.internal.impl.protobuf.f.s(3, this.f42061f);
        }
        if ((this.f42058c & 4) == 4) {
            i10 += kotlin.reflect.jvm.internal.impl.protobuf.f.h(4, this.f42062g.getNumber());
        }
        int size = i10 + this.f42057b.size();
        this.f42064i = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42063h;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < w(); i10++) {
            if (!v(i10).isInitialized()) {
                this.f42063h = 0;
                return false;
            }
        }
        if (!z() || t().isInitialized()) {
            this.f42063h = 1;
            return true;
        }
        this.f42063h = 0;
        return false;
    }

    public h t() {
        return this.f42061f;
    }

    public h v(int i10) {
        return this.f42060e.get(i10);
    }

    public int w() {
        return this.f42060e.size();
    }

    public c x() {
        return this.f42059d;
    }

    public d y() {
        return this.f42062g;
    }

    public boolean z() {
        return (this.f42058c & 2) == 2;
    }

    private f(i.b bVar) {
        super(bVar);
        this.f42063h = -1;
        this.f42064i = -1;
        this.f42057b = bVar.f();
    }

    private f(boolean z10) {
        this.f42063h = -1;
        this.f42064i = -1;
        this.f42057b = kotlin.reflect.jvm.internal.impl.protobuf.d.f42670a;
    }

    private f(e eVar, g gVar) throws k {
        this.f42063h = -1;
        this.f42064i = -1;
        C();
        d.b q10 = kotlin.reflect.jvm.internal.impl.protobuf.d.q();
        kotlin.reflect.jvm.internal.impl.protobuf.f J = kotlin.reflect.jvm.internal.impl.protobuf.f.J(q10, 1);
        boolean z10 = false;
        boolean z11 = false;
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
                            this.f42058c |= 1;
                            this.f42059d = valueOf;
                        }
                    } else if (K == 18) {
                        if (!(z11 & true)) {
                            this.f42060e = new ArrayList();
                            z11 |= true;
                        }
                        this.f42060e.add(eVar.u(h.f42080n, gVar));
                    } else if (K == 26) {
                        h.b Q = (this.f42058c & 2) == 2 ? this.f42061f.toBuilder() : null;
                        h hVar = (h) eVar.u(h.f42080n, gVar);
                        this.f42061f = hVar;
                        if (Q != null) {
                            Q.h(hVar);
                            this.f42061f = Q.l();
                        }
                        this.f42058c |= 2;
                    } else if (K == 32) {
                        int n11 = eVar.n();
                        d valueOf2 = d.valueOf(n11);
                        if (valueOf2 == null) {
                            J.o0(K);
                            J.o0(n11);
                        } else {
                            this.f42058c |= 4;
                            this.f42062g = valueOf2;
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
                if (z11 & true) {
                    this.f42060e = Collections.unmodifiableList(this.f42060e);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42057b = q10.m();
                    throw th3;
                }
                this.f42057b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 & true) {
            this.f42060e = Collections.unmodifiableList(this.f42060e);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42057b = q10.m();
            throw th4;
        }
        this.f42057b = q10.m();
        h();
    }
}
