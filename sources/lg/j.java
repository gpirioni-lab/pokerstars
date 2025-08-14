package lg;

import androidx.annotation.Nullable;
import eg.e;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;
import sg.c;
import sg.d;
import sg.g;

public class j implements i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public e f39265a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public String f39266b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f39267c;

    @Nullable
    public CookieJar a() {
        e eVar = this.f39265a;
        if (eVar == null) {
            return null;
        }
        return eVar.a();
    }

    @Nullable
    public String b() {
        e eVar = this.f39265a;
        return (eVar == null || this.f39267c) ? this.f39266b : eVar.f38311e;
    }

    @Nullable
    public d c() {
        e eVar = this.f39265a;
        if (eVar == null) {
            return null;
        }
        return eVar.c();
    }

    @Nullable
    public String d() {
        e eVar = this.f39265a;
        if (eVar == null) {
            return null;
        }
        return eVar.d();
    }

    @Nullable
    public OkHttpClient e() {
        e eVar = this.f39265a;
        if (eVar == null) {
            return null;
        }
        return eVar.e();
    }

    @Nullable
    public c getMethod() {
        e eVar = this.f39265a;
        if (eVar == null) {
            return null;
        }
        return eVar.getMethod();
    }

    @Nullable
    public g getProtocol() {
        e eVar = this.f39265a;
        if (eVar == null) {
            return null;
        }
        return eVar.getProtocol();
    }
}
