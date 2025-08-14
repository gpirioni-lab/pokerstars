package n4;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import s4.i;

@TargetApi(19)
public class l implements m, j {

    /* renamed from: a  reason: collision with root package name */
    private final Path f12721a = new Path();

    /* renamed from: b  reason: collision with root package name */
    private final Path f12722b = new Path();

    /* renamed from: c  reason: collision with root package name */
    private final Path f12723c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private final String f12724d;

    /* renamed from: e  reason: collision with root package name */
    private final List<m> f12725e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final i f12726f;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f12727a;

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
                s4.i$a[] r0 = s4.i.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f12727a = r0
                s4.i$a r1 = s4.i.a.MERGE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f12727a     // Catch:{ NoSuchFieldError -> 0x001d }
                s4.i$a r1 = s4.i.a.ADD     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f12727a     // Catch:{ NoSuchFieldError -> 0x0028 }
                s4.i$a r1 = s4.i.a.SUBTRACT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f12727a     // Catch:{ NoSuchFieldError -> 0x0033 }
                s4.i$a r1 = s4.i.a.INTERSECT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f12727a     // Catch:{ NoSuchFieldError -> 0x003e }
                s4.i$a r1 = s4.i.a.EXCLUDE_INTERSECTIONS     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: n4.l.a.<clinit>():void");
        }
    }

    public l(i iVar) {
        this.f12724d = iVar.c();
        this.f12726f = iVar;
    }

    private void a() {
        for (int i10 = 0; i10 < this.f12725e.size(); i10++) {
            this.f12723c.addPath(this.f12725e.get(i10).getPath());
        }
    }

    @TargetApi(19)
    private void c(Path.Op op) {
        this.f12722b.reset();
        this.f12721a.reset();
        for (int size = this.f12725e.size() - 1; size >= 1; size--) {
            m mVar = this.f12725e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List<m> k10 = dVar.k();
                for (int size2 = k10.size() - 1; size2 >= 0; size2--) {
                    Path path = k10.get(size2).getPath();
                    path.transform(dVar.l());
                    this.f12722b.addPath(path);
                }
            } else {
                this.f12722b.addPath(mVar.getPath());
            }
        }
        m mVar2 = this.f12725e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> k11 = dVar2.k();
            for (int i10 = 0; i10 < k11.size(); i10++) {
                Path path2 = k11.get(i10).getPath();
                path2.transform(dVar2.l());
                this.f12721a.addPath(path2);
            }
        } else {
            this.f12721a.set(mVar2.getPath());
        }
        this.f12723c.op(this.f12721a, this.f12722b, op);
    }

    public void b(List<c> list, List<c> list2) {
        for (int i10 = 0; i10 < this.f12725e.size(); i10++) {
            this.f12725e.get(i10).b(list, list2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000a, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(java.util.ListIterator<n4.c> r3) {
        /*
            r2 = this;
        L_0x0000:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x000d
            java.lang.Object r0 = r3.previous()
            if (r0 == r2) goto L_0x000d
            goto L_0x0000
        L_0x000d:
            boolean r0 = r3.hasPrevious()
            if (r0 == 0) goto L_0x0028
            java.lang.Object r0 = r3.previous()
            n4.c r0 = (n4.c) r0
            boolean r1 = r0 instanceof n4.m
            if (r1 == 0) goto L_0x000d
            java.util.List<n4.m> r1 = r2.f12725e
            n4.m r0 = (n4.m) r0
            r1.add(r0)
            r3.remove()
            goto L_0x000d
        L_0x0028:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n4.l.f(java.util.ListIterator):void");
    }

    public Path getPath() {
        this.f12723c.reset();
        if (this.f12726f.d()) {
            return this.f12723c;
        }
        int i10 = a.f12727a[this.f12726f.b().ordinal()];
        if (i10 == 1) {
            a();
        } else if (i10 == 2) {
            c(Path.Op.UNION);
        } else if (i10 == 3) {
            c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            c(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            c(Path.Op.XOR);
        }
        return this.f12723c;
    }
}
