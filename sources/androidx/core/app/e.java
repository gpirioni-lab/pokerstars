package androidx.core.app;

import android.app.SharedElementCallback$OnSharedElementsReadyListener;
import androidx.core.app.b;
import androidx.core.app.q1;

public final /* synthetic */ class e implements q1.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedElementCallback$OnSharedElementsReadyListener f4298a;

    public /* synthetic */ e(SharedElementCallback$OnSharedElementsReadyListener sharedElementCallback$OnSharedElementsReadyListener) {
        this.f4298a = sharedElementCallback$OnSharedElementsReadyListener;
    }

    public final void onSharedElementsReady() {
        b.d.a(this.f4298a);
    }
}
