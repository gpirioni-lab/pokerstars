package y5;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.InputStream;
import s5.d;
import s5.h;
import s5.m;
import y5.n;

public class a<Data> implements n<Uri, Data> {

    /* renamed from: c  reason: collision with root package name */
    private static final int f16247c = 22;

    /* renamed from: a  reason: collision with root package name */
    private final AssetManager f16248a;

    /* renamed from: b  reason: collision with root package name */
    private final C0224a<Data> f16249b;

    /* renamed from: y5.a$a  reason: collision with other inner class name */
    public interface C0224a<Data> {
        d<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements o<Uri, ParcelFileDescriptor>, C0224a<ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f16250a;

        public b(AssetManager assetManager) {
            this.f16250a = assetManager;
        }

        public d<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new h(assetManager, str);
        }

        @NonNull
        public n<Uri, ParcelFileDescriptor> b(r rVar) {
            return new a(this.f16250a, this);
        }
    }

    public static class c implements o<Uri, InputStream>, C0224a<InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final AssetManager f16251a;

        public c(AssetManager assetManager) {
            this.f16251a = assetManager;
        }

        public d<InputStream> a(AssetManager assetManager, String str) {
            return new m(assetManager, str);
        }

        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new a(this.f16251a, this);
        }
    }

    public a(AssetManager assetManager, C0224a<Data> aVar) {
        this.f16248a = assetManager;
        this.f16249b = aVar;
    }

    /* renamed from: c */
    public n.a<Data> b(@NonNull Uri uri, int i10, int i11, @NonNull r5.h hVar) {
        return new n.a<>(new m6.b(uri), this.f16249b.a(this.f16248a, uri.toString().substring(f16247c)));
    }

    /* renamed from: d */
    public boolean a(@NonNull Uri uri) {
        if (!"file".equals(uri.getScheme()) || uri.getPathSegments().isEmpty() || !"android_asset".equals(uri.getPathSegments().get(0))) {
            return false;
        }
        return true;
    }
}
