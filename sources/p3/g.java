package p3;

import android.os.Build;
import androidx.work.impl.constraints.trackers.ConstraintTracker;
import androidx.work.impl.model.a;
import androidx.work.q;
import kotlin.Metadata;
import o3.b;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¨\u0006\r"}, d2 = {"Lp3/g;", "Lp3/c;", "Lo3/b;", "Landroidx/work/impl/model/a;", "workSpec", "", "b", "value", "i", "Landroidx/work/impl/constraints/trackers/ConstraintTracker;", "tracker", "<init>", "(Landroidx/work/impl/constraints/trackers/ConstraintTracker;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class g extends c<b> {
    public g(@NotNull ConstraintTracker<b> constraintTracker) {
        super(constraintTracker);
    }

    public boolean b(@NotNull a aVar) {
        q d10 = aVar.f7618j.d();
        if (d10 == q.UNMETERED || (Build.VERSION.SDK_INT >= 30 && d10 == q.TEMPORARILY_UNMETERED)) {
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public boolean c(@NotNull b bVar) {
        return !bVar.a() || bVar.b();
    }
}
