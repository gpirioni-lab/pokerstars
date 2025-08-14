package ee;

import ee.u;
import java.lang.ref.WeakReference;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f25277a;

    public /* synthetic */ t(WeakReference weakReference) {
        this.f25277a = weakReference;
    }

    public final void run() {
        u.a.c(this.f25277a);
    }
}
