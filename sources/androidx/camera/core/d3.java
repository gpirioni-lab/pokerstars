package androidx.camera.core;

import androidx.annotation.RequiresApi;
import java.util.concurrent.atomic.AtomicBoolean;

@RequiresApi
final class d3 extends m0 {

    /* renamed from: d  reason: collision with root package name */
    private final AtomicBoolean f2185d = new AtomicBoolean(false);

    d3(v1 v1Var) {
        super(v1Var);
    }

    public void close() {
        if (!this.f2185d.getAndSet(true)) {
            super.close();
        }
    }
}
