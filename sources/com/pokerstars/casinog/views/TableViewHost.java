package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import org.jetbrains.annotations.NotNull;

public final class TableViewHost extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f30681a;

    /* renamed from: b  reason: collision with root package name */
    private float f30682b = 300.0f;

    /* renamed from: c  reason: collision with root package name */
    private float f30683c = 300.0f;

    /* renamed from: d  reason: collision with root package name */
    private ViewPager2 f30684d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final GestureDetector f30685e = new GestureDetector(getContext(), new e(this));

    public TableViewHost(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final ViewPager2 getPager() {
        return this.f30684d;
    }

    public final boolean getSwipeEnabled() {
        return this.f30681a;
    }

    public final float getTableSwipeThreshold() {
        return this.f30682b;
    }

    public final float getTableSwipeVelocityThreshold() {
        return this.f30683c;
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewPager2 viewPager2;
        RecyclerView.h adapter;
        if (!(!this.f30681a || motionEvent == null || (viewPager2 = this.f30684d) == null || (adapter = viewPager2.getAdapter()) == null || adapter.getItemCount() <= 1)) {
            this.f30685e.onTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setPager(ViewPager2 viewPager2) {
        this.f30684d = viewPager2;
    }

    public final void setSwipeEnabled(boolean z10) {
        this.f30681a = z10;
    }

    public final void setTableSwipeThreshold(float f10) {
        this.f30682b = f10;
    }

    public final void setTableSwipeVelocityThreshold(float f10) {
        this.f30683c = f10;
    }
}
