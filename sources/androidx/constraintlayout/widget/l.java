package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;

public abstract class l extends b {

    /* renamed from: j  reason: collision with root package name */
    private boolean f4183j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4184k;

    public l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    public void j(ConstraintLayout constraintLayout) {
        i(constraintLayout);
    }

    /* access modifiers changed from: protected */
    public void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f4012n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f4096u1) {
                    this.f4183j = true;
                } else if (index == i.B1) {
                    this.f4184k = true;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f4183j || this.f4184k) {
            ViewParent parent = getParent();
            if (parent instanceof ConstraintLayout) {
                ConstraintLayout constraintLayout = (ConstraintLayout) parent;
                int visibility = getVisibility();
                float elevation = getElevation();
                for (int i10 = 0; i10 < this.f3712b; i10++) {
                    View viewById = constraintLayout.getViewById(this.f3711a[i10]);
                    if (viewById != null) {
                        if (this.f4183j) {
                            viewById.setVisibility(visibility);
                        }
                        if (this.f4184k && elevation > 0.0f) {
                            viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                        }
                    }
                }
            }
        }
    }

    public void setElevation(float f10) {
        super.setElevation(f10);
        h();
    }

    public void setVisibility(int i10) {
        super.setVisibility(i10);
        h();
    }

    public void u(p1.l lVar, int i10, int i11) {
    }
}
