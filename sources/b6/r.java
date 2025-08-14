package b6;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.File;

public final class r {

    /* renamed from: d  reason: collision with root package name */
    private static final File f8180d = new File("/proc/self/fd");

    /* renamed from: e  reason: collision with root package name */
    private static volatile int f8181e = 700;

    /* renamed from: f  reason: collision with root package name */
    private static volatile int f8182f = 128;

    /* renamed from: g  reason: collision with root package name */
    private static volatile r f8183g;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f8184a = d();

    /* renamed from: b  reason: collision with root package name */
    private int f8185b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f8186c = true;

    @VisibleForTesting
    r() {
    }

    public static r a() {
        if (f8183g == null) {
            synchronized (r.class) {
                if (f8183g == null) {
                    f8183g = new r();
                }
            }
        }
        return f8183g;
    }

    private synchronized boolean b() {
        boolean z10 = true;
        int i10 = this.f8185b + 1;
        this.f8185b = i10;
        if (i10 >= 50) {
            this.f8185b = 0;
            int length = f8180d.list().length;
            if (length >= f8181e) {
                z10 = false;
            }
            this.f8186c = z10;
            if (!z10 && Log.isLoggable("Downsampler", 5)) {
                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + f8181e);
            }
        }
        return this.f8186c;
    }

    private static boolean d() {
        String str = Build.MODEL;
        if (str == null || str.length() < 7) {
            return true;
        }
        String substring = str.substring(0, 7);
        substring.hashCode();
        char c10 = 65535;
        switch (substring.hashCode()) {
            case -1398613787:
                if (substring.equals("SM-A520")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1398431166:
                if (substring.equals("SM-G930")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1398431161:
                if (substring.equals("SM-G935")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1398431073:
                if (substring.equals("SM-G960")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1398431068:
                if (substring.equals("SM-G965")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1398343746:
                if (substring.equals("SM-J720")) {
                    c10 = 5;
                    break;
                }
                break;
            case -1398222624:
                if (substring.equals("SM-N935")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                if (Build.VERSION.SDK_INT != 26) {
                    return true;
                }
                return false;
            default:
                return true;
        }
    }

    public boolean c(int i10, int i11, boolean z10, boolean z11) {
        if (!z10 || !this.f8184a || Build.VERSION.SDK_INT < 26 || z11 || i10 < f8182f || i11 < f8182f || !b()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    @TargetApi(26)
    public boolean e(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean c10 = c(i10, i11, z10, z11);
        if (c10) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return c10;
    }
}
