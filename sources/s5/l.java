package s5;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.f;
import java.io.FileNotFoundException;
import java.io.IOException;
import r5.a;
import s5.d;

public abstract class l<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f14907a;

    /* renamed from: b  reason: collision with root package name */
    private final ContentResolver f14908b;

    /* renamed from: c  reason: collision with root package name */
    private T f14909c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f14908b = contentResolver;
        this.f14907a = uri;
    }

    public void b() {
        T t10 = this.f14909c;
        if (t10 != null) {
            try {
                c(t10);
            } catch (IOException unused) {
            }
        }
    }

    /* access modifiers changed from: protected */
    public abstract void c(T t10) throws IOException;

    public void cancel() {
    }

    public final void d(@NonNull f fVar, @NonNull d.a<? super T> aVar) {
        try {
            T f10 = f(this.f14907a, this.f14908b);
            this.f14909c = f10;
            aVar.f(f10);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e10);
            }
            aVar.c(e10);
        }
    }

    @NonNull
    public a e() {
        return a.LOCAL;
    }

    /* access modifiers changed from: protected */
    public abstract T f(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;
}
