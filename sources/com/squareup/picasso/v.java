package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;
import com.squareup.picasso.u;

final class v extends BitmapDrawable {

    /* renamed from: h  reason: collision with root package name */
    private static final Paint f32351h = new Paint();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f32352a;

    /* renamed from: b  reason: collision with root package name */
    private final float f32353b;

    /* renamed from: c  reason: collision with root package name */
    private final u.e f32354c;

    /* renamed from: d  reason: collision with root package name */
    Drawable f32355d;

    /* renamed from: e  reason: collision with root package name */
    long f32356e;

    /* renamed from: f  reason: collision with root package name */
    boolean f32357f;

    /* renamed from: g  reason: collision with root package name */
    int f32358g = 255;

    v(Context context, Bitmap bitmap, Drawable drawable, u.e eVar, boolean z10, boolean z11) {
        super(context.getResources(), bitmap);
        boolean z12;
        this.f32352a = z11;
        this.f32353b = context.getResources().getDisplayMetrics().density;
        this.f32354c = eVar;
        if (eVar == u.e.MEMORY || z10) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            this.f32355d = drawable;
            this.f32357f = true;
            this.f32356e = SystemClock.uptimeMillis();
        }
    }

    private void a(Canvas canvas) {
        Paint paint = f32351h;
        paint.setColor(-1);
        canvas.drawPath(b(0, 0, (int) (this.f32353b * 16.0f)), paint);
        paint.setColor(this.f32354c.debugColor);
        canvas.drawPath(b(0, 0, (int) (this.f32353b * 15.0f)), paint);
    }

    private static Path b(int i10, int i11, int i12) {
        Path path = new Path();
        float f10 = (float) i10;
        float f11 = (float) i11;
        path.moveTo(f10, f11);
        path.lineTo((float) (i10 + i12), f11);
        path.lineTo(f10, (float) (i11 + i12));
        return path;
    }

    static void c(ImageView imageView, Context context, Bitmap bitmap, u.e eVar, boolean z10, boolean z11) {
        Drawable drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        imageView.setImageDrawable(new v(context, bitmap, drawable, eVar, z10, z11));
    }

    static void d(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
        if (imageView.getDrawable() instanceof Animatable) {
            ((Animatable) imageView.getDrawable()).start();
        }
    }

    public void draw(Canvas canvas) {
        if (!this.f32357f) {
            super.draw(canvas);
        } else {
            float uptimeMillis = ((float) (SystemClock.uptimeMillis() - this.f32356e)) / 200.0f;
            if (uptimeMillis >= 1.0f) {
                this.f32357f = false;
                this.f32355d = null;
                super.draw(canvas);
            } else {
                Drawable drawable = this.f32355d;
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                super.setAlpha((int) (((float) this.f32358g) * uptimeMillis));
                super.draw(canvas);
                super.setAlpha(this.f32358g);
            }
        }
        if (this.f32352a) {
            a(canvas);
        }
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f32355d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        super.onBoundsChange(rect);
    }

    public void setAlpha(int i10) {
        this.f32358g = i10;
        Drawable drawable = this.f32355d;
        if (drawable != null) {
            drawable.setAlpha(i10);
        }
        super.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f32355d;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        }
        super.setColorFilter(colorFilter);
    }
}
