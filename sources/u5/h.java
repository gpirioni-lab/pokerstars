package u5;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import b6.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import o6.a;
import r5.k;
import r5.l;
import u5.f;
import u5.i;

class h<R> implements f.a, Runnable, Comparable<h<?>>, a.f {
    private r5.a A;
    private s5.d<?> B;
    private volatile f C;
    private volatile boolean D;
    private volatile boolean E;

    /* renamed from: a  reason: collision with root package name */
    private final g<R> f15439a = new g<>();

    /* renamed from: b  reason: collision with root package name */
    private final List<Throwable> f15440b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final o6.c f15441c = o6.c.a();

    /* renamed from: d  reason: collision with root package name */
    private final e f15442d;

    /* renamed from: e  reason: collision with root package name */
    private final androidx.core.util.f<h<?>> f15443e;

    /* renamed from: f  reason: collision with root package name */
    private final d<?> f15444f = new d<>();

    /* renamed from: g  reason: collision with root package name */
    private final f f15445g = new f();

    /* renamed from: h  reason: collision with root package name */
    private com.bumptech.glide.d f15446h;

    /* renamed from: i  reason: collision with root package name */
    private r5.f f15447i;

    /* renamed from: j  reason: collision with root package name */
    private com.bumptech.glide.f f15448j;

    /* renamed from: k  reason: collision with root package name */
    private n f15449k;

    /* renamed from: l  reason: collision with root package name */
    private int f15450l;

    /* renamed from: m  reason: collision with root package name */
    private int f15451m;

    /* renamed from: n  reason: collision with root package name */
    private j f15452n;

    /* renamed from: o  reason: collision with root package name */
    private r5.h f15453o;

    /* renamed from: p  reason: collision with root package name */
    private b<R> f15454p;

    /* renamed from: q  reason: collision with root package name */
    private int f15455q;

    /* renamed from: r  reason: collision with root package name */
    private C0205h f15456r;

    /* renamed from: s  reason: collision with root package name */
    private g f15457s;

    /* renamed from: t  reason: collision with root package name */
    private long f15458t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f15459u;

    /* renamed from: v  reason: collision with root package name */
    private Object f15460v;

    /* renamed from: w  reason: collision with root package name */
    private Thread f15461w;

    /* renamed from: x  reason: collision with root package name */
    private r5.f f15462x;

    /* renamed from: y  reason: collision with root package name */
    private r5.f f15463y;

    /* renamed from: z  reason: collision with root package name */
    private Object f15464z;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f15465a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f15466b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f15467c;

        /* JADX WARNING: Can't wrap try/catch for region: R(25:0|1|2|3|(2:5|6)|7|9|10|11|12|13|15|16|17|18|19|20|21|23|24|25|26|27|28|30) */
        /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x006a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0074 */
        static {
            /*
                r5.c[] r0 = r5.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f15467c = r0
                r1 = 1
                r5.c r2 = r5.c.SOURCE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f15467c     // Catch:{ NoSuchFieldError -> 0x001d }
                r5.c r3 = r5.c.TRANSFORMED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                u5.h$h[] r2 = u5.h.C0205h.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f15466b = r2
                u5.h$h r3 = u5.h.C0205h.RESOURCE_CACHE     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r2 = f15466b     // Catch:{ NoSuchFieldError -> 0x0038 }
                u5.h$h r3 = u5.h.C0205h.DATA_CACHE     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                r2 = 3
                int[] r3 = f15466b     // Catch:{ NoSuchFieldError -> 0x0043 }
                u5.h$h r4 = u5.h.C0205h.SOURCE     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r3 = f15466b     // Catch:{ NoSuchFieldError -> 0x004e }
                u5.h$h r4 = u5.h.C0205h.FINISHED     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r5 = 4
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r3 = f15466b     // Catch:{ NoSuchFieldError -> 0x0059 }
                u5.h$h r4 = u5.h.C0205h.INITIALIZE     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r5 = 5
                r3[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                u5.h$g[] r3 = u5.h.g.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f15465a = r3
                u5.h$g r4 = u5.h.g.INITIALIZE     // Catch:{ NoSuchFieldError -> 0x006a }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x006a }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x006a }
            L_0x006a:
                int[] r1 = f15465a     // Catch:{ NoSuchFieldError -> 0x0074 }
                u5.h$g r3 = u5.h.g.SWITCH_TO_SOURCE_SERVICE     // Catch:{ NoSuchFieldError -> 0x0074 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0074 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0074 }
            L_0x0074:
                int[] r0 = f15465a     // Catch:{ NoSuchFieldError -> 0x007e }
                u5.h$g r1 = u5.h.g.DECODE_DATA     // Catch:{ NoSuchFieldError -> 0x007e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007e }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x007e }
            L_0x007e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: u5.h.a.<clinit>():void");
        }
    }

    interface b<R> {
        void a(v<R> vVar, r5.a aVar);

        void b(q qVar);

        void d(h<?> hVar);
    }

    private final class c<Z> implements i.a<Z> {

        /* renamed from: a  reason: collision with root package name */
        private final r5.a f15468a;

        c(r5.a aVar) {
            this.f15468a = aVar;
        }

        @NonNull
        public v<Z> a(@NonNull v<Z> vVar) {
            return h.this.C(this.f15468a, vVar);
        }
    }

    private static class d<Z> {

        /* renamed from: a  reason: collision with root package name */
        private r5.f f15470a;

        /* renamed from: b  reason: collision with root package name */
        private k<Z> f15471b;

        /* renamed from: c  reason: collision with root package name */
        private u<Z> f15472c;

        d() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            this.f15470a = null;
            this.f15471b = null;
            this.f15472c = null;
        }

        /* access modifiers changed from: package-private */
        public void b(e eVar, r5.h hVar) {
            o6.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.f15470a, new e(this.f15471b, this.f15472c, hVar));
            } finally {
                this.f15472c.g();
                o6.b.d();
            }
        }

        /* access modifiers changed from: package-private */
        public boolean c() {
            return this.f15472c != null;
        }

        /* access modifiers changed from: package-private */
        public <X> void d(r5.f fVar, k<X> kVar, u<X> uVar) {
            this.f15470a = fVar;
            this.f15471b = kVar;
            this.f15472c = uVar;
        }
    }

    interface e {
        w5.a a();
    }

    private static class f {

        /* renamed from: a  reason: collision with root package name */
        private boolean f15473a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f15474b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f15475c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f15475c || z10 || this.f15474b) && this.f15473a;
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean b() {
            this.f15474b = true;
            return a(false);
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean c() {
            this.f15475c = true;
            return a(false);
        }

        /* access modifiers changed from: package-private */
        public synchronized boolean d(boolean z10) {
            this.f15473a = true;
            return a(z10);
        }

        /* access modifiers changed from: package-private */
        public synchronized void e() {
            this.f15474b = false;
            this.f15473a = false;
            this.f15475c = false;
        }
    }

    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* renamed from: u5.h$h  reason: collision with other inner class name */
    private enum C0205h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, androidx.core.util.f<h<?>> fVar) {
        this.f15442d = eVar;
        this.f15443e = fVar;
    }

    private void A() {
        if (this.f15445g.b()) {
            E();
        }
    }

    private void B() {
        if (this.f15445g.c()) {
            E();
        }
    }

    private void E() {
        this.f15445g.e();
        this.f15444f.a();
        this.f15439a.a();
        this.D = false;
        this.f15446h = null;
        this.f15447i = null;
        this.f15453o = null;
        this.f15448j = null;
        this.f15449k = null;
        this.f15454p = null;
        this.f15456r = null;
        this.C = null;
        this.f15461w = null;
        this.f15462x = null;
        this.f15464z = null;
        this.A = null;
        this.B = null;
        this.f15458t = 0;
        this.E = false;
        this.f15460v = null;
        this.f15440b.clear();
        this.f15443e.a(this);
    }

    private void F() {
        this.f15461w = Thread.currentThread();
        this.f15458t = n6.f.b();
        boolean z10 = false;
        while (!this.E && this.C != null && !(z10 = this.C.b())) {
            this.f15456r = r(this.f15456r);
            this.C = q();
            if (this.f15456r == C0205h.SOURCE) {
                d();
                return;
            }
        }
        if ((this.f15456r == C0205h.FINISHED || this.E) && !z10) {
            z();
        }
    }

    private <Data, ResourceType> v<R> G(Data data, r5.a aVar, t<Data, ResourceType, R> tVar) throws q {
        r5.h s10 = s(aVar);
        s5.e l10 = this.f15446h.h().l(data);
        try {
            return tVar.a(l10, s10, this.f15450l, this.f15451m, new c(aVar));
        } finally {
            l10.b();
        }
    }

    private void H() {
        int i10 = a.f15465a[this.f15457s.ordinal()];
        if (i10 == 1) {
            this.f15456r = r(C0205h.INITIALIZE);
            this.C = q();
            F();
        } else if (i10 == 2) {
            F();
        } else if (i10 == 3) {
            p();
        } else {
            throw new IllegalStateException("Unrecognized run reason: " + this.f15457s);
        }
    }

    private void I() {
        Throwable th2;
        this.f15441c.c();
        if (this.D) {
            if (this.f15440b.isEmpty()) {
                th2 = null;
            } else {
                List<Throwable> list = this.f15440b;
                th2 = list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th2);
        }
        this.D = true;
    }

    private <Data> v<R> n(s5.d<?> dVar, Data data, r5.a aVar) throws q {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long b10 = n6.f.b();
            v<R> o10 = o(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                v("Decoded result " + o10, b10);
            }
            return o10;
        } finally {
            dVar.b();
        }
    }

    private <Data> v<R> o(Data data, r5.a aVar) throws q {
        return G(data, aVar, this.f15439a.h(data.getClass()));
    }

    private void p() {
        if (Log.isLoggable("DecodeJob", 2)) {
            long j10 = this.f15458t;
            w("Retrieved data", j10, "data: " + this.f15464z + ", cache key: " + this.f15462x + ", fetcher: " + this.B);
        }
        v<R> vVar = null;
        try {
            vVar = n(this.B, this.f15464z, this.A);
        } catch (q e10) {
            e10.i(this.f15463y, this.A);
            this.f15440b.add(e10);
        }
        if (vVar != null) {
            y(vVar, this.A);
        } else {
            F();
        }
    }

    private f q() {
        int i10 = a.f15466b[this.f15456r.ordinal()];
        if (i10 == 1) {
            return new w(this.f15439a, this);
        }
        if (i10 == 2) {
            return new c(this.f15439a, this);
        }
        if (i10 == 3) {
            return new z(this.f15439a, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f15456r);
    }

    private C0205h r(C0205h hVar) {
        int i10 = a.f15466b[hVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3 || i10 == 4) {
                    return C0205h.FINISHED;
                }
                if (i10 != 5) {
                    throw new IllegalArgumentException("Unrecognized stage: " + hVar);
                } else if (this.f15452n.b()) {
                    return C0205h.RESOURCE_CACHE;
                } else {
                    return r(C0205h.RESOURCE_CACHE);
                }
            } else if (this.f15459u) {
                return C0205h.FINISHED;
            } else {
                return C0205h.SOURCE;
            }
        } else if (this.f15452n.a()) {
            return C0205h.DATA_CACHE;
        } else {
            return r(C0205h.DATA_CACHE);
        }
    }

    @NonNull
    private r5.h s(r5.a aVar) {
        boolean z10;
        r5.h hVar = this.f15453o;
        if (Build.VERSION.SDK_INT < 26) {
            return hVar;
        }
        if (aVar == r5.a.RESOURCE_DISK_CACHE || this.f15439a.w()) {
            z10 = true;
        } else {
            z10 = false;
        }
        r5.g gVar = m.f8166j;
        Boolean bool = (Boolean) hVar.c(gVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return hVar;
        }
        r5.h hVar2 = new r5.h();
        hVar2.d(this.f15453o);
        hVar2.e(gVar, Boolean.valueOf(z10));
        return hVar2;
    }

    private int t() {
        return this.f15448j.ordinal();
    }

    private void v(String str, long j10) {
        w(str, j10, (String) null);
    }

    private void w(String str, long j10, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(n6.f.a(j10));
        sb2.append(", load key: ");
        sb2.append(this.f15449k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void x(v<R> vVar, r5.a aVar) {
        I();
        this.f15454p.a(vVar, aVar);
    }

    private void y(v<R> vVar, r5.a aVar) {
        if (vVar instanceof r) {
            ((r) vVar).initialize();
        }
        u<R> uVar = null;
        u<R> uVar2 = vVar;
        if (this.f15444f.c()) {
            u<R> e10 = u.e(vVar);
            uVar = e10;
            uVar2 = e10;
        }
        x(uVar2, aVar);
        this.f15456r = C0205h.ENCODE;
        try {
            if (this.f15444f.c()) {
                this.f15444f.b(this.f15442d, this.f15453o);
            }
            A();
        } finally {
            if (uVar != null) {
                uVar.g();
            }
        }
    }

    private void z() {
        I();
        this.f15454p.b(new q("Failed to load resource", (List<Throwable>) new ArrayList(this.f15440b)));
        B();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: u5.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v8, resolved type: u5.x} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: u5.x} */
    /* JADX WARNING: type inference failed for: r12v5, types: [r5.f] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Z> u5.v<Z> C(r5.a r12, @androidx.annotation.NonNull u5.v<Z> r13) {
        /*
            r11 = this;
            java.lang.Object r0 = r13.get()
            java.lang.Class r8 = r0.getClass()
            r5.a r0 = r5.a.RESOURCE_DISK_CACHE
            r1 = 0
            if (r12 == r0) goto L_0x0020
            u5.g<R> r0 = r11.f15439a
            r5.l r0 = r0.r(r8)
            com.bumptech.glide.d r2 = r11.f15446h
            int r3 = r11.f15450l
            int r4 = r11.f15451m
            u5.v r2 = r0.a(r2, r13, r3, r4)
            r7 = r0
            r0 = r2
            goto L_0x0022
        L_0x0020:
            r0 = r13
            r7 = r1
        L_0x0022:
            boolean r2 = r13.equals(r0)
            if (r2 != 0) goto L_0x002b
            r13.a()
        L_0x002b:
            u5.g<R> r13 = r11.f15439a
            boolean r13 = r13.v(r0)
            if (r13 == 0) goto L_0x0040
            u5.g<R> r13 = r11.f15439a
            r5.k r1 = r13.n(r0)
            r5.h r13 = r11.f15453o
            r5.c r13 = r1.b(r13)
            goto L_0x0042
        L_0x0040:
            r5.c r13 = r5.c.NONE
        L_0x0042:
            r10 = r1
            u5.g<R> r1 = r11.f15439a
            r5.f r2 = r11.f15462x
            boolean r1 = r1.x(r2)
            r2 = 1
            r1 = r1 ^ r2
            u5.j r3 = r11.f15452n
            boolean r12 = r3.d(r1, r12, r13)
            if (r12 == 0) goto L_0x00b3
            if (r10 == 0) goto L_0x00a5
            int[] r12 = u5.h.a.f15467c
            int r1 = r13.ordinal()
            r12 = r12[r1]
            if (r12 == r2) goto L_0x0092
            r1 = 2
            if (r12 != r1) goto L_0x007b
            u5.x r12 = new u5.x
            u5.g<R> r13 = r11.f15439a
            v5.b r2 = r13.b()
            r5.f r3 = r11.f15462x
            r5.f r4 = r11.f15447i
            int r5 = r11.f15450l
            int r6 = r11.f15451m
            r5.h r9 = r11.f15453o
            r1 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x009b
        L_0x007b:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unknown strategy: "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r13 = r0.toString()
            r12.<init>(r13)
            throw r12
        L_0x0092:
            u5.d r12 = new u5.d
            r5.f r13 = r11.f15462x
            r5.f r1 = r11.f15447i
            r12.<init>(r13, r1)
        L_0x009b:
            u5.u r0 = u5.u.e(r0)
            u5.h$d<?> r13 = r11.f15444f
            r13.d(r12, r10, r0)
            goto L_0x00b3
        L_0x00a5:
            com.bumptech.glide.h$d r12 = new com.bumptech.glide.h$d
            java.lang.Object r13 = r0.get()
            java.lang.Class r13 = r13.getClass()
            r12.<init>(r13)
            throw r12
        L_0x00b3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: u5.h.C(r5.a, u5.v):u5.v");
    }

    /* access modifiers changed from: package-private */
    public void D(boolean z10) {
        if (this.f15445g.d(z10)) {
            E();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean J() {
        C0205h r10 = r(C0205h.INITIALIZE);
        if (r10 == C0205h.RESOURCE_CACHE || r10 == C0205h.DATA_CACHE) {
            return true;
        }
        return false;
    }

    public void a(r5.f fVar, Object obj, s5.d<?> dVar, r5.a aVar, r5.f fVar2) {
        this.f15462x = fVar;
        this.f15464z = obj;
        this.B = dVar;
        this.A = aVar;
        this.f15463y = fVar2;
        if (Thread.currentThread() != this.f15461w) {
            this.f15457s = g.DECODE_DATA;
            this.f15454p.d(this);
            return;
        }
        o6.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            p();
        } finally {
            o6.b.d();
        }
    }

    @NonNull
    public o6.c c() {
        return this.f15441c;
    }

    public void d() {
        this.f15457s = g.SWITCH_TO_SOURCE_SERVICE;
        this.f15454p.d(this);
    }

    public void g(r5.f fVar, Exception exc, s5.d<?> dVar, r5.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", (Throwable) exc);
        qVar.j(fVar, aVar, dVar.a());
        this.f15440b.add(qVar);
        if (Thread.currentThread() != this.f15461w) {
            this.f15457s = g.SWITCH_TO_SOURCE_SERVICE;
            this.f15454p.d(this);
            return;
        }
        F();
    }

    public void l() {
        this.E = true;
        f fVar = this.C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    /* renamed from: m */
    public int compareTo(@NonNull h<?> hVar) {
        int t10 = t() - hVar.t();
        if (t10 == 0) {
            return this.f15455q - hVar.f15455q;
        }
        return t10;
    }

    public void run() {
        o6.b.b("DecodeJob#run(model=%s)", this.f15460v);
        s5.d<?> dVar = this.B;
        try {
            if (this.E) {
                z();
                if (dVar != null) {
                    dVar.b();
                }
                o6.b.d();
                return;
            }
            H();
            if (dVar != null) {
                dVar.b();
            }
            o6.b.d();
        } catch (b e10) {
            throw e10;
        } catch (Throwable th2) {
            if (dVar != null) {
                dVar.b();
            }
            o6.b.d();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public h<R> u(com.bumptech.glide.d dVar, Object obj, n nVar, r5.f fVar, int i10, int i11, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar2, j jVar, Map<Class<?>, l<?>> map, boolean z10, boolean z11, boolean z12, r5.h hVar, b<R> bVar, int i12) {
        this.f15439a.u(dVar, obj, fVar, i10, i11, jVar, cls, cls2, fVar2, hVar, map, z10, z11, this.f15442d);
        this.f15446h = dVar;
        this.f15447i = fVar;
        this.f15448j = fVar2;
        this.f15449k = nVar;
        this.f15450l = i10;
        this.f15451m = i11;
        this.f15452n = jVar;
        this.f15459u = z12;
        this.f15453o = hVar;
        this.f15454p = bVar;
        this.f15455q = i12;
        this.f15457s = g.INITIALIZE;
        this.f15460v = obj;
        return this;
    }
}
