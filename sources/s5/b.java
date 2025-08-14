package s5;

import android.content.res.AssetManager;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.f;
import java.io.IOException;
import r5.a;
import s5.d;

public abstract class b<T> implements d<T> {

    /* renamed from: a  reason: collision with root package name */
    private final String f14883a;

    /* renamed from: b  reason: collision with root package name */
    private final AssetManager f14884b;

    /* renamed from: c  reason: collision with root package name */
    private T f14885c;

    public b(AssetManager assetManager, String str) {
        this.f14884b = assetManager;
        this.f14883a = str;
    }

    public void b() {
        T t10 = this.f14885c;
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

    public void d(@NonNull f fVar, @NonNull d.a<? super T> aVar) {
        try {
            T f10 = f(this.f14884b, this.f14883a);
            this.f14885c = f10;
            aVar.f(f10);
        } catch (IOException e10) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e10);
            }
            aVar.c(e10);
        }
    }

    @NonNull
    public a e() {
        return a.LOCAL;
    }

    /* access modifiers changed from: protected */
    public abstract T f(AssetManager assetManager, String str) throws IOException;
}
