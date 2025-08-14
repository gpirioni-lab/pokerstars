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

public final class m extends i.d<m> {

    /* renamed from: k  reason: collision with root package name */
    private static final m f42153k;

    /* renamed from: l  reason: collision with root package name */
    public static s<m> f42154l = new a();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final d f42155c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f42156d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public p f42157e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public o f42158f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public l f42159g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public List<c> f42160h;

    /* renamed from: i  reason: collision with root package name */
    private byte f42161i;

    /* renamed from: j  reason: collision with root package name */
    private int f42162j;

    static class a extends kotlin.reflect.jvm.internal.impl.protobuf.b<m> {
        a() {
        }

        /* renamed from: m */
        public m c(e eVar, g gVar) throws k {
            return new m(eVar, gVar);
        }
    }

    public static final class b extends i.c<m, b> {

        /* renamed from: d  reason: collision with root package name */
        private int f42163d;

        /* renamed from: e  reason: collision with root package name */
        private p f42164e = p.p();

        /* renamed from: f  reason: collision with root package name */
        private o f42165f = o.p();

        /* renamed from: g  reason: collision with root package name */
        private l f42166g = l.F();

        /* renamed from: h  reason: collision with root package name */
        private List<c> f42167h = Collections.emptyList();

        private b() {
            t();
        }

        /* access modifiers changed from: private */
        public static b r() {
            return new b();
        }

        private void s() {
            if ((this.f42163d & 8) != 8) {
                this.f42167h = new ArrayList(this.f42167h);
                this.f42163d |= 8;
            }
        }

        private void t() {
        }

        /* renamed from: o */
        public m build() {
            m p10 = p();
            if (p10.isInitialized()) {
                return p10;
            }
            throw a.C0781a.c(p10);
        }

        public m p() {
            m mVar = new m((i.c) this);
            int i10 = this.f42163d;
            int i11 = 1;
            if ((i10 & 1) != 1) {
                i11 = 0;
            }
            p unused = mVar.f42157e = this.f42164e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            o unused2 = mVar.f42158f = this.f42165f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            l unused3 = mVar.f42159g = this.f42166g;
            if ((this.f42163d & 8) == 8) {
                this.f42167h = Collections.unmodifiableList(this.f42167h);
                this.f42163d &= -9;
            }
            List unused4 = mVar.f42160h = this.f42167h;
            int unused5 = mVar.f42156d = i11;
            return mVar;
        }

        /* renamed from: q */
        public b e() {
            return r().h(p());
        }

        /* renamed from: u */
        public b h(m mVar) {
            if (mVar == m.F()) {
                return this;
            }
            if (mVar.M()) {
                y(mVar.J());
            }
            if (mVar.L()) {
                x(mVar.I());
            }
            if (mVar.K()) {
                w(mVar.H());
            }
            if (!mVar.f42160h.isEmpty()) {
                if (this.f42167h.isEmpty()) {
                    this.f42167h = mVar.f42160h;
                    this.f42163d &= -9;
                } else {
                    s();
                    this.f42167h.addAll(mVar.f42160h);
                }
            }
            m(mVar);
            i(f().c(mVar.f42155c));
            return this;
        }

        /* renamed from: v */
        public b g(e eVar, g gVar) throws IOException {
            m mVar;
            m mVar2 = null;
            try {
                m c10 = m.f42154l.c(eVar, gVar);
                if (c10 != null) {
                    h(c10);
                }
                return this;
            } catch (k e10) {
                mVar = (m) e10.a();
                throw e10;
            } catch (Throwable th2) {
                th = th2;
                mVar2 = mVar;
            }
            if (mVar2 != null) {
                h(mVar2);
            }
            throw th;
        }

        public b w(l lVar) {
            if ((this.f42163d & 4) != 4 || this.f42166g == l.F()) {
                this.f42166g = lVar;
            } else {
                this.f42166g = l.W(this.f42166g).h(lVar).p();
            }
            this.f42163d |= 4;
            return this;
        }

        public b x(o oVar) {
            if ((this.f42163d & 2) != 2 || this.f42165f == o.p()) {
                this.f42165f = oVar;
            } else {
                this.f42165f = o.u(this.f42165f).h(oVar).l();
            }
            this.f42163d |= 2;
            return this;
        }

        public b y(p pVar) {
            if ((this.f42163d & 1) != 1 || this.f42164e == p.p()) {
                this.f42164e = pVar;
            } else {
                this.f42164e = p.u(this.f42164e).h(pVar).l();
            }
            this.f42163d |= 1;
            return this;
        }
    }

    static {
        m mVar = new m(true);
        f42153k = mVar;
        mVar.N();
    }

    public static m F() {
        return f42153k;
    }

    private void N() {
        this.f42157e = p.p();
        this.f42158f = o.p();
        this.f42159g = l.F();
        this.f42160h = Collections.emptyList();
    }

    public static b O() {
        return b.r();
    }

    public static b P(m mVar) {
        return O().h(mVar);
    }

    public static m R(InputStream inputStream, g gVar) throws IOException {
        return f42154l.a(inputStream, gVar);
    }

    public c C(int i10) {
        return this.f42160h.get(i10);
    }

    public int D() {
        return this.f42160h.size();
    }

    public List<c> E() {
        return this.f42160h;
    }

    /* renamed from: G */
    public m getDefaultInstanceForType() {
        return f42153k;
    }

    public l H() {
        return this.f42159g;
    }

    public o I() {
        return this.f42158f;
    }

    public p J() {
        return this.f42157e;
    }

    public boolean K() {
        return (this.f42156d & 4) == 4;
    }

    public boolean L() {
        return (this.f42156d & 2) == 2;
    }

    public boolean M() {
        return (this.f42156d & 1) == 1;
    }

    /* renamed from: Q */
    public b newBuilderForType() {
        return O();
    }

    /* renamed from: S */
    public b toBuilder() {
        return P(this);
    }

    public void a(f fVar) throws IOException {
        getSerializedSize();
        i.d<MessageType>.a t10 = t();
        if ((this.f42156d & 1) == 1) {
            fVar.d0(1, this.f42157e);
        }
        if ((this.f42156d & 2) == 2) {
            fVar.d0(2, this.f42158f);
        }
        if ((this.f42156d & 4) == 4) {
            fVar.d0(3, this.f42159g);
        }
        for (int i10 = 0; i10 < this.f42160h.size(); i10++) {
            fVar.d0(4, this.f42160h.get(i10));
        }
        t10.a(200, fVar);
        fVar.i0(this.f42155c);
    }

    public s<m> getParserForType() {
        return f42154l;
    }

    public int getSerializedSize() {
        int i10;
        int i11 = this.f42162j;
        if (i11 != -1) {
            return i11;
        }
        if ((this.f42156d & 1) == 1) {
            i10 = f.s(1, this.f42157e) + 0;
        } else {
            i10 = 0;
        }
        if ((this.f42156d & 2) == 2) {
            i10 += f.s(2, this.f42158f);
        }
        if ((this.f42156d & 4) == 4) {
            i10 += f.s(3, this.f42159g);
        }
        for (int i12 = 0; i12 < this.f42160h.size(); i12++) {
            i10 += f.s(4, this.f42160h.get(i12));
        }
        int o10 = i10 + o() + this.f42155c.size();
        this.f42162j = o10;
        return o10;
    }

    public final boolean isInitialized() {
        byte b10 = this.f42161i;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (L() && !I().isInitialized()) {
            this.f42161i = 0;
            return false;
        } else if (!K() || H().isInitialized()) {
            for (int i10 = 0; i10 < D(); i10++) {
                if (!C(i10).isInitialized()) {
                    this.f42161i = 0;
                    return false;
                }
            }
            if (!n()) {
                this.f42161i = 0;
                return false;
            }
            this.f42161i = 1;
            return true;
        } else {
            this.f42161i = 0;
            return false;
        }
    }

    private m(i.c<m, ?> cVar) {
        super(cVar);
        this.f42161i = -1;
        this.f42162j = -1;
        this.f42155c = cVar.f();
    }

    private m(boolean z10) {
        this.f42161i = -1;
        this.f42162j = -1;
        this.f42155c = d.f42670a;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: im.p$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: im.o$b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: im.l$b} */
    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v7 */
    /* JADX WARNING: type inference failed for: r8v8 */
    /* JADX WARNING: type inference failed for: r8v9 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private m(kotlin.reflect.jvm.internal.impl.protobuf.e r10, kotlin.reflect.jvm.internal.impl.protobuf.g r11) throws kotlin.reflect.jvm.internal.impl.protobuf.k {
        /*
            r9 = this;
            r9.<init>()
            r0 = -1
            r9.f42161i = r0
            r9.f42162j = r0
            r9.N()
            kotlin.reflect.jvm.internal.impl.protobuf.d$b r0 = kotlin.reflect.jvm.internal.impl.protobuf.d.q()
            r1 = 1
            kotlin.reflect.jvm.internal.impl.protobuf.f r2 = kotlin.reflect.jvm.internal.impl.protobuf.f.J(r0, r1)
            r3 = 0
            r4 = 0
        L_0x0016:
            r5 = 8
            if (r3 != 0) goto L_0x0104
            int r6 = r10.K()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            if (r6 == 0) goto L_0x00c8
            r7 = 10
            r8 = 0
            if (r6 == r7) goto L_0x00a1
            r7 = 18
            if (r6 == r7) goto L_0x0079
            r7 = 26
            if (r6 == r7) goto L_0x0052
            r7 = 34
            if (r6 == r7) goto L_0x0039
            boolean r5 = r9.k(r10, r2, r11, r6)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            if (r5 != 0) goto L_0x0016
            goto L_0x00c8
        L_0x0039:
            r6 = r4 & 8
            if (r6 == r5) goto L_0x0046
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r6.<init>()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r9.f42160h = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r4 = r4 | 8
        L_0x0046:
            java.util.List<im.c> r6 = r9.f42160h     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.c> r7 = im.c.O     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            kotlin.reflect.jvm.internal.impl.protobuf.q r7 = r10.u(r7, r11)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r6.add(r7)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            goto L_0x0016
        L_0x0052:
            int r6 = r9.f42156d     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r7 = 4
            r6 = r6 & r7
            if (r6 != r7) goto L_0x005e
            im.l r6 = r9.f42159g     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.l$b r8 = r6.toBuilder()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
        L_0x005e:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.l> r6 = im.l.f42137m     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            kotlin.reflect.jvm.internal.impl.protobuf.q r6 = r10.u(r6, r11)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.l r6 = (im.l) r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r9.f42159g = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            if (r8 == 0) goto L_0x0073
            r8.h(r6)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.l r6 = r8.p()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r9.f42159g = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
        L_0x0073:
            int r6 = r9.f42156d     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r6 = r6 | r7
            r9.f42156d = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            goto L_0x0016
        L_0x0079:
            int r6 = r9.f42156d     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r7 = 2
            r6 = r6 & r7
            if (r6 != r7) goto L_0x0085
            im.o r6 = r9.f42158f     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.o$b r8 = r6.toBuilder()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
        L_0x0085:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.o> r6 = im.o.f42205g     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            kotlin.reflect.jvm.internal.impl.protobuf.q r6 = r10.u(r6, r11)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.o r6 = (im.o) r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r9.f42158f = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            if (r8 == 0) goto L_0x009a
            r8.h(r6)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.o r6 = r8.l()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r9.f42158f = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
        L_0x009a:
            int r6 = r9.f42156d     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r6 = r6 | r7
            r9.f42156d = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            goto L_0x0016
        L_0x00a1:
            int r6 = r9.f42156d     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r6 = r6 & r1
            if (r6 != r1) goto L_0x00ac
            im.p r6 = r9.f42157e     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.p$b r8 = r6.toBuilder()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
        L_0x00ac:
            kotlin.reflect.jvm.internal.impl.protobuf.s<im.p> r6 = im.p.f42226g     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            kotlin.reflect.jvm.internal.impl.protobuf.q r6 = r10.u(r6, r11)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.p r6 = (im.p) r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r9.f42157e = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            if (r8 == 0) goto L_0x00c1
            r8.h(r6)     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            im.p r6 = r8.l()     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r9.f42157e = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
        L_0x00c1:
            int r6 = r9.f42156d     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            r6 = r6 | r1
            r9.f42156d = r6     // Catch:{ k -> 0x00dc, IOException -> 0x00cd }
            goto L_0x0016
        L_0x00c8:
            r3 = 1
            goto L_0x0016
        L_0x00cb:
            r10 = move-exception
            goto L_0x00e2
        L_0x00cd:
            r10 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r11 = new kotlin.reflect.jvm.internal.impl.protobuf.k     // Catch:{ all -> 0x00cb }
            java.lang.String r10 = r10.getMessage()     // Catch:{ all -> 0x00cb }
            r11.<init>(r10)     // Catch:{ all -> 0x00cb }
            kotlin.reflect.jvm.internal.impl.protobuf.k r10 = r11.i(r9)     // Catch:{ all -> 0x00cb }
            throw r10     // Catch:{ all -> 0x00cb }
        L_0x00dc:
            r10 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.k r10 = r10.i(r9)     // Catch:{ all -> 0x00cb }
            throw r10     // Catch:{ all -> 0x00cb }
        L_0x00e2:
            r11 = r4 & 8
            if (r11 != r5) goto L_0x00ee
            java.util.List<im.c> r11 = r9.f42160h
            java.util.List r11 = java.util.Collections.unmodifiableList(r11)
            r9.f42160h = r11
        L_0x00ee:
            r2.I()     // Catch:{ IOException -> 0x00f1, all -> 0x00f8 }
        L_0x00f1:
            kotlin.reflect.jvm.internal.impl.protobuf.d r11 = r0.m()
            r9.f42155c = r11
            goto L_0x0100
        L_0x00f8:
            r10 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r11 = r0.m()
            r9.f42155c = r11
            throw r10
        L_0x0100:
            r9.h()
            throw r10
        L_0x0104:
            r10 = r4 & 8
            if (r10 != r5) goto L_0x0110
            java.util.List<im.c> r10 = r9.f42160h
            java.util.List r10 = java.util.Collections.unmodifiableList(r10)
            r9.f42160h = r10
        L_0x0110:
            r2.I()     // Catch:{ IOException -> 0x0113, all -> 0x011a }
        L_0x0113:
            kotlin.reflect.jvm.internal.impl.protobuf.d r10 = r0.m()
            r9.f42155c = r10
            goto L_0x0122
        L_0x011a:
            r10 = move-exception
            kotlin.reflect.jvm.internal.impl.protobuf.d r11 = r0.m()
            r9.f42155c = r11
            throw r10
        L_0x0122:
            r9.h()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: im.m.<init>(kotlin.reflect.jvm.internal.impl.protobuf.e, kotlin.reflect.jvm.internal.impl.protobuf.g):void");
    }
}
