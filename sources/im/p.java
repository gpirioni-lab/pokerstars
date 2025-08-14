package im;

import java.io.IOException;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.e;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.n;
import kotlin.reflect.jvm.internal.impl.protobuf.o;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.s;
import kotlin.reflect.jvm.internal.impl.protobuf.t;

public final class p extends i implements r {

    /* renamed from: f  reason: collision with root package name */
    private static final p f42225f;

    /* renamed from: g  reason: collision with root package name */
    public static s<p> f42226g = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final d f42227b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public o f42228c;

    /* renamed from: d  reason: collision with root package name */
    private byte f42229d;

    /* renamed from: e  reason: collision with root package name */
    private int f42230e;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<p> {
        a() {
        }

        /* renamed from: m */
        public p c(e eVar, g gVar) throws k {
            return new p(eVar, gVar);
        }
    }

    public static final class b extends i.b<p, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42231b;

        /* renamed from: c  reason: collision with root package name */
        private o f42232c = n.f42736b;

        private b() {
            p();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
            if ((this.f42231b & 1) != 1) {
                this.f42232c = new n(this.f42232c);
                this.f42231b |= 1;
            }
        }

        private void p() {
        }

        /* renamed from: k */
        public p build() {
            p l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public p l() {
            p pVar = new p((i.b) this);
            if ((this.f42231b & 1) == 1) {
                this.f42232c = this.f42232c.getUnmodifiableView();
                this.f42231b &= -2;
            }
            o unused = pVar.f42228c = this.f42232c;
            return pVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        /* renamed from: q */
        public b h(p pVar) {
            if (pVar == p.p()) {
                return this;
            }
            if (!pVar.f42228c.isEmpty()) {
                if (this.f42232c.isEmpty()) {
                    this.f42232c = pVar.f42228c;
                    this.f42231b &= -2;
                } else {
                    o();
                    this.f42232c.addAll(pVar.f42228c);
                }
            }
            i(f().c(pVar.f42227b));
            return this;
        }

        /* renamed from: r */
        public b g(e eVar, g gVar) throws IOException {
            p pVar;
            p pVar2 = null;
            try {
                p c10 = p.f42226g.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                pVar = (p) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                pVar2 = pVar;
            }
            if (pVar2 != null) {
                h(pVar2);
            }
            throw th;
        }
    }

    static {
        p pVar = new p(true);
        f42225f = pVar;
        pVar.s();
    }

    public static p p() {
        return f42225f;
    }

    private void s() {
        this.f42228c = n.f42736b;
    }

    public static b t() {
        return b.n();
    }

    public static b u(p pVar) {
        return t().h(pVar);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f42228c.size(); i10++) {
            fVar.O(1, this.f42228c.getByteString(i10));
        }
        fVar.i0(this.f42227b);
    }

    public s<p> getParserForType() {
        return f42226g;
    }

    public int getSerializedSize() {
        int i10 = this.f42230e;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42228c.size(); i12++) {
            i11 += f.e(this.f42228c.getByteString(i12));
        }
        int size = 0 + i11 + (r().size() * 1) + this.f42227b.size();
        this.f42230e = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42229d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f42229d = 1;
        return true;
    }

    public String q(int i10) {
        return (String) this.f42228c.get(i10);
    }

    public t r() {
        return this.f42228c;
    }

    /* renamed from: v */
    public b newBuilderForType() {
        return t();
    }

    /* renamed from: w */
    public b toBuilder() {
        return u(this);
    }

    private p(i.b bVar) {
        super(bVar);
        this.f42229d = -1;
        this.f42230e = -1;
        this.f42227b = bVar.f();
    }

    private p(boolean z10) {
        this.f42229d = -1;
        this.f42230e = -1;
        this.f42227b = d.f42670a;
    }

    private p(e eVar, g gVar) throws k {
        this.f42229d = -1;
        this.f42230e = -1;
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
                        d l10 = eVar.l();
                        if (!z11 || !true) {
                            this.f42228c = new n();
                            z11 |= true;
                        }
                        this.f42228c.m(l10);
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
                    this.f42228c = this.f42228c.getUnmodifiableView();
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42227b = q10.m();
                    throw th3;
                }
                this.f42227b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 && true) {
            this.f42228c = this.f42228c.getUnmodifiableView();
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42227b = q10.m();
            throw th4;
        }
        this.f42227b = q10.m();
        h();
    }
}
