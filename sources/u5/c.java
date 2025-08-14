package u5;

import androidx.annotation.NonNull;
import java.io.File;
import java.util.List;
import r5.a;
import r5.f;
import s5.d;
import u5.f;
import y5.n;

class c implements f, d.a<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final List<f> f15407a;

    /* renamed from: b  reason: collision with root package name */
    private final g<?> f15408b;

    /* renamed from: c  reason: collision with root package name */
    private final f.a f15409c;

    /* renamed from: d  reason: collision with root package name */
    private int f15410d;

    /* renamed from: e  reason: collision with root package name */
    private r5.f f15411e;

    /* renamed from: f  reason: collision with root package name */
    private List<n<File, ?>> f15412f;

    /* renamed from: g  reason: collision with root package name */
    private int f15413g;

    /* renamed from: h  reason: collision with root package name */
    private volatile n.a<?> f15414h;

    /* renamed from: i  reason: collision with root package name */
    private File f15415i;

    c(g<?> gVar, f.a aVar) {
        this(gVar.c(), gVar, aVar);
    }

    private boolean a() {
        return this.f15413g < this.f15412f.size();
    }

    public boolean b() {
        while (true) {
            boolean z10 = false;
            if (this.f15412f == null || !a()) {
                int i10 = this.f15410d + 1;
                this.f15410d = i10;
                if (i10 >= this.f15407a.size()) {
                    return false;
                }
                r5.f fVar = this.f15407a.get(this.f15410d);
                File b10 = this.f15408b.d().b(new d(fVar, this.f15408b.o()));
                this.f15415i = b10;
                if (b10 != null) {
                    this.f15411e = fVar;
                    this.f15412f = this.f15408b.j(b10);
                    this.f15413g = 0;
                }
            } else {
                this.f15414h = null;
                while (!z10 && a()) {
                    List<n<File, ?>> list = this.f15412f;
                    int i11 = this.f15413g;
                    this.f15413g = i11 + 1;
                    this.f15414h = list.get(i11).b(this.f15415i, this.f15408b.s(), this.f15408b.f(), this.f15408b.k());
                    if (this.f15414h != null && this.f15408b.t(this.f15414h.f16299c.a())) {
                        this.f15414h.f16299c.d(this.f15408b.l(), this);
                        z10 = true;
                    }
                }
                return z10;
            }
        }
    }

    public void c(@NonNull Exception exc) {
        this.f15409c.g(this.f15411e, exc, this.f15414h.f16299c, a.DATA_DISK_CACHE);
    }

    public void cancel() {
        n.a<?> aVar = this.f15414h;
        if (aVar != null) {
            aVar.f16299c.cancel();
        }
    }

    public void f(Object obj) {
        this.f15409c.a(this.f15411e, obj, this.f15414h.f16299c, a.DATA_DISK_CACHE, this.f15411e);
    }

    c(List<r5.f> list, g<?> gVar, f.a aVar) {
        this.f15410d = -1;
        this.f15407a = list;
        this.f15408b = gVar;
        this.f15409c = aVar;
    }
}
