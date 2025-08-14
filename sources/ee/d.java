package ee;

import ee.e;
import java.lang.ref.WeakReference;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WeakReference f25229a;

    public /* synthetic */ d(WeakReference weakReference) {
        this.f25229a = weakReference;
    }

    public final void run() {
        e.a.c(this.f25229a);
    }
}
