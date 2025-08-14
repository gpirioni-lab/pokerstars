package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import c0.a;

public class p0 extends SeekBar {

    /* renamed from: a  reason: collision with root package name */
    private final q0 f1435a;

    public p0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.M);
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f1435a.h();
    }

    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        this.f1435a.i();
    }

    /* access modifiers changed from: protected */
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f1435a.g(canvas);
    }

    public p0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        d2.a(this, getContext());
        q0 q0Var = new q0(this);
        this.f1435a = q0Var;
        q0Var.c(attributeSet, i10);
    }
}
