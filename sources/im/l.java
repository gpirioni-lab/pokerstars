package im;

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

public final class l extends i.d<l> {

    /* renamed from: l  reason: collision with root package name */
    private static final l f42136l;

    /* renamed from: m  reason: collision with root package name */
    public static s<l> f42137m = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42138c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42139d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public List<i> f42140e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public List<n> f42141f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public List<r> f42142g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public t f42143h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public w f42144i;

    /* renamed from: j  reason: collision with root package name */
    private byte f42145j;

    /* renamed from: k  reason: collision with root package name */
    private int f42146k;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<l> {
        a() {
        }

        /* renamed from: m */
        public l c(e eVar, g gVar) throws k {
            return new l(eVar, gVar);
        }
    }

    public static final class b extends i.c<l, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42147d;

        /* renamed from: e  reason: collision with root package name */
        private List<i> f42148e = Collections.emptyList();

        /* renamed from: f  reason: collision with root package name */
        private List<n> f42149f = Collections.emptyList();

        /* renamed from: g  reason: collision with root package name */
        private List<r> f42150g = Collections.emptyList();

        /* renamed from: h  reason: collision with root package name */
        private t f42151h = t.r();

        /* renamed from: i  reason: collision with root package name */
        private w f42152i = w.p();

        private b() {
            v();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
            if ((this.f42147d & 1) != 1) {
                this.f42148e = new ArrayList(this.f42148e);
                this.f42147d |= 1;
            }
        }

        private void t() {
            if ((this.f42147d & 2) != 2) {
                this.f42149f = new ArrayList(this.f42149f);
                this.f42147d |= 2;
            }
        }

        private void u() {
            if ((this.f42147d & 4) != 4) {
                this.f42150g = new ArrayList(this.f42150g);
                this.f42147d |= 4;
            }
        }

        private void v() {
        }

        /* renamed from: o */
        public l build() {
            l p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public l p() {
            l lVar = new l((i.c) this);
            int i10 = this.f42147d;
            int i11 = 1;
            if ((i10 & 1) == 1) {
                this.f42148e = Collections.unmodifiableList(this.f42148e);
                this.f42147d &= -2;
            }
            List unused = lVar.f42140e = this.f42148e;
            if ((this.f42147d & 2) == 2) {
                this.f42149f = Collections.unmodifiableList(this.f42149f);
                this.f42147d &= -3;
            }
            List unused2 = lVar.f42141f = this.f42149f;
            if ((this.f42147d & 4) == 4) {
                this.f42150g = Collections.unmodifiableList(this.f42150g);
                this.f42147d &= -5;
            }
            List unused3 = lVar.f42142g = this.f42150g;
            if ((i10 & 8) != 8) {
                i11 = 0;
            }
            t unused4 = lVar.f42143h = this.f42151h;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            w unused5 = lVar.f42144i = this.f42152i;
            int unused6 = lVar.f42139d = i11;
            return lVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        /* renamed from: w */
        public b h(l lVar) {
            if (lVar == l.F()) {
                return this;
            }
            if (!lVar.f42140e.isEmpty()) {
                if (this.f42148e.isEmpty()) {
                    this.f42148e = lVar.f42140e;
                    this.f42147d &= -2;
                } else {
                    s();
                    this.f42148e.addAll(lVar.f42140e);
                }
            }
            if (!lVar.f42141f.isEmpty()) {
                if (this.f42149f.isEmpty()) {
                    this.f42149f = lVar.f42141f;
                    this.f42147d &= -3;
                } else {
                    t();
                    this.f42149f.addAll(lVar.f42141f);
                }
            }
            if (!lVar.f42142g.isEmpty()) {
                if (this.f42150g.isEmpty()) {
                    this.f42150g = lVar.f42142g;
                    this.f42147d &= -5;
                } else {
                    u();
                    this.f42150g.addAll(lVar.f42142g);
                }
            }
            if (lVar.S()) {
                y(lVar.Q());
            }
            if (lVar.T()) {
                z(lVar.R());
            }
            m(lVar);
            i(f().c(lVar.f42138c));
            return this;
        }

        /* renamed from: x */
        public b g(e eVar, g gVar) throws IOException {
            l lVar;
            l lVar2 = null;
            try {
                l c10 = l.f42137m.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                lVar = (l) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                lVar2 = lVar;
            }
            if (lVar2 != null) {
                h(lVar2);
            }
            throw th;
        }

        public b y(t tVar) {
            if ((this.f42147d & 8) != 8 || this.f42151h == t.r()) {
                this.f42151h = tVar;
            } else {
                this.f42151h = t.z(this.f42151h).h(tVar).l();
            }
            this.f42147d |= 8;
            return this;
        }

        public b z(w wVar) {
            if ((this.f42147d & 16) != 16 || this.f42152i == w.p()) {
                this.f42152i = wVar;
            } else {
                this.f42152i = w.u(this.f42152i).h(wVar).l();
            }
            this.f42147d |= 16;
            return this;
        }
    }

    static {
        l lVar = new l(true);
        f42136l = lVar;
        lVar.U();
    }

    public static l F() {
        return f42136l;
    }

    private void U() {
        this.f42140e = Collections.emptyList();
        this.f42141f = Collections.emptyList();
        this.f42142g = Collections.emptyList();
        this.f42143h = t.r();
        this.f42144i = w.p();
    }

    public static b V() {
        return b.r();
    }

    public static b W(l lVar) {
        return V().h(lVar);
    }

    public static l Y(InputStream inputStream, g gVar) throws IOException {
        return f42137m.a(inputStream, gVar);
    }

    /* renamed from: G */
    public l getDefaultInstanceForType() {
        return f42136l;
    }

    public i H(int i10) {
        return this.f42140e.get(i10);
    }

    public int I() {
        return this.f42140e.size();
    }

    public List<i> J() {
        return this.f42140e;
    }

    public n K(int i10) {
        return this.f42141f.get(i10);
    }

    public int L() {
        return this.f42141f.size();
    }

    public List<n> M() {
        return this.f42141f;
    }

    public r N(int i10) {
        return this.f42142g.get(i10);
    }

    public int O() {
        return this.f42142g.size();
    }

    public List<r> P() {
        return this.f42142g;
    }

    public t Q() {
        return this.f42143h;
    }

    public w R() {
        return this.f42144i;
    }

    public boolean S() {
        return (this.f42139d & 1) == 1;
    }

    public boolean T() {
        return (this.f42139d & 2) == 2;
    }

    /* renamed from: X */
    public b newBuilderForType() {
        return V();
    }

    /* renamed from: Z */
    public b toBuilder() {
        return W(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        for (int i10 = 0; i10 < this.f42140e.size(); i10++) {
            fVar.d0(3, this.f42140e.get(i10));
        }
        for (int i11 = 0; i11 < this.f42141f.size(); i11++) {
            fVar.d0(4, this.f42141f.get(i11));
        }
        for (int i12 = 0; i12 < this.f42142g.size(); i12++) {
            fVar.d0(5, this.f42142g.get(i12));
        }
        if ((this.f42139d & 1) == 1) {
            fVar.d0(30, this.f42143h);
        }
        if ((this.f42139d & 2) == 2) {
            fVar.d0(32, this.f42144i);
        }
        t10.a(200, fVar);
        fVar.i0(this.f42138c);
    }

    public s<l> getParserForType() {
        return f42137m;
    }

    public int getSerializedSize() {
        int i10 = this.f42146k;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f42140e.size(); i12++) {
            i11 += f.s(3, this.f42140e.get(i12));
        }
        for (int i13 = 0; i13 < this.f42141f.size(); i13++) {
            i11 += f.s(4, this.f42141f.get(i13));
        }
        for (int i14 = 0; i14 < this.f42142g.size(); i14++) {
            i11 += f.s(5, this.f42142g.get(i14));
        }
        if ((this.f42139d & 1) == 1) {
            i11 += f.s(30, this.f42143h);
        }
        if ((this.f42139d & 2) == 2) {
            i11 += f.s(32, this.f42144i);
        }
        int o10 = i11 + o() + this.f42138c.size();
        this.f42146k = o10;
        return o10;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42145j;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < I(); i10++) {
            if (!H(i10).isInitialized()) {
                this.f42145j = 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < L(); i11++) {
            if (!K(i11).isInitialized()) {
                this.f42145j = 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < O(); i12++) {
            if (!N(i12).isInitialized()) {
                this.f42145j = 0;
                return false;
            }
        }
        if (S() && !Q().isInitialized()) {
            this.f42145j = 0;
            return false;
        } else if (!n()) {
            this.f42145j = 0;
            return false;
        } else {
            this.f42145j = 1;
            return true;
        }
    }

    private l(i.c<l, ?> cVar) {
        super(cVar);
        this.f42145j = -1;
        this.f42146k = -1;
        this.f42138c = cVar.f();
    }

    private l(boolean z10) {
        this.f42145j = -1;
        this.f42146k = -1;
        this.f42138c = d.f42670a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: im.t$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: im.w$b} */
    /* JADX WARNING: type inference failed for: r9v0 */
    /* JADX WARNING: type inference failed for: r9v5 */
    /* JADX WARNING: type inference failed for: r9v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private l(kotlin.reflect.jvm.internal.impl.protobuf.e r11, kotlin.reflect.jvm.internal.impl.protobuf.g r12) throws kotlin.reflect.jvm.internal.impl.protobuf.k {
        /*
            r10 = this;
            r10.<init>()
            r0 = -1
            r10.f42145j = r0
            r10.f42146k = r0
            r10.U()
            kotlin.reflect.jvm.internal.impl.protobuf.d$b r0 = kotlin.reflect.jvm.internal.impl.protobuf.d.q()
            r1 = 1
            kotlin.reflect.jvm.internal.impl.protobuf.f r2 = kotlin.reflect.jvm.internal.impl.protobuf.f.J(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0016:
            r5 = 4
            r6 = 2
            if (r3 != 0) goto L_0x012b
            int r7 = r11.K()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            if (r7 == 0) goto L_0x00d7
            r8 = 26
            if (r7 == r8) goto L_0x00bd
            r8 = 34
            if (r7 == r8) goto L_0x00a3
            r8 = 42
            if (r7 == r8) goto L_0x0089
            r8 = 242(0xf2, float:3.39E-43)
            r9 = 0
            if (r7 == r8) goto L_0x0063
            r8 = 258(0x102, float:3.62E-43)
            if (r7 == r8) goto L_0x003d
            boolean r5 = r10.k(r11, r2, r12, r7)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            if (r5 != 0) goto L_0x0016
            goto L_0x00d7
        L_0x003d:
            int r7 = r10.f42139d     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7 = r7 & r6
            if (r7 != r6) goto L_0x0048
            im.w r7 = r10.f42144i     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            im.w$b r9 = r7.toBuilder()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
        L_0x0048:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.w> r7 = im.w.f42376g     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.q r7 = r11.u(r7, r12)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            im.w r7 = (im.w) r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r10.f42144i = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            if (r9 == 0) goto L_0x005d
            r9.h(r7)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            im.w r7 = r9.l()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r10.f42144i = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
        L_0x005d:
            int r7 = r10.f42139d     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7 = r7 | r6
            r10.f42139d = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            goto L_0x0016
        L_0x0063:
            int r7 = r10.f42139d     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7 = r7 & r1
            if (r7 != r1) goto L_0x006e
            im.t r7 = r10.f42143h     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            im.t$b r9 = r7.toBuilder()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
        L_0x006e:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.t> r7 = im.t.f42327i     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.q r7 = r11.u(r7, r12)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            im.t r7 = (im.t) r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r10.f42143h = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            if (r9 == 0) goto L_0x0083
            r9.h(r7)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            im.t r7 = r9.l()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r10.f42143h = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
        L_0x0083:
            int r7 = r10.f42139d     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7 = r7 | r1
            r10.f42139d = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            goto L_0x0016
        L_0x0089:
            r7 = r4 & 4
            if (r7 == r5) goto L_0x0096
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7.<init>()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r10.f42142g = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r4 = r4 | 4
        L_0x0096:
            java.util.List<im.r> r7 = r10.f42142g     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.r> r8 = im.r.f42282q     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.q r8 = r11.u(r8, r12)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7.add(r8)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            goto L_0x0016
        L_0x00a3:
            r7 = r4 & 2
            if (r7 == r6) goto L_0x00b0
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7.<init>()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r10.f42141f = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r4 = r4 | 2
        L_0x00b0:
            java.util.List<im.n> r7 = r10.f42141f     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.n> r8 = im.n.f42169w     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.q r8 = r11.u(r8, r12)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7.add(r8)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            goto L_0x0016
        L_0x00bd:
            r7 = r4 & 1
            if (r7 == r1) goto L_0x00ca
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7.<init>()     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r10.f42140e = r7     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r4 = r4 | 1
        L_0x00ca:
            java.util.List<im.i> r7 = r10.f42140e     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.i> r8 = im.i.f42101w     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            kotlin.reflect.jvm.internal.impl.protobuf.q r8 = r11.u(r8, r12)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            r7.add(r8)     // Catch:{ k -> 0x00eb, IOException -> 0x00dc }
            goto L_0x0016
        L_0x00d7:
            r3 = 1
            goto L_0x0016
        L_0x00da:
            r11 = move-exception
            goto L_0x00f1
        L_0x00dc:
            r11 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r12 = new kotlin.reflect.jvm.internal.impl.protobuf.k     // Catch:{ all -> 0x00da }
            java.lang.String r11 = r11.getMessage()     // Catch:{ all -> 0x00da }
            r12.<init>(r11)     // Catch:{ all -> 0x00da }
            kotlin.reflect.jvm.internal.impl.protobuf.k r11 = r12.i(r10)     // Catch:{ all -> 0x00da }
            throw r11     // Catch:{ all -> 0x00da }
        L_0x00eb:
            r11 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r11 = r11.i(r10)     // Catch:{ all -> 0x00da }
            throw r11     // Catch:{ all -> 0x00da }
        L_0x00f1:
            r12 = r4 & 1
            if (r12 != r1) goto L_0x00fd
            java.util.List<im.i> r12 = r10.f42140e
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f42140e = r12
        L_0x00fd:
            r12 = r4 & 2
            if (r12 != r6) goto L_0x0109
            java.util.List<im.n> r12 = r10.f42141f
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f42141f = r12
        L_0x0109:
            r12 = r4 & 4
            if (r12 != r5) goto L_0x0115
            java.util.List<im.r> r12 = r10.f42142g
            java.util.List r12 = java.util.Collections.unmodifiableList(r12)
            r10.f42142g = r12
        L_0x0115:
            r2.I()     // Catch:{ IOException -> 0x0118, all -> 0x011f }
        L_0x0118:
            kotlin.reflect.jvm.internal.impl.protobuf.d r12 = r0.m()
            r10.f42138c = r12
            goto L_0x0127
        L_0x011f:
            r11 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r12 = r0.m()
            r10.f42138c = r12
            throw r11
        L_0x0127:
            r10.h()
            throw r11
        L_0x012b:
            r11 = r4 & 1
            if (r11 != r1) goto L_0x0137
            java.util.List<im.i> r11 = r10.f42140e
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f42140e = r11
        L_0x0137:
            r11 = r4 & 2
            if (r11 != r6) goto L_0x0143
            java.util.List<im.n> r11 = r10.f42141f
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f42141f = r11
        L_0x0143:
            r11 = r4 & 4
            if (r11 != r5) goto L_0x014f
            java.util.List<im.r> r11 = r10.f42142g
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r10.f42142g = r11
        L_0x014f:
            r2.I()     // Catch:{ IOException -> 0x0152, all -> 0x0159 }
        L_0x0152:
            kotlin.reflect.jvm.internal.impl.protobuf.d r11 = r0.m()
            r10.f42138c = r11
            goto L_0x0161
        L_0x0159:
            r11 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r12 = r0.m()
            r10.f42138c = r12
            throw r11
        L_0x0161:
            r10.h()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: im.l.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.g):void");
    }
}
