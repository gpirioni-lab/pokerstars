package ej;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import cj.c;

public class i implements LeadingMarginSpan {

    /* renamed from: a  reason: collision with root package name */
    private final c f38382a;

    /* renamed from: b  reason: collision with root package name */
    private final String f38383b;

    /* renamed from: c  reason: collision with root package name */
    private final Paint f38384c = h.a();

    /* renamed from: d  reason: collision with root package name */
    private int f38385d;

    public i(@NonNull c cVar, @NonNull String str) {
        this.f38382a = cVar;
        this.f38383b = str;
    }

    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int i17;
        if (z10 && qj.c.b(i15, charSequence, this)) {
            this.f38384c.set(paint);
            this.f38382a.g(this.f38384c);
            int measureText = (int) (this.f38384c.measureText(this.f38383b) + 0.5f);
            int j10 = this.f38382a.j();
            if (measureText > j10) {
                this.f38385d = measureText;
                j10 = measureText;
            } else {
                this.f38385d = 0;
            }
            if (i11 > 0) {
                i17 = (i10 + (j10 * i11)) - measureText;
            } else {
                i17 = i10 + (i11 * j10) + (j10 - measureText);
            }
            canvas.drawText(this.f38383b, (float) i17, (float) i13, this.f38384c);
        }
    }

    public int getLeadingMargin(boolean z10) {
        return Math.max(this.f38385d, this.f38382a.j());
    }
}
