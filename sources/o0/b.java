package o0;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final a f13117a;

    interface a {
        void a(long j10);

        void b(@NonNull Surface surface);

        void c(@Nullable String str);

        @Nullable
        String d();

        void e();

        @Nullable
        Object f();

        @Nullable
        Surface getSurface();
    }

    public b(int i10, @NonNull Surface surface) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            this.f13117a = new i(i10, surface);
        } else if (i11 >= 28) {
            this.f13117a = new h(i10, surface);
        } else if (i11 >= 26) {
            this.f13117a = new f(i10, surface);
        } else if (i11 >= 24) {
            this.f13117a = new c(i10, surface);
        } else {
            this.f13117a = new j(surface);
        }
    }

    @Nullable
    public static b h(@Nullable Object obj) {
        a aVar;
        if (obj == null) {
            return null;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            aVar = i.k((OutputConfiguration) obj);
        } else if (i10 >= 28) {
            aVar = h.j((OutputConfiguration) obj);
        } else if (i10 >= 26) {
            aVar = f.i((OutputConfiguration) obj);
        } else if (i10 >= 24) {
            aVar = c.h((OutputConfiguration) obj);
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return null;
        }
        return new b(aVar);
    }

    public void a(@NonNull Surface surface) {
        this.f13117a.b(surface);
    }

    public void b() {
        this.f13117a.e();
    }

    @Nullable
    public String c() {
        return this.f13117a.d();
    }

    @Nullable
    public Surface d() {
        return this.f13117a.getSurface();
    }

    public void e(@Nullable String str) {
        this.f13117a.c(str);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f13117a.equals(((b) obj).f13117a);
    }

    public void f(long j10) {
        this.f13117a.a(j10);
    }

    @Nullable
    public Object g() {
        return this.f13117a.f();
    }

    public int hashCode() {
        return this.f13117a.hashCode();
    }

    private b(@NonNull a aVar) {
        this.f13117a = aVar;
    }
}
