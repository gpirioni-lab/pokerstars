package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.e2;
import androidx.camera.core.impl.utils.c;
import androidx.camera.core.impl.utils.r;
import androidx.camera.core.o3;
import androidx.camera.view.PreviewView;
import androidx.core.util.i;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

@RequiresApi
final class f {

    /* renamed from: g  reason: collision with root package name */
    private static final PreviewView.g f3108g = PreviewView.g.FILL_CENTER;

    /* renamed from: a  reason: collision with root package name */
    private Size f3109a;

    /* renamed from: b  reason: collision with root package name */
    private Rect f3110b;

    /* renamed from: c  reason: collision with root package name */
    private int f3111c;

    /* renamed from: d  reason: collision with root package name */
    private int f3112d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f3113e;

    /* renamed from: f  reason: collision with root package name */
    private PreviewView.g f3114f = f3108g;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f3115a;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                androidx.camera.view.PreviewView$g[] r0 = androidx.camera.view.PreviewView.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f3115a = r0
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f3115a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FILL_CENTER     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f3115a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FIT_END     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f3115a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FILL_END     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f3115a     // Catch:{ NoSuchFieldError -> 0x003e }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FIT_START     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f3115a     // Catch:{ NoSuchFieldError -> 0x0049 }
                androidx.camera.view.PreviewView$g r1 = androidx.camera.view.PreviewView.g.FILL_START     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.view.f.a.<clinit>():void");
        }
    }

    f() {
    }

    private static RectF b(RectF rectF, float f10) {
        float f11 = f10 + f10;
        return new RectF(f11 - rectF.right, rectF.top, f11 - rectF.left, rectF.bottom);
    }

    private Size e() {
        if (r.f(this.f3111c)) {
            return new Size(this.f3110b.height(), this.f3110b.width());
        }
        return new Size(this.f3110b.width(), this.f3110b.height());
    }

    private RectF j(Size size, int i10) {
        i.i(k());
        Matrix h10 = h(size, i10);
        RectF rectF = new RectF(0.0f, 0.0f, (float) this.f3109a.getWidth(), (float) this.f3109a.getHeight());
        h10.mapRect(rectF);
        return rectF;
    }

    private boolean k() {
        return (this.f3110b == null || this.f3109a == null || this.f3112d == -1) ? false : true;
    }

    private static void n(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.g gVar) {
        Matrix.ScaleToFit scaleToFit;
        boolean z10;
        switch (a.f3115a[gVar.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                e2.c("PreviewTransform", "Unexpected crop rect: " + gVar);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (gVar == PreviewView.g.FIT_CENTER || gVar == PreviewView.g.FIT_START || gVar == PreviewView.g.FIT_END) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            return;
        }
        matrix.setRectToRect(rectF2, rectF, scaleToFit);
        matrix.invert(matrix);
    }

    /* access modifiers changed from: package-private */
    public Bitmap a(@NonNull Bitmap bitmap, Size size, int i10) {
        if (!k()) {
            return bitmap;
        }
        Matrix i11 = i();
        RectF j10 = j(size, i10);
        Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(createBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(i11);
        matrix.postScale(j10.width() / ((float) this.f3109a.getWidth()), j10.height() / ((float) this.f3109a.getHeight()));
        matrix.postTranslate(j10.left, j10.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return createBitmap;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Matrix c(Size size, int i10) {
        if (!k()) {
            return null;
        }
        Matrix matrix = new Matrix();
        h(size, i10).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, (float) this.f3109a.getWidth(), (float) this.f3109a.getHeight()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    /* access modifiers changed from: package-private */
    public RectF d(Size size, int i10) {
        RectF rectF = new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight());
        Size e10 = e();
        RectF rectF2 = new RectF(0.0f, 0.0f, (float) e10.getWidth(), (float) e10.getHeight());
        Matrix matrix = new Matrix();
        n(matrix, rectF2, rectF, this.f3114f);
        matrix.mapRect(rectF2);
        if (i10 == 1) {
            return b(rectF2, ((float) size.getWidth()) / 2.0f);
        }
        return rectF2;
    }

    /* access modifiers changed from: package-private */
    public PreviewView.g f() {
        return this.f3114f;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Rect g() {
        return this.f3110b;
    }

    /* access modifiers changed from: package-private */
    public Matrix h(Size size, int i10) {
        RectF rectF;
        i.i(k());
        if (l(size)) {
            rectF = new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight());
        } else {
            rectF = d(size, i10);
        }
        Matrix c10 = r.c(new RectF(this.f3110b), rectF, this.f3111c);
        if (this.f3113e) {
            if (r.f(this.f3111c)) {
                c10.preScale(1.0f, -1.0f, (float) this.f3110b.centerX(), (float) this.f3110b.centerY());
            } else {
                c10.preScale(-1.0f, 1.0f, (float) this.f3110b.centerX(), (float) this.f3110b.centerY());
            }
        }
        return c10;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public Matrix i() {
        i.i(k());
        RectF rectF = new RectF(0.0f, 0.0f, (float) this.f3109a.getWidth(), (float) this.f3109a.getHeight());
        return r.c(rectF, rectF, -c.b(this.f3112d));
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public boolean l(Size size) {
        return r.g(size, true, e(), false);
    }

    /* access modifiers changed from: package-private */
    public void m(int i10, int i11) {
        this.f3111c = i10;
        this.f3112d = i11;
    }

    /* access modifiers changed from: package-private */
    public void o(PreviewView.g gVar) {
        this.f3114f = gVar;
    }

    /* access modifiers changed from: package-private */
    public void p(@NonNull o3.g gVar, Size size, boolean z10) {
        e2.a("PreviewTransform", "Transformation info set: " + gVar + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + size + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + z10);
        this.f3110b = gVar.a();
        this.f3111c = gVar.b();
        this.f3112d = gVar.c();
        this.f3109a = size;
        this.f3113e = z10;
    }

    /* access modifiers changed from: package-private */
    public void q(Size size, int i10, @NonNull View view) {
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            e2.l("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
        } else if (k()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(i());
            } else {
                Display display = view.getDisplay();
                if (!(display == null || display.getRotation() == this.f3112d)) {
                    e2.c("PreviewTransform", "Non-display rotation not supported with SurfaceView / PERFORMANCE mode.");
                }
            }
            RectF j10 = j(size, i10);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(j10.width() / ((float) this.f3109a.getWidth()));
            view.setScaleY(j10.height() / ((float) this.f3109a.getHeight()));
            view.setTranslationX(j10.left - ((float) view.getLeft()));
            view.setTranslationY(j10.top - ((float) view.getTop()));
        }
    }
}
