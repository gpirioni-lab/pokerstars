package z5;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.InputStream;
import r5.h;
import t5.b;
import y5.n;
import y5.o;
import y5.r;

public class c implements n<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f16412a;

    public static class a implements o<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f16413a;

        public a(Context context) {
            this.f16413a = context;
        }

        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new c(this.f16413a);
        }
    }

    public c(Context context) {
        this.f16412a = context.getApplicationContext();
    }

    /* renamed from: c */
    public n.a<InputStream> b(@NonNull Uri uri, int i10, int i11, @NonNull h hVar) {
        if (b.d(i10, i11)) {
            return new n.a<>(new m6.b(uri), t5.c.f(this.f16412a, uri));
        }
        return null;
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return b.a(uri);
    }
}
