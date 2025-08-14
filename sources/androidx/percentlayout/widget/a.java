package androidx.percentlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.h;
import androidx.core.view.n0;

@Deprecated
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ViewGroup f6081a;

    @Deprecated
    /* renamed from: androidx.percentlayout.widget.a$a  reason: collision with other inner class name */
    public static class C0089a {

        /* renamed from: a  reason: collision with root package name */
        public float f6082a = -1.0f;

        /* renamed from: b  reason: collision with root package name */
        public float f6083b = -1.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f6084c = -1.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f6085d = -1.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f6086e = -1.0f;

        /* renamed from: f  reason: collision with root package name */
        public float f6087f = -1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f6088g = -1.0f;

        /* renamed from: h  reason: collision with root package name */
        public float f6089h = -1.0f;

        /* renamed from: i  reason: collision with root package name */
        public float f6090i;

        /* renamed from: j  reason: collision with root package name */
        final c f6091j = new c(0, 0);

        public void a(ViewGroup.LayoutParams layoutParams, int i10, int i11) {
            boolean z10;
            c cVar = this.f6091j;
            int i12 = layoutParams.width;
            cVar.width = i12;
            int i13 = layoutParams.height;
            cVar.height = i13;
            boolean z11 = false;
            if ((cVar.f6093b || i12 == 0) && this.f6082a < 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((cVar.f6092a || i13 == 0) && this.f6083b < 0.0f) {
                z11 = true;
            }
            float f10 = this.f6082a;
            if (f10 >= 0.0f) {
                layoutParams.width = Math.round(((float) i10) * f10);
            }
            float f11 = this.f6083b;
            if (f11 >= 0.0f) {
                layoutParams.height = Math.round(((float) i11) * f11);
            }
            float f12 = this.f6090i;
            if (f12 >= 0.0f) {
                if (z10) {
                    layoutParams.width = Math.round(((float) layoutParams.height) * f12);
                    this.f6091j.f6093b = true;
                }
                if (z11) {
                    layoutParams.height = Math.round(((float) layoutParams.width) / this.f6090i);
                    this.f6091j.f6092a = true;
                }
            }
        }

        public void b(View view, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
            a(marginLayoutParams, i10, i11);
            c cVar = this.f6091j;
            cVar.leftMargin = marginLayoutParams.leftMargin;
            cVar.topMargin = marginLayoutParams.topMargin;
            cVar.rightMargin = marginLayoutParams.rightMargin;
            cVar.bottomMargin = marginLayoutParams.bottomMargin;
            h.e(cVar, h.b(marginLayoutParams));
            h.d(this.f6091j, h.a(marginLayoutParams));
            float f10 = this.f6084c;
            if (f10 >= 0.0f) {
                marginLayoutParams.leftMargin = Math.round(((float) i10) * f10);
            }
            float f11 = this.f6085d;
            if (f11 >= 0.0f) {
                marginLayoutParams.topMargin = Math.round(((float) i11) * f11);
            }
            float f12 = this.f6086e;
            if (f12 >= 0.0f) {
                marginLayoutParams.rightMargin = Math.round(((float) i10) * f12);
            }
            float f13 = this.f6087f;
            if (f13 >= 0.0f) {
                marginLayoutParams.bottomMargin = Math.round(((float) i11) * f13);
            }
            boolean z10 = false;
            float f14 = this.f6088g;
            boolean z11 = true;
            if (f14 >= 0.0f) {
                h.e(marginLayoutParams, Math.round(((float) i10) * f14));
                z10 = true;
            }
            float f15 = this.f6089h;
            if (f15 >= 0.0f) {
                h.d(marginLayoutParams, Math.round(((float) i10) * f15));
            } else {
                z11 = z10;
            }
            if (z11 && view != null) {
                h.c(marginLayoutParams, n0.F(view));
            }
        }

        public void c(ViewGroup.LayoutParams layoutParams) {
            c cVar = this.f6091j;
            if (!cVar.f6093b) {
                layoutParams.width = cVar.width;
            }
            if (!cVar.f6092a) {
                layoutParams.height = cVar.height;
            }
            cVar.f6093b = false;
            cVar.f6092a = false;
        }

        public void d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            c(marginLayoutParams);
            c cVar = this.f6091j;
            marginLayoutParams.leftMargin = cVar.leftMargin;
            marginLayoutParams.topMargin = cVar.topMargin;
            marginLayoutParams.rightMargin = cVar.rightMargin;
            marginLayoutParams.bottomMargin = cVar.bottomMargin;
            h.e(marginLayoutParams, h.b(cVar));
            h.d(marginLayoutParams, h.a(this.f6091j));
        }

        public String toString() {
            return String.format("PercentLayoutInformation width: %f height %f, margins (%f, %f,  %f, %f, %f, %f)", new Object[]{Float.valueOf(this.f6082a), Float.valueOf(this.f6083b), Float.valueOf(this.f6084c), Float.valueOf(this.f6085d), Float.valueOf(this.f6086e), Float.valueOf(this.f6087f), Float.valueOf(this.f6088g), Float.valueOf(this.f6089h)});
        }
    }

    @Deprecated
    public interface b {
        C0089a a();
    }

    static class c extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        boolean f6092a;

        /* renamed from: b  reason: collision with root package name */
        boolean f6093b;

        public c(int i10, int i11) {
            super(i10, i11);
        }
    }

    public a(@NonNull ViewGroup viewGroup) {
        if (viewGroup != null) {
            this.f6081a = viewGroup;
            return;
        }
        throw new IllegalArgumentException("host must be non-null");
    }

    public static void b(ViewGroup.LayoutParams layoutParams, TypedArray typedArray, int i10, int i11) {
        layoutParams.width = typedArray.getLayoutDimension(i10, 0);
        layoutParams.height = typedArray.getLayoutDimension(i11, 0);
    }

    public static C0089a c(Context context, AttributeSet attributeSet) {
        C0089a aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s2.a.f14707f);
        float fraction = obtainStyledAttributes.getFraction(s2.a.f14717p, 1, 1, -1.0f);
        if (fraction != -1.0f) {
            aVar = new C0089a();
            aVar.f6082a = fraction;
        } else {
            aVar = null;
        }
        float fraction2 = obtainStyledAttributes.getFraction(s2.a.f14709h, 1, 1, -1.0f);
        if (fraction2 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6083b = fraction2;
        }
        float fraction3 = obtainStyledAttributes.getFraction(s2.a.f14713l, 1, 1, -1.0f);
        if (fraction3 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6084c = fraction3;
            aVar.f6085d = fraction3;
            aVar.f6086e = fraction3;
            aVar.f6087f = fraction3;
        }
        float fraction4 = obtainStyledAttributes.getFraction(s2.a.f14712k, 1, 1, -1.0f);
        if (fraction4 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6084c = fraction4;
        }
        float fraction5 = obtainStyledAttributes.getFraction(s2.a.f14716o, 1, 1, -1.0f);
        if (fraction5 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6085d = fraction5;
        }
        float fraction6 = obtainStyledAttributes.getFraction(s2.a.f14714m, 1, 1, -1.0f);
        if (fraction6 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6086e = fraction6;
        }
        float fraction7 = obtainStyledAttributes.getFraction(s2.a.f14710i, 1, 1, -1.0f);
        if (fraction7 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6087f = fraction7;
        }
        float fraction8 = obtainStyledAttributes.getFraction(s2.a.f14715n, 1, 1, -1.0f);
        if (fraction8 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6088g = fraction8;
        }
        float fraction9 = obtainStyledAttributes.getFraction(s2.a.f14711j, 1, 1, -1.0f);
        if (fraction9 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6089h = fraction9;
        }
        float fraction10 = obtainStyledAttributes.getFraction(s2.a.f14708g, 1, 1, -1.0f);
        if (fraction10 != -1.0f) {
            if (aVar == null) {
                aVar = new C0089a();
            }
            aVar.f6090i = fraction10;
        }
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private static boolean f(View view, C0089a aVar) {
        if ((view.getMeasuredHeightAndState() & -16777216) == 16777216 && aVar.f6083b >= 0.0f && aVar.f6091j.height == -2) {
            return true;
        }
        return false;
    }

    private static boolean g(View view, C0089a aVar) {
        if ((view.getMeasuredWidthAndState() & -16777216) == 16777216 && aVar.f6082a >= 0.0f && aVar.f6091j.width == -2) {
            return true;
        }
        return false;
    }

    public void a(int i10, int i11) {
        C0089a a10;
        int size = (View.MeasureSpec.getSize(i10) - this.f6081a.getPaddingLeft()) - this.f6081a.getPaddingRight();
        int size2 = (View.MeasureSpec.getSize(i11) - this.f6081a.getPaddingTop()) - this.f6081a.getPaddingBottom();
        int childCount = this.f6081a.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = this.f6081a.getChildAt(i12);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (a10 = ((b) layoutParams).a()) != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    a10.b(childAt, (ViewGroup.MarginLayoutParams) layoutParams, size, size2);
                } else {
                    a10.a(layoutParams, size, size2);
                }
            }
        }
    }

    public boolean d() {
        C0089a a10;
        int childCount = this.f6081a.getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = this.f6081a.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof b) && (a10 = ((b) layoutParams).a()) != null) {
                if (g(childAt, a10)) {
                    layoutParams.width = -2;
                    z10 = true;
                }
                if (f(childAt, a10)) {
                    layoutParams.height = -2;
                    z10 = true;
                }
            }
        }
        return z10;
    }

    public void e() {
        C0089a a10;
        int childCount = this.f6081a.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            ViewGroup.LayoutParams layoutParams = this.f6081a.getChildAt(i10).getLayoutParams();
            if ((layoutParams instanceof b) && (a10 = ((b) layoutParams).a()) != null) {
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    a10.d((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    a10.c(layoutParams);
                }
            }
        }
    }
}
