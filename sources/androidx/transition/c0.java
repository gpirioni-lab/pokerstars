package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.n0;

class c0 {

    /* renamed from: a  reason: collision with root package name */
    private static final o0 f6941a;

    /* renamed from: b  reason: collision with root package name */
    static final Property<View, Float> f6942b = new a(Float.class, "translationAlpha");

    /* renamed from: c  reason: collision with root package name */
    static final Property<View, Rect> f6943c = new b(Rect.class, "clipBounds");

    static class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(c0.c(view));
        }

        /* renamed from: b */
        public void set(View view, Float f10) {
            c0.g(view, f10.floatValue());
        }
    }

    static class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Rect get(View view) {
            return n0.x(view);
        }

        /* renamed from: b */
        public void set(View view, Rect rect) {
            n0.C0(view, rect);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f6941a = new n0();
        } else if (i10 >= 23) {
            f6941a = new m0();
        } else if (i10 >= 22) {
            f6941a = new k0();
        } else {
            f6941a = new i0();
        }
    }

    static void a(@NonNull View view) {
        f6941a.a(view);
    }

    static b0 b(@NonNull View view) {
        return new a0(view);
    }

    static float c(@NonNull View view) {
        return f6941a.c(view);
    }

    static r0 d(@NonNull View view) {
        return new q0(view);
    }

    static void e(@NonNull View view) {
        f6941a.d(view);
    }

    static void f(@NonNull View view, int i10, int i11, int i12, int i13) {
        f6941a.e(view, i10, i11, i12, i13);
    }

    static void g(@NonNull View view, float f10) {
        f6941a.f(view, f10);
    }

    static void h(@NonNull View view, int i10) {
        f6941a.g(view, i10);
    }

    static void i(@NonNull View view, @NonNull Matrix matrix) {
        f6941a.h(view, matrix);
    }

    static void j(@NonNull View view, @NonNull Matrix matrix) {
        f6941a.i(view, matrix);
    }
}
