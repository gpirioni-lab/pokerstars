package androidx.camera.core.impl;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.concurrent.Executor;

final class d extends n0 {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f2280a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f2281b;

    d(Executor executor, Handler handler) {
        if (executor != null) {
            this.f2280a = executor;
            if (handler != null) {
                this.f2281b = handler;
                return;
            }
            throw new NullPointerException("Null schedulerHandler");
        }
        throw new NullPointerException("Null cameraExecutor");
    }

    @NonNull
    public Executor b() {
        return this.f2280a;
    }

    @NonNull
    public Handler c() {
        return this.f2281b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        if (!this.f2280a.equals(n0Var.b()) || !this.f2281b.equals(n0Var.c())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.f2280a.hashCode() ^ 1000003) * 1000003) ^ this.f2281b.hashCode();
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f2280a + ", schedulerHandler=" + this.f2281b + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }
}
