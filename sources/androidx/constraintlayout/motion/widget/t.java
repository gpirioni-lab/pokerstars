package androidx.constraintlayout.motion.widget;

import android.view.View;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u f3587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View[] f3588b;

    public /* synthetic */ t(u uVar, View[] viewArr) {
        this.f3587a = uVar;
        this.f3588b = viewArr;
    }

    public final void run() {
        this.f3587a.j(this.f3588b);
    }
}
