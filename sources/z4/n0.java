package z4;

import com.google.android.gms.internal.play_billing.zzb;
import java.util.concurrent.Future;

public final /* synthetic */ class n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Future f16404a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f16405b;

    public /* synthetic */ n0(Future future, Runnable runnable) {
        this.f16404a = future;
        this.f16405b = runnable;
    }

    public final void run() {
        Future future = this.f16404a;
        Runnable runnable = this.f16405b;
        if (!future.isDone() && !future.isCancelled()) {
            future.cancel(true);
            zzb.zzj("BillingClient", "Async task is taking too long, cancel it!");
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
