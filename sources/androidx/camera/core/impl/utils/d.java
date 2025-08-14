package androidx.camera.core.impl.utils;

import android.os.Build;
import android.util.CloseGuard;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.i;

@RequiresApi
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final b f2405a;

    @RequiresApi
    static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        private final CloseGuard f2406a = new CloseGuard();

        a() {
        }

        public void a(@NonNull String str) {
            this.f2406a.open(str);
        }

        public void b() {
            this.f2406a.warnIfOpen();
        }

        public void close() {
            this.f2406a.close();
        }
    }

    private interface b {
        void a(@NonNull String str);

        void b();

        void close();
    }

    static final class c implements b {
        c() {
        }

        public void a(@NonNull String str) {
            i.h(str, "CloseMethodName must not be null.");
        }

        public void b() {
        }

        public void close() {
        }
    }

    private d(b bVar) {
        this.f2405a = bVar;
    }

    @NonNull
    public static d b() {
        if (Build.VERSION.SDK_INT >= 30) {
            return new d(new a());
        }
        return new d(new c());
    }

    public void a() {
        this.f2405a.close();
    }

    public void c(@NonNull String str) {
        this.f2405a.a(str);
    }

    public void d() {
        this.f2405a.b();
    }
}
