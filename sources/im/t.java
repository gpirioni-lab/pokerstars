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
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class t extends i implements r {

    /* renamed from: h  reason: collision with root package name */
    private static final t f42326h;

    /* renamed from: i  reason: collision with root package name */
    public static s<t> f42327i = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final d f42328b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f42329c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public List<q> f42330d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public int f42331e;

    /* renamed from: f  reason: collision with root package name */
    private byte f42332f;

    /* renamed from: g  reason: collision with root package name */
    private int f42333g;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<t> {
        a() {
        }

        /* renamed from: m */
        public t c(e eVar, g gVar) throws k {
            return new t(eVar, gVar);
        }
    }

    public static final class b extends i.b<t, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42334b;

        /* renamed from: c  reason: collision with root package name */
        private List<q> f42335c = Collections.emptyList();

        /* renamed from: d  reason: collision with root package name */
        private int f42336d = -1;

        private b() {
            p();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
            if ((this.f42334b & 1) != 1) {
                this.f42335c = new ArrayList(this.f42335c);
                this.f42334b |= 1;
            }
        }

        private void p() {
        }

        /* renamed from: k */
        public t build() {
            t l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public t l() {
            t tVar = new t((i.b) this);
            int i10 = this.f42334b;
            int i11 = 1;
            if ((i10 & 1) == 1) {
                this.f42335c = Collections.unmodifiableList(this.f42335c);
                this.f42334b &= -2;
            }
            List unused = tVar.f42330d = this.f42335c;
            if ((i10 & 2) != 2) {
                i11 = 0;
            }
            int unused2 = tVar.f42331e = this.f42336d;
            int unused3 = tVar.f42329c = i11;
            return tVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        /* renamed from: q */
        public b h(t tVar) {
            if (tVar == t.r()) {
                return this;
            }
            if (!tVar.f42330d.isEmpty()) {
                if (this.f42335c.isEmpty()) {
                    this.f42335c = tVar.f42330d;
                    this.f42334b &= -2;
                } else {
                    o();
                    this.f42335c.addAll(tVar.f42330d);
                }
            }
            if (tVar.w()) {
                s(tVar.s());
            }
            i(f().c(tVar.f42328b));
            return this;
        }

        /* renamed from: r */
        public b g(e eVar, g gVar) throws IOException {
            t tVar;
            t tVar2 = null;
            try {
                t c10 = t.f42327i.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                tVar = (t) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                tVar2 = tVar;
            }
            if (tVar2 != null) {
                h(tVar2);
            }
            throw th;
        }

        public b s(int i10) {
            this.f42334b |= 2;
            this.f42336d = i10;
            return this;
        }
    }

    static {
        t tVar = new t(true);
        f42326h = tVar;
        tVar.x();
    }

    public static t r() {
        return f42326h;
    }

    private void x() {
        this.f42330d = Collections.emptyList();
        this.f42331e = -1;
    }

    public static b y() {
        return b.n();
    }

    public static b z(t tVar) {
        return y().h(tVar);
    }

    /* renamed from: A */
    public b newBuilderForType() {
        return y();
    }

    /* renamed from: B */
    public b toBuilder() {
        return z(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f42330d.size(); i10++) {
            fVar.d0(1, this.f42330d.get(i10));
        }
        if ((this.f42329c & 1) == 1) {
            fVar.a0(2, this.f42331e);
        }
        fVar.i0(this.f42328b);
    }

    public s<t> getParserForType() {
        return f42327i;
    }

    public int getSerializedSize() {
        int i10 = this.f42333g;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42330d.size(); i12++) {
            i11 += f.s(1, this.f42330d.get(i12));
        }
        if ((this.f42329c & 1) == 1) {
            i11 += f.o(2, this.f42331e);
        }
        int size = i11 + this.f42328b.size();
        this.f42333g = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42332f;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < u(); i10++) {
            if (!t(i10).isInitialized()) {
                this.f42332f = 0;
                return false;
            }
        }
        this.f42332f = 1;
        return true;
    }

    public int s() {
        return this.f42331e;
    }

    public q t(int i10) {
        return this.f42330d.get(i10);
    }

    public int u() {
        return this.f42330d.size();
    }

    public List<q> v() {
        return this.f42330d;
    }

    public boolean w() {
        return (this.f42329c & 1) == 1;
    }

    private t(i.b bVar) {
        super(bVar);
        this.f42332f = -1;
        this.f42333g = -1;
        this.f42328b = bVar.f();
    }

    private t(boolean z10) {
        this.f42332f = -1;
        this.f42333g = -1;
        this.f42328b = d.f42670a;
    }

    private t(e eVar, g gVar) throws k {
        this.f42332f = -1;
        this.f42333g = -1;
        x();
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
                            this.f42330d = new ArrayList();
                            z11 |= true;
                        }
                        this.f42330d.add(eVar.u(q.f42234v, gVar));
                    } else if (K == 16) {
                        this.f42329c |= 1;
                        this.f42331e = eVar.s();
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
                    this.f42330d = Collections.unmodifiableList(this.f42330d);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42328b = q10.m();
                    throw th3;
                }
                this.f42328b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 && true) {
            this.f42330d = Collections.unmodifiableList(this.f42330d);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42328b = q10.m();
            throw th4;
        }
        this.f42328b = q10.m();
        h();
    }
}
