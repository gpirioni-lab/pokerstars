package tj;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import rj.m;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final m f40003a = sj.a.d(new C0696a());

    /* renamed from: tj.a$a  reason: collision with other inner class name */
    static class C0696a implements Callable<m> {
        C0696a() {
        }

        /* renamed from: a */
        public m call() throws Exception {
            return b.f40004a;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        static final m f40004a = new c(new Handler(Looper.getMainLooper()), false);
    }

    public static m a() {
        return sj.a.e(f40003a);
    }
}
