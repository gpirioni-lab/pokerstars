package androidx.emoji.widget;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final b f5334a;

    @RequiresApi
    private static class a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f5335a;

        /* renamed from: b  reason: collision with root package name */
        private final d f5336b;

        a(TextView textView) {
            this.f5335a = textView;
            this.f5336b = new d(textView);
        }

        /* access modifiers changed from: package-private */
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter instanceof d) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length + 1)];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, r0);
            inputFilterArr2[r0] = this.f5336b;
            return inputFilterArr2;
        }

        /* access modifiers changed from: package-private */
        public void b(boolean z10) {
            if (z10) {
                c();
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            TransformationMethod transformationMethod = this.f5335a.getTransformationMethod();
            if (transformationMethod != null && !(transformationMethod instanceof PasswordTransformationMethod)) {
                this.f5335a.setTransformationMethod(d(transformationMethod));
            }
        }

        /* access modifiers changed from: package-private */
        public TransformationMethod d(TransformationMethod transformationMethod) {
            if (transformationMethod instanceof h) {
                return transformationMethod;
            }
            return new h(transformationMethod);
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void b(boolean z10) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void c() {
            throw null;
        }
    }

    public f(@NonNull TextView textView) {
        i.h(textView, "textView cannot be null");
        this.f5334a = new a(textView);
    }

    @NonNull
    public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f5334a.a(inputFilterArr);
    }

    public void b(boolean z10) {
        this.f5334a.b(z10);
    }

    public void c() {
        this.f5334a.c();
    }
}
