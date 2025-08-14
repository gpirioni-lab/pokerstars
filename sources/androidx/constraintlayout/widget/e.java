package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

public class e extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    d f3845a;

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    /* renamed from: b */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public d getConstraintSet() {
        if (this.f3845a == null) {
            this.f3845a = new d();
        }
        this.f3845a.p(this);
        return this.f3845a;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    /* access modifiers changed from: protected */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.b(layoutParams);
    }

    public static class a extends ConstraintLayout.b {
        public float A0;
        public float B0;
        public float C0;
        public float D0;
        public float E0;
        public float F0;
        public float G0;
        public float H0;
        public float I0;
        public float J0;

        /* renamed from: x0  reason: collision with root package name */
        public float f3846x0;

        /* renamed from: y0  reason: collision with root package name */
        public boolean f3847y0;

        /* renamed from: z0  reason: collision with root package name */
        public float f3848z0;

        public a(int i10, int i11) {
            super(i10, i11);
            this.f3846x0 = 1.0f;
            this.f3847y0 = false;
            this.f3848z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 1.0f;
            this.E0 = 1.0f;
            this.F0 = 0.0f;
            this.G0 = 0.0f;
            this.H0 = 0.0f;
            this.I0 = 0.0f;
            this.J0 = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3846x0 = 1.0f;
            this.f3847y0 = false;
            this.f3848z0 = 0.0f;
            this.A0 = 0.0f;
            this.B0 = 0.0f;
            this.C0 = 0.0f;
            this.D0 = 1.0f;
            this.E0 = 1.0f;
            this.F0 = 0.0f;
            this.G0 = 0.0f;
            this.H0 = 0.0f;
            this.I0 = 0.0f;
            this.J0 = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.K4);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.L4) {
                    this.f3846x0 = obtainStyledAttributes.getFloat(index, this.f3846x0);
                } else if (index == i.W4) {
                    this.f3848z0 = obtainStyledAttributes.getFloat(index, this.f3848z0);
                    this.f3847y0 = true;
                } else if (index == i.T4) {
                    this.B0 = obtainStyledAttributes.getFloat(index, this.B0);
                } else if (index == i.U4) {
                    this.C0 = obtainStyledAttributes.getFloat(index, this.C0);
                } else if (index == i.S4) {
                    this.A0 = obtainStyledAttributes.getFloat(index, this.A0);
                } else if (index == i.Q4) {
                    this.D0 = obtainStyledAttributes.getFloat(index, this.D0);
                } else if (index == i.R4) {
                    this.E0 = obtainStyledAttributes.getFloat(index, this.E0);
                } else if (index == i.M4) {
                    this.F0 = obtainStyledAttributes.getFloat(index, this.F0);
                } else if (index == i.N4) {
                    this.G0 = obtainStyledAttributes.getFloat(index, this.G0);
                } else if (index == i.O4) {
                    this.H0 = obtainStyledAttributes.getFloat(index, this.H0);
                } else if (index == i.P4) {
                    this.I0 = obtainStyledAttributes.getFloat(index, this.I0);
                } else if (index == i.V4) {
                    this.J0 = obtainStyledAttributes.getFloat(index, this.J0);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }
}
