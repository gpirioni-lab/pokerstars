package p3;

import androidx.work.impl.constraints.trackers.ConstraintTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\f\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0018B\u0017\b\u0000\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b'\u0010(J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&J\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0012\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0010J\u0006\u0010\u0013\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001eR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00140\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u0018\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!R.\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lp3/c;", "T", "Lo3/a;", "Lp3/c$a;", "callback", "currentValue", "", "h", "(Lp3/c$a;Ljava/lang/Object;)V", "Landroidx/work/impl/model/a;", "workSpec", "", "b", "value", "c", "(Ljava/lang/Object;)Z", "", "workSpecs", "e", "f", "", "workSpecId", "d", "newValue", "a", "(Ljava/lang/Object;)V", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "tracker", "", "Ljava/util/List;", "matchingWorkSpecs", "matchingWorkSpecIds", "Ljava/lang/Object;", "Lp3/c$a;", "getCallback", "()Lp3/c$a;", "g", "(Lp3/c$a;)V", "<init>", "(Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class c<T> implements o3.a<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintTracker<T> f13523a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<androidx.work.impl.model.a> f13524b = new ArrayList();
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<String> f13525c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private T f13526d;

    /* renamed from: e  reason: collision with root package name */
    private a f13527e;

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0016\u0010\u0007\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\b"}, d2 = {"Lp3/c$a;", "", "", "Landroidx/work/impl/model/a;", "workSpecs", "", "b", "c", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void b(@NotNull List<androidx.work.impl.model.a> list);

        void c(@NotNull List<androidx.work.impl.model.a> list);
    }

    public c(@NotNull ConstraintTracker<T> constraintTracker) {
        this.f13523a = constraintTracker;
    }

    private final void h(a aVar, T t10) {
        if (!this.f13524b.isEmpty() && aVar != null) {
            if (t10 == null || c(t10)) {
                aVar.c(this.f13524b);
            } else {
                aVar.b(this.f13524b);
            }
        }
    }

    public void a(T t10) {
        this.f13526d = t10;
        h(this.f13527e, t10);
    }

    public abstract boolean b(@NotNull androidx.work.impl.model.a aVar);

    public abstract boolean c(T t10);

    public final boolean d(@NotNull String str) {
        T t10 = this.f13526d;
        if (t10 == null || !c(t10) || !this.f13525c.contains(str)) {
            return false;
        }
        return true;
    }

    public final void e(@NotNull Iterable<androidx.work.impl.model.a> iterable) {
        this.f13524b.clear();
        this.f13525c.clear();
        List<androidx.work.impl.model.a> list = this.f13524b;
        for (androidx.work.impl.model.a next : iterable) {
            if (b(next)) {
                list.add(next);
            }
        }
        List<androidx.work.impl.model.a> list2 = this.f13524b;
        List<String> list3 = this.f13525c;
        for (androidx.work.impl.model.a aVar : list2) {
            list3.add(aVar.f7609a);
        }
        if (this.f13524b.isEmpty()) {
            this.f13523a.e(this);
        } else {
            this.f13523a.b(this);
        }
        h(this.f13527e, this.f13526d);
    }

    public final void f() {
        if (!this.f13524b.isEmpty()) {
            this.f13524b.clear();
            this.f13523a.e(this);
        }
    }

    public final void g(a aVar) {
        if (this.f13527e != aVar) {
            this.f13527e = aVar;
            h(aVar, this.f13526d);
        }
    }
}
