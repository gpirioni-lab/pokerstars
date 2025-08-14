package x4;

import android.util.Log;
import java.util.HashSet;
import java.util.Set;
import l4.m0;

public class e implements m0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f16135a = new HashSet();

    public void a(String str) {
        d(str, (Throwable) null);
    }

    public void b(String str, Throwable th2) {
        if (l4.e.f11925a) {
            Log.d("LOTTIE", str, th2);
        }
    }

    public void c(String str) {
        e(str, (Throwable) null);
    }

    public void d(String str, Throwable th2) {
        Set<String> set = f16135a;
        if (!set.contains(str)) {
            Log.w("LOTTIE", str, th2);
            set.add(str);
        }
    }

    public void e(String str, Throwable th2) {
        if (l4.e.f11925a) {
            Log.d("LOTTIE", str, th2);
        }
    }
}
