package z5;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import r5.h;
import y5.g;
import y5.n;
import y5.o;
import y5.r;

public class b implements n<Uri, InputStream> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f16410b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"http", "https"})));

    /* renamed from: a  reason: collision with root package name */
    private final n<g, InputStream> f16411a;

    public static class a implements o<Uri, InputStream> {
        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new b(rVar.d(g.class, InputStream.class));
        }
    }

    public b(n<g, InputStream> nVar) {
        this.f16411a = nVar;
    }

    /* renamed from: c */
    public n.a<InputStream> b(@NonNull Uri uri, int i10, int i11, @NonNull h hVar) {
        return this.f16411a.b(new g(uri.toString()), i10, i11, hVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return f16410b.contains(uri.getScheme());
    }
}
