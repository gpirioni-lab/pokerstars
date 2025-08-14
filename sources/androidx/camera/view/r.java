package androidx.camera.view;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.Size;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.o3;
import androidx.camera.view.PreviewView;
import androidx.camera.view.l;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import u0.f;

@RequiresApi
final class r extends l {

    /* renamed from: e  reason: collision with root package name */
    SurfaceView f3138e;

    /* renamed from: f  reason: collision with root package name */
    final b f3139f = new b();
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private l.a f3140g;

    @RequiresApi
    private static class a {
        static void a(@NonNull SurfaceView surfaceView, @NonNull Bitmap bitmap, @NonNull PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, @NonNull Handler handler) {
            PixelCopy.request(surfaceView, bitmap, onPixelCopyFinishedListener, handler);
        }
    }

    @RequiresApi
    class b implements SurfaceHolder.Callback {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Size f3141a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private o3 f3142b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private Size f3143c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f3144d = false;

        b() {
        }

        private boolean b() {
            Size size;
            if (this.f3144d || this.f3142b == null || (size = this.f3141a) == null || !size.equals(this.f3143c)) {
                return false;
            }
            return true;
        }

        private void c() {
            if (this.f3142b != null) {
                e2.a("SurfaceViewImpl", "Request canceled: " + this.f3142b);
                this.f3142b.z();
            }
        }

        private void d() {
            if (this.f3142b != null) {
                e2.a("SurfaceViewImpl", "Surface invalidated " + this.f3142b);
                this.f3142b.k().c();
            }
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(o3.f fVar) {
            e2.a("SurfaceViewImpl", "Safe to release surface.");
            r.this.p();
        }

        private boolean g() {
            Surface surface = r.this.f3138e.getHolder().getSurface();
            if (!b()) {
                return false;
            }
            e2.a("SurfaceViewImpl", "Surface set on Preview.");
            this.f3142b.w(surface, androidx.core.content.a.getMainExecutor(r.this.f3138e.getContext()), new s(this));
            this.f3144d = true;
            r.this.f();
            return true;
        }

        /* access modifiers changed from: package-private */
        public void f(@NonNull o3 o3Var) {
            c();
            this.f3142b = o3Var;
            Size m10 = o3Var.m();
            this.f3141a = m10;
            this.f3144d = false;
            if (!g()) {
                e2.a("SurfaceViewImpl", "Wait for new Surface creation.");
                r.this.f3138e.getHolder().setFixedSize(m10.getWidth(), m10.getHeight());
            }
        }

        public void surfaceChanged(@NonNull SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            e2.a("SurfaceViewImpl", "Surface changed. Size: " + i11 + "x" + i12);
            this.f3143c = new Size(i11, i12);
            g();
        }

        public void surfaceCreated(@NonNull SurfaceHolder surfaceHolder) {
            e2.a("SurfaceViewImpl", "Surface created.");
        }

        public void surfaceDestroyed(@NonNull SurfaceHolder surfaceHolder) {
            e2.a("SurfaceViewImpl", "Surface destroyed.");
            if (this.f3144d) {
                d();
            } else {
                c();
            }
            this.f3144d = false;
            this.f3142b = null;
            this.f3143c = null;
            this.f3141a = null;
        }
    }

    r(@NonNull FrameLayout frameLayout, @NonNull f fVar) {
        super(frameLayout, fVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void n(int i10) {
        if (i10 == 0) {
            e2.a("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
            return;
        }
        e2.c("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o(o3 o3Var) {
        this.f3139f.f(o3Var);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public View b() {
        return this.f3138e;
    }

    /* access modifiers changed from: package-private */
    @RequiresApi
    @Nullable
    public Bitmap c() {
        SurfaceView surfaceView = this.f3138e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.f3138e.getHolder().getSurface().isValid()) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(this.f3138e.getWidth(), this.f3138e.getHeight(), Bitmap.Config.ARGB_8888);
        a.a(this.f3138e, createBitmap, new q(), this.f3138e.getHandler());
        return createBitmap;
    }

    /* access modifiers changed from: package-private */
    public void d() {
    }

    /* access modifiers changed from: package-private */
    public void e() {
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull o3 o3Var, @Nullable l.a aVar) {
        this.f3125a = o3Var.m();
        this.f3140g = aVar;
        m();
        o3Var.i(androidx.core.content.a.getMainExecutor(this.f3138e.getContext()), new o(this));
        this.f3138e.post(new p(this, o3Var));
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull Executor executor, @NonNull PreviewView.e eVar) {
        throw new IllegalArgumentException("SurfaceView doesn't support frame update listener");
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<Void> j() {
        return f.h(null);
    }

    /* access modifiers changed from: package-private */
    public void m() {
        i.g(this.f3126b);
        i.g(this.f3125a);
        SurfaceView surfaceView = new SurfaceView(this.f3126b.getContext());
        this.f3138e = surfaceView;
        surfaceView.setLayoutParams(new FrameLayout.LayoutParams(this.f3125a.getWidth(), this.f3125a.getHeight()));
        this.f3126b.removeAllViews();
        this.f3126b.addView(this.f3138e);
        this.f3138e.getHolder().addCallback(this.f3139f);
    }

    /* access modifiers changed from: package-private */
    public void p() {
        l.a aVar = this.f3140g;
        if (aVar != null) {
            aVar.a();
            this.f3140g = null;
        }
    }
}
