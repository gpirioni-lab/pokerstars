package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.exifinterface.media.a;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import java.io.IOException;
import okio.p;

class k extends g {
    k(Context context) {
        super(context);
    }

    static int k(Uri uri) throws IOException {
        return new a(uri.getPath()).i("Orientation", 1);
    }

    public boolean c(x xVar) {
        return "file".equals(xVar.f32364d.getScheme());
    }

    public z.a f(x xVar, int i10) throws IOException {
        return new z.a((Bitmap) null, p.k(j(xVar)), u.e.DISK, k(xVar.f32364d));
    }
}
