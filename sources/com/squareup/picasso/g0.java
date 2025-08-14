package com.squareup.picasso;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import com.google.android.exoplayer2.upstream.cache.CacheDataSink;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import okio.g;
import okio.h;

final class g0 {

    /* renamed from: a  reason: collision with root package name */
    static final StringBuilder f32273a = new StringBuilder();

    /* renamed from: b  reason: collision with root package name */
    private static final h f32274b = h.g("RIFF");

    /* renamed from: c  reason: collision with root package name */
    private static final h f32275c = h.g("WEBP");

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            sendMessageDelayed(obtainMessage(), 1000);
        }
    }

    private static class b extends Thread {
        b(Runnable runnable) {
            super(runnable);
        }

        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    static class c implements ThreadFactory {
        c() {
        }

        public Thread newThread(Runnable runnable) {
            return new b(runnable);
        }
    }

    @TargetApi(18)
    static long a(File file) {
        long j10;
        try {
            StatFs statFs = new StatFs(file.getAbsolutePath());
            j10 = (statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 50;
        } catch (IllegalArgumentException unused) {
            j10 = 5242880;
        }
        return Math.max(Math.min(j10, 52428800), CacheDataSink.DEFAULT_FRAGMENT_SIZE);
    }

    static int b(Context context) {
        boolean z10;
        int i10;
        ActivityManager activityManager = (ActivityManager) o(context, "activity");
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
        return (int) ((((long) i10) * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) / 7);
    }

    static void c() {
        if (!r()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    static void d() {
        if (r()) {
            throw new IllegalStateException("Method call should not happen from the main thread.");
        }
    }

    static <T> T e(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        throw new NullPointerException(str);
    }

    static File f(Context context) {
        File file = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    static String g(x xVar) {
        StringBuilder sb2 = f32273a;
        String h10 = h(xVar, sb2);
        sb2.setLength(0);
        return h10;
    }

    static String h(x xVar, StringBuilder sb2) {
        String str = xVar.f32366f;
        if (str != null) {
            sb2.ensureCapacity(str.length() + 50);
            sb2.append(xVar.f32366f);
        } else {
            Uri uri = xVar.f32364d;
            if (uri != null) {
                String uri2 = uri.toString();
                sb2.ensureCapacity(uri2.length() + 50);
                sb2.append(uri2);
            } else {
                sb2.ensureCapacity(50);
                sb2.append(xVar.f32365e);
            }
        }
        sb2.append(10);
        if (xVar.f32374n != 0.0f) {
            sb2.append("rotation:");
            sb2.append(xVar.f32374n);
            if (xVar.f32377q) {
                sb2.append('@');
                sb2.append(xVar.f32375o);
                sb2.append('x');
                sb2.append(xVar.f32376p);
            }
            sb2.append(10);
        }
        if (xVar.c()) {
            sb2.append("resize:");
            sb2.append(xVar.f32368h);
            sb2.append('x');
            sb2.append(xVar.f32369i);
            sb2.append(10);
        }
        if (xVar.f32370j) {
            sb2.append("centerCrop:");
            sb2.append(xVar.f32371k);
            sb2.append(10);
        } else if (xVar.f32372l) {
            sb2.append("centerInside");
            sb2.append(10);
        }
        List<f0> list = xVar.f32367g;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append(xVar.f32367g.get(i10).a());
                sb2.append(10);
            }
        }
        return sb2.toString();
    }

    static void i(Looper looper) {
        a aVar = new a(looper);
        aVar.sendMessageDelayed(aVar.obtainMessage(), 1000);
    }

    static int j(Bitmap bitmap) {
        int allocationByteCount = bitmap.getAllocationByteCount();
        if (allocationByteCount >= 0) {
            return allocationByteCount;
        }
        throw new IllegalStateException("Negative size: " + bitmap);
    }

    static String k(c cVar) {
        return l(cVar, "");
    }

    static String l(c cVar, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        a h10 = cVar.h();
        if (h10 != null) {
            sb2.append(h10.f32194b.d());
        }
        List<a> i10 = cVar.i();
        if (i10 != null) {
            int size = i10.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (i11 > 0 || h10 != null) {
                    sb2.append(", ");
                }
                sb2.append(i10.get(i11).f32194b.d());
            }
        }
        return sb2.toString();
    }

    static int m(Resources resources, x xVar) throws FileNotFoundException {
        Uri uri;
        int i10 = xVar.f32365e;
        if (i10 != 0 || (uri = xVar.f32364d) == null) {
            return i10;
        }
        String authority = uri.getAuthority();
        if (authority != null) {
            List<String> pathSegments = xVar.f32364d.getPathSegments();
            if (pathSegments == null || pathSegments.isEmpty()) {
                throw new FileNotFoundException("No path segments: " + xVar.f32364d);
            } else if (pathSegments.size() == 1) {
                try {
                    return Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Last path segment is not a resource ID: " + xVar.f32364d);
                }
            } else if (pathSegments.size() == 2) {
                return resources.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            } else {
                throw new FileNotFoundException("More than two path segments: " + xVar.f32364d);
            }
        } else {
            throw new FileNotFoundException("No package provided: " + xVar.f32364d);
        }
    }

    static Resources n(Context context, x xVar) throws FileNotFoundException {
        Uri uri;
        if (xVar.f32365e != 0 || (uri = xVar.f32364d) == null) {
            return context.getResources();
        }
        String authority = uri.getAuthority();
        if (authority != null) {
            try {
                return context.getPackageManager().getResourcesForApplication(authority);
            } catch (PackageManager.NameNotFoundException unused) {
                throw new FileNotFoundException("Unable to obtain resources for package: " + xVar.f32364d);
            }
        } else {
            throw new FileNotFoundException("No package provided: " + xVar.f32364d);
        }
    }

    static <T> T o(Context context, String str) {
        return context.getSystemService(str);
    }

    static boolean p(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    static boolean q(Context context) {
        try {
            if (Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0) {
                return true;
            }
            return false;
        } catch (NullPointerException | SecurityException unused) {
            return false;
        }
    }

    static boolean r() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    static boolean s(g gVar) throws IOException {
        if (!gVar.P(0, f32274b) || !gVar.P(8, f32275c)) {
            return false;
        }
        return true;
    }

    static void t(String str, String str2, String str3) {
        u(str, str2, str3, "");
    }

    static void u(String str, String str2, String str3, String str4) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", new Object[]{str, str2, str3, str4}));
    }
}
