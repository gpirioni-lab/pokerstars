package androidx.work;

import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.d;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class b {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    final Executor f7347a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    final Executor f7348b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    final b0 f7349c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    final k f7350d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    final w f7351e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    final androidx.core.util.a<Throwable> f7352f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    final androidx.core.util.a<Throwable> f7353g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    final String f7354h;

    /* renamed from: i  reason: collision with root package name */
    final int f7355i;

    /* renamed from: j  reason: collision with root package name */
    final int f7356j;

    /* renamed from: k  reason: collision with root package name */
    final int f7357k;

    /* renamed from: l  reason: collision with root package name */
    final int f7358l;

    /* renamed from: m  reason: collision with root package name */
    private final boolean f7359m;

    class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f7360a = new AtomicInteger(0);

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f7361b;

        a(boolean z10) {
            this.f7361b = z10;
        }

        public Thread newThread(Runnable runnable) {
            String str;
            if (this.f7361b) {
                str = "WM.task-";
            } else {
                str = "androidx.work-";
            }
            return new Thread(runnable, str + this.f7360a.incrementAndGet());
        }
    }

    /* renamed from: androidx.work.b$b  reason: collision with other inner class name */
    public static final class C0108b {

        /* renamed from: a  reason: collision with root package name */
        Executor f7363a;

        /* renamed from: b  reason: collision with root package name */
        b0 f7364b;

        /* renamed from: c  reason: collision with root package name */
        k f7365c;

        /* renamed from: d  reason: collision with root package name */
        Executor f7366d;

        /* renamed from: e  reason: collision with root package name */
        w f7367e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        androidx.core.util.a<Throwable> f7368f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        androidx.core.util.a<Throwable> f7369g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        String f7370h;

        /* renamed from: i  reason: collision with root package name */
        int f7371i = 4;

        /* renamed from: j  reason: collision with root package name */
        int f7372j = 0;

        /* renamed from: k  reason: collision with root package name */
        int f7373k = Integer.MAX_VALUE;

        /* renamed from: l  reason: collision with root package name */
        int f7374l = 20;

        @NonNull
        public b a() {
            return new b(this);
        }
    }

    public interface c {
        @NonNull
        b a();
    }

    b(@NonNull C0108b bVar) {
        Executor executor = bVar.f7363a;
        if (executor == null) {
            this.f7347a = a(false);
        } else {
            this.f7347a = executor;
        }
        Executor executor2 = bVar.f7366d;
        if (executor2 == null) {
            this.f7359m = true;
            this.f7348b = a(true);
        } else {
            this.f7359m = false;
            this.f7348b = executor2;
        }
        b0 b0Var = bVar.f7364b;
        if (b0Var == null) {
            this.f7349c = b0.c();
        } else {
            this.f7349c = b0Var;
        }
        k kVar = bVar.f7365c;
        if (kVar == null) {
            this.f7350d = k.c();
        } else {
            this.f7350d = kVar;
        }
        w wVar = bVar.f7367e;
        if (wVar == null) {
            this.f7351e = new d();
        } else {
            this.f7351e = wVar;
        }
        this.f7355i = bVar.f7371i;
        this.f7356j = bVar.f7372j;
        this.f7357k = bVar.f7373k;
        this.f7358l = bVar.f7374l;
        this.f7352f = bVar.f7368f;
        this.f7353g = bVar.f7369g;
        this.f7354h = bVar.f7370h;
    }

    @NonNull
    private Executor a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z10));
    }

    @NonNull
    private ThreadFactory b(boolean z10) {
        return new a(z10);
    }

    @Nullable
    public String c() {
        return this.f7354h;
    }

    @NonNull
    public Executor d() {
        return this.f7347a;
    }

    @Nullable
    public androidx.core.util.a<Throwable> e() {
        return this.f7352f;
    }

    @NonNull
    public k f() {
        return this.f7350d;
    }

    public int g() {
        return this.f7357k;
    }

    public int h() {
        if (Build.VERSION.SDK_INT == 23) {
            return this.f7358l / 2;
        }
        return this.f7358l;
    }

    public int i() {
        return this.f7356j;
    }

    public int j() {
        return this.f7355i;
    }

    @NonNull
    public w k() {
        return this.f7351e;
    }

    @Nullable
    public androidx.core.util.a<Throwable> l() {
        return this.f7353g;
    }

    @NonNull
    public Executor m() {
        return this.f7348b;
    }

    @NonNull
    public b0 n() {
        return this.f7349c;
    }
}
