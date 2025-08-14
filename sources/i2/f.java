package i2;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;
import androidx.emoji2.text.e;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    private final b f11667a;

    @RequiresApi
    private static class a extends b {

        /* renamed from: a  reason: collision with root package name */
        private final TextView f11668a;

        /* renamed from: b  reason: collision with root package name */
        private final d f11669b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f11670c = true;

        a(TextView textView) {
            this.f11668a = textView;
            this.f11669b = new d(textView);
        }

        @NonNull
        private InputFilter[] f(@NonNull InputFilter[] inputFilterArr) {
            for (d dVar : inputFilterArr) {
                if (dVar == this.f11669b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length + 1)];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, r0);
            inputFilterArr2[r0] = this.f11669b;
            return inputFilterArr2;
        }

        private SparseArray<InputFilter> g(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> sparseArray = new SparseArray<>(1);
            for (int i10 = 0; i10 < inputFilterArr.length; i10++) {
                InputFilter inputFilter = inputFilterArr[i10];
                if (inputFilter instanceof d) {
                    sparseArray.put(i10, inputFilter);
                }
            }
            return sparseArray;
        }

        @NonNull
        private InputFilter[] h(@NonNull InputFilter[] inputFilterArr) {
            SparseArray<InputFilter> g10 = g(inputFilterArr);
            if (g10.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[(inputFilterArr.length - g10.size())];
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (g10.indexOfKey(i11) < 0) {
                    inputFilterArr2[i10] = inputFilterArr[i11];
                    i10++;
                }
            }
            return inputFilterArr2;
        }

        @Nullable
        private TransformationMethod j(@Nullable TransformationMethod transformationMethod) {
            if (transformationMethod instanceof h) {
                return ((h) transformationMethod).a();
            }
            return transformationMethod;
        }

        private void k() {
            this.f11668a.setFilters(a(this.f11668a.getFilters()));
        }

        @NonNull
        private TransformationMethod m(@Nullable TransformationMethod transformationMethod) {
            if (!(transformationMethod instanceof h) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                return new h(transformationMethod);
            }
            return transformationMethod;
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            if (!this.f11670c) {
                return h(inputFilterArr);
            }
            return f(inputFilterArr);
        }

        public boolean b() {
            return this.f11670c;
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
            if (z10) {
                l();
            }
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            this.f11670c = z10;
            l();
            k();
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            if (this.f11670c) {
                return m(transformationMethod);
            }
            return j(transformationMethod);
        }

        /* access modifiers changed from: package-private */
        public void i(boolean z10) {
            this.f11670c = z10;
        }

        /* access modifiers changed from: package-private */
        public void l() {
            this.f11668a.setTransformationMethod(e(this.f11668a.getTransformationMethod()));
        }
    }

    static class b {
        b() {
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            throw null;
        }

        public boolean b() {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            throw null;
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            throw null;
        }
    }

    @RequiresApi
    private static class c extends b {

        /* renamed from: a  reason: collision with root package name */
        private final a f11671a;

        c(TextView textView) {
            this.f11671a = new a(textView);
        }

        private boolean f() {
            return !e.h();
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
            if (f()) {
                return inputFilterArr;
            }
            return this.f11671a.a(inputFilterArr);
        }

        public boolean b() {
            return this.f11671a.b();
        }

        /* access modifiers changed from: package-private */
        public void c(boolean z10) {
            if (!f()) {
                this.f11671a.c(z10);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(boolean z10) {
            if (f()) {
                this.f11671a.i(z10);
            } else {
                this.f11671a.d(z10);
            }
        }

        /* access modifiers changed from: package-private */
        @Nullable
        public TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
            if (f()) {
                return transformationMethod;
            }
            return this.f11671a.e(transformationMethod);
        }
    }

    public f(@NonNull TextView textView, boolean z10) {
        i.h(textView, "textView cannot be null");
        if (!z10) {
            this.f11667a = new c(textView);
        } else {
            this.f11667a = new a(textView);
        }
    }

    @NonNull
    public InputFilter[] a(@NonNull InputFilter[] inputFilterArr) {
        return this.f11667a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f11667a.b();
    }

    public void c(boolean z10) {
        this.f11667a.c(z10);
    }

    public void d(boolean z10) {
        this.f11667a.d(z10);
    }

    @Nullable
    public TransformationMethod e(@Nullable TransformationMethod transformationMethod) {
        return this.f11667a.e(transformationMethod);
    }
}
