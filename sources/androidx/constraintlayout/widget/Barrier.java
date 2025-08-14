package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import p1.a;
import p1.e;

public class Barrier extends b {

    /* renamed from: j  reason: collision with root package name */
    private int f3639j;

    /* renamed from: k  reason: collision with root package name */
    private int f3640k;

    /* renamed from: l  reason: collision with root package name */
    private a f3641l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void u(e eVar, int i10, boolean z10) {
        this.f3640k = i10;
        if (z10) {
            int i11 = this.f3639j;
            if (i11 == 5) {
                this.f3640k = 1;
            } else if (i11 == 6) {
                this.f3640k = 0;
            }
        } else {
            int i12 = this.f3639j;
            if (i12 == 5) {
                this.f3640k = 0;
            } else if (i12 == 6) {
                this.f3640k = 1;
            }
        }
        if (eVar instanceof a) {
            ((a) eVar).A1(this.f3640k);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f3641l.u1();
    }

    public int getMargin() {
        return this.f3641l.w1();
    }

    public int getType() {
        return this.f3639j;
    }

    /* access modifiers changed from: protected */
    public void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        this.f3641l = new a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f4012n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.D1) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.C1) {
                    this.f3641l.z1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == i.E1) {
                    this.f3641l.B1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f3714d = this.f3641l;
        t();
    }

    public void o(e eVar, boolean z10) {
        u(eVar, this.f3639j, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f3641l.z1(z10);
    }

    public void setDpMargin(int i10) {
        a aVar = this.f3641l;
        aVar.B1((int) ((((float) i10) * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f3641l.B1(i10);
    }

    public void setType(int i10) {
        this.f3639j = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
