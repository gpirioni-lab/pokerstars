package v5;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class j implements d {

    /* renamed from: k  reason: collision with root package name */
    private static final Bitmap.Config f15904k = Bitmap.Config.ARGB_8888;

    /* renamed from: a  reason: collision with root package name */
    private final k f15905a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Bitmap.Config> f15906b;

    /* renamed from: c  reason: collision with root package name */
    private final long f15907c;

    /* renamed from: d  reason: collision with root package name */
    private final a f15908d;

    /* renamed from: e  reason: collision with root package name */
    private long f15909e;

    /* renamed from: f  reason: collision with root package name */
    private long f15910f;

    /* renamed from: g  reason: collision with root package name */
    private int f15911g;

    /* renamed from: h  reason: collision with root package name */
    private int f15912h;

    /* renamed from: i  reason: collision with root package name */
    private int f15913i;

    /* renamed from: j  reason: collision with root package name */
    private int f15914j;

    private interface a {
        void a(Bitmap bitmap);

        void c(Bitmap bitmap);
    }

    private static final class b implements a {
        b() {
        }

        public void a(Bitmap bitmap) {
        }

        public void c(Bitmap bitmap) {
        }
    }

    j(long j10, k kVar, Set<Bitmap.Config> set) {
        this.f15907c = j10;
        this.f15909e = j10;
        this.f15905a = kVar;
        this.f15906b = set;
        this.f15908d = new b();
    }

    @TargetApi(26)
    private static void f(Bitmap.Config config) {
        if (Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE) {
            throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + config + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
        }
    }

    @NonNull
    private static Bitmap g(int i10, int i11, @Nullable Bitmap.Config config) {
        if (config == null) {
            config = f15904k;
        }
        return Bitmap.createBitmap(i10, i11, config);
    }

    private void h() {
        if (Log.isLoggable("LruBitmapPool", 2)) {
            i();
        }
    }

    private void i() {
        Log.v("LruBitmapPool", "Hits=" + this.f15911g + ", misses=" + this.f15912h + ", puts=" + this.f15913i + ", evictions=" + this.f15914j + ", currentSize=" + this.f15910f + ", maxSize=" + this.f15909e + "\nStrategy=" + this.f15905a);
    }

    private void j() {
        q(this.f15909e);
    }

    @TargetApi(26)
    private static Set<Bitmap.Config> k() {
        HashSet hashSet = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int i10 = Build.VERSION.SDK_INT;
        hashSet.add((Object) null);
        if (i10 >= 26) {
            hashSet.remove(Bitmap.Config.HARDWARE);
        }
        return Collections.unmodifiableSet(hashSet);
    }

    private static k l() {
        return new m();
    }

    @Nullable
    private synchronized Bitmap m(int i10, int i11, @Nullable Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap c10;
        f(config);
        k kVar = this.f15905a;
        if (config != null) {
            config2 = config;
        } else {
            config2 = f15904k;
        }
        c10 = kVar.c(i10, i11, config2);
        if (c10 == null) {
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Missing bitmap=" + this.f15905a.d(i10, i11, config));
            }
            this.f15912h++;
        } else {
            this.f15911g++;
            this.f15910f -= (long) this.f15905a.e(c10);
            this.f15908d.c(c10);
            p(c10);
        }
        if (Log.isLoggable("LruBitmapPool", 2)) {
            Log.v("LruBitmapPool", "Get bitmap=" + this.f15905a.d(i10, i11, config));
        }
        h();
        return c10;
    }

    @TargetApi(19)
    private static void o(Bitmap bitmap) {
        bitmap.setPremultiplied(true);
    }

    private static void p(Bitmap bitmap) {
        bitmap.setHasAlpha(true);
        o(bitmap);
    }

    private synchronized void q(long j10) {
        while (this.f15910f > j10) {
            Bitmap removeLast = this.f15905a.removeLast();
            if (removeLast == null) {
                if (Log.isLoggable("LruBitmapPool", 5)) {
                    Log.w("LruBitmapPool", "Size mismatch, resetting");
                    i();
                }
                this.f15910f = 0;
                return;
            }
            this.f15908d.c(removeLast);
            this.f15910f -= (long) this.f15905a.e(removeLast);
            this.f15914j++;
            if (Log.isLoggable("LruBitmapPool", 3)) {
                Log.d("LruBitmapPool", "Evicting bitmap=" + this.f15905a.a(removeLast));
            }
            h();
            removeLast.recycle();
        }
    }

    @SuppressLint({"InlinedApi"})
    public void a(int i10) {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "trimMemory, level=" + i10);
        }
        if (i10 >= 40 || (Build.VERSION.SDK_INT >= 23 && i10 >= 20)) {
            d();
        } else if (i10 >= 20 || i10 == 15) {
            q(n() / 2);
        }
    }

    public synchronized void b(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                if (!bitmap.isRecycled()) {
                    if (bitmap.isMutable() && ((long) this.f15905a.e(bitmap)) <= this.f15909e) {
                        if (this.f15906b.contains(bitmap.getConfig())) {
                            int e10 = this.f15905a.e(bitmap);
                            this.f15905a.b(bitmap);
                            this.f15908d.a(bitmap);
                            this.f15913i++;
                            this.f15910f += (long) e10;
                            if (Log.isLoggable("LruBitmapPool", 2)) {
                                Log.v("LruBitmapPool", "Put bitmap in pool=" + this.f15905a.a(bitmap));
                            }
                            h();
                            j();
                            return;
                        }
                    }
                    if (Log.isLoggable("LruBitmapPool", 2)) {
                        Log.v("LruBitmapPool", "Reject bitmap from pool, bitmap: " + this.f15905a.a(bitmap) + ", is mutable: " + bitmap.isMutable() + ", is allowed config: " + this.f15906b.contains(bitmap.getConfig()));
                    }
                    bitmap.recycle();
                    return;
                }
                throw new IllegalStateException("Cannot pool recycled bitmap");
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            throw new NullPointerException("Bitmap must not be null");
        }
    }

    @NonNull
    public Bitmap c(int i10, int i11, Bitmap.Config config) {
        Bitmap m10 = m(i10, i11, config);
        if (m10 == null) {
            return g(i10, i11, config);
        }
        m10.eraseColor(0);
        return m10;
    }

    public void d() {
        if (Log.isLoggable("LruBitmapPool", 3)) {
            Log.d("LruBitmapPool", "clearMemory");
        }
        q(0);
    }

    @NonNull
    public Bitmap e(int i10, int i11, Bitmap.Config config) {
        Bitmap m10 = m(i10, i11, config);
        if (m10 == null) {
            return g(i10, i11, config);
        }
        return m10;
    }

    public long n() {
        return this.f15909e;
    }

    public j(long j10) {
        this(j10, l(), k());
    }
}
