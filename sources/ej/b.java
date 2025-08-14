package ej;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import cj.c;

public class b implements LeadingMarginSpan {

    /* renamed from: f  reason: collision with root package name */
    private static final boolean f38362f;

    /* renamed from: a  reason: collision with root package name */
    private c f38363a;

    /* renamed from: b  reason: collision with root package name */
    private final Paint f38364b = h.a();

    /* renamed from: c  reason: collision with root package name */
    private final RectF f38365c = h.c();

    /* renamed from: d  reason: collision with root package name */
    private final Rect f38366d = h.b();

    /* renamed from: e  reason: collision with root package name */
    private final int f38367e;

    static {
        boolean z10;
        int i10 = Build.VERSION.SDK_INT;
        if (24 == i10 || 25 == i10) {
            z10 = true;
        } else {
            z10 = false;
        }
        f38362f = z10;
    }

    public b(@NonNull c cVar, int i10) {
        this.f38363a = cVar;
        this.f38367e = i10;
    }

    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int i17;
        int i18;
        Paint.Style style;
        int i19;
        if (z10 && qj.c.b(i15, charSequence, this)) {
            this.f38364b.set(paint);
            this.f38363a.g(this.f38364b);
            int save = canvas.save();
            try {
                int j10 = this.f38363a.j();
                int l10 = this.f38363a.l((int) ((this.f38364b.descent() - this.f38364b.ascent()) + 0.5f));
                int i20 = (j10 - l10) / 2;
                if (f38362f) {
                    if (i11 < 0) {
                        i19 = i10 - (layout.getWidth() - (j10 * this.f38367e));
                    } else {
                        i19 = (j10 * this.f38367e) - i10;
                    }
                    int i21 = i10 + (i20 * i11);
                    int i22 = (i11 * l10) + i21;
                    int i23 = i11 * i19;
                    i17 = Math.min(i21, i22) + i23;
                    i18 = Math.max(i21, i22) + i23;
                } else {
                    if (i11 <= 0) {
                        i10 -= j10;
                    }
                    i17 = i10 + i20;
                    i18 = i17 + l10;
                }
                int descent = (i13 + ((int) (((this.f38364b.descent() + this.f38364b.ascent()) / 2.0f) + 0.5f))) - (l10 / 2);
                int i24 = l10 + descent;
                int i25 = this.f38367e;
                if (i25 != 0) {
                    if (i25 != 1) {
                        this.f38366d.set(i17, descent, i18, i24);
                        this.f38364b.setStyle(Paint.Style.FILL);
                        canvas.drawRect(this.f38366d, this.f38364b);
                    }
                }
                this.f38365c.set((float) i17, (float) descent, (float) i18, (float) i24);
                if (this.f38367e == 0) {
                    style = Paint.Style.FILL;
                } else {
                    style = Paint.Style.STROKE;
                }
                this.f38364b.setStyle(style);
                canvas.drawOval(this.f38365c, this.f38364b);
            } finally {
                canvas.restoreToCount(save);
            }
        }
    }

    public int getLeadingMargin(boolean z10) {
        return this.f38363a.j();
    }
}
