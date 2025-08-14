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

public final class w extends i implements r {

    /* renamed from: f  reason: collision with root package name */
    private static final w f42375f;

    /* renamed from: g  reason: collision with root package name */
    public static s<w> f42376g = new a();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final d f42377b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public List<v> f42378c;

    /* renamed from: d  reason: collision with root package name */
    private byte f42379d;

    /* renamed from: e  reason: collision with root package name */
    private int f42380e;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<w> {
        a() {
        }

        /* renamed from: m */
        public w c(e eVar, g gVar) throws k {
            return new w(eVar, gVar);
        }
    }

    public static final class b extends i.b<w, b> implements r {

        /* renamed from: b  reason: collision with root package name */
        private int f42381b;

        /* renamed from: c  reason: collision with root package name */
        private List<v> f42382c = Collections.emptyList();

        private b() {
            p();
        }

        /* access modifiers changed from: private */
        public static b n() {
            return new b();
        }

        private void o() {
            if ((this.f42381b & 1) != 1) {
                this.f42382c = new ArrayList(this.f42382c);
                this.f42381b |= 1;
            }
        }

        private void p() {
        }

        /* renamed from: k */
        public w build() {
            w l10 = l();
            if (l10.isInitialized()) {
                return l10;
            }
            throw a.C0781a.c(l10);
        }

        public w l() {
            w wVar = new w((i.b) this);
            if ((this.f42381b & 1) == 1) {
                this.f42382c = Collections.unmodifiableList(this.f42382c);
                this.f42381b &= -2;
            }
            List unused = wVar.f42378c = this.f42382c;
            return wVar;
        }

        /* renamed from: m */
        public b e() {
            return n().h(l());
        }

        /* renamed from: q */
        public b h(w wVar) {
            if (wVar == w.p()) {
                return this;
            }
            if (!wVar.f42378c.isEmpty()) {
                if (this.f42382c.isEmpty()) {
                    this.f42382c = wVar.f42378c;
                    this.f42381b &= -2;
                } else {
                    o();
                    this.f42382c.addAll(wVar.f42378c);
                }
            }
            i(f().c(wVar.f42377b));
            return this;
        }

        /* renamed from: r */
        public b g(e eVar, g gVar) throws IOException {
            w wVar;
            w wVar2 = null;
            try {
                w c10 = w.f42376g.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                wVar = (w) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                wVar2 = wVar;
            }
            if (wVar2 != null) {
                h(wVar2);
            }
            throw th;
        }
    }

    static {
        w wVar = new w(true);
        f42375f = wVar;
        wVar.s();
    }

    public static w p() {
        return f42375f;
    }

    private void s() {
        this.f42378c = Collections.emptyList();
    }

    public static b t() {
        return b.n();
    }

    public static b u(w wVar) {
        return t().h(wVar);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        for (int i10 = 0; i10 < this.f42378c.size(); i10++) {
            fVar.d0(1, this.f42378c.get(i10));
        }
        fVar.i0(this.f42377b);
    }

    public s<w> getParserForType() {
        return f42376g;
    }

    public int getSerializedSize() {
        int i10 = this.f42380e;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42378c.size(); i12++) {
            i11 += f.s(1, this.f42378c.get(i12));
        }
        int size = i11 + this.f42377b.size();
        this.f42380e = size;
        return size;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42379d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f42379d = 1;
        return true;
    }

    public int q() {
        return this.f42378c.size();
    }

    public List<v> r() {
        return this.f42378c;
    }

    /* renamed from: v */
    public b newBuilderForType() {
        return t();
    }

    /* renamed from: w */
    public b toBuilder() {
        return u(this);
    }

    private w(i.b bVar) {
        super(bVar);
        this.f42379d = -1;
        this.f42380e = -1;
        this.f42377b = bVar.f();
    }

    private w(boolean z10) {
        this.f42379d = -1;
        this.f42380e = -1;
        this.f42377b = d.f42670a;
    }

    private w(e eVar, g gVar) throws k {
        this.f42379d = -1;
        this.f42380e = -1;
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
                            this.f42378c = new ArrayList();
                            z11 |= true;
                        }
                        this.f42378c.add(eVar.u(v.f42357m, gVar));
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
                    this.f42378c = Collections.unmodifiableList(this.f42378c);
                }
                try {
                    J.I();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f42377b = q10.m();
                    throw th3;
                }
                this.f42377b = q10.m();
                h();
                throw th2;
            }
        }
        if (z11 && true) {
            this.f42378c = Collections.unmodifiableList(this.f42378c);
        }
        try {
            J.I();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f42377b = q10.m();
            throw th4;
        }
        this.f42377b = q10.m();
        h();
    }
}
