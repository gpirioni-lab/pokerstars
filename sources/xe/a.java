package xe;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.TypedValue;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class a extends Drawable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final RectF f28863a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f28864b;

    /* renamed from: c  reason: collision with root package name */
    private final float f28865c;

    /* renamed from: d  reason: collision with root package name */
    private final float f28866d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final TextPaint f28867e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Paint f28868f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f28869g;

    /* renamed from: h  reason: collision with root package name */
    private final float f28870h;

    /* renamed from: i  reason: collision with root package name */
    private final float f28871i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final RectF f28872j;

    /* renamed from: k  reason: collision with root package name */
    private final float f28873k;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Context context, String str, boolean z10, int i10, Typeface typeface, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, z10, i10, typeface, (i11 & 32) != 0 ? false : z11);
    }

    private final RectF a(float f10) {
        float f11 = ((float) 4) * f10;
        float f12 = f10 * 2.5f;
        return new RectF(f11, f12, f11, f12);
    }

    public final void b(int i10) {
        this.f28868f.setColor(i10);
    }

    public final void c(int i10) {
        Paint paint = new Paint(1);
        this.f28869g = paint;
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = this.f28869g;
        if (paint2 != null) {
            paint2.setColor(i10);
        }
        Paint paint3 = this.f28869g;
        if (paint3 != null) {
            paint3.setStrokeWidth(1.5f);
        }
    }

    public final void d(int i10) {
        this.f28867e.setColor(i10);
    }

    public void draw(@NotNull Canvas canvas) {
        RectF rectF = this.f28872j;
        float f10 = this.f28873k;
        canvas.drawRoundRect(rectF, f10, f10, this.f28868f);
        Paint paint = this.f28869g;
        if (paint != null) {
            RectF rectF2 = this.f28872j;
            float f11 = this.f28873k;
            canvas.drawRoundRect(rectF2, f11, f11, paint);
        }
        canvas.drawText(this.f28864b, this.f28865c, this.f28866d, this.f28867e);
    }

    public int getIntrinsicHeight() {
        return (int) this.f28871i;
    }

    public int getIntrinsicWidth() {
        return (int) this.f28870h;
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i10) {
        this.f28868f.setAlpha(i10);
        this.f28867e.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f28868f.setColorFilter(colorFilter);
        this.f28867e.setColorFilter(colorFilter);
    }

    public a(@NotNull Context context, @NotNull String str, boolean z10, int i10, @NotNull Typeface typeface, boolean z11) {
        str = z10 ? str.toUpperCase(Locale.ROOT) : str;
        this.f28864b = str;
        TextPaint textPaint = new TextPaint();
        this.f28867e = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(TypedValue.applyDimension(2, (float) i10, context.getResources().getDisplayMetrics()));
        d(-16777216);
        textPaint.setTypeface(typeface);
        textPaint.setTextAlign(Paint.Align.CENTER);
        Rect rect = new Rect();
        textPaint.getTextBounds(str, 0, str.length(), rect);
        float measureText = textPaint.measureText(str);
        int height = rect.height();
        this.f28868f = new Paint(1);
        b(-1);
        RectF a10 = a(TypedValue.applyDimension(1, 1.5f, context.getResources().getDisplayMetrics()));
        this.f28863a = a10;
        float f10 = measureText + a10.left + a10.right;
        this.f28870h = f10;
        float f11 = ((((float) height) + a10.top) + a10.bottom) - ((float) rect.bottom);
        this.f28871i = f11;
        this.f28872j = new RectF(z11 ? -f10 : 0.0f, 0.0f, f10, f11);
        float f12 = (float) 2;
        this.f28873k = f11 / f12;
        this.f28865c = f10 / f12;
        this.f28866d = f11 - a10.bottom;
    }
}
