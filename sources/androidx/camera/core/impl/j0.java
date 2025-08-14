package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.l;
import androidx.camera.core.p3;
import androidx.camera.core.t;
import java.util.Collection;

@RequiresApi
public interface j0 extends l, p3.d {

    public enum a {
        PENDING_OPEN(false),
        OPENING(true),
        OPEN(true),
        CLOSING(true),
        CLOSED(false),
        RELEASING(true),
        RELEASED(false);
        
        private final boolean mHoldsCameraSlot;

        private a(boolean z10) {
            this.mHoldsCameraSlot = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    @NonNull
    t a();

    @NonNull
    e0 e();

    @NonNull
    z f();

    void g(boolean z10);

    void h(@NonNull Collection<p3> collection);

    void i(@NonNull Collection<p3> collection);

    @NonNull
    h0 j();

    void l(@Nullable z zVar);

    @NonNull
    d2<a> m();
}
