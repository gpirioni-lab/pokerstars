package ej;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import cj.c;

public class g extends URLSpan {

    /* renamed from: a  reason: collision with root package name */
    private final c f38376a;

    /* renamed from: b  reason: collision with root package name */
    private final String f38377b;

    /* renamed from: c  reason: collision with root package name */
    private final bj.c f38378c;

    public g(@NonNull c cVar, @NonNull String str, @NonNull bj.c cVar2) {
        super(str);
        this.f38376a = cVar;
        this.f38377b = str;
        this.f38378c = cVar2;
    }

    public void onClick(View view) {
        this.f38378c.a(view, this.f38377b);
    }

    public void updateDrawState(@NonNull TextPaint textPaint) {
        this.f38376a.f(textPaint);
    }
}
