package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.o3;
import androidx.camera.view.PreviewView;
import androidx.camera.view.l;
import androidx.concurrent.futures.c;
import androidx.core.util.i;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import u0.f;

@RequiresApi
final class z extends l {

    /* renamed from: e  reason: collision with root package name */
    TextureView f3159e;

    /* renamed from: f  reason: collision with root package name */
    SurfaceTexture f3160f;

    /* renamed from: g  reason: collision with root package name */
    ListenableFuture<o3.f> f3161g;

    /* renamed from: h  reason: collision with root package name */
    o3 f3162h;

    /* renamed from: i  reason: collision with root package name */
    boolean f3163i = false;

    /* renamed from: j  reason: collision with root package name */
    SurfaceTexture f3164j;

    /* renamed from: k  reason: collision with root package name */
    AtomicReference<c.a<Void>> f3165k = new AtomicReference<>();
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    l.a f3166l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    PreviewView.e f3167m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    Executor f3168n;

    class a implements TextureView.SurfaceTextureListener {

        /* renamed from: androidx.camera.view.z$a$a  reason: collision with other inner class name */
        class C0028a implements u0.c<o3.f> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ SurfaceTexture f3170a;

            C0028a(SurfaceTexture surfaceTexture) {
                this.f3170a = surfaceTexture;
            }

            /* renamed from: a */
            public void onSuccess(o3.f fVar) {
                boolean z10;
                if (fVar.a() != 3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i.j(z10, "Unexpected result from SurfaceRequest. Surface was provided twice.");
                e2.a("TextureViewImpl", "SurfaceTexture about to manually be destroyed");
                this.f3170a.release();
                z zVar = z.this;
                if (zVar.f3164j != null) {
                    zVar.f3164j = null;
                }
            }

            public void onFailure(@NonNull Throwable th2) {
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th2);
            }
        }

        a() {
        }

        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
            e2.a("TextureViewImpl", "SurfaceTexture available. Size: " + i10 + "x" + i11);
            z zVar = z.this;
            zVar.f3160f = surfaceTexture;
            if (zVar.f3161g != null) {
                i.g(zVar.f3162h);
                e2.a("TextureViewImpl", "Surface invalidated " + z.this.f3162h);
                z.this.f3162h.k().c();
                return;
            }
            zVar.v();
        }

        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
            z zVar = z.this;
            zVar.f3160f = null;
            ListenableFuture<o3.f> listenableFuture = zVar.f3161g;
            if (listenableFuture != null) {
                f.b(listenableFuture, new C0028a(surfaceTexture), androidx.core.content.a.getMainExecutor(z.this.f3159e.getContext()));
                z.this.f3164j = surfaceTexture;
                return false;
            }
            e2.a("TextureViewImpl", "SurfaceTexture about to be destroyed");
            return true;
        }

        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
            e2.a("TextureViewImpl", "SurfaceTexture size changed: " + i10 + "x" + i11);
        }

        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
            c.a andSet = z.this.f3165k.getAndSet((Object) null);
            if (andSet != null) {
                andSet.c(null);
            }
            z zVar = z.this;
            PreviewView.e eVar = zVar.f3167m;
            Executor executor = zVar.f3168n;
            if (eVar != null && executor != null) {
                executor.execute(new y(eVar, surfaceTexture));
            }
        }
    }

    z(@NonNull FrameLayout frameLayout, @NonNull f fVar) {
        super(frameLayout, fVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(o3 o3Var) {
        o3 o3Var2 = this.f3162h;
        if (o3Var2 != null && o3Var2 == o3Var) {
            this.f3162h = null;
            this.f3161g = null;
        }
        t();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object q(Surface surface, c.a aVar) throws Exception {
        e2.a("TextureViewImpl", "Surface set on Preview.");
        o3 o3Var = this.f3162h;
        Executor a10 = t0.a.a();
        Objects.requireNonNull(aVar);
        o3Var.w(surface, a10, new x(aVar));
        return "provideSurface[request=" + this.f3162h + " surface=" + surface + "]";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r(Surface surface, ListenableFuture listenableFuture, o3 o3Var) {
        e2.a("TextureViewImpl", "Safe to release surface.");
        t();
        surface.release();
        if (this.f3161g == listenableFuture) {
            this.f3161g = null;
        }
        if (this.f3162h == o3Var) {
            this.f3162h = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object s(c.a aVar) throws Exception {
        this.f3165k.set(aVar);
        return "textureViewImpl_waitForNextFrame";
    }

    private void t() {
        l.a aVar = this.f3166l;
        if (aVar != null) {
            aVar.a();
            this.f3166l = null;
        }
    }

    private void u() {
        SurfaceTexture surfaceTexture;
        if (this.f3163i && this.f3164j != null && this.f3159e.getSurfaceTexture() != (surfaceTexture = this.f3164j)) {
            this.f3159e.setSurfaceTexture(surfaceTexture);
            this.f3164j = null;
            this.f3163i = false;
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public View b() {
        return this.f3159e;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Bitmap c() {
        TextureView textureView = this.f3159e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.f3159e.getBitmap();
    }

    /* access modifiers changed from: package-private */
    public void d() {
        u();
    }

    /* access modifiers changed from: package-private */
    public void e() {
        this.f3163i = true;
    }

    /* access modifiers changed from: package-private */
    public void g(@NonNull o3 o3Var, @Nullable l.a aVar) {
        this.f3125a = o3Var.m();
        this.f3166l = aVar;
        o();
        o3 o3Var2 = this.f3162h;
        if (o3Var2 != null) {
            o3Var2.z();
        }
        this.f3162h = o3Var;
        o3Var.i(androidx.core.content.a.getMainExecutor(this.f3159e.getContext()), new t(this, o3Var));
        v();
    }

    /* access modifiers changed from: package-private */
    public void i(@NonNull Executor executor, @NonNull PreviewView.e eVar) {
        this.f3167m = eVar;
        this.f3168n = executor;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public ListenableFuture<Void> j() {
        return c.a(new w(this));
    }

    public void o() {
        i.g(this.f3126b);
        i.g(this.f3125a);
        TextureView textureView = new TextureView(this.f3126b.getContext());
        this.f3159e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f3125a.getWidth(), this.f3125a.getHeight()));
        this.f3159e.setSurfaceTextureListener(new a());
        this.f3126b.removeAllViews();
        this.f3126b.addView(this.f3159e);
    }

    /* access modifiers changed from: package-private */
    public void v() {
        SurfaceTexture surfaceTexture;
        Size size = this.f3125a;
        if (size != null && (surfaceTexture = this.f3160f) != null && this.f3162h != null) {
            surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f3125a.getHeight());
            Surface surface = new Surface(this.f3160f);
            o3 o3Var = this.f3162h;
            ListenableFuture<o3.f> a10 = c.a(new u(this, surface));
            this.f3161g = a10;
            a10.addListener(new v(this, surface, a10, o3Var), androidx.core.content.a.getMainExecutor(this.f3159e.getContext()));
            f();
        }
    }
}
