package ej;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import cj.c;

public class a implements LeadingMarginSpan {

    /* renamed from: a  reason: collision with root package name */
    private final c f38359a;

    /* renamed from: b  reason: collision with root package name */
    private final Rect f38360b = h.b();

    /* renamed from: c  reason: collision with root package name */
    private final Paint f38361c = h.a();

    public a(@NonNull c cVar) {
        this.f38359a = cVar;
    }

    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int k10 = this.f38359a.k();
        this.f38361c.set(paint);
        this.f38359a.a(this.f38361c);
        int i17 = i11 * k10;
        int i18 = i10 + i17;
        int i19 = i17 + i18;
        this.f38360b.set(Math.min(i18, i19), i12, Math.max(i18, i19), i14);
        canvas.drawRect(this.f38360b, this.f38361c);
    }

    public int getLeadingMargin(boolean z10) {
        return this.f38359a.j();
    }
}
