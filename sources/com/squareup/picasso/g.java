package com.squareup.picasso;

import android.content.Context;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import okio.p;

class g extends z {

    /* renamed from: a  reason: collision with root package name */
    final Context f32272a;

    g(Context context) {
        this.f32272a = context;
    }

    public boolean c(x xVar) {
        return "content".equals(xVar.f32364d.getScheme());
    }

    public z.a f(x xVar, int i10) throws IOException {
        return new z.a(p.k(j(xVar)), u.e.DISK);
    }

    /* access modifiers changed from: package-private */
    public InputStream j(x xVar) throws FileNotFoundException {
        return this.f32272a.getContentResolver().openInputStream(xVar.f32364d);
    }
}
