package androidx.emoji2.text;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public abstract class i extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    private final Paint.FontMetricsInt f5422a = new Paint.FontMetricsInt();
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final g f5423b;

    /* renamed from: c  reason: collision with root package name */
    private short f5424c = -1;

    /* renamed from: d  reason: collision with root package name */
    private short f5425d = -1;

    /* renamed from: e  reason: collision with root package name */
    private float f5426e = 1.0f;

    i(@NonNull g gVar) {
        androidx.core.util.i.h(gVar, "metadata cannot be null");
        this.f5423b = gVar;
    }

    @NonNull
    public final g a() {
        return this.f5423b;
    }

    /* access modifiers changed from: package-private */
    public final int b() {
        return this.f5424c;
    }

    public int getSize(@NonNull Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f5422a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f5422a;
        this.f5426e = (((float) Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent)) * 1.0f) / ((float) this.f5423b.e());
        this.f5425d = (short) ((int) (((float) this.f5423b.e()) * this.f5426e));
        short i12 = (short) ((int) (((float) this.f5423b.i()) * this.f5426e));
        this.f5424c = i12;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f5422a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return i12;
    }
}
