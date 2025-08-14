package ej;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import cj.c;

public class f extends MetricAffectingSpan implements LeadingMarginSpan {

    /* renamed from: a  reason: collision with root package name */
    private final c f38372a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f38373b = h.b();

    /* renamed from: c  reason: collision with root package name */
    private final Paint f38374c = h.a();

    /* renamed from: d  reason: collision with root package name */
    private final int f38375d;

    public f(@NonNull c cVar, int i10) {
        this.f38372a = cVar;
        this.f38375d = i10;
    }

    private void a(TextPaint textPaint) {
        this.f38372a.e(textPaint, this.f38375d);
    }

    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int i17;
        int i18 = this.f38375d;
        if ((i18 == 1 || i18 == 2) && qj.c.a(i16, charSequence, this)) {
            this.f38374c.set(paint);
            this.f38372a.d(this.f38374c);
            float strokeWidth = this.f38374c.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i19 = (int) ((((float) i14) - strokeWidth) + 0.5f);
                if (i11 > 0) {
                    i17 = canvas.getWidth();
                } else {
                    i17 = i10;
                    i10 -= canvas.getWidth();
                }
                this.f38373b.set(i10, i19, i17, i14);
                canvas.drawRect(this.f38373b, this.f38374c);
            }
        }
    }

    public int getLeadingMargin(boolean z10) {
        return 0;
    }

    public void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    public void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
