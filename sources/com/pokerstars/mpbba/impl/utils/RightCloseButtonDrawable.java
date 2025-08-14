package com.pokerstars.mpbba.impl.utils;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import e0.d;

public class RightCloseButtonDrawable extends d {
    public RightCloseButtonDrawable(Context context) {
        super(context);
    }

    public void draw(Canvas canvas) {
        Paint paint = getPaint();
        int intrinsicWidth = getIntrinsicWidth();
        int intrinsicHeight = getIntrinsicHeight();
        float f10 = (float) intrinsicWidth;
        float barLength = f10 - getBarLength();
        float f11 = f10 - barLength;
        float f12 = ((float) intrinsicHeight) - barLength;
        Canvas canvas2 = canvas;
        float f13 = barLength;
        float f14 = f11;
        Paint paint2 = paint;
        canvas2.drawLine(f13, barLength, f14, f12, paint2);
        canvas2.drawLine(f13, f12, f14, barLength, paint2);
    }
}
