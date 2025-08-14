package g2;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

@RequiresApi
public abstract class d extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private final Paint.FontMetricsInt f11473a = new Paint.FontMetricsInt();

    /* renamed from: b  reason: collision with root package name */
    private final b f11474b;

    /* renamed from: c  reason: collision with root package name */
    private short f11475c = -1;

    /* renamed from: d  reason: collision with root package name */
    private short f11476d = -1;

    /* renamed from: e  reason: collision with root package name */
    private float f11477e = 1.0f;

    d(@NonNull b bVar) {
        i.h(bVar, "metadata cannot be null");
        this.f11474b = bVar;
    }

    /* access modifiers changed from: package-private */
    public final b a() {
        return this.f11474b;
    }

    /* access modifiers changed from: package-private */
    public final int b() {
        return this.f11475c;
    }

    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f11473a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f11473a;
        this.f11477e = (((float) Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent)) * 1.0f) / ((float) this.f11474b.e());
        this.f11476d = (short) ((int) (((float) this.f11474b.e()) * this.f11477e));
        short i12 = (short) ((int) (((float) this.f11474b.i()) * this.f11477e));
        this.f11475c = i12;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f11473a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i12;
    }
}
