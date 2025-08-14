package androidx.appcompat.widget;

import android.window.OnBackInvokedCallback;

public final /* synthetic */ class l2 implements OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f1360a;

    public /* synthetic */ l2(Runnable runnable) {
        this.f1360a = runnable;
    }

    public final void onBackInvoked() {
        this.f1360a.run();
    }
}
