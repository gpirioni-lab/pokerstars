package q3;

import android.content.Context;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o3.b;
import org.jetbrains.annotations.NotNull;
import t3.c;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BS\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0002\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0005\u001a\u0004\b\u000e\u0010\u0006R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0005\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0018"}, d2 = {"Lq3/n;", "", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "", "a", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "()Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "batteryChargingTracker", "Lq3/c;", "b", "Lq3/c;", "()Lq3/c;", "batteryNotLowTracker", "Lo3/b;", "c", "networkStateTracker", "d", "storageNotLowTracker", "Landroid/content/Context;", "context", "Lt3/c;", "taskExecutor", "<init>", "(Landroid/content/Context;Lt3/c;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Lq3/c;Landroidx/work/impl/constraints/trackers/ConstraintTracker;Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class n {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintTracker<Boolean> f13878a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f13879b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ConstraintTracker<b> f13880c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ConstraintTracker<Boolean> f13881d;

    public n(@NotNull Context context, @NotNull c cVar) {
        this(context, cVar, (ConstraintTracker) null, (c) null, (ConstraintTracker) null, (ConstraintTracker) null, 60, (DefaultConstructorMarker) null);
    }

    public n(@NotNull Context context, @NotNull c cVar, @NotNull ConstraintTracker<Boolean> constraintTracker, @NotNull c cVar2, @NotNull ConstraintTracker<b> constraintTracker2, @NotNull ConstraintTracker<Boolean> constraintTracker3) {
        this.f13878a = constraintTracker;
        this.f13879b = cVar2;
        this.f13880c = constraintTracker2;
        this.f13881d = constraintTracker3;
    }

    @NotNull
    public final ConstraintTracker<Boolean> a() {
        return this.f13878a;
    }

    @NotNull
    public final c b() {
        return this.f13879b;
    }

    @NotNull
    public final ConstraintTracker<b> c() {
        return this.f13880c;
    }

    @NotNull
    public final ConstraintTracker<Boolean> d() {
        return this.f13881d;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(Context context, c cVar, ConstraintTracker constraintTracker, c cVar2, ConstraintTracker<b> constraintTracker2, ConstraintTracker constraintTracker3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, cVar, (i10 & 4) != 0 ? new a(context.getApplicationContext(), cVar) : constraintTracker, (i10 & 8) != 0 ? new c(context.getApplicationContext(), cVar) : cVar2, (i10 & 16) != 0 ? j.a(context.getApplicationContext(), cVar) : constraintTracker2, (i10 & 32) != 0 ? new l(context.getApplicationContext(), cVar) : constraintTracker3);
    }
}
