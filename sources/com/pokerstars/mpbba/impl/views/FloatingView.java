package com.pokerstars.mpbba.impl.views;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.StyleManagerImpl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpbba.impl.utils.DisplayUtils;

public class FloatingView extends FrameLayout {
    public static final int MAX_DISTANCE_FOR_CLICK = 20;
    private Float downX = null;
    private Float downY = null;
    private Float firstDownX = null;
    private Float firstDownY = null;
    private boolean isMovable = true;
    private String styleName;
    private Float translationXPercent = null;
    private Float translationYPercent = null;

    public FloatingView(@NonNull Context context) {
        super(context);
    }

    private int getContainerHeight() {
        int height;
        Point screenSize = DisplayUtils.getScreenSize(getContext());
        ViewParent parent = getParent();
        int i10 = screenSize.y;
        if (!(parent instanceof ViewGroup) || (height = ((ViewGroup) parent).getHeight()) <= 0) {
            return i10;
        }
        return height;
    }

    private int getContainerWidth() {
        int width;
        Point screenSize = DisplayUtils.getScreenSize(getContext());
        ViewParent parent = getParent();
        int i10 = screenSize.x;
        if (!(parent instanceof ViewGroup) || (width = ((ViewGroup) parent).getWidth()) <= 0) {
            return i10;
        }
        return width;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttachedToWindow$0() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (!(context instanceof MutableContextWrapper) || ((MutableContextWrapper) context).getBaseContext() != null) {
            if (this.translationXPercent != null) {
                setTranslationX(((float) getContainerWidth()) * this.translationXPercent.floatValue());
            }
            if (this.translationYPercent != null) {
                setTranslationY(((float) getContainerHeight()) * this.translationYPercent.floatValue());
            }
        }
    }

    private void setPosition(MotionEvent motionEvent) {
        if (motionEvent == null || !this.isMovable) {
            this.downX = null;
            this.downY = null;
            this.firstDownX = null;
            this.firstDownY = null;
            return;
        }
        this.downX = Float.valueOf(motionEvent.getRawX());
        this.downY = Float.valueOf(motionEvent.getRawY());
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            setPosition(motionEvent);
            this.firstDownX = Float.valueOf(motionEvent.getRawX());
            this.firstDownY = Float.valueOf(motionEvent.getRawY());
        } else if (actionMasked != 1) {
            if (actionMasked != 2) {
                setPosition((MotionEvent) null);
            } else if (this.downX != null) {
                setTranslationX(getTranslationX() + (motionEvent.getRawX() - this.downX.floatValue()));
                setTranslationY(getTranslationY() + (motionEvent.getRawY() - this.downY.floatValue()));
                setPosition(motionEvent);
            }
        } else if (this.downX != null) {
            if (Math.abs(this.firstDownX.floatValue() - motionEvent.getRawX()) > 20.0f || Math.abs(this.firstDownY.floatValue() - motionEvent.getRawY()) > 20.0f) {
                motionEvent.setAction(3);
            }
            setPosition((MotionEvent) null);
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new b(this));
    }

    public void setMovable(boolean z10) {
        this.isMovable = z10;
    }

    public void setStyleName(String str) {
        this.styleName = str;
    }

    public void setTranslationX(float f10) {
        int containerWidth = getContainerWidth();
        float max = Math.max(0.0f, Math.min((float) (containerWidth - getWidth()), f10));
        if (containerWidth > 0) {
            this.translationXPercent = Float.valueOf(max / ((float) containerWidth));
        }
        if (this.styleName != null) {
            StyleManagerImpl.saveStyleData(getContext(), this.styleName, StyleConstants.PropertyNames.FLOATING_VIEW_OFFSET_X, max);
        }
        super.setTranslationX(max);
    }

    public void setTranslationY(float f10) {
        int containerHeight = getContainerHeight();
        float max = Math.max(0.0f, Math.min((float) (containerHeight - getHeight()), f10));
        if (containerHeight > 0) {
            this.translationYPercent = Float.valueOf(max / ((float) containerHeight));
        }
        if (this.styleName != null) {
            StyleManagerImpl.saveStyleData(getContext(), this.styleName, StyleConstants.PropertyNames.FLOATING_VIEW_OFFSET_Y, max);
        }
        super.setTranslationY(max);
    }

    public FloatingView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public FloatingView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
