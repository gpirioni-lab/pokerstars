package androidx.camera.core;

import android.view.Surface;
import androidx.camera.core.o3;
import androidx.core.util.a;

public final /* synthetic */ class m3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f2546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Surface f2547b;

    public /* synthetic */ m3(a aVar, Surface surface) {
        this.f2546a = aVar;
        this.f2547b = surface;
    }

    public final void run() {
        this.f2546a.accept(o3.f.c(3, this.f2547b));
    }
}
