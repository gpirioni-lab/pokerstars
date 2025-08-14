package w5;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final int f15986a;

    /* renamed from: b  reason: collision with root package name */
    private final int f15987b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f15988c;

    /* renamed from: d  reason: collision with root package name */
    private final int f15989d;

    public static final class a {

        /* renamed from: i  reason: collision with root package name */
        static final int f15990i = (Build.VERSION.SDK_INT < 26 ? 4 : 1);

        /* renamed from: a  reason: collision with root package name */
        final Context f15991a;

        /* renamed from: b  reason: collision with root package name */
        ActivityManager f15992b;

        /* renamed from: c  reason: collision with root package name */
        c f15993c;

        /* renamed from: d  reason: collision with root package name */
        float f15994d = 2.0f;

        /* renamed from: e  reason: collision with root package name */
        float f15995e = ((float) f15990i);

        /* renamed from: f  reason: collision with root package name */
        float f15996f = 0.4f;

        /* renamed from: g  reason: collision with root package name */
        float f15997g = 0.33f;

        /* renamed from: h  reason: collision with root package name */
        int f15998h = 4194304;

        public a(Context context) {
            this.f15991a = context;
            this.f15992b = (ActivityManager) context.getSystemService("activity");
            this.f15993c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && i.e(this.f15992b)) {
                this.f15995e = 0.0f;
            }
        }

        public i a() {
            return new i(this);
        }
    }

    private static final class b implements c {

        /* renamed from: a  reason: collision with root package name */
        private final DisplayMetrics f15999a;

        b(DisplayMetrics displayMetrics) {
            this.f15999a = displayMetrics;
        }

        public int a() {
            return this.f15999a.heightPixels;
        }

        public int b() {
            return this.f15999a.widthPixels;
        }
    }

    interface c {
        int a();

        int b();
    }

    i(a aVar) {
        int i10;
        boolean z10;
        this.f15988c = aVar.f15991a;
        if (e(aVar.f15992b)) {
            i10 = aVar.f15998h / 2;
        } else {
            i10 = aVar.f15998h;
        }
        this.f15989d = i10;
        int c10 = c(aVar.f15992b, aVar.f15996f, aVar.f15997g);
        float b10 = (float) (aVar.f15993c.b() * aVar.f15993c.a() * 4);
        int round = Math.round(aVar.f15995e * b10);
        int round2 = Math.round(b10 * aVar.f15994d);
        int i11 = c10 - i10;
        int i12 = round2 + round;
        if (i12 <= i11) {
            this.f15987b = round2;
            this.f15986a = round;
        } else {
            float f10 = (float) i11;
            float f11 = aVar.f15995e;
            float f12 = aVar.f15994d;
            float f13 = f10 / (f11 + f12);
            this.f15987b = Math.round(f12 * f13);
            this.f15986a = Math.round(f13 * aVar.f15995e);
        }
        if (Log.isLoggable("MemorySizeCalculator", 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(f(this.f15987b));
            sb2.append(", pool size: ");
            sb2.append(f(this.f15986a));
            sb2.append(", byte array size: ");
            sb2.append(f(i10));
            sb2.append(", memory class limited? ");
            if (i12 > c10) {
                z10 = true;
            } else {
                z10 = false;
            }
            sb2.append(z10);
            sb2.append(", max size: ");
            sb2.append(f(c10));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f15992b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(e(aVar.f15992b));
            Log.d("MemorySizeCalculator", sb2.toString());
        }
    }

    private static int c(ActivityManager activityManager, float f10, float f11) {
        boolean e10 = e(activityManager);
        float memoryClass = (float) (activityManager.getMemoryClass() * 1024 * 1024);
        if (e10) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    @TargetApi(19)
    static boolean e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    private String f(int i10) {
        return Formatter.formatFileSize(this.f15988c, (long) i10);
    }

    public int a() {
        return this.f15989d;
    }

    public int b() {
        return this.f15986a;
    }

    public int d() {
        return this.f15987b;
    }
}
