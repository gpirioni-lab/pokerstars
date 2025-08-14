package y5;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.f;
import java.io.File;
import java.io.FileNotFoundException;
import r5.h;
import s5.d;
import y5.n;

public final class k implements n<Uri, File> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f16286a;

    public static final class a implements o<Uri, File> {

        /* renamed from: a  reason: collision with root package name */
        private final Context f16287a;

        public a(Context context) {
            this.f16287a = context;
        }

        @NonNull
        public n<Uri, File> b(r rVar) {
            return new k(this.f16287a);
        }
    }

    private static class b implements d<File> {

        /* renamed from: c  reason: collision with root package name */
        private static final String[] f16288c = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final Context f16289a;

        /* renamed from: b  reason: collision with root package name */
        private final Uri f16290b;

        b(Context context, Uri uri) {
            this.f16289a = context;
            this.f16290b = uri;
        }

        @NonNull
        public Class<File> a() {
            return File.class;
        }

        public void b() {
        }

        public void cancel() {
        }

        public void d(@NonNull f fVar, @NonNull d.a<? super File> aVar) {
            Cursor query = this.f16289a.getContentResolver().query(this.f16290b, f16288c, (String) null, (String[]) null, (String) null);
            String str = null;
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        str = query.getString(query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    query.close();
                }
            }
            if (TextUtils.isEmpty(str)) {
                aVar.c(new FileNotFoundException("Failed to find file path for: " + this.f16290b));
                return;
            }
            aVar.f(new File(str));
        }

        @NonNull
        public r5.a e() {
            return r5.a.LOCAL;
        }
    }

    public k(Context context) {
        this.f16286a = context;
    }

    /* renamed from: c */
    public n.a<File> b(@NonNull Uri uri, int i10, int i11, @NonNull h hVar) {
        return new n.a<>(new m6.b(uri), new b(this.f16286a, uri));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return t5.b.b(uri);
    }
}
