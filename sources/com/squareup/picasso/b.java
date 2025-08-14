package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import java.io.IOException;
import okio.p;

class b extends z {

    /* renamed from: d  reason: collision with root package name */
    private static final int f32207d = 22;

    /* renamed from: a  reason: collision with root package name */
    private final Context f32208a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f32209b = new Object();

    /* renamed from: c  reason: collision with root package name */
    private AssetManager f32210c;

    b(Context context) {
        this.f32208a = context;
    }

    static String j(x xVar) {
        return xVar.f32364d.toString().substring(f32207d);
    }

    public boolean c(x xVar) {
        Uri uri = xVar.f32364d;
        if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }

    public z.a f(x xVar, int i10) throws IOException {
        if (this.f32210c == null) {
            synchronized (this.f32209b) {
                if (this.f32210c == null) {
                    this.f32210c = this.f32208a.getAssets();
                }
            }
        }
        return new z.a(p.k(this.f32210c.open(j(xVar))), u.e.DISK);
    }
}
