package ze;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class r0 extends Drawable {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final a f40885g = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CharSequence f40886a;

    /* renamed from: b  reason: collision with root package name */
    private final float f40887b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Paint f40888c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Paint f40889d;

    /* renamed from: e  reason: collision with root package name */
    private final int f40890e;

    /* renamed from: f  reason: collision with root package name */
    private final int f40891f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(Resources resources, CharSequence charSequence, float f10, int i10, int i11, float f11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(resources, charSequence, (i12 & 4) != 0 ? 7.5f : f10, (i12 & 8) != 0 ? -16777216 : i10, (i12 & 16) != 0 ? -1 : i11, (i12 & 32) != 0 ? 10.0f : f11);
    }

    private final void a(Canvas canvas) {
        RectF rectF = new RectF();
        rectF.set(-10.0f, 0.0f, ((float) this.f40890e) + 10.0f, (float) this.f40891f);
        float f10 = this.f40887b;
        canvas.drawRoundRect(rectF, f10, f10, this.f40889d);
    }

    private final void b(Canvas canvas) {
        CharSequence charSequence = this.f40886a;
        canvas.drawText(charSequence, 0, charSequence.length(), (float) getBounds().centerX(), (float) (((double) ((float) getBounds().centerY())) * 1.5d), this.f40888c);
    }

    public void draw(@NotNull Canvas canvas) {
        a(canvas);
        b(canvas);
    }

    public int getIntrinsicHeight() {
        return this.f40891f;
    }

    public int getIntrinsicWidth() {
        return this.f40890e;
    }

    public int getOpacity() {
        return this.f40888c.getAlpha();
    }

    public void setAlpha(int i10) {
        this.f40888c.setAlpha(i10);
        this.f40889d.setAlpha(i10);
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.f40888c.setColorFilter(colorFilter);
    }

    public r0(@NotNull Resources resources, @NotNull CharSequence charSequence, float f10, int i10, int i11, float f11) {
        this.f40886a = charSequence;
        this.f40887b = f11;
        Paint paint = new Paint(1);
        this.f40888c = paint;
        Paint paint2 = new Paint(1);
        this.f40889d = paint2;
        paint.setColor(i10);
        paint.setTextAlign(Paint.Align.CENTER);
        paint.setTextSize(TypedValue.applyDimension(2, f10, resources.getDisplayMetrics()));
        paint2.setColor(i11);
        this.f40890e = (int) (((double) paint.measureText(charSequence, 0, charSequence.length())) + 0.5d);
        this.f40891f = paint.getFontMetricsInt((Paint.FontMetricsInt) null) + 10;
    }
}
