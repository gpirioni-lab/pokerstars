package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import androidx.annotation.NonNull;
import androidx.vectordrawable.graphics.drawable.j;
import com.pokerstars.mpbba.impl.StyleManagerImpl;
import e0.d;

public class DrawerArrowDrawableIcon extends d {
    private StyleManagerImpl.CustomizedStateListDrawable stateListDrawable;
    private final Paint tintPaint;

    private DrawerArrowDrawableIcon(Context context) {
        super(context);
        this.stateListDrawable = null;
        Paint paint = new Paint();
        this.tintPaint = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
    }

    public void draw(Canvas canvas) {
        StyleManagerImpl.CustomizedStateListDrawable customizedStateListDrawable = this.stateListDrawable;
        if (customizedStateListDrawable != null) {
            Drawable current = customizedStateListDrawable.getCurrent();
            if (current instanceof BitmapDrawable) {
                canvas.drawBitmap(((BitmapDrawable) current).getBitmap(), 0.0f, 0.0f, this.tintPaint);
            } else if (current instanceof VectorDrawable) {
                VectorDrawable vectorDrawable = (VectorDrawable) current;
                vectorDrawable.setBounds(0, 0, vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight());
                vectorDrawable.draw(canvas);
            } else if (current instanceof j) {
                j jVar = (j) current;
                jVar.setBounds(0, 0, jVar.getIntrinsicWidth(), jVar.getIntrinsicHeight());
                jVar.draw(canvas);
            }
        }
    }

    public int getIntrinsicHeight() {
        return this.stateListDrawable.getIntrinsicHeight();
    }

    public int getIntrinsicWidth() {
        return this.stateListDrawable.getIntrinsicWidth();
    }

    public boolean isStateful() {
        return true;
    }

    public boolean setState(@NonNull int[] iArr) {
        StyleManagerImpl.CustomizedStateListDrawable customizedStateListDrawable = this.stateListDrawable;
        if (customizedStateListDrawable != null) {
            return customizedStateListDrawable.setState(iArr);
        }
        return false;
    }

    public void setTintColor(int i10) {
        Paint paint = this.tintPaint;
        if (paint != null) {
            paint.setColorFilter(new PorterDuffColorFilter(i10, PorterDuff.Mode.SRC_IN));
        }
    }

    public DrawerArrowDrawableIcon(Context context, StyleManagerImpl.CustomizedStateListDrawable customizedStateListDrawable) {
        this(context);
        this.stateListDrawable = customizedStateListDrawable;
        customizedStateListDrawable.setUseCustomMode(true);
    }

    public DrawerArrowDrawableIcon(Context context, BitmapDrawable bitmapDrawable) {
        this(context);
        StyleManagerImpl.CustomizedStateListDrawable customizedStateListDrawable = new StyleManagerImpl.CustomizedStateListDrawable();
        this.stateListDrawable = customizedStateListDrawable;
        customizedStateListDrawable.setUseCustomMode(true);
        this.stateListDrawable.addState(new int[0], bitmapDrawable);
    }

    public DrawerArrowDrawableIcon(Context context, j jVar) {
        this(context);
        StyleManagerImpl.CustomizedStateListDrawable customizedStateListDrawable = new StyleManagerImpl.CustomizedStateListDrawable();
        this.stateListDrawable = customizedStateListDrawable;
        customizedStateListDrawable.setUseCustomMode(true);
        this.stateListDrawable.addState(new int[0], jVar);
    }

    public DrawerArrowDrawableIcon(Context context, VectorDrawable vectorDrawable) {
        this(context);
        StyleManagerImpl.CustomizedStateListDrawable customizedStateListDrawable = new StyleManagerImpl.CustomizedStateListDrawable();
        this.stateListDrawable = customizedStateListDrawable;
        customizedStateListDrawable.setUseCustomMode(true);
        this.stateListDrawable.addState(new int[0], vectorDrawable);
    }
}
