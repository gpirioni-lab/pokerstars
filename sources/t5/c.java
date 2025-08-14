package t5;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.f;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import s5.d;
import s5.g;

public class c implements d<InputStream> {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f15079a;

    /* renamed from: b  reason: collision with root package name */
    private final e f15080b;

    /* renamed from: c  reason: collision with root package name */
    private InputStream f15081c;

    static class a implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f15082b = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f15083a;

        a(ContentResolver contentResolver) {
            this.f15083a = contentResolver;
        }

        public Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f15083a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f15082b, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, (String) null);
        }
    }

    static class b implements d {

        /* renamed from: b  reason: collision with root package name */
        private static final String[] f15084b = {"_data"};

        /* renamed from: a  reason: collision with root package name */
        private final ContentResolver f15085a;

        b(ContentResolver contentResolver) {
            this.f15085a = contentResolver;
        }

        public Cursor a(Uri uri) {
            String lastPathSegment = uri.getLastPathSegment();
            return this.f15085a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f15084b, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, (String) null);
        }
    }

    @VisibleForTesting
    c(Uri uri, e eVar) {
        this.f15079a = uri;
        this.f15080b = eVar;
    }

    private static c c(Context context, Uri uri, d dVar) {
        return new c(uri, new e(com.bumptech.glide.b.c(context).j().g(), dVar, com.bumptech.glide.b.c(context).e(), context.getContentResolver()));
    }

    public static c f(Context context, Uri uri) {
        return c(context, uri, new a(context.getContentResolver()));
    }

    public static c g(Context context, Uri uri) {
        return c(context, uri, new b(context.getContentResolver()));
    }

    private InputStream h() throws FileNotFoundException {
        int i10;
        InputStream d10 = this.f15080b.d(this.f15079a);
        if (d10 != null) {
            i10 = this.f15080b.a(this.f15079a);
        } else {
            i10 = -1;
        }
        if (i10 != -1) {
            return new g(d10, i10);
        }
        return d10;
    }

    @NonNull
    public Class<InputStream> a() {
        return InputStream.class;
    }

    public void b() {
        InputStream inputStream = this.f15081c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    public void cancel() {
    }

    public void d(@NonNull f fVar, @NonNull d.a<? super InputStream> aVar) {
        try {
            InputStream h10 = h();
            this.f15081c = h10;
            aVar.f(h10);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e10);
            }
            aVar.c(e10);
        }
    }

    @NonNull
    public r5.a e() {
        return r5.a.LOCAL;
    }
}
