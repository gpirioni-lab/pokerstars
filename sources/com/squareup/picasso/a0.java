package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import java.io.IOException;

class a0 extends z {

    /* renamed from: a  reason: collision with root package name */
    private final Context f32206a;

    a0(Context context) {
        this.f32206a = context;
    }

    private static Bitmap j(Resources resources, int i10, x xVar) {
        BitmapFactory.Options d10 = z.d(xVar);
        if (z.g(d10)) {
            BitmapFactory.decodeResource(resources, i10, d10);
            z.b(xVar.f32368h, xVar.f32369i, d10, xVar);
        }
        return BitmapFactory.decodeResource(resources, i10, d10);
    }

    public boolean c(x xVar) {
        if (xVar.f32365e != 0) {
            return true;
        }
        return "android.resource".equals(xVar.f32364d.getScheme());
    }

    public z.a f(x xVar, int i10) throws IOException {
        Resources n10 = g0.n(this.f32206a, xVar);
        return new z.a(j(n10, g0.m(n10, xVar), xVar), u.e.DISK);
    }
}
