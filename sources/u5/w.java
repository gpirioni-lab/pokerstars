package u5;

import androidx.annotation.NonNull;
import java.io.File;
import java.util.List;
import r5.a;
import s5.d;
import u5.f;
import y5.n;

class w implements f, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final f.a f15580a;

    /* renamed from: b  reason: collision with root package name */
    private final g<?> f15581b;

    /* renamed from: c  reason: collision with root package name */
    private int f15582c;

    /* renamed from: d  reason: collision with root package name */
    private int f15583d = -1;

    /* renamed from: e  reason: collision with root package name */
    private r5.f f15584e;

    /* renamed from: f  reason: collision with root package name */
    private List<n<File, ?>> f15585f;

    /* renamed from: g  reason: collision with root package name */
    private int f15586g;

    /* renamed from: h  reason: collision with root package name */
    private volatile n.a<?> f15587h;

    /* renamed from: i  reason: collision with root package name */
    private File f15588i;

    /* renamed from: j  reason: collision with root package name */
    private x f15589j;

    w(g<?> gVar, f.a aVar) {
        this.f15581b = gVar;
        this.f15580a = aVar;
    }

    private boolean a() {
        return this.f15586g < this.f15585f.size();
    }

    public boolean b() {
        List<r5.f> c10 = this.f15581b.c();
        boolean z10 = false;
        if (c10.isEmpty()) {
            return false;
        }
        List<Class<?>> m10 = this.f15581b.m();
        if (!m10.isEmpty()) {
            while (true) {
                if (this.f15585f == null || !a()) {
                    int i10 = this.f15583d + 1;
                    this.f15583d = i10;
                    if (i10 >= m10.size()) {
                        int i11 = this.f15582c + 1;
                        this.f15582c = i11;
                        if (i11 >= c10.size()) {
                            return false;
                        }
                        this.f15583d = 0;
                    }
                    r5.f fVar = c10.get(this.f15582c);
                    Class cls = m10.get(this.f15583d);
                    r5.f fVar2 = fVar;
                    this.f15589j = new x(this.f15581b.b(), fVar2, this.f15581b.o(), this.f15581b.s(), this.f15581b.f(), this.f15581b.r(cls), cls, this.f15581b.k());
                    File b10 = this.f15581b.d().b(this.f15589j);
                    this.f15588i = b10;
                    if (b10 != null) {
                        this.f15584e = fVar;
                        this.f15585f = this.f15581b.j(b10);
                        this.f15586g = 0;
                    }
                } else {
                    this.f15587h = null;
                    while (!z10 && a()) {
                        List<n<File, ?>> list = this.f15585f;
                        int i12 = this.f15586g;
                        this.f15586g = i12 + 1;
                        this.f15587h = list.get(i12).b(this.f15588i, this.f15581b.s(), this.f15581b.f(), this.f15581b.k());
                        if (this.f15587h != null && this.f15581b.t(this.f15587h.f16299c.a())) {
                            this.f15587h.f16299c.d(this.f15581b.l(), this);
                            z10 = true;
                        }
                    }
                    return z10;
                }
            }
        } else if (File.class.equals(this.f15581b.q())) {
            return false;
        } else {
            throw new IllegalStateException("Failed to find any load path from " + this.f15581b.i() + " to " + this.f15581b.q());
        }
    }

    public void c(@NonNull Exception exc) {
        this.f15580a.g(this.f15589j, exc, this.f15587h.f16299c, a.RESOURCE_DISK_CACHE);
    }

    public void cancel() {
        n.a<?> aVar = this.f15587h;
        if (aVar != null) {
            aVar.f16299c.cancel();
        }
    }

    public void f(Object obj) {
        this.f15580a.a(this.f15584e, obj, this.f15587h.f16299c, a.RESOURCE_DISK_CACHE, this.f15589j);
    }
}
