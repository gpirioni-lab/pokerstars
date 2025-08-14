package q3;

import androidx.work.impl.constraints.trackers.ConstraintTracker;
import java.util.List;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f13869a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConstraintTracker f13870b;

    public /* synthetic */ g(List list, ConstraintTracker constraintTracker) {
        this.f13869a = list;
        this.f13870b = constraintTracker;
    }

    public final void run() {
        ConstraintTracker._set_state_$lambda$4$lambda$3(this.f13869a, this.f13870b);
    }
}
