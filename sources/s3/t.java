package s3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkerParameters;
import androidx.work.impl.e0;
import androidx.work.impl.v;

public class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private e0 f14767a;

    /* renamed from: b  reason: collision with root package name */
    private v f14768b;

    /* renamed from: c  reason: collision with root package name */
    private WorkerParameters.a f14769c;

    public t(@NonNull e0 e0Var, @NonNull v vVar, @Nullable WorkerParameters.a aVar) {
        this.f14767a = e0Var;
        this.f14768b = vVar;
        this.f14769c = aVar;
    }

    public void run() {
        this.f14767a.o().q(this.f14768b, this.f14769c);
    }
}
