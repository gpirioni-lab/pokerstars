package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.j;
import i2.f;

class m {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TextView f1361a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final f f1362b;

    m(@NonNull TextView textView) {
        this.f1361a = textView;
        this.f1362b = new f(textView, false);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f1362b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f1362b.b();
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public void c(@Nullable AttributeSet attributeSet, int i10) {
        TypedArray obtainStyledAttributes = this.f1361a.getContext().obtainStyledAttributes(attributeSet, j.f8384g0, i10, 0);
        try {
            int i11 = j.f8454u0;
            boolean z10 = true;
            if (obtainStyledAttributes.hasValue(i11)) {
                z10 = obtainStyledAttributes.getBoolean(i11, true);
            }
            obtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* access modifiers changed from: package-private */
    public void d(boolean z10) {
        this.f1362b.c(z10);
    }

    /* access modifiers changed from: package-private */
    public void e(boolean z10) {
        this.f1362b.d(z10);
    }

    @Nullable
    public TransformationMethod f(@Nullable TransformationMethod transformationMethod) {
        return this.f1362b.e(transformationMethod);
    }
}
