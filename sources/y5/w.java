package y5;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import r5.h;
import s5.i;
import s5.n;
import y5.n;

public class w<Data> implements n<Uri, Data> {

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f16333b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"file", "android.resource", "content"})));

    /* renamed from: a  reason: collision with root package name */
    private final c<Data> f16334a;

    public static final class a implements o<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f16335a;

        public a(ContentResolver contentResolver) {
            this.f16335a = contentResolver;
        }

        public s5.d<AssetFileDescriptor> a(Uri uri) {
            return new s5.a(this.f16335a, uri);
        }

        public n<Uri, AssetFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f16336a;

        public b(ContentResolver contentResolver) {
            this.f16336a = contentResolver;
        }

        public s5.d<ParcelFileDescriptor> a(Uri uri) {
            return new i(this.f16336a, uri);
        }

        @NonNull
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new w(this);
        }
    }

    public interface c<Data> {
        s5.d<Data> a(Uri uri);
    }

    public static class d implements o<Uri, InputStream>, c<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f16337a;

        public d(ContentResolver contentResolver) {
            this.f16337a = contentResolver;
        }

        public s5.d<InputStream> a(Uri uri) {
            return new n(this.f16337a, uri);
        }

        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new w(this);
        }
    }

    public w(c<Data> cVar) {
        this.f16334a = cVar;
    }

    /* renamed from: c */
    public n.a<Data> b(@NonNull Uri uri, int i10, int i11, @NonNull h hVar) {
        return new n.a<>(new m6.b(uri), this.f16334a.a(uri));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        return f16333b.contains(uri.getScheme());
    }
}
