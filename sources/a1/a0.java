package a1;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.e2;
import androidx.camera.core.e3;
import androidx.camera.core.impl.utils.p;
import androidx.camera.core.impl.utils.r;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi
final class a0 implements e3 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f10a = new Object();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Surface f11b;

    /* renamed from: c  reason: collision with root package name */
    private final int f12c;

    /* renamed from: d  reason: collision with root package name */
    private final int f13d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final Size f14e;

    /* renamed from: f  reason: collision with root package name */
    private final e3.b f15f;

    /* renamed from: g  reason: collision with root package name */
    private final Size f16g;

    /* renamed from: h  reason: collision with root package name */
    private final Rect f17h;

    /* renamed from: i  reason: collision with root package name */
    private final int f18i;

    /* renamed from: j  reason: collision with root package name */
    private final boolean f19j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    private final float[] f20k = new float[16];
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private androidx.core.util.a<e3.a> f21l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private Executor f22m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f23n = false;

    /* renamed from: o  reason: collision with root package name */
    private boolean f24o = false;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    private final ListenableFuture<Void> f25p;

    /* renamed from: q  reason: collision with root package name */
    private c.a<Void> f26q;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f27a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.camera.core.e3$b[] r0 = androidx.camera.core.e3.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f27a = r0
                androidx.camera.core.e3$b r1 = androidx.camera.core.e3.b.USE_SURFACE_TEXTURE_TRANSFORM     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f27a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.core.e3$b r1 = androidx.camera.core.e3.b.APPLY_CROP_ROTATE_AND_MIRRORING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: a1.a0.a.<clinit>():void");
        }
    }

    a0(@NonNull Surface surface, int i10, int i11, @NonNull Size size, @NonNull e3.b bVar, @NonNull Size size2, @NonNull Rect rect, int i12, boolean z10) {
        this.f11b = surface;
        this.f12c = i10;
        this.f13d = i11;
        this.f14e = size;
        this.f15f = bVar;
        this.f16g = size2;
        this.f17h = new Rect(rect);
        this.f19j = z10;
        if (bVar == e3.b.APPLY_CROP_ROTATE_AND_MIRRORING) {
            this.f18i = i12;
            f();
        } else {
            this.f18i = 0;
        }
        this.f25p = c.a(new y(this));
    }

    private void f() {
        Matrix.setIdentityM(this.f20k, 0);
        Matrix.translateM(this.f20k, 0, 0.0f, 1.0f, 0.0f);
        Matrix.scaleM(this.f20k, 0, 1.0f, -1.0f, 1.0f);
        p.c(this.f20k, (float) this.f18i, 0.5f, 0.5f);
        if (this.f19j) {
            Matrix.translateM(this.f20k, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(this.f20k, 0, -1.0f, 1.0f, 1.0f);
        }
        Size k10 = r.k(this.f16g, this.f18i);
        android.graphics.Matrix d10 = r.d(r.n(this.f16g), r.n(k10), this.f18i, this.f19j);
        RectF rectF = new RectF(this.f17h);
        d10.mapRect(rectF);
        float width = rectF.left / ((float) k10.getWidth());
        float height = ((((float) k10.getHeight()) - rectF.height()) - rectF.top) / ((float) k10.getHeight());
        float height2 = rectF.height() / ((float) k10.getHeight());
        Matrix.translateM(this.f20k, 0, width, height, 0.0f);
        Matrix.scaleM(this.f20k, 0, rectF.width() / ((float) k10.getWidth()), height2, 1.0f);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object h(c.a aVar) throws Exception {
        this.f26q = aVar;
        return "SurfaceOutputImpl close future complete";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(AtomicReference atomicReference) {
        ((androidx.core.util.a) atomicReference.get()).accept(e3.a.c(0, this));
    }

    public void a(@NonNull float[] fArr, @NonNull float[] fArr2) {
        int i10 = a.f27a[this.f15f.ordinal()];
        if (i10 == 1) {
            System.arraycopy(fArr2, 0, fArr, 0, 16);
        } else if (i10 == 2) {
            System.arraycopy(this.f20k, 0, fArr, 0, 16);
        } else {
            throw new AssertionError("Unknown GlTransformOptions: " + this.f15f);
        }
    }

    @NonNull
    public Surface b(@NonNull Executor executor, @NonNull androidx.core.util.a<e3.a> aVar) {
        boolean z10;
        synchronized (this.f10a) {
            this.f22m = executor;
            this.f21l = aVar;
            z10 = this.f23n;
        }
        if (z10) {
            j();
        }
        return this.f11b;
    }

    public int c() {
        return this.f18i;
    }

    public void close() {
        synchronized (this.f10a) {
            if (!this.f24o) {
                this.f24o = true;
            }
        }
        this.f26q.c(null);
    }

    @NonNull
    public ListenableFuture<Void> g() {
        return this.f25p;
    }

    public void j() {
        Executor executor;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.f10a) {
            if (this.f22m != null) {
                androidx.core.util.a<e3.a> aVar = this.f21l;
                if (aVar != null) {
                    if (!this.f24o) {
                        atomicReference.set(aVar);
                        executor = this.f22m;
                        this.f23n = false;
                    }
                    executor = null;
                }
            }
            this.f23n = true;
            executor = null;
        }
        if (executor != null) {
            try {
                executor.execute(new z(this, atomicReference));
            } catch (RejectedExecutionException e10) {
                e2.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e10);
            }
        }
    }
}
