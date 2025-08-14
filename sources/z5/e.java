package z5;

import androidx.annotation.NonNull;
import java.io.InputStream;
import java.net.URL;
import r5.h;
import y5.g;
import y5.n;
import y5.o;
import y5.r;

public class e implements n<URL, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final n<g, InputStream> f16416a;

    public static class a implements o<URL, InputStream> {
        @NonNull
        public n<URL, InputStream> b(r rVar) {
            return new e(rVar.d(g.class, InputStream.class));
        }
    }

    public e(n<g, InputStream> nVar) {
        this.f16416a = nVar;
    }

    /* renamed from: c */
    public n.a<InputStream> b(@NonNull URL url, int i10, int i11, @NonNull h hVar) {
        return this.f16416a.b(new g(url), i10, i11, hVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull URL url) {
        return true;
    }
}
