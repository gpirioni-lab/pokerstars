package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.t1;
import java.io.IOException;
import java.util.List;

final class j implements f1 {

    /* renamed from: a  reason: collision with root package name */
    private final i f5078a;

    /* renamed from: b  reason: collision with root package name */
    private int f5079b;

    /* renamed from: c  reason: collision with root package name */
    private int f5080c;

    /* renamed from: d  reason: collision with root package name */
    private int f5081d = 0;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f5082a;

        /* JADX WARNING: Can't wrap try/catch for region: R(36:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|33|34|36) */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x00c0 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.datastore.preferences.protobuf.t1$b[] r0 = androidx.datastore.preferences.protobuf.t1.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f5082a = r0
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.BOOL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.BYTES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.DOUBLE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.ENUM     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FIXED32     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FIXED64     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0054 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.FLOAT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0060 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.INT32     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x006c }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.INT64     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0078 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.MESSAGE     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0084 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SFIXED32     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x0090 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SFIXED64     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x009c }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SINT32     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x00a8 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.SINT64     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x00b4 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.STRING     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x00c0 }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.UINT32     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                int[] r0 = f5082a     // Catch:{ NoSuchFieldError -> 0x00cc }
                androidx.datastore.preferences.protobuf.t1$b r1 = androidx.datastore.preferences.protobuf.t1.b.UINT64     // Catch:{ NoSuchFieldError -> 0x00cc }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cc }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00cc }
            L_0x00cc:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.j.a.<clinit>():void");
        }
    }

    private j(i iVar) {
        i iVar2 = (i) a0.b(iVar, "input");
        this.f5078a = iVar2;
        iVar2.f5051d = this;
    }

    public static j h(i iVar) {
        j jVar = iVar.f5051d;
        if (jVar != null) {
            return jVar;
        }
        return new j(iVar);
    }

    private Object i(t1.b bVar, Class<?> cls, p pVar) throws IOException {
        switch (a.f5082a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(readBool());
            case 2:
                return readBytes();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(readEnum());
            case 5:
                return Integer.valueOf(readFixed32());
            case 6:
                return Long.valueOf(readFixed64());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(readInt32());
            case 9:
                return Long.valueOf(readInt64());
            case 10:
                return d(cls, pVar);
            case 11:
                return Integer.valueOf(readSFixed32());
            case 12:
                return Long.valueOf(readSFixed64());
            case 13:
                return Integer.valueOf(readSInt32());
            case 14:
                return Long.valueOf(readSInt64());
            case 15:
                return readStringRequireUtf8();
            case 16:
                return Integer.valueOf(readUInt32());
            case 17:
                return Long.valueOf(readUInt64());
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private <T> T j(g1<T> g1Var, p pVar) throws IOException {
        int i10 = this.f5080c;
        this.f5080c = t1.c(t1.a(this.f5079b), 4);
        try {
            T newInstance = g1Var.newInstance();
            g1Var.a(newInstance, this, pVar);
            g1Var.makeImmutable(newInstance);
            if (this.f5079b == this.f5080c) {
                return newInstance;
            }
            throw b0.g();
        } finally {
            this.f5080c = i10;
        }
    }

    private <T> T k(g1<T> g1Var, p pVar) throws IOException {
        int C = this.f5078a.C();
        i iVar = this.f5078a;
        if (iVar.f5048a < iVar.f5049b) {
            int l10 = iVar.l(C);
            T newInstance = g1Var.newInstance();
            this.f5078a.f5048a++;
            g1Var.a(newInstance, this, pVar);
            g1Var.makeImmutable(newInstance);
            this.f5078a.a(0);
            i iVar2 = this.f5078a;
            iVar2.f5048a--;
            iVar2.k(l10);
            return newInstance;
        }
        throw b0.h();
    }

    private void m(int i10) throws IOException {
        if (this.f5078a.d() != i10) {
            throw b0.k();
        }
    }

    private void n(int i10) throws IOException {
        if (t1.b(this.f5079b) != i10) {
            throw b0.d();
        }
    }

    private void o(int i10) throws IOException {
        if ((i10 & 3) != 0) {
            throw b0.g();
        }
    }

    private void p(int i10) throws IOException {
        if ((i10 & 7) != 0) {
            throw b0.g();
        }
    }

    public <T> T a(g1<T> g1Var, p pVar) throws IOException {
        n(2);
        return k(g1Var, pVar);
    }

    public <T> void b(List<T> list, g1<T> g1Var, p pVar) throws IOException {
        int B;
        if (t1.b(this.f5079b) == 2) {
            int i10 = this.f5079b;
            do {
                list.add(k(g1Var, pVar));
                if (!this.f5078a.e() && this.f5081d == 0) {
                    B = this.f5078a.B();
                } else {
                    return;
                }
            } while (B == i10);
            this.f5081d = B;
            return;
        }
        throw b0.d();
    }

    public <T> T c(g1<T> g1Var, p pVar) throws IOException {
        n(3);
        return j(g1Var, pVar);
    }

    public <T> T d(Class<T> cls, p pVar) throws IOException {
        n(2);
        return k(c1.a().d(cls), pVar);
    }

    public <T> T e(Class<T> cls, p pVar) throws IOException {
        n(3);
        return j(c1.a().d(cls), pVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
        if (skipField() != false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005b, code lost:
        throw new androidx.datastore.preferences.protobuf.b0("Unable to parse map entry.");
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <K, V> void f(java.util.Map<K, V> r8, androidx.datastore.preferences.protobuf.k0.a<K, V> r9, androidx.datastore.preferences.protobuf.p r10) throws java.io.IOException {
        /*
            r7 = this;
            r0 = 2
            r7.n(r0)
            androidx.datastore.preferences.protobuf.i r1 = r7.f5078a
            int r1 = r1.C()
            androidx.datastore.preferences.protobuf.i r2 = r7.f5078a
            int r1 = r2.l(r1)
            K r2 = r9.f5124b
            V r3 = r9.f5126d
        L_0x0014:
            int r4 = r7.getFieldNumber()     // Catch:{ all -> 0x0065 }
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L_0x005c
            androidx.datastore.preferences.protobuf.i r5 = r7.f5078a     // Catch:{ all -> 0x0065 }
            boolean r5 = r5.e()     // Catch:{ all -> 0x0065 }
            if (r5 == 0) goto L_0x0026
            goto L_0x005c
        L_0x0026:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L_0x0047
            if (r4 == r0) goto L_0x003a
            boolean r4 = r7.skipField()     // Catch:{ a -> 0x004f }
            if (r4 == 0) goto L_0x0034
            goto L_0x0014
        L_0x0034:
            androidx.datastore.preferences.protobuf.b0 r4 = new androidx.datastore.preferences.protobuf.b0     // Catch:{ a -> 0x004f }
            r4.<init>(r6)     // Catch:{ a -> 0x004f }
            throw r4     // Catch:{ a -> 0x004f }
        L_0x003a:
            androidx.datastore.preferences.protobuf.t1$b r4 = r9.f5125c     // Catch:{ a -> 0x004f }
            V r5 = r9.f5126d     // Catch:{ a -> 0x004f }
            java.lang.Class r5 = r5.getClass()     // Catch:{ a -> 0x004f }
            java.lang.Object r3 = r7.i(r4, r5, r10)     // Catch:{ a -> 0x004f }
            goto L_0x0014
        L_0x0047:
            androidx.datastore.preferences.protobuf.t1$b r4 = r9.f5123a     // Catch:{ a -> 0x004f }
            r5 = 0
            java.lang.Object r2 = r7.i(r4, r5, r5)     // Catch:{ a -> 0x004f }
            goto L_0x0014
        L_0x004f:
            boolean r4 = r7.skipField()     // Catch:{ all -> 0x0065 }
            if (r4 == 0) goto L_0x0056
            goto L_0x0014
        L_0x0056:
            androidx.datastore.preferences.protobuf.b0 r8 = new androidx.datastore.preferences.protobuf.b0     // Catch:{ all -> 0x0065 }
            r8.<init>(r6)     // Catch:{ all -> 0x0065 }
            throw r8     // Catch:{ all -> 0x0065 }
        L_0x005c:
            r8.put(r2, r3)     // Catch:{ all -> 0x0065 }
            androidx.datastore.preferences.protobuf.i r8 = r7.f5078a
            r8.k(r1)
            return
        L_0x0065:
            r8 = move-exception
            androidx.datastore.preferences.protobuf.i r9 = r7.f5078a
            r9.k(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.j.f(java.util.Map, androidx.datastore.preferences.protobuf.k0$a, androidx.datastore.preferences.protobuf.p):void");
    }

    public <T> void g(List<T> list, g1<T> g1Var, p pVar) throws IOException {
        int B;
        if (t1.b(this.f5079b) == 3) {
            int i10 = this.f5079b;
            do {
                list.add(j(g1Var, pVar));
                if (!this.f5078a.e() && this.f5081d == 0) {
                    B = this.f5078a.B();
                } else {
                    return;
                }
            } while (B == i10);
            this.f5081d = B;
            return;
        }
        throw b0.d();
    }

    public int getFieldNumber() throws IOException {
        int i10 = this.f5081d;
        if (i10 != 0) {
            this.f5079b = i10;
            this.f5081d = 0;
        } else {
            this.f5079b = this.f5078a.B();
        }
        int i11 = this.f5079b;
        if (i11 == 0 || i11 == this.f5080c) {
            return Integer.MAX_VALUE;
        }
        return t1.a(i11);
    }

    public int getTag() {
        return this.f5079b;
    }

    public void l(List<String> list, boolean z10) throws IOException {
        String str;
        int B;
        int B2;
        if (t1.b(this.f5079b) != 2) {
            throw b0.d();
        } else if (!(list instanceof g0) || z10) {
            do {
                if (z10) {
                    str = readStringRequireUtf8();
                } else {
                    str = readString();
                }
                list.add(str);
                if (!this.f5078a.e()) {
                    B = this.f5078a.B();
                } else {
                    return;
                }
            } while (B == this.f5079b);
            this.f5081d = B;
        } else {
            g0 g0Var = (g0) list;
            do {
                g0Var.A(readBytes());
                if (!this.f5078a.e()) {
                    B2 = this.f5078a.B();
                } else {
                    return;
                }
            } while (B2 == this.f5079b);
            this.f5081d = B2;
        }
    }

    public boolean readBool() throws IOException {
        n(0);
        return this.f5078a.m();
    }

    public void readBoolList(List<Boolean> list) throws IOException {
        int B;
        int B2;
        if (list instanceof f) {
            f fVar = (f) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    fVar.addBoolean(this.f5078a.m());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    fVar.addBoolean(this.f5078a.m());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Boolean.valueOf(this.f5078a.m()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Boolean.valueOf(this.f5078a.m()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public h readBytes() throws IOException {
        n(2);
        return this.f5078a.n();
    }

    public void readBytesList(List<h> list) throws IOException {
        int B;
        if (t1.b(this.f5079b) == 2) {
            do {
                list.add(readBytes());
                if (!this.f5078a.e()) {
                    B = this.f5078a.B();
                } else {
                    return;
                }
            } while (B == this.f5079b);
            this.f5081d = B;
            return;
        }
        throw b0.d();
    }

    public double readDouble() throws IOException {
        n(1);
        return this.f5078a.o();
    }

    public void readDoubleList(List<Double> list) throws IOException {
        int B;
        int B2;
        if (list instanceof m) {
            m mVar = (m) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 1) {
                do {
                    mVar.addDouble(this.f5078a.o());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int C = this.f5078a.C();
                p(C);
                int d10 = this.f5078a.d() + C;
                do {
                    mVar.addDouble(this.f5078a.o());
                } while (this.f5078a.d() < d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 1) {
                do {
                    list.add(Double.valueOf(this.f5078a.o()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int C2 = this.f5078a.C();
                p(C2);
                int d11 = this.f5078a.d() + C2;
                do {
                    list.add(Double.valueOf(this.f5078a.o()));
                } while (this.f5078a.d() < d11);
            } else {
                throw b0.d();
            }
        }
    }

    public int readEnum() throws IOException {
        n(0);
        return this.f5078a.p();
    }

    public void readEnumList(List<Integer> list) throws IOException {
        int B;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    zVar.addInt(this.f5078a.p());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    zVar.addInt(this.f5078a.p());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f5078a.p()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Integer.valueOf(this.f5078a.p()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public int readFixed32() throws IOException {
        n(5);
        return this.f5078a.q();
    }

    public void readFixed32List(List<Integer> list) throws IOException {
        int B;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 2) {
                int C = this.f5078a.C();
                o(C);
                int d10 = this.f5078a.d() + C;
                do {
                    zVar.addInt(this.f5078a.q());
                } while (this.f5078a.d() < d10);
            } else if (b10 == 5) {
                do {
                    zVar.addInt(this.f5078a.q());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 2) {
                int C2 = this.f5078a.C();
                o(C2);
                int d11 = this.f5078a.d() + C2;
                do {
                    list.add(Integer.valueOf(this.f5078a.q()));
                } while (this.f5078a.d() < d11);
            } else if (b11 == 5) {
                do {
                    list.add(Integer.valueOf(this.f5078a.q()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else {
                throw b0.d();
            }
        }
    }

    public long readFixed64() throws IOException {
        n(1);
        return this.f5078a.r();
    }

    public void readFixed64List(List<Long> list) throws IOException {
        int B;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 1) {
                do {
                    i0Var.addLong(this.f5078a.r());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int C = this.f5078a.C();
                p(C);
                int d10 = this.f5078a.d() + C;
                do {
                    i0Var.addLong(this.f5078a.r());
                } while (this.f5078a.d() < d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 1) {
                do {
                    list.add(Long.valueOf(this.f5078a.r()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int C2 = this.f5078a.C();
                p(C2);
                int d11 = this.f5078a.d() + C2;
                do {
                    list.add(Long.valueOf(this.f5078a.r()));
                } while (this.f5078a.d() < d11);
            } else {
                throw b0.d();
            }
        }
    }

    public float readFloat() throws IOException {
        n(5);
        return this.f5078a.s();
    }

    public void readFloatList(List<Float> list) throws IOException {
        int B;
        int B2;
        if (list instanceof w) {
            w wVar = (w) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 2) {
                int C = this.f5078a.C();
                o(C);
                int d10 = this.f5078a.d() + C;
                do {
                    wVar.addFloat(this.f5078a.s());
                } while (this.f5078a.d() < d10);
            } else if (b10 == 5) {
                do {
                    wVar.addFloat(this.f5078a.s());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 2) {
                int C2 = this.f5078a.C();
                o(C2);
                int d11 = this.f5078a.d() + C2;
                do {
                    list.add(Float.valueOf(this.f5078a.s()));
                } while (this.f5078a.d() < d11);
            } else if (b11 == 5) {
                do {
                    list.add(Float.valueOf(this.f5078a.s()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else {
                throw b0.d();
            }
        }
    }

    public int readInt32() throws IOException {
        n(0);
        return this.f5078a.t();
    }

    public void readInt32List(List<Integer> list) throws IOException {
        int B;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    zVar.addInt(this.f5078a.t());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    zVar.addInt(this.f5078a.t());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f5078a.t()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Integer.valueOf(this.f5078a.t()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public long readInt64() throws IOException {
        n(0);
        return this.f5078a.u();
    }

    public void readInt64List(List<Long> list) throws IOException {
        int B;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    i0Var.addLong(this.f5078a.u());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    i0Var.addLong(this.f5078a.u());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f5078a.u()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Long.valueOf(this.f5078a.u()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public int readSFixed32() throws IOException {
        n(5);
        return this.f5078a.v();
    }

    public void readSFixed32List(List<Integer> list) throws IOException {
        int B;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 2) {
                int C = this.f5078a.C();
                o(C);
                int d10 = this.f5078a.d() + C;
                do {
                    zVar.addInt(this.f5078a.v());
                } while (this.f5078a.d() < d10);
            } else if (b10 == 5) {
                do {
                    zVar.addInt(this.f5078a.v());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 2) {
                int C2 = this.f5078a.C();
                o(C2);
                int d11 = this.f5078a.d() + C2;
                do {
                    list.add(Integer.valueOf(this.f5078a.v()));
                } while (this.f5078a.d() < d11);
            } else if (b11 == 5) {
                do {
                    list.add(Integer.valueOf(this.f5078a.v()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else {
                throw b0.d();
            }
        }
    }

    public long readSFixed64() throws IOException {
        n(1);
        return this.f5078a.w();
    }

    public void readSFixed64List(List<Long> list) throws IOException {
        int B;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 1) {
                do {
                    i0Var.addLong(this.f5078a.w());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int C = this.f5078a.C();
                p(C);
                int d10 = this.f5078a.d() + C;
                do {
                    i0Var.addLong(this.f5078a.w());
                } while (this.f5078a.d() < d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 1) {
                do {
                    list.add(Long.valueOf(this.f5078a.w()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int C2 = this.f5078a.C();
                p(C2);
                int d11 = this.f5078a.d() + C2;
                do {
                    list.add(Long.valueOf(this.f5078a.w()));
                } while (this.f5078a.d() < d11);
            } else {
                throw b0.d();
            }
        }
    }

    public int readSInt32() throws IOException {
        n(0);
        return this.f5078a.x();
    }

    public void readSInt32List(List<Integer> list) throws IOException {
        int B;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    zVar.addInt(this.f5078a.x());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    zVar.addInt(this.f5078a.x());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f5078a.x()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Integer.valueOf(this.f5078a.x()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public long readSInt64() throws IOException {
        n(0);
        return this.f5078a.y();
    }

    public void readSInt64List(List<Long> list) throws IOException {
        int B;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    i0Var.addLong(this.f5078a.y());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    i0Var.addLong(this.f5078a.y());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f5078a.y()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Long.valueOf(this.f5078a.y()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public String readString() throws IOException {
        n(2);
        return this.f5078a.z();
    }

    public void readStringList(List<String> list) throws IOException {
        l(list, false);
    }

    public void readStringListRequireUtf8(List<String> list) throws IOException {
        l(list, true);
    }

    public String readStringRequireUtf8() throws IOException {
        n(2);
        return this.f5078a.A();
    }

    public int readUInt32() throws IOException {
        n(0);
        return this.f5078a.C();
    }

    public void readUInt32List(List<Integer> list) throws IOException {
        int B;
        int B2;
        if (list instanceof z) {
            z zVar = (z) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    zVar.addInt(this.f5078a.C());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    zVar.addInt(this.f5078a.C());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Integer.valueOf(this.f5078a.C()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Integer.valueOf(this.f5078a.C()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public long readUInt64() throws IOException {
        n(0);
        return this.f5078a.D();
    }

    public void readUInt64List(List<Long> list) throws IOException {
        int B;
        int B2;
        if (list instanceof i0) {
            i0 i0Var = (i0) list;
            int b10 = t1.b(this.f5079b);
            if (b10 == 0) {
                do {
                    i0Var.addLong(this.f5078a.D());
                    if (!this.f5078a.e()) {
                        B2 = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B2 == this.f5079b);
                this.f5081d = B2;
            } else if (b10 == 2) {
                int d10 = this.f5078a.d() + this.f5078a.C();
                do {
                    i0Var.addLong(this.f5078a.D());
                } while (this.f5078a.d() < d10);
                m(d10);
            } else {
                throw b0.d();
            }
        } else {
            int b11 = t1.b(this.f5079b);
            if (b11 == 0) {
                do {
                    list.add(Long.valueOf(this.f5078a.D()));
                    if (!this.f5078a.e()) {
                        B = this.f5078a.B();
                    } else {
                        return;
                    }
                } while (B == this.f5079b);
                this.f5081d = B;
            } else if (b11 == 2) {
                int d11 = this.f5078a.d() + this.f5078a.C();
                do {
                    list.add(Long.valueOf(this.f5078a.D()));
                } while (this.f5078a.d() < d11);
                m(d11);
            } else {
                throw b0.d();
            }
        }
    }

    public boolean skipField() throws IOException {
        int i10;
        if (this.f5078a.e() || (i10 = this.f5079b) == this.f5080c) {
            return false;
        }
        return this.f5078a.E(i10);
    }
}
