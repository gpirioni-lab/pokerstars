package yi;

import com.urbanairship.util.RetryingExecutor;

public final /* synthetic */ class h implements RetryingExecutor.Operation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f40833a;

    public /* synthetic */ h(Runnable runnable) {
        this.f40833a = runnable;
    }

    public final RetryingExecutor.Result run() {
        return this.f40833a.run();
    }
}
