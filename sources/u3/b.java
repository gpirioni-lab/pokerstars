package u3;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f15386a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f15387b;

    public /* synthetic */ b(ConstraintTrackingWorker constraintTrackingWorker, ListenableFuture listenableFuture) {
        this.f15386a = constraintTrackingWorker;
        this.f15387b = listenableFuture;
    }

    public final void run() {
        ConstraintTrackingWorker.e(this.f15386a, this.f15387b);
    }
}
