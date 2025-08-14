package com.pokerstars.casinog.views;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.viewpager2.widget.ViewPager2;
import org.jetbrains.annotations.NotNull;

public final class e extends GestureDetector.SimpleOnGestureListener {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ TableViewHost f30708a;

    e(TableViewHost tableViewHost) {
        this.f30708a = tableViewHost;
    }

    public boolean onFling(MotionEvent motionEvent, @NotNull MotionEvent motionEvent2, float f10, float f11) {
        float f12;
        float f13;
        ViewPager2 pager;
        if (motionEvent != null) {
            f12 = motionEvent.getY();
        } else {
            f12 = 0.0f;
        }
        if (motionEvent != null) {
            f13 = motionEvent.getX();
        } else {
            f13 = 0.0f;
        }
        float x10 = motionEvent2.getX() - f13;
        if (Math.abs(x10) <= Math.abs(motionEvent2.getY() - f12) || Math.abs(x10) <= this.f30708a.getTableSwipeThreshold() || Math.abs(f10) <= this.f30708a.getTableSwipeVelocityThreshold() || (pager = this.f30708a.getPager()) == null) {
            return false;
        }
        if (x10 > 0.0f) {
            pager.setCurrentItem(pager.getCurrentItem() - 1);
            return false;
        } else if (x10 >= 0.0f) {
            return false;
        } else {
            pager.setCurrentItem(pager.getCurrentItem() + 1);
            return false;
        }
    }
}
