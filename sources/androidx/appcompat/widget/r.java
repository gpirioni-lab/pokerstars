package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.n;
import c0.j;

class r extends PopupWindow {

    /* renamed from: b  reason: collision with root package name */
    private static final boolean f1448b = false;

    /* renamed from: a  reason: collision with root package name */
    private boolean f1449a;

    public r(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    private void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        i2 v10 = i2.v(context, attributeSet, j.f8386g2, i10, i11);
        int i12 = j.f8396i2;
        if (v10.s(i12)) {
            b(v10.a(i12, false));
        }
        setBackgroundDrawable(v10.g(j.f8391h2));
        v10.w();
    }

    private void b(boolean z10) {
        if (f1448b) {
            this.f1449a = z10;
        } else {
            n.a(this, z10);
        }
    }

    public void showAsDropDown(View view, int i10, int i11) {
        if (f1448b && this.f1449a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f1448b && this.f1449a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f1448b && this.f1449a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
