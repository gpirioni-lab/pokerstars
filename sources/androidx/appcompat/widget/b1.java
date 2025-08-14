package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.StaticLayout$Builder;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.n0;
import c0.j;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

class b1 {

    /* renamed from: l  reason: collision with root package name */
    private static final RectF f1208l = new RectF();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: m  reason: collision with root package name */
    private static ConcurrentHashMap<String, Method> f1209m = new ConcurrentHashMap<>();
    @SuppressLint({"BanConcurrentHashMap"})

    /* renamed from: n  reason: collision with root package name */
    private static ConcurrentHashMap<String, Field> f1210n = new ConcurrentHashMap<>();

    /* renamed from: a  reason: collision with root package name */
    private int f1211a = 0;

    /* renamed from: b  reason: collision with root package name */
    private boolean f1212b = false;

    /* renamed from: c  reason: collision with root package name */
    private float f1213c = -1.0f;

    /* renamed from: d  reason: collision with root package name */
    private float f1214d = -1.0f;

    /* renamed from: e  reason: collision with root package name */
    private float f1215e = -1.0f;

    /* renamed from: f  reason: collision with root package name */
    private int[] f1216f = new int[0];

    /* renamed from: g  reason: collision with root package name */
    private boolean f1217g = false;

    /* renamed from: h  reason: collision with root package name */
    private TextPaint f1218h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    private final TextView f1219i;

    /* renamed from: j  reason: collision with root package name */
    private final Context f1220j;

    /* renamed from: k  reason: collision with root package name */
    private final f f1221k;

    @RequiresApi
    private static final class a {
        @NonNull
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, @NonNull TextView textView, @NonNull TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i10, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        static int b(@NonNull TextView textView) {
            return textView.getMaxLines();
        }
    }

    @RequiresApi
    private static final class b {
        static boolean a(@NonNull View view) {
            return view.isInLayout();
        }
    }

    @RequiresApi
    private static final class c {
        @NonNull
        static StaticLayout a(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, int i11, @NonNull TextView textView, @NonNull TextPaint textPaint, @NonNull f fVar) {
            StaticLayout$Builder obtain = StaticLayout$Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout$Builder hyphenationFrequency = obtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = Integer.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                fVar.a(obtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return obtain.build();
        }
    }

    @RequiresApi
    private static class d extends f {
        d() {
        }

        /* access modifiers changed from: package-private */
        public void a(StaticLayout$Builder staticLayout$Builder, TextView textView) {
            staticLayout$Builder.setTextDirection((TextDirectionHeuristic) b1.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    @RequiresApi
    private static class e extends d {
        e() {
        }

        /* access modifiers changed from: package-private */
        public void a(StaticLayout$Builder staticLayout$Builder, TextView textView) {
            staticLayout$Builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        /* access modifiers changed from: package-private */
        public boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    private static class f {
        f() {
        }

        /* access modifiers changed from: package-private */
        public void a(StaticLayout$Builder staticLayout$Builder, TextView textView) {
        }

        /* access modifiers changed from: package-private */
        public boolean b(TextView textView) {
            return ((Boolean) b1.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    b1(@NonNull TextView textView) {
        this.f1219i = textView;
        this.f1220j = textView.getContext();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            this.f1221k = new e();
        } else if (i10 >= 23) {
            this.f1221k = new d();
        } else {
            this.f1221k = new f();
        }
    }

    private int[] b(int[] iArr) {
        if (r0 == 0) {
            return iArr;
        }
        Arrays.sort(iArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArr) {
            if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        if (r0 == arrayList.size()) {
            return iArr;
        }
        int size = arrayList.size();
        int[] iArr2 = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
        }
        return iArr2;
    }

    private void c() {
        this.f1211a = 0;
        this.f1214d = -1.0f;
        this.f1215e = -1.0f;
        this.f1213c = -1.0f;
        this.f1216f = new int[0];
        this.f1212b = false;
    }

    private int e(RectF rectF) {
        int length = this.f1216f.length;
        if (length != 0) {
            int i10 = length - 1;
            int i11 = 1;
            int i12 = 0;
            while (i11 <= i10) {
                int i13 = (i11 + i10) / 2;
                if (x(this.f1216f[i13], rectF)) {
                    int i14 = i13 + 1;
                    i12 = i11;
                    i11 = i14;
                } else {
                    i12 = i13 - 1;
                    i10 = i12;
                }
            }
            return this.f1216f[i12];
        }
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    @Nullable
    private static Method k(@NonNull String str) {
        try {
            Method method = f1209m.get(str);
            if (method == null && (method = TextView.class.getDeclaredMethod(str, new Class[0])) != null) {
                method.setAccessible(true);
                f1209m.put(str, method);
            }
            return method;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    static <T> T m(@NonNull Object obj, @NonNull String str, @NonNull T t10) {
        try {
            return k(str).invoke(obj, new Object[0]);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return t10;
        }
    }

    private void s(float f10) {
        if (f10 != this.f1219i.getPaint().getTextSize()) {
            this.f1219i.getPaint().setTextSize(f10);
            boolean a10 = b.a(this.f1219i);
            if (this.f1219i.getLayout() != null) {
                this.f1212b = false;
                try {
                    Method k10 = k("nullLayouts");
                    if (k10 != null) {
                        k10.invoke(this.f1219i, new Object[0]);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (!a10) {
                    this.f1219i.requestLayout();
                } else {
                    this.f1219i.forceLayout();
                }
                this.f1219i.invalidate();
            }
        }
    }

    private boolean u() {
        if (!y() || this.f1211a != 1) {
            this.f1212b = false;
        } else {
            if (!this.f1217g || this.f1216f.length == 0) {
                int floor = ((int) Math.floor((double) ((this.f1215e - this.f1214d) / this.f1213c))) + 1;
                int[] iArr = new int[floor];
                for (int i10 = 0; i10 < floor; i10++) {
                    iArr[i10] = Math.round(this.f1214d + (((float) i10) * this.f1213c));
                }
                this.f1216f = b(iArr);
            }
            this.f1212b = true;
        }
        return this.f1212b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f1216f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z10;
        int[] iArr = this.f1216f;
        int length = iArr.length;
        if (length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f1217g = z10;
        if (z10) {
            this.f1211a = 1;
            this.f1214d = (float) iArr[0];
            this.f1215e = (float) iArr[length - 1];
            this.f1213c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f1219i.getText();
        TransformationMethod transformationMethod = this.f1219i.getTransformationMethod();
        if (!(transformationMethod == null || (transformation = transformationMethod.getTransformation(text, this.f1219i)) == null)) {
            text = transformation;
        }
        int b10 = a.b(this.f1219i);
        l(i10);
        StaticLayout d10 = d(text, (Layout.Alignment) m(this.f1219i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), b10);
        if ((b10 == -1 || (d10.getLineCount() <= b10 && d10.getLineEnd(d10.getLineCount() - 1) == text.length())) && ((float) d10.getHeight()) <= rectF.bottom) {
            return true;
        }
        return false;
    }

    private boolean y() {
        return !(this.f1219i instanceof k);
    }

    private void z(float f10, float f11, float f12) throws IllegalArgumentException {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        } else if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        } else if (f12 > 0.0f) {
            this.f1211a = 1;
            this.f1214d = f10;
            this.f1215e = f11;
            this.f1213c = f12;
            this.f1217g = false;
        } else {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
    }

    /* access modifiers changed from: package-private */
    public void a() {
        int i10;
        if (n()) {
            if (this.f1212b) {
                if (this.f1219i.getMeasuredHeight() > 0 && this.f1219i.getMeasuredWidth() > 0) {
                    if (this.f1221k.b(this.f1219i)) {
                        i10 = 1048576;
                    } else {
                        i10 = (this.f1219i.getMeasuredWidth() - this.f1219i.getTotalPaddingLeft()) - this.f1219i.getTotalPaddingRight();
                    }
                    int height = (this.f1219i.getHeight() - this.f1219i.getCompoundPaddingBottom()) - this.f1219i.getCompoundPaddingTop();
                    if (i10 > 0 && height > 0) {
                        RectF rectF = f1208l;
                        synchronized (rectF) {
                            rectF.setEmpty();
                            rectF.right = (float) i10;
                            rectF.bottom = (float) height;
                            float e10 = (float) e(rectF);
                            if (e10 != this.f1219i.getTextSize()) {
                                t(0, e10);
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            this.f1212b = true;
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    @NonNull
    public StaticLayout d(@NonNull CharSequence charSequence, @NonNull Layout.Alignment alignment, int i10, int i11) {
        if (Build.VERSION.SDK_INT < 23) {
            return a.a(charSequence, alignment, i10, this.f1219i, this.f1218h);
        }
        return c.a(charSequence, alignment, i10, i11, this.f1219i, this.f1218h, this.f1221k);
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return Math.round(this.f1215e);
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return Math.round(this.f1214d);
    }

    /* access modifiers changed from: package-private */
    public int h() {
        return Math.round(this.f1213c);
    }

    /* access modifiers changed from: package-private */
    public int[] i() {
        return this.f1216f;
    }

    /* access modifiers changed from: package-private */
    public int j() {
        return this.f1211a;
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void l(int i10) {
        TextPaint textPaint = this.f1218h;
        if (textPaint == null) {
            this.f1218h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f1218h.set(this.f1219i.getPaint());
        this.f1218h.setTextSize((float) i10);
    }

    /* access modifiers changed from: package-private */
    public boolean n() {
        return y() && this.f1211a != 0;
    }

    /* access modifiers changed from: package-private */
    public void o(@Nullable AttributeSet attributeSet, int i10) {
        float f10;
        float f11;
        float f12;
        int resourceId;
        Context context = this.f1220j;
        int[] iArr = j.f8384g0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        TextView textView = this.f1219i;
        n0.t0(textView, textView.getContext(), iArr, attributeSet, obtainStyledAttributes, i10, 0);
        int i11 = j.f8409l0;
        if (obtainStyledAttributes.hasValue(i11)) {
            this.f1211a = obtainStyledAttributes.getInt(i11, 0);
        }
        int i12 = j.f8404k0;
        if (obtainStyledAttributes.hasValue(i12)) {
            f10 = obtainStyledAttributes.getDimension(i12, -1.0f);
        } else {
            f10 = -1.0f;
        }
        int i13 = j.f8394i0;
        if (obtainStyledAttributes.hasValue(i13)) {
            f11 = obtainStyledAttributes.getDimension(i13, -1.0f);
        } else {
            f11 = -1.0f;
        }
        int i14 = j.f8389h0;
        if (obtainStyledAttributes.hasValue(i14)) {
            f12 = obtainStyledAttributes.getDimension(i14, -1.0f);
        } else {
            f12 = -1.0f;
        }
        int i15 = j.f8399j0;
        if (obtainStyledAttributes.hasValue(i15) && (resourceId = obtainStyledAttributes.getResourceId(i15, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(obtainTypedArray);
            obtainTypedArray.recycle();
        }
        obtainStyledAttributes.recycle();
        if (!y()) {
            this.f1211a = 0;
        } else if (this.f1211a == 1) {
            if (!this.f1217g) {
                DisplayMetrics displayMetrics = this.f1220j.getResources().getDisplayMetrics();
                if (f11 == -1.0f) {
                    f11 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (f12 == -1.0f) {
                    f12 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (f10 == -1.0f) {
                    f10 = 1.0f;
                }
                z(f11, f12, f10);
            }
            u();
        }
    }

    /* access modifiers changed from: package-private */
    public void p(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (y()) {
            DisplayMetrics displayMetrics = this.f1220j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i13, (float) i10, displayMetrics), TypedValue.applyDimension(i13, (float) i11, displayMetrics), TypedValue.applyDimension(i13, (float) i12, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void q(@NonNull int[] iArr, int i10) throws IllegalArgumentException {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArr2 = new int[length];
                if (i10 == 0) {
                    iArr2 = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f1220j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArr2[i11] = Math.round(TypedValue.applyDimension(i10, (float) iArr[i11], displayMetrics));
                    }
                }
                this.f1216f = b(iArr2);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f1217g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void r(int i10) {
        if (!y()) {
            return;
        }
        if (i10 == 0) {
            c();
        } else if (i10 == 1) {
            DisplayMetrics displayMetrics = this.f1220j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        } else {
            throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
        }
    }

    /* access modifiers changed from: package-private */
    public void t(int i10, float f10) {
        Resources resources;
        Context context = this.f1220j;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        s(TypedValue.applyDimension(i10, f10, resources.getDisplayMetrics()));
    }
}
