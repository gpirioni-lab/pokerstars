package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import androidx.core.content.res.h;
import d0.a;

public class i2 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1311a;

    /* renamed from: b  reason: collision with root package name */
    private final TypedArray f1312b;

    /* renamed from: c  reason: collision with root package name */
    private TypedValue f1313c;

    private i2(Context context, TypedArray typedArray) {
        this.f1311a = context;
        this.f1312b = typedArray;
    }

    public static i2 t(Context context, int i10, int[] iArr) {
        return new i2(context, context.obtainStyledAttributes(i10, iArr));
    }

    public static i2 u(Context context, AttributeSet attributeSet, int[] iArr) {
        return new i2(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static i2 v(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new i2(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public boolean a(int i10, boolean z10) {
        return this.f1312b.getBoolean(i10, z10);
    }

    public int b(int i10, int i11) {
        return this.f1312b.getColor(i10, i11);
    }

    public ColorStateList c(int i10) {
        int resourceId;
        ColorStateList a10;
        if (!this.f1312b.hasValue(i10) || (resourceId = this.f1312b.getResourceId(i10, 0)) == 0 || (a10 = a.a(this.f1311a, resourceId)) == null) {
            return this.f1312b.getColorStateList(i10);
        }
        return a10;
    }

    public float d(int i10, float f10) {
        return this.f1312b.getDimension(i10, f10);
    }

    public int e(int i10, int i11) {
        return this.f1312b.getDimensionPixelOffset(i10, i11);
    }

    public int f(int i10, int i11) {
        return this.f1312b.getDimensionPixelSize(i10, i11);
    }

    public Drawable g(int i10) {
        int resourceId;
        if (!this.f1312b.hasValue(i10) || (resourceId = this.f1312b.getResourceId(i10, 0)) == 0) {
            return this.f1312b.getDrawable(i10);
        }
        return a.b(this.f1311a, resourceId);
    }

    public Drawable h(int i10) {
        int resourceId;
        if (!this.f1312b.hasValue(i10) || (resourceId = this.f1312b.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return j.b().d(this.f1311a, resourceId, true);
    }

    public float i(int i10, float f10) {
        return this.f1312b.getFloat(i10, f10);
    }

    @Nullable
    public Typeface j(int i10, int i11, @Nullable h.e eVar) {
        int resourceId = this.f1312b.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f1313c == null) {
            this.f1313c = new TypedValue();
        }
        return h.i(this.f1311a, resourceId, this.f1313c, i11, eVar);
    }

    public int k(int i10, int i11) {
        return this.f1312b.getInt(i10, i11);
    }

    public int l(int i10, int i11) {
        return this.f1312b.getInteger(i10, i11);
    }

    public int m(int i10, int i11) {
        return this.f1312b.getLayoutDimension(i10, i11);
    }

    public int n(int i10, int i11) {
        return this.f1312b.getResourceId(i10, i11);
    }

    public String o(int i10) {
        return this.f1312b.getString(i10);
    }

    public CharSequence p(int i10) {
        return this.f1312b.getText(i10);
    }

    public CharSequence[] q(int i10) {
        return this.f1312b.getTextArray(i10);
    }

    public TypedArray r() {
        return this.f1312b;
    }

    public boolean s(int i10) {
        return this.f1312b.hasValue(i10);
    }

    public void w() {
        this.f1312b.recycle();
    }
}
