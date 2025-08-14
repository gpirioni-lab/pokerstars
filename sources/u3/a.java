package u3;

import androidx.work.impl.workers.ConstraintTrackingWorker;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f15385a;

    public /* synthetic */ a(ConstraintTrackingWorker constraintTrackingWorker) {
        this.f15385a = constraintTrackingWorker;
    }

    public final void run() {
        ConstraintTrackingWorker.g(this.f15385a);
    }
}
