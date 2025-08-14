package androidx.camera.core;

import android.net.Uri;

public final /* synthetic */ class z1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b2 f2853a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Uri f2854b;

    public /* synthetic */ z1(b2 b2Var, Uri uri) {
        this.f2853a = b2Var;
        this.f2854b = uri;
    }

    public final void run() {
        this.f2853a.l(this.f2854b);
    }
}
