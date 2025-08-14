package k4;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.StatFs;
import androidx.core.content.a;
import com.pokerstars.mpbba.impl.utils.NetworkHandler;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\nJ\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fJ\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\u0013\u001a\u00020\u000fR\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lk4/m;", "", "", "width", "height", "Landroid/graphics/Bitmap$Config;", "config", "a", "Landroid/content/Context;", "context", "Ljava/io/File;", "g", "cacheDirectory", "", "c", "", "percentage", "b", "e", "f", "d", "()Landroid/graphics/Bitmap$Config;", "DEFAULT_BITMAP_CONFIG", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public static final m f11864a = new m();

    private m() {
    }

    public final int a(int i10, int i11, Bitmap.Config config) {
        return i10 * i11 * a.b(config);
    }

    public final long b(@NotNull Context context, double d10) {
        int i10;
        boolean z10;
        try {
            Object systemService = a.getSystemService(context, ActivityManager.class);
            if (systemService != null) {
                ActivityManager activityManager = (ActivityManager) systemService;
                if ((context.getApplicationInfo().flags & 1048576) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i10 = activityManager.getLargeMemoryClass();
                } else {
                    i10 = activityManager.getMemoryClass();
                }
                double d11 = (double) 1024;
                return (long) (d10 * ((double) i10) * d11 * d11);
            }
            throw new IllegalStateException(("System service of type " + ActivityManager.class + " was not found.").toString());
        } catch (Exception unused) {
            i10 = 256;
        }
    }

    public final long c(@NotNull File file) {
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            return m.l((long) (0.02d * ((double) statFs.getBlockCountLong()) * ((double) statFs.getBlockSizeLong())), NetworkHandler.DISK_CACHE_SIZE, 262144000);
        } catch (Exception unused) {
            return NetworkHandler.DISK_CACHE_SIZE;
        }
    }

    @NotNull
    public final Bitmap.Config d() {
        return Build.VERSION.SDK_INT >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public final double e(@NotNull Context context) {
        boolean z10;
        try {
            Object systemService = a.getSystemService(context, ActivityManager.class);
            if (systemService != null) {
                if (((ActivityManager) systemService).isLowRamDevice()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return 0.15d;
                }
                return 0.2d;
            }
            throw new IllegalStateException(("System service of type " + ActivityManager.class + " was not found.").toString());
        } catch (Exception unused) {
            return 0.2d;
        }
    }

    public final double f() {
        return Build.VERSION.SDK_INT >= 24 ? 0.0d : 0.5d;
    }

    @NotNull
    public final File g(@NotNull Context context) {
        File file = new File(context.getCacheDir(), "image_cache");
        file.mkdirs();
        return file;
    }
}
