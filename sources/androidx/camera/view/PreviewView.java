package androidx.camera.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e2;
import androidx.camera.core.i2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.impl.j0;
import androidx.camera.core.impl.utils.q;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.n2;
import androidx.camera.core.o3;
import androidx.camera.core.x3;
import androidx.core.view.n0;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

@RequiresApi
public final class PreviewView extends FrameLayout {

    /* renamed from: p  reason: collision with root package name */
    private static final d f3070p = d.PERFORMANCE;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    d f3071a;
    @VisibleForTesting
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    l f3072b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final f f3073c;

    /* renamed from: d  reason: collision with root package name */
    boolean f3074d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    final d0<h> f3075e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    final AtomicReference<e> f3076f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    e f3077g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    Executor f3078h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    m f3079i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private final ScaleGestureDetector f3080j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    h0 f3081k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private MotionEvent f3082l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    private final c f3083m;

    /* renamed from: n  reason: collision with root package name */
    private final View.OnLayoutChangeListener f3084n;

    /* renamed from: o  reason: collision with root package name */
    final n2.d f3085o;

    class a implements n2.d {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void e(o3 o3Var) {
            PreviewView.this.f3085o.a(o3Var);
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:9:0x0043, code lost:
            r4 = r3.f3086a;
         */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x004e  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0051  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public /* synthetic */ void f(androidx.camera.core.impl.j0 r4, androidx.camera.core.o3 r5, androidx.camera.core.o3.g r6) {
            /*
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Preview transformation info updated. "
                r0.append(r1)
                r0.append(r6)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "PreviewView"
                androidx.camera.core.e2.a(r1, r0)
                androidx.camera.core.impl.h0 r4 = r4.j()
                java.lang.Integer r4 = r4.c()
                r0 = 0
                r2 = 1
                if (r4 != 0) goto L_0x0029
                java.lang.String r4 = "The lens facing is null, probably an external."
                androidx.camera.core.e2.l(r1, r4)
            L_0x0027:
                r4 = 1
                goto L_0x0031
            L_0x0029:
                int r4 = r4.intValue()
                if (r4 != 0) goto L_0x0030
                goto L_0x0027
            L_0x0030:
                r4 = 0
            L_0x0031:
                androidx.camera.view.PreviewView r1 = androidx.camera.view.PreviewView.this
                androidx.camera.view.f r1 = r1.f3073c
                android.util.Size r5 = r5.m()
                r1.p(r6, r5, r4)
                int r4 = r6.c()
                r5 = -1
                if (r4 == r5) goto L_0x0051
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                androidx.camera.view.l r5 = r4.f3072b
                if (r5 == 0) goto L_0x004e
                boolean r5 = r5 instanceof androidx.camera.view.r
                if (r5 == 0) goto L_0x004e
                goto L_0x0051
            L_0x004e:
                r4.f3074d = r0
                goto L_0x0055
            L_0x0051:
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.f3074d = r2
            L_0x0055:
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.i()
                androidx.camera.view.PreviewView r4 = androidx.camera.view.PreviewView.this
                r4.e()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.PreviewView.a.f(androidx.camera.core.impl.j0, androidx.camera.core.o3, androidx.camera.core.o3$g):void");
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void g(e eVar, j0 j0Var) {
            if (h.a(PreviewView.this.f3076f, eVar, (Object) null)) {
                eVar.l(h.IDLE);
            }
            eVar.f();
            j0Var.m().d(eVar);
        }

        public void a(@NonNull o3 o3Var) {
            l lVar;
            Executor executor;
            if (!q.b()) {
                androidx.core.content.a.getMainExecutor(PreviewView.this.getContext()).execute(new i(this, o3Var));
                return;
            }
            e2.a("PreviewView", "Surface requested by Preview.");
            j0 j10 = o3Var.j();
            PreviewView.this.f3081k = j10.j();
            o3Var.x(androidx.core.content.a.getMainExecutor(PreviewView.this.getContext()), new j(this, j10, o3Var));
            PreviewView previewView = PreviewView.this;
            if (PreviewView.f(o3Var, previewView.f3071a)) {
                PreviewView previewView2 = PreviewView.this;
                lVar = new z(previewView2, previewView2.f3073c);
            } else {
                PreviewView previewView3 = PreviewView.this;
                lVar = new r(previewView3, previewView3.f3073c);
            }
            previewView.f3072b = lVar;
            h0 j11 = j10.j();
            PreviewView previewView4 = PreviewView.this;
            e eVar = new e(j11, previewView4.f3075e, previewView4.f3072b);
            PreviewView.this.f3076f.set(eVar);
            j10.m().c(androidx.core.content.a.getMainExecutor(PreviewView.this.getContext()), eVar);
            PreviewView.this.f3072b.g(o3Var, new k(this, eVar, j10));
            PreviewView previewView5 = PreviewView.this;
            e eVar2 = previewView5.f3077g;
            if (eVar2 != null && (executor = previewView5.f3078h) != null) {
                previewView5.f3072b.i(executor, eVar2);
            }
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3087a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f3088b;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(19:0|1|2|3|(2:5|6)|7|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0043 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0059 */
        static {
            /*
                androidx.camera.view.PreviewView$d[] r0 = androidx.camera.view.PreviewView.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3088b = r0
                r1 = 1
                androidx.camera.view.PreviewView$d r2 = androidx.camera.view.PreviewView.d.COMPATIBLE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f3088b     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.view.PreviewView$d r3 = androidx.camera.view.PreviewView.d.PERFORMANCE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                androidx.camera.view.PreviewView$g[] r2 = androidx.camera.view.PreviewView.g.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f3087a = r2
                androidx.camera.view.PreviewView$g r3 = androidx.camera.view.PreviewView.g.FILL_END     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r1 = f3087a     // Catch:{ NoSuchFieldError -> 0x0038 }
                androidx.camera.view.PreviewView$g r2 = androidx.camera.view.PreviewView.g.FILL_CENTER     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r0 = f3087a     // Catch:{ NoSuchFieldError -> 0x0043 }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FILL_START     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f3087a     // Catch:{ NoSuchFieldError -> 0x004e }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FIT_END     // Catch:{ NoSuchFieldError -> 0x004e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f3087a     // Catch:{ NoSuchFieldError -> 0x0059 }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0059 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0059 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0059 }
            L_0x0059:
                int[] r0 = f3087a     // Catch:{ NoSuchFieldError -> 0x0064 }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FIT_START     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.PreviewView.b.<clinit>():void");
        }
    }

    class c implements DisplayManager.DisplayListener {
        c() {
        }

        public void onDisplayAdded(int i10) {
        }

        public void onDisplayChanged(int i10) {
            Display display = PreviewView.this.getDisplay();
            if (display != null && display.getDisplayId() == i10) {
                PreviewView.this.i();
                PreviewView.this.e();
            }
        }

        public void onDisplayRemoved(int i10) {
        }
    }

    @RequiresApi
    public enum d {
        PERFORMANCE(0),
        COMPATIBLE(1);
        
        private final int mId;

        private d(int i10) {
            this.mId = i10;
        }

        static d fromId(int i10) {
            for (d dVar : values()) {
                if (dVar.mId == i10) {
                    return dVar;
                }
            }
            throw new IllegalArgumentException("Unknown implementation mode id " + i10);
        }

        /* access modifiers changed from: package-private */
        public int getId() {
            return this.mId;
        }
    }

    public interface e {
        void a(long j10);
    }

    class f extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        f() {
        }

        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            PreviewView.this.getClass();
            return true;
        }
    }

    @RequiresApi
    public enum g {
        FILL_START(0),
        FILL_CENTER(1),
        FILL_END(2),
        FIT_START(3),
        FIT_CENTER(4),
        FIT_END(5);
        
        private final int mId;

        private g(int i10) {
            this.mId = i10;
        }

        static g fromId(int i10) {
            for (g gVar : values()) {
                if (gVar.mId == i10) {
                    return gVar;
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + i10);
        }

        /* access modifiers changed from: package-private */
        public int getId() {
            return this.mId;
        }
    }

    public enum h {
        IDLE,
        STREAMING
    }

    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b(boolean z10) {
        q.a();
        getDisplay();
        getViewPort();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean z10;
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            e();
            b(true);
        }
    }

    static boolean f(@NonNull o3 o3Var, @NonNull d dVar) {
        boolean z10;
        int i10;
        boolean equals = o3Var.j().j().i().equals("androidx.camera.camera2.legacy");
        if (j1.a.a(j1.d.class) == null && j1.a.a(j1.c.class) == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (o3Var.n() || Build.VERSION.SDK_INT <= 24 || equals || z10 || (i10 = b.f3088b[dVar.ordinal()]) == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("Invalid implementation mode: " + dVar);
    }

    private void g() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.registerDisplayListener(this.f3083m, new Handler(Looper.getMainLooper()));
        }
    }

    @Nullable
    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getApplicationContext().getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
    }

    private int getViewPortScaleType() {
        switch (b.f3087a[getScaleType().ordinal()]) {
            case 1:
                return 2;
            case 2:
                return 1;
            case 3:
                return 0;
            case 4:
            case 5:
            case 6:
                return 3;
            default:
                throw new IllegalStateException("Unexpected scale type: " + getScaleType());
        }
    }

    private void h() {
        DisplayManager displayManager = getDisplayManager();
        if (displayManager != null) {
            displayManager.unregisterDisplayListener(this.f3083m);
        }
    }

    @SuppressLint({"WrongConstant"})
    @Nullable
    public x3 c(int i10) {
        q.a();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        return new x3.a(new Rational(getWidth(), getHeight()), i10).c(getViewPortScaleType()).b(getLayoutDirection()).a();
    }

    /* access modifiers changed from: package-private */
    public void e() {
        q.a();
        l lVar = this.f3072b;
        if (lVar != null) {
            lVar.h();
        }
        this.f3079i.a(new Size(getWidth(), getHeight()), getLayoutDirection());
    }

    @Nullable
    public Bitmap getBitmap() {
        q.a();
        l lVar = this.f3072b;
        if (lVar == null) {
            return null;
        }
        return lVar.a();
    }

    @Nullable
    public a getController() {
        q.a();
        return null;
    }

    @NonNull
    public d getImplementationMode() {
        q.a();
        return this.f3071a;
    }

    @NonNull
    public i2 getMeteringPointFactory() {
        q.a();
        return this.f3079i;
    }

    @Nullable
    public k1.a getOutputTransform() {
        Matrix matrix;
        q.a();
        try {
            matrix = this.f3073c.h(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrix = null;
        }
        Rect g10 = this.f3073c.g();
        if (matrix == null || g10 == null) {
            e2.a("PreviewView", "Transform info is not ready");
            return null;
        }
        matrix.preConcat(r.a(g10));
        if (this.f3072b instanceof z) {
            matrix.postConcat(getMatrix());
        } else {
            e2.l("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new k1.a(matrix, new Size(g10.width(), g10.height()));
    }

    @NonNull
    public LiveData<h> getPreviewStreamState() {
        return this.f3075e;
    }

    @NonNull
    public g getScaleType() {
        q.a();
        return this.f3073c.f();
    }

    @NonNull
    public n2.d getSurfaceProvider() {
        q.a();
        return this.f3085o;
    }

    @Nullable
    public x3 getViewPort() {
        q.a();
        if (getDisplay() == null) {
            return null;
        }
        return c(getDisplay().getRotation());
    }

    /* access modifiers changed from: package-private */
    public void i() {
        Display display;
        h0 h0Var;
        if (this.f3074d && (display = getDisplay()) != null && (h0Var = this.f3081k) != null) {
            this.f3073c.m(h0Var.j(display.getRotation()), display.getRotation());
        }
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i();
        g();
        addOnLayoutChangeListener(this.f3084n);
        l lVar = this.f3072b;
        if (lVar != null) {
            lVar.d();
        }
        b(true);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f3084n);
        l lVar = this.f3072b;
        if (lVar != null) {
            lVar.e();
        }
        h();
    }

    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public boolean performClick() {
        this.f3082l = null;
        return super.performClick();
    }

    public void setController(@Nullable a aVar) {
        q.a();
        b(false);
    }

    public void setImplementationMode(@NonNull d dVar) {
        q.a();
        this.f3071a = dVar;
        if (dVar == d.PERFORMANCE && this.f3077g != null) {
            throw new IllegalArgumentException("PERFORMANCE mode doesn't support frame update listener");
        }
    }

    public void setScaleType(@NonNull g gVar) {
        q.a();
        this.f3073c.o(gVar);
        e();
        b(false);
    }

    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    /* JADX INFO: finally extract failed */
    public PreviewView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        d dVar = f3070p;
        this.f3071a = dVar;
        f fVar = new f();
        this.f3073c = fVar;
        this.f3074d = true;
        this.f3075e = new d0<>(h.IDLE);
        this.f3076f = new AtomicReference<>();
        this.f3079i = new m(fVar);
        this.f3083m = new c();
        this.f3084n = new g(this);
        this.f3085o = new a();
        q.a();
        Resources.Theme theme = context.getTheme();
        int[] iArr = n.f3132a;
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        n0.t0(this, context, iArr, attributeSet, obtainStyledAttributes, i10, i11);
        try {
            setScaleType(g.fromId(obtainStyledAttributes.getInteger(n.f3134c, fVar.f().getId())));
            setImplementationMode(d.fromId(obtainStyledAttributes.getInteger(n.f3133b, dVar.getId())));
            obtainStyledAttributes.recycle();
            this.f3080j = new ScaleGestureDetector(context, new f());
            if (getBackground() == null) {
                setBackgroundColor(androidx.core.content.a.getColor(getContext(), 17170444));
            }
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }
}
