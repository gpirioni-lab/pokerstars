package com.pokerstars.casinog.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.google.android.material.card.MaterialCardView;
import org.jetbrains.annotations.NotNull;
import we.q1;

public final class SwipeMaterialCardView extends MaterialCardView {

    /* renamed from: d  reason: collision with root package name */
    private q1 f30673d;

    public SwipeMaterialCardView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        q1 q1Var;
        if (!(motionEvent == null || (q1Var = this.f30673d) == null)) {
            q1Var.onTouch(this, motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final q1 getSwipeListener() {
        return this.f30673d;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        this.f30673d = null;
        super.onDetachedFromWindow();
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final void setSwipeListener(q1 q1Var) {
        this.f30673d = q1Var;
    }
}
