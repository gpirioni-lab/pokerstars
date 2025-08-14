package s3;

import androidx.annotation.NonNull;
import androidx.work.impl.e0;
import androidx.work.impl.v;
import androidx.work.p;

public class u implements Runnable {

    /* renamed from: d  reason: collision with root package name */
    private static final String f14770d = p.i("StopWorkRunnable");

    /* renamed from: a  reason: collision with root package name */
    private final e0 f14771a;

    /* renamed from: b  reason: collision with root package name */
    private final v f14772b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f14773c;

    public u(@NonNull e0 e0Var, @NonNull v vVar, boolean z10) {
        this.f14771a = e0Var;
        this.f14772b = vVar;
        this.f14773c = z10;
    }

    public void run() {
        boolean z10;
        if (this.f14773c) {
            z10 = this.f14771a.o().t(this.f14772b);
        } else {
            z10 = this.f14771a.o().u(this.f14772b);
        }
        p e10 = p.e();
        String str = f14770d;
        e10.a(str, "StopWorkRunnable for " + this.f14772b.a().b() + "; Processor.stopWork = " + z10);
    }
}
