package a1;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e3;
import androidx.camera.core.o3;
import androidx.concurrent.futures.c;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import t0.a;

@RequiresApi
public class k implements b0, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    private final m f72a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final HandlerThread f73b;

    /* renamed from: c  reason: collision with root package name */
    private final Executor f74c;
    @VisibleForTesting

    /* renamed from: d  reason: collision with root package name */
    final Handler f75d;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f76e;

    /* renamed from: f  reason: collision with root package name */
    private final float[] f77f;

    /* renamed from: g  reason: collision with root package name */
    private final float[] f78g;

    /* renamed from: h  reason: collision with root package name */
    final Map<e3, Surface> f79h;

    /* renamed from: i  reason: collision with root package name */
    private int f80i;

    public k() {
        this(w.f124a);
    }

    /* access modifiers changed from: private */
    public void j() {
        if (this.f76e.get() && this.f80i == 0) {
            for (e3 close : this.f79h.keySet()) {
                close.close();
            }
            this.f79h.clear();
            this.f72a.u();
            this.f73b.quit();
        }
    }

    private void k(@NonNull w wVar) {
        try {
            c.a(new f(this, wVar)).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(w wVar, c.a aVar) {
        try {
            this.f72a.o(wVar);
            aVar.c(null);
        } catch (RuntimeException e10) {
            aVar.f(e10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object m(w wVar, c.a aVar) throws Exception {
        this.f74c.execute(new h(this, wVar, aVar));
        return "Init GlRenderer";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n(SurfaceTexture surfaceTexture, Surface surface, o3.f fVar) {
        surfaceTexture.setOnFrameAvailableListener((SurfaceTexture.OnFrameAvailableListener) null);
        surfaceTexture.release();
        surface.release();
        this.f80i--;
        j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(o3 o3Var) {
        this.f80i++;
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f72a.n());
        surfaceTexture.setDefaultBufferSize(o3Var.m().getWidth(), o3Var.m().getHeight());
        Surface surface = new Surface(surfaceTexture);
        o3Var.w(surface, this.f74c, new j(this, surfaceTexture, surface));
        surfaceTexture.setOnFrameAvailableListener(this, this.f75d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(e3 e3Var, e3.a aVar) {
        e3Var.close();
        this.f79h.remove(e3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(e3 e3Var) {
        this.f79h.put(e3Var, e3Var.b(this.f74c, new i(this, e3Var)));
    }

    public void a(@NonNull o3 o3Var) {
        if (this.f76e.get()) {
            o3Var.z();
        } else {
            this.f74c.execute(new e(this, o3Var));
        }
    }

    public void b(@NonNull e3 e3Var) {
        if (this.f76e.get()) {
            e3Var.close();
        } else {
            this.f74c.execute(new d(this, e3Var));
        }
    }

    public void onFrameAvailable(@NonNull SurfaceTexture surfaceTexture) {
        if (!this.f76e.get()) {
            surfaceTexture.updateTexImage();
            surfaceTexture.getTransformMatrix(this.f77f);
            for (Map.Entry next : this.f79h.entrySet()) {
                this.f72a.x((Surface) next.getValue());
                ((e3) next.getKey()).a(this.f78g, this.f77f);
                this.f72a.w(surfaceTexture.getTimestamp(), this.f78g);
            }
        }
    }

    public void release() {
        if (!this.f76e.getAndSet(true)) {
            this.f74c.execute(new g(this));
        }
    }

    public k(@NonNull w wVar) {
        this.f76e = new AtomicBoolean(false);
        this.f77f = new float[16];
        this.f78g = new float[16];
        this.f79h = new LinkedHashMap();
        this.f80i = 0;
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f73b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f75d = handler;
        this.f74c = a.e(handler);
        this.f72a = new m();
        try {
            k(wVar);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }
}
