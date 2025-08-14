package w5;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p5.b;
import r5.f;
import w5.a;

public class e implements a {

    /* renamed from: a  reason: collision with root package name */
    private final j f15978a;

    /* renamed from: b  reason: collision with root package name */
    private final File f15979b;

    /* renamed from: c  reason: collision with root package name */
    private final long f15980c;

    /* renamed from: d  reason: collision with root package name */
    private final c f15981d = new c();

    /* renamed from: e  reason: collision with root package name */
    private b f15982e;

    @Deprecated
    protected e(File file, long j10) {
        this.f15979b = file;
        this.f15980c = j10;
        this.f15978a = new j();
    }

    public static a c(File file, long j10) {
        return new e(file, j10);
    }

    private synchronized b d() throws IOException {
        if (this.f15982e == null) {
            this.f15982e = b.f0(this.f15979b, 1, 1, this.f15980c);
        }
        return this.f15982e;
    }

    public void a(f fVar, a.b bVar) {
        b.c X;
        String b10 = this.f15978a.b(fVar);
        this.f15981d.a(b10);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + b10 + " for for Key: " + fVar);
            }
            try {
                b d10 = d();
                if (d10.b0(b10) == null) {
                    X = d10.X(b10);
                    if (X != null) {
                        if (bVar.a(X.f(0))) {
                            X.e();
                        }
                        X.b();
                        this.f15981d.b(b10);
                        return;
                    }
                    throw new IllegalStateException("Had two simultaneous puts for: " + b10);
                }
            } catch (IOException e10) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e10);
                }
            } catch (Throwable th2) {
                X.b();
                throw th2;
            }
        } finally {
            this.f15981d.b(b10);
        }
    }

    public File b(f fVar) {
        String b10 = this.f15978a.b(fVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + b10 + " for for Key: " + fVar);
        }
        try {
            b.e b02 = d().b0(b10);
            if (b02 != null) {
                return b02.a(0);
            }
            return null;
        } catch (IOException e10) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e10);
            return null;
        }
    }
}
