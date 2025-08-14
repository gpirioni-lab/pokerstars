package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.a;

public class m0 extends RatingBar {

    /* renamed from: a  reason: collision with root package name */
    private final k0 f1363a;

    public m0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.K);
    }

    /* access modifiers changed from: protected */
    public synchronized void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        Bitmap b10 = this.f1363a.b();
        if (b10 != null) {
            setMeasuredDimension(View.resolveSizeAndState(b10.getWidth() * getNumStars(), i10, 0), getMeasuredHeight());
        }
    }

    public m0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        d2.a(this, getContext());
        k0 k0Var = new k0(this);
        this.f1363a = k0Var;
        k0Var.c(attributeSet, i10);
    }
}
