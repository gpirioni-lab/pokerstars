package ej;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import cj.c;

public class k implements LeadingMarginSpan {

    /* renamed from: a  reason: collision with root package name */
    private final c f38386a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f38387b = h.b();

    /* renamed from: c  reason: collision with root package name */
    private final Paint f38388c = h.a();

    public k(@NonNull c cVar) {
        this.f38386a = cVar;
    }

    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int i17;
        int i18 = i12 + ((i14 - i12) / 2);
        this.f38388c.set(paint);
        this.f38386a.h(this.f38388c);
        int strokeWidth = (int) ((((float) ((int) (this.f38388c.getStrokeWidth() + 0.5f))) / 2.0f) + 0.5f);
        if (i11 > 0) {
            i17 = canvas.getWidth();
        } else {
            i17 = i10;
            i10 -= canvas.getWidth();
        }
        this.f38387b.set(i10, i18 - strokeWidth, i17, i18 + strokeWidth);
        canvas.drawRect(this.f38387b, this.f38388c);
    }

    public int getLeadingMargin(boolean z10) {
        return 0;
    }
}
