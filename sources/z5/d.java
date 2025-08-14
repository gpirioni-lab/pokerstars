package z5;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b6.a0;
import java.io.InputStream;
import r5.h;
import t5.b;
import t5.c;
import y5.n;
import y5.o;
import y5.r;

public class d implements n<Uri, InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f16414a;

    public static class a implements o<Uri, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f16415a;

        public a(Context context) {
            this.f16415a = context;
        }

        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new d(this.f16415a);
        }
    }

    public d(Context context) {
        this.f16414a = context.getApplicationContext();
    }

    private boolean e(h hVar) {
        Long l10 = (Long) hVar.c(a0.f8128d);
        if (l10 == null || l10.longValue() != -1) {
            return false;
        }
        return true;
    }

    @Nullable
    /* renamed from: c */
    public n.a<InputStream> b(@NonNull Uri uri, int i10, int i11, @NonNull h hVar) {
        if (!b.d(i10, i11) || !e(hVar)) {
            return null;
        }
        return new n.a<>(new m6.b(uri), c.g(this.f16414a, uri));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return b.c(uri);
    }
}
