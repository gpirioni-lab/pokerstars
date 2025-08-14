package androidx.camera.core;

import android.media.ImageReader;
import androidx.camera.core.impl.p1;
import java.util.concurrent.Executor;

public final /* synthetic */ class b implements ImageReader.OnImageAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f2134a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f2135b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p1.a f2136c;

    public /* synthetic */ b(d dVar, Executor executor, p1.a aVar) {
        this.f2134a = dVar;
        this.f2135b = executor;
        this.f2136c = aVar;
    }

    public final void onImageAvailable(ImageReader imageReader) {
        this.f2134a.k(this.f2135b, this.f2136c, imageReader);
    }
}
