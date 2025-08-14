package f6;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.b;
import f6.g;
import java.nio.ByteBuffer;
import java.util.List;
import n6.j;
import r5.l;

public class c extends Drawable implements g.b, Animatable {

    /* renamed from: a  reason: collision with root package name */
    private final a f11313a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11314b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f11315c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11316d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f11317e;

    /* renamed from: f  reason: collision with root package name */
    private int f11318f;

    /* renamed from: g  reason: collision with root package name */
    private int f11319g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f11320h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f11321i;

    /* renamed from: j  reason: collision with root package name */
    private Rect f11322j;

    /* renamed from: k  reason: collision with root package name */
    private List<b> f11323k;

    static final class a extends Drawable.ConstantState {
        @VisibleForTesting

        /* renamed from: a  reason: collision with root package name */
        final g f11324a;

        a(g gVar) {
            this.f11324a = gVar;
        }

        public int getChangingConfigurations() {
            return 0;
        }

        @NonNull
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @NonNull
        public Drawable newDrawable() {
            return new c(this);
        }
    }

    public c(Context context, q5.a aVar, l<Bitmap> lVar, int i10, int i11, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.b.c(context), aVar, i10, i11, lVar, bitmap)));
    }

    private Drawable.Callback b() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    private Rect d() {
        if (this.f11322j == null) {
            this.f11322j = new Rect();
        }
        return this.f11322j;
    }

    private Paint h() {
        if (this.f11321i == null) {
            this.f11321i = new Paint(2);
        }
        return this.f11321i;
    }

    private void j() {
        List<b> list = this.f11323k;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f11323k.get(i10).onAnimationEnd(this);
            }
        }
    }

    private void l() {
        this.f11318f = 0;
    }

    private void n() {
        j.a(!this.f11316d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f11313a.f11324a.f() == 1) {
            invalidateSelf();
        } else if (!this.f11314b) {
            this.f11314b = true;
            this.f11313a.f11324a.r(this);
            invalidateSelf();
        }
    }

    private void o() {
        this.f11314b = false;
        this.f11313a.f11324a.s(this);
    }

    public void a() {
        if (b() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (g() == f() - 1) {
            this.f11318f++;
        }
        int i10 = this.f11319g;
        if (i10 != -1 && this.f11318f >= i10) {
            j();
            stop();
        }
    }

    public ByteBuffer c() {
        return this.f11313a.f11324a.b();
    }

    public void draw(@NonNull Canvas canvas) {
        if (!this.f11316d) {
            if (this.f11320h) {
                Gravity.apply(119, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), d());
                this.f11320h = false;
            }
            canvas.drawBitmap(this.f11313a.f11324a.c(), (Rect) null, d(), h());
        }
    }

    public Bitmap e() {
        return this.f11313a.f11324a.e();
    }

    public int f() {
        return this.f11313a.f11324a.f();
    }

    public int g() {
        return this.f11313a.f11324a.d();
    }

    public Drawable.ConstantState getConstantState() {
        return this.f11313a;
    }

    public int getIntrinsicHeight() {
        return this.f11313a.f11324a.h();
    }

    public int getIntrinsicWidth() {
        return this.f11313a.f11324a.k();
    }

    public int getOpacity() {
        return -2;
    }

    public int i() {
        return this.f11313a.f11324a.j();
    }

    public boolean isRunning() {
        return this.f11314b;
    }

    public void k() {
        this.f11316d = true;
        this.f11313a.f11324a.a();
    }

    public void m(l<Bitmap> lVar, Bitmap bitmap) {
        this.f11313a.f11324a.o(lVar, bitmap);
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f11320h = true;
    }

    public void setAlpha(int i10) {
        h().setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        h().setColorFilter(colorFilter);
    }

    public boolean setVisible(boolean z10, boolean z11) {
        j.a(!this.f11316d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.f11317e = z10;
        if (!z10) {
            o();
        } else if (this.f11315c) {
            n();
        }
        return super.setVisible(z10, z11);
    }

    public void start() {
        this.f11315c = true;
        l();
        if (this.f11317e) {
            n();
        }
    }

    public void stop() {
        this.f11315c = false;
        o();
    }

    c(a aVar) {
        this.f11317e = true;
        this.f11319g = -1;
        this.f11313a = (a) j.d(aVar);
    }
}
