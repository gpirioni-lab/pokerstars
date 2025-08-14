package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.d;
import c0.j;

public class d2 {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f1267a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    static final int[] f1268b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    static final int[] f1269c = {16842908};

    /* renamed from: d  reason: collision with root package name */
    static final int[] f1270d = {16843518};

    /* renamed from: e  reason: collision with root package name */
    static final int[] f1271e = {16842919};

    /* renamed from: f  reason: collision with root package name */
    static final int[] f1272f = {16842912};

    /* renamed from: g  reason: collision with root package name */
    static final int[] f1273g = {16842913};

    /* renamed from: h  reason: collision with root package name */
    static final int[] f1274h = {-16842919, -16842908};

    /* renamed from: i  reason: collision with root package name */
    static final int[] f1275i = new int[0];

    /* renamed from: j  reason: collision with root package name */
    private static final int[] f1276j = new int[1];

    public static void a(@NonNull View view, @NonNull Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(j.f8474y0);
        try {
            if (!obtainStyledAttributes.hasValue(j.D0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int b(@NonNull Context context, int i10) {
        ColorStateList e10 = e(context, i10);
        if (e10 != null && e10.isStateful()) {
            return e10.getColorForState(f1268b, e10.getDefaultColor());
        }
        TypedValue f10 = f();
        context.getTheme().resolveAttribute(16842803, f10, true);
        return d(context, i10, f10.getFloat());
    }

    public static int c(@NonNull Context context, int i10) {
        int[] iArr = f1276j;
        iArr[0] = i10;
        i2 u10 = i2.u(context, (AttributeSet) null, iArr);
        try {
            return u10.b(0, 0);
        } finally {
            u10.w();
        }
    }

    static int d(@NonNull Context context, int i10, float f10) {
        int c10 = c(context, i10);
        return d.k(c10, Math.round(((float) Color.alpha(c10)) * f10));
    }

    @Nullable
    public static ColorStateList e(@NonNull Context context, int i10) {
        int[] iArr = f1276j;
        iArr[0] = i10;
        i2 u10 = i2.u(context, (AttributeSet) null, iArr);
        try {
            return u10.c(0);
        } finally {
            u10.w();
        }
    }

    private static TypedValue f() {
        ThreadLocal<TypedValue> threadLocal = f1267a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
