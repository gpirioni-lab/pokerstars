package w5;

import android.content.Context;
import java.io.File;
import w5.d;

public final class f extends d {

    class a implements d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f15983a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f15984b;

        a(Context context, String str) {
            this.f15983a = context;
            this.f15984b = str;
        }

        public File a() {
            File cacheDir = this.f15983a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            if (this.f15984b != null) {
                return new File(cacheDir, this.f15984b);
            }
            return cacheDir;
        }
    }

    public f(Context context) {
        this(context, "image_manager_disk_cache", 262144000);
    }

    public f(Context context, String str, long j10) {
        super(new a(context, str), j10);
    }
}
