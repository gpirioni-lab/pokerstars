package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.p;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import o3.a;
import org.jetbrains.annotations.NotNull;
import q3.g;
import q3.h;
import t3.c;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0019\b\u0004\u0012\u0006\u0010!\u001a\u00020\u000e\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0014\u0010\u0007\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003J\b\u0010\b\u001a\u00020\u0005H&J\b\u0010\t\u001a\u00020\u0005H&R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\u00020\u000e8\u0004X\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R$\u0010\u001f\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00028\u00008F@FX\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001c¨\u0006$"}, d2 = {"Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "T", "", "Lo3/a;", "listener", "", "b", "e", "g", "h", "Lt3/c;", "a", "Lt3/c;", "taskExecutor", "Landroid/content/Context;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "appContext", "Ljava/lang/Object;", "lock", "Ljava/util/LinkedHashSet;", "d", "Ljava/util/LinkedHashSet;", "listeners", "currentState", "newState", "getState", "()Ljava/lang/Object;", "f", "(Ljava/lang/Object;)V", "state", "initialState", "context", "<init>", "(Landroid/content/Context;Lt3/c;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class ConstraintTracker<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f7484a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Context f7485b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Object f7486c = new Object();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LinkedHashSet<a<T>> f7487d = new LinkedHashSet<>();

    /* renamed from: e  reason: collision with root package name */
    private T f7488e;

    protected ConstraintTracker(@NotNull Context context, @NotNull c cVar) {
        this.f7484a = cVar;
        this.f7485b = context.getApplicationContext();
    }

    /* access modifiers changed from: private */
    public static final void _set_state_$lambda$4$lambda$3(List list, ConstraintTracker constraintTracker) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).a(constraintTracker.f7488e);
        }
    }

    public final void b(@NotNull a<T> aVar) {
        synchronized (this.f7486c) {
            if (this.f7487d.add(aVar)) {
                if (this.f7487d.size() == 1) {
                    this.f7488e = d();
                    p e10 = p.e();
                    String a10 = h.f13871a;
                    e10.a(a10, getClass().getSimpleName() + ": initial state = " + this.f7488e);
                    g();
                }
                aVar.a(this.f7488e);
            }
            Unit unit = Unit.f39065a;
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Context c() {
        return this.f7485b;
    }

    public abstract T d();

    public final void e(@NotNull a<T> aVar) {
        synchronized (this.f7486c) {
            if (this.f7487d.remove(aVar) && this.f7487d.isEmpty()) {
                h();
            }
            Unit unit = Unit.f39065a;
        }
    }

    public final void f(T t10) {
        synchronized (this.f7486c) {
            T t11 = this.f7488e;
            if (t11 == null || !Intrinsics.a(t11, t10)) {
                this.f7488e = t10;
                this.f7484a.a().execute(new g(z.T0(this.f7487d), this));
                Unit unit = Unit.f39065a;
            }
        }
    }

    public abstract void g();

    public abstract void h();
}
