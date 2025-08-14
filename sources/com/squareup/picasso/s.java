package com.squareup.picasso;

import android.net.NetworkInfo;
import com.squareup.picasso.u;
import com.squareup.picasso.z;
import java.io.IOException;
import okhttp3.CacheControl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.c0;

class s extends z {

    /* renamed from: a  reason: collision with root package name */
    private final j f32312a;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f32313b;

    static class a extends IOException {
        a(String str) {
            super(str);
        }
    }

    static final class b extends IOException {

        /* renamed from: a  reason: collision with root package name */
        final int f32314a;

        /* renamed from: b  reason: collision with root package name */
        final int f32315b;

        b(int i10, int i11) {
            super("HTTP " + i10);
            this.f32314a = i10;
            this.f32315b = i11;
        }
    }

    s(j jVar, b0 b0Var) {
        this.f32312a = jVar;
        this.f32313b = b0Var;
    }

    private static Request j(x xVar, int i10) {
        CacheControl cacheControl;
        if (i10 == 0) {
            cacheControl = null;
        } else if (r.isOfflineOnly(i10)) {
            cacheControl = CacheControl.FORCE_CACHE;
        } else {
            CacheControl.Builder builder = new CacheControl.Builder();
            if (!r.shouldReadFromDiskCache(i10)) {
                builder.noCache();
            }
            if (!r.shouldWriteToDiskCache(i10)) {
                builder.noStore();
            }
            cacheControl = builder.build();
        }
        Request.Builder url = new Request.Builder().url(xVar.f32364d.toString());
        if (cacheControl != null) {
            url.cacheControl(cacheControl);
        }
        return url.build();
    }

    public boolean c(x xVar) {
        String scheme = xVar.f32364d.getScheme();
        if ("http".equals(scheme) || "https".equals(scheme)) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public int e() {
        return 2;
    }

    public z.a f(x xVar, int i10) throws IOException {
        u.e eVar;
        Response a10 = this.f32312a.a(j(xVar, i10));
        ResponseBody body = a10.body();
        if (a10.isSuccessful()) {
            if (a10.cacheResponse() == null) {
                eVar = u.e.NETWORK;
            } else {
                eVar = u.e.DISK;
            }
            if (eVar == u.e.DISK && body.contentLength() == 0) {
                body.close();
                throw new a("Received response with 0 content-length header.");
            }
            if (eVar == u.e.NETWORK && body.contentLength() > 0) {
                this.f32313b.f(body.contentLength());
            }
            return new z.a((c0) body.source(), eVar);
        }
        body.close();
        throw new b(a10.code(), xVar.f32363c);
    }

    /* access modifiers changed from: package-private */
    public boolean h(boolean z10, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    /* access modifiers changed from: package-private */
    public boolean i() {
        return true;
    }
}
