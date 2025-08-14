package ej;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import cj.c;

public class d extends MetricAffectingSpan {

    /* renamed from: a  reason: collision with root package name */
    private final c f38371a;

    public d(@NonNull c cVar) {
        this.f38371a = cVar;
    }

    private void a(TextPaint textPaint) {
        this.f38371a.c(textPaint);
    }

    public void updateDrawState(TextPaint textPaint) {
        a(textPaint);
        textPaint.bgColor = this.f38371a.m(textPaint);
    }

    public void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
