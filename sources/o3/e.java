package o3;

import androidx.annotation.VisibleForTesting;
import androidx.work.impl.model.a;
import androidx.work.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import p3.b;
import p3.c;
import p3.d;
import p3.f;
import p3.g;
import p3.h;
import q3.n;

@Metadata(bv = {}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B%\b\u0001\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u0013¢\u0006\u0004\b\u001a\u0010\u001bB\u001b\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001a\u0010\u001eJ\u0016\u0010\u0007\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u000e\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0016J\u0016\u0010\u000f\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0016R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001e\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018¨\u0006\u001f"}, d2 = {"Lo3/e;", "Lo3/d;", "Lp3/c$a;", "", "Landroidx/work/impl/model/a;", "workSpecs", "", "a", "reset", "", "workSpecId", "", "d", "", "b", "c", "Lo3/c;", "Lo3/c;", "callback", "", "Lp3/c;", "[Lp3/c;", "constraintControllers", "", "Ljava/lang/Object;", "lock", "<init>", "(Lo3/c;[Lp3/c;)V", "Lq3/n;", "trackers", "(Lq3/n;Lo3/c;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class e implements d, c.a {

    /* renamed from: a  reason: collision with root package name */
    private final c f13170a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c<?>[] f13171b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Object f13172c;

    @VisibleForTesting
    public e(c cVar, @NotNull c<?>[] cVarArr) {
        this.f13170a = cVar;
        this.f13171b = cVarArr;
        this.f13172c = new Object();
    }

    public void a(@NotNull Iterable<a> iterable) {
        synchronized (this.f13172c) {
            for (c<?> g10 : this.f13171b) {
                g10.g((c.a) null);
            }
            for (c<?> e10 : this.f13171b) {
                e10.e(iterable);
            }
            for (c<?> g11 : this.f13171b) {
                g11.g(this);
            }
            Unit unit = Unit.f39065a;
        }
    }

    public void b(@NotNull List<a> list) {
        synchronized (this.f13172c) {
            ArrayList<a> arrayList = new ArrayList<>();
            for (T next : list) {
                if (d(((a) next).f7609a)) {
                    arrayList.add(next);
                }
            }
            for (a aVar : arrayList) {
                p e10 = p.e();
                String a10 = f.f13173a;
                e10.a(a10, "Constraints met for " + aVar);
            }
            c cVar = this.f13170a;
            if (cVar != null) {
                cVar.f(arrayList);
                Unit unit = Unit.f39065a;
            }
        }
    }

    public void c(@NotNull List<a> list) {
        synchronized (this.f13172c) {
            c cVar = this.f13170a;
            if (cVar != null) {
                cVar.b(list);
                Unit unit = Unit.f39065a;
            }
        }
    }

    public final boolean d(@NotNull String str) {
        boolean z10;
        c<?> cVar;
        synchronized (this.f13172c) {
            c<?>[] cVarArr = this.f13171b;
            int length = cVarArr.length;
            z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    cVar = null;
                    break;
                }
                cVar = cVarArr[i10];
                if (cVar.d(str)) {
                    break;
                }
                i10++;
            }
            if (cVar != null) {
                p e10 = p.e();
                String a10 = f.f13173a;
                e10.a(a10, "Work " + str + " constrained by " + cVar.getClass().getSimpleName());
            }
            if (cVar == null) {
                z10 = true;
            }
        }
        return z10;
    }

    public void reset() {
        synchronized (this.f13172c) {
            for (c<?> f10 : this.f13171b) {
                f10.f();
            }
            Unit unit = Unit.f39065a;
        }
    }

    public e(@NotNull n nVar, c cVar) {
        this(cVar, (c<?>[]) new c[]{new p3.a(nVar.a()), new b(nVar.b()), new h(nVar.d()), new d(nVar.c()), new g(nVar.c()), new f(nVar.c()), new p3.e(nVar.c())});
    }
}
