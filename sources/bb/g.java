package bb;

import gb.f;
import sa.r0;
import sa.z;
import u7.c;
import x8.o;
import x8.p;

public class g extends c {

    /* renamed from: d  reason: collision with root package name */
    private cb.a f20458d;

    class a extends y8.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f20459a;

        a(String str) {
            this.f20459a = str;
        }

        public void a(p pVar) {
            c cVar = c.f17176a;
            cVar.i("CloseConnectionTask", "new socket state:" + pVar.name());
            int i10 = b.f20461a[pVar.ordinal()];
            if (i10 == 2) {
                return;
            }
            if (i10 == 4 || i10 == 5) {
                o.c().m(this.f20459a, this);
                f.a();
                g.this.f20439b.a();
                return;
            }
            o.c().m(this.f20459a, this);
            b bVar = g.this.f20439b;
            r0 r0Var = r0.CLOSING_SOCKET;
            z zVar = z.SOCKET;
            bVar.b(r0Var, zVar, new Exception("Failed to close socket. Current status: " + pVar.name()));
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20461a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                x8.p[] r0 = x8.p.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20461a = r0
                x8.p r1 = x8.p.CONNECTING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20461a     // Catch:{ NoSuchFieldError -> 0x001d }
                x8.p r1 = x8.p.CLOSING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f20461a     // Catch:{ NoSuchFieldError -> 0x0028 }
                x8.p r1 = x8.p.OPEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f20461a     // Catch:{ NoSuchFieldError -> 0x0033 }
                x8.p r1 = x8.p.ERROR     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f20461a     // Catch:{ NoSuchFieldError -> 0x003e }
                x8.p r1 = x8.p.CLOSED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: bb.g.b.<clinit>():void");
        }
    }

    public g(cb.a aVar) {
        this.f20458d = aVar;
    }

    private void i(String str) {
        o.c().i(str, new a(str));
    }

    public String d() {
        return "CloseConnectionTask";
    }

    public void execute() {
        c cVar = c.f17176a;
        cVar.a("CloseConnectionTask", "Running close socket task...");
        f.b();
        String g10 = this.f20458d.g(this.f20451a);
        p e10 = o.c().e(g10);
        cVar.i("CloseConnectionTask", "Current socket state: " + e10);
        int i10 = b.f20461a[e10.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            i(g10);
            o.c().b(g10);
            return;
        }
        this.f20439b.a();
    }
}
