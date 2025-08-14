package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.o3;
import androidx.core.util.a;

public final /* synthetic */ class n3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f2629a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f2630b;

    public /* synthetic */ n3(a aVar, Surface surface) {
        this.f2629a = aVar;
        this.f2630b = surface;
    }

    public final void run() {
        this.f2629a.accept(o3.f.c(4, this.f2630b));
    }
}
