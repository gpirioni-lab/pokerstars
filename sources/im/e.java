package im;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.protobuf.a;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.f;
import kotlin.reflect.jvm.internal.impl.protobuf.g;
import kotlin.reflect.jvm.internal.impl.protobuf.i;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.protobuf.r;
import kotlin.reflect.jvm.internal.impl.protobuf.s;

public final class e extends i implements r {

    /* renamed from: f  reason: collision with root package name */
    private static final e f42047f;

    /* renamed from: g  reason: collision with root package name */
    public static s<e> f42048g = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final d f42049b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List<f> f42050c;

    /* renamed from: d  reason: collision with root package name */
    private byte f42051d;

    /* renamed from: e  reason: collision with root package name */
    private int f42052e;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<e> {
        a() {
        }

        /* renamed from: m */
        public e c(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
            return new e(eVar, gVar);
        }
    }

    public static final class b extends i.b<e, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42053b;

        /* renamed from: c  reason: collision with root package name */
        private List<f> f42054c = Collections.emptyList();

        private b() {
            p();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
            if ((this.f42053b & 1) != 1) {
                this.f42054c = new ArrayList(this.f42054c);
                this.f42053b |= 1;
            }
        }

        private void p() {
        }

        /* renamed from: k */
        public e build() {
            e l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public e l() {
            e eVar = new e((i.b) this);
            if ((this.f42053b & 1) == 1) {
                this.f42054c = Collections.unmodifiableList(this.f42054c);
                this.f42053b &= -2;
            }
            List unused = eVar.f42050c = this.f42054c;
            return eVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        /* renamed from: q */
        public b h(e eVar) {
            if (eVar == e.p()) {
                return this;
            }
            if (!eVar.f42050c.isEmpty()) {
                if (this.f42054c.isEmpty()) {
                    this.f42054c = eVar.f42050c;
                    this.f42053b &= -2;
                } else {
                    o();
                    this.f42054c.addAll(eVar.f42050c);
                }
            }
            i(f().c(eVar.f42049b));
            return this;
        }

        /* renamed from: r */
        public b g(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws IOException {
            e eVar2;
            e eVar3 = null;
            try {
                e c10 = e.f42048g.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                eVar2 = (e) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                eVar3 = eVar2;
            }
            if (eVar3 != null) {
                h(eVar3);
            }
            throw th;
        }
    }

    static {
        e eVar = new e(true);
        f42047f = eVar;
        eVar.s();
    }

    public static e p() {
        return f42047f;
    }

    private void s() {
        this.f42050c = Collections.emptyList();
    }

    public static b t() {
        return b.n();
    }

    public static b u(e eVar) {
        return t().h(eVar);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f42050c.size(); i10++) {
            fVar.d0(1, this.f42050c.get(i10));
        }
        fVar.i0(this.f42049b);
    }

    public s<e> getParserForType() {
        return f42048g;
    }

    public int getSerializedSize() {
        int i10 = this.f42052e;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42050c.size(); i12++) {
            i11 += f.s(1, this.f42050c.get(i12));
        }
        int size = i11 + this.f42049b.size();
        this.f42052e = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42051d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < r(); i10++) {
            if (!q(i10).isInitialized()) {
                this.f42051d = 0;
                return false;
            }
        }
        this.f42051d = 1;
        return true;
    }

    public f q(int i10) {
        return this.f42050c.get(i10);
    }

    public int r() {
        return this.f42050c.size();
    }

    /* renamed from: v */
    public b newBuilderForType() {
        return t();
    }

    /* renamed from: w */
    public b toBuilder() {
        return u(this);
    }

    private e(i.b bVar) {
        super(bVar);
        this.f42051d = -1;
        this.f42052e = -1;
        this.f42049b = bVar.f();
    }

    private e(boolean z10) {
        this.f42051d = -1;
        this.f42052e = -1;
        this.f42049b = d.f42670a;
    }

    private e(kotlin.reflect.jvm.internal.impl.protobuf.e eVar, g gVar) throws k {
        this.f42051d = -1;
        this.f42052e = -1;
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
                            this.f42050c = new ArrayList();
                            z11 |= true;
                        }
                        this.f42050c.add(eVar.u(f.f42056k, gVar));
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
                    this.f42050c = Collections.unmodifiableList(this.f42050c);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42049b = q10.m();
                    throw th3;
                }
                this.f42049b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 && true) {
            this.f42050c = Collections.unmodifiableList(this.f42050c);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42049b = q10.m();
            throw th4;
        }
        this.f42049b = q10.m();
        h();
    }
}
