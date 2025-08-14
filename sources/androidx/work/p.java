package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;

public abstract class p {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f7728a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static volatile p f7729b = null;

    /* renamed from: c  reason: collision with root package name */
    private static final int f7730c = 20;

    public static class a extends p {

        /* renamed from: d  reason: collision with root package name */
        private final int f7731d;

        public a(int i10) {
            super(i10);
            this.f7731d = i10;
        }

        public void a(@NonNull String str, @NonNull String str2) {
            if (this.f7731d <= 3) {
                Log.d(str, str2);
            }
        }

        public void b(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
            if (this.f7731d <= 3) {
                Log.d(str, str2, th2);
            }
        }

        public void c(@NonNull String str, @NonNull String str2) {
            if (this.f7731d <= 6) {
                Log.e(str, str2);
            }
        }

        public void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
            if (this.f7731d <= 6) {
                Log.e(str, str2, th2);
            }
        }

        public void f(@NonNull String str, @NonNull String str2) {
            if (this.f7731d <= 4) {
                Log.i(str, str2);
            }
        }

        public void g(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
            if (this.f7731d <= 4) {
                Log.i(str, str2, th2);
            }
        }

        public void j(@NonNull String str, @NonNull String str2) {
            if (this.f7731d <= 2) {
                Log.v(str, str2);
            }
        }

        public void k(@NonNull String str, @NonNull String str2) {
            if (this.f7731d <= 5) {
                Log.w(str, str2);
            }
        }

        public void l(@NonNull String str, @NonNull String str2, @NonNull Throwable th2) {
            if (this.f7731d <= 5) {
                Log.w(str, str2, th2);
            }
        }
    }

    public p(int i10) {
    }

    @NonNull
    public static p e() {
        p pVar;
        synchronized (f7728a) {
            if (f7729b == null) {
                f7729b = new a(3);
            }
            pVar = f7729b;
        }
        return pVar;
    }

    public static void h(@NonNull p pVar) {
        synchronized (f7728a) {
            f7729b = pVar;
        }
    }

    @NonNull
    public static String i(@NonNull String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f7730c;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    public abstract void a(@NonNull String str, @NonNull String str2);

    public abstract void b(@NonNull String str, @NonNull String str2, @NonNull Throwable th2);

    public abstract void c(@NonNull String str, @NonNull String str2);

    public abstract void d(@NonNull String str, @NonNull String str2, @NonNull Throwable th2);

    public abstract void f(@NonNull String str, @NonNull String str2);

    public abstract void g(@NonNull String str, @NonNull String str2, @NonNull Throwable th2);

    public abstract void j(@NonNull String str, @NonNull String str2);

    public abstract void k(@NonNull String str, @NonNull String str2);

    public abstract void l(@NonNull String str, @NonNull String str2, @NonNull Throwable th2);
}
