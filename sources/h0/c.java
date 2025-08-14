package h0;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

public class c extends f {

    /* renamed from: c  reason: collision with root package name */
    private static volatile c f11547c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private static final Executor f11548d = new a();
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private static final Executor f11549e = new b();
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private f f11550a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final f f11551b;

    private c() {
        d dVar = new d();
        this.f11551b = dVar;
        this.f11550a = dVar;
    }

    @NonNull
    public static Executor f() {
        return f11549e;
    }

    @NonNull
    public static c g() {
        if (f11547c != null) {
            return f11547c;
        }
        synchronized (c.class) {
            if (f11547c == null) {
                f11547c = new c();
            }
        }
        return f11547c;
    }

    public void a(@NonNull Runnable runnable) {
        this.f11550a.a(runnable);
    }

    public boolean b() {
        return this.f11550a.b();
    }

    public void c(@NonNull Runnable runnable) {
        this.f11550a.c(runnable);
    }
}
