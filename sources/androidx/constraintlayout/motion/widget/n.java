package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.p;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import androidx.constraintlayout.widget.i;

public class n extends b implements p.i {

    /* renamed from: j  reason: collision with root package name */
    private boolean f3422j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f3423k;

    /* renamed from: l  reason: collision with root package name */
    private float f3424l;

    /* renamed from: m  reason: collision with root package name */
    protected View[] f3425m;

    public void A(View view, float f10) {
    }

    public void a(p pVar, int i10, int i11, float f10) {
    }

    public void b(p pVar, int i10) {
    }

    public void c(p pVar, int i10, int i11) {
    }

    public void d(p pVar, int i10, boolean z10, float f10) {
    }

    public float getProgress() {
        return this.f3424l;
    }

    /* access modifiers changed from: protected */
    public void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.F8);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.H8) {
                    this.f3422j = obtainStyledAttributes.getBoolean(index, this.f3422j);
                } else if (index == i.G8) {
                    this.f3423k = obtainStyledAttributes.getBoolean(index, this.f3423k);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.f3424l = f10;
        int i10 = 0;
        if (this.f3712b > 0) {
            this.f3425m = m((ConstraintLayout) getParent());
            while (i10 < this.f3712b) {
                A(this.f3425m[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof n)) {
                A(childAt, f10);
            }
            i10++;
        }
    }

    public boolean u() {
        return false;
    }

    public boolean v() {
        return this.f3423k;
    }

    public boolean w() {
        return this.f3422j;
    }

    public void x(p pVar) {
    }

    public void y(Canvas canvas) {
    }

    public void z(Canvas canvas) {
    }
}
