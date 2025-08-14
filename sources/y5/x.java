package y5;

import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import r5.h;
import y5.n;

public class x<Data> implements n<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f16338b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"http", "https"})));

    /* renamed from: a  reason: collision with root package name */
    private final n<g, Data> f16339a;

    public static class a implements o<Uri, InputStream> {
        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new x(rVar.d(g.class, InputStream.class));
        }
    }

    public x(n<g, Data> nVar) {
        this.f16339a = nVar;
    }

    /* renamed from: c */
    public n.a<Data> b(@NonNull Uri uri, int i10, int i11, @NonNull h hVar) {
        return this.f16339a.b(new g(uri.toString()), i10, i11, hVar);
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return f16338b.contains(uri.getScheme());
    }
}
