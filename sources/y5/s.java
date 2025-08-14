package y5;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import r5.h;
import y5.n;

public class s<Data> implements n<Integer, Data> {

    /* renamed from: a  reason: collision with root package name */
    private final n<Uri, Data> f16322a;

    /* renamed from: b  reason: collision with root package name */
    private final Resources f16323b;

    public static final class a implements o<Integer, AssetFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f16324a;

        public a(Resources resources) {
            this.f16324a = resources;
        }

        public n<Integer, AssetFileDescriptor> b(r rVar) {
            return new s(this.f16324a, rVar.d(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements o<Integer, ParcelFileDescriptor> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f16325a;

        public b(Resources resources) {
            this.f16325a = resources;
        }

        @NonNull
        public n<Integer, ParcelFileDescriptor> b(r rVar) {
            return new s(this.f16325a, rVar.d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements o<Integer, InputStream> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f16326a;

        public c(Resources resources) {
            this.f16326a = resources;
        }

        @NonNull
        public n<Integer, InputStream> b(r rVar) {
            return new s(this.f16326a, rVar.d(Uri.class, InputStream.class));
        }
    }

    public static class d implements o<Integer, Uri> {

        /* renamed from: a  reason: collision with root package name */
        private final Resources f16327a;

        public d(Resources resources) {
            this.f16327a = resources;
        }

        @NonNull
        public n<Integer, Uri> b(r rVar) {
            return new s(this.f16327a, v.c());
        }
    }

    public s(Resources resources, n<Uri, Data> nVar) {
        this.f16323b = resources;
        this.f16322a = nVar;
    }

    @Nullable
    private Uri d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f16323b.getResourcePackageName(num.intValue()) + '/' + this.f16323b.getResourceTypeName(num.intValue()) + '/' + this.f16323b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable("ResourceLoader", 5)) {
                return null;
            }
            Log.w("ResourceLoader", "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    /* renamed from: c */
    public n.a<Data> b(@NonNull Integer num, int i10, int i11, @NonNull h hVar) {
        Uri d10 = d(num);
        if (d10 == null) {
            return null;
        }
        return this.f16322a.b(d10, i10, i11, hVar);
    }

    /* renamed from: e */
    public boolean a(@NonNull Integer num) {
        return true;
    }
}
