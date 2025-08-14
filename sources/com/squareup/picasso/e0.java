package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.u;

final class e0 extends a<d0> {
    e0(u uVar, d0 d0Var, x xVar, int i10, int i11, Drawable drawable, String str, Object obj, int i12) {
        super(uVar, d0Var, xVar, i10, i11, i12, drawable, str, obj, false);
    }

    /* access modifiers changed from: package-private */
    public void b(Bitmap bitmap, u.e eVar) {
        if (bitmap != null) {
            d0 d0Var = (d0) k();
            if (d0Var != null) {
                d0Var.a(bitmap, eVar);
                if (bitmap.isRecycled()) {
                    throw new IllegalStateException("Target callback must not recycle bitmap!");
                }
                return;
            }
            return;
        }
        throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", new Object[]{this}));
    }

    /* access modifiers changed from: package-private */
    public void c(Exception exc) {
        d0 d0Var = (d0) k();
        if (d0Var == null) {
            return;
        }
        if (this.f32199g != 0) {
            d0Var.b(exc, this.f32193a.f32325e.getResources().getDrawable(this.f32199g));
        } else {
            d0Var.b(exc, this.f32200h);
        }
    }
}
