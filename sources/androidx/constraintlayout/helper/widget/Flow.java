package androidx.constraintlayout.helper.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.i;
import androidx.constraintlayout.widget.l;
import p1.e;
import p1.g;

public class Flow extends l {

    /* renamed from: l  reason: collision with root package name */
    private g f3261l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* access modifiers changed from: protected */
    public void n(AttributeSet attributeSet) {
        super.n(attributeSet);
        this.f3261l = new g();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, i.f4012n1);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == i.f4024o1) {
                    this.f3261l.D2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.f4036p1) {
                    this.f3261l.I1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f4156z1) {
                    this.f3261l.N1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.A1) {
                    this.f3261l.K1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f4048q1) {
                    this.f3261l.L1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f4060r1) {
                    this.f3261l.O1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f4072s1) {
                    this.f3261l.M1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.f4084t1) {
                    this.f3261l.J1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.Z1) {
                    this.f3261l.I2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.P1) {
                    this.f3261l.x2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.Y1) {
                    this.f3261l.H2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.J1) {
                    this.f3261l.r2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.R1) {
                    this.f3261l.z2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.L1) {
                    this.f3261l.t2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.T1) {
                    this.f3261l.B2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == i.N1) {
                    this.f3261l.v2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.I1) {
                    this.f3261l.q2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.Q1) {
                    this.f3261l.y2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.K1) {
                    this.f3261l.s2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.S1) {
                    this.f3261l.A2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.W1) {
                    this.f3261l.F2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == i.M1) {
                    this.f3261l.u2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == i.V1) {
                    this.f3261l.E2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == i.O1) {
                    this.f3261l.w2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.X1) {
                    this.f3261l.G2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == i.U1) {
                    this.f3261l.C2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f3714d = this.f3261l;
        t();
    }

    public void o(e eVar, boolean z10) {
        this.f3261l.t1(z10);
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"WrongCall"})
    public void onMeasure(int i10, int i11) {
        u(this.f3261l, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f3261l.q2(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f3261l.r2(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f3261l.s2(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f3261l.t2(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f3261l.u2(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f3261l.v2(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f3261l.w2(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f3261l.x2(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.f3261l.y2(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.f3261l.z2(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.f3261l.A2(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.f3261l.B2(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f3261l.C2(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f3261l.D2(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f3261l.I1(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f3261l.J1(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f3261l.L1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f3261l.M1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f3261l.O1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f3261l.E2(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f3261l.F2(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f3261l.G2(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f3261l.H2(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f3261l.I2(i10);
        requestLayout();
    }

    public void u(p1.l lVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (lVar != null) {
            lVar.C1(mode, size, mode2, size2);
            setMeasuredDimension(lVar.x1(), lVar.w1());
            return;
        }
        setMeasuredDimension(0, 0);
    }
}
