package androidx.camera.core;

import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.p1;
import androidx.camera.core.impl.utils.o;
import java.util.concurrent.Executor;

@RequiresApi
class d implements p1 {

    /* renamed from: a  reason: collision with root package name */
    private final ImageReader f2180a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f2181b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private boolean f2182c = true;

    d(ImageReader imageReader) {
        this.f2180a = imageReader;
    }

    private boolean i(RuntimeException runtimeException) {
        return "ImageReaderContext is not initialized".equals(runtimeException.getMessage());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(p1.a aVar) {
        aVar.a(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k(Executor executor, p1.a aVar, ImageReader imageReader) {
        synchronized (this.f2181b) {
            if (!this.f2182c) {
                executor.execute(new c(this, aVar));
            }
        }
    }

    @Nullable
    public v1 b() {
        Image image;
        synchronized (this.f2181b) {
            try {
                image = this.f2180a.acquireLatestImage();
            } catch (RuntimeException e10) {
                if (i(e10)) {
                    image = null;
                } else {
                    throw e10;
                }
            }
            if (image == null) {
                return null;
            }
            a aVar = new a(image);
            return aVar;
        }
    }

    public int c() {
        int imageFormat;
        synchronized (this.f2181b) {
            imageFormat = this.f2180a.getImageFormat();
        }
        return imageFormat;
    }

    public void close() {
        synchronized (this.f2181b) {
            this.f2180a.close();
        }
    }

    public void d() {
        synchronized (this.f2181b) {
            this.f2182c = true;
            this.f2180a.setOnImageAvailableListener((ImageReader.OnImageAvailableListener) null, (Handler) null);
        }
    }

    public int e() {
        int maxImages;
        synchronized (this.f2181b) {
            maxImages = this.f2180a.getMaxImages();
        }
        return maxImages;
    }

    public void f(@NonNull p1.a aVar, @NonNull Executor executor) {
        synchronized (this.f2181b) {
            this.f2182c = false;
            this.f2180a.setOnImageAvailableListener(new b(this, executor, aVar), o.a());
        }
    }

    @Nullable
    public v1 g() {
        Image image;
        synchronized (this.f2181b) {
            try {
                image = this.f2180a.acquireNextImage();
            } catch (RuntimeException e10) {
                if (i(e10)) {
                    image = null;
                } else {
                    throw e10;
                }
            }
            if (image == null) {
                return null;
            }
            a aVar = new a(image);
            return aVar;
        }
    }

    public int getHeight() {
        int height;
        synchronized (this.f2181b) {
            height = this.f2180a.getHeight();
        }
        return height;
    }

    @Nullable
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f2181b) {
            surface = this.f2180a.getSurface();
        }
        return surface;
    }

    public int getWidth() {
        int width;
        synchronized (this.f2181b) {
            width = this.f2180a.getWidth();
        }
        return width;
    }
}
