package y5;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import n6.j;
import r5.f;

public class g implements f {

    /* renamed from: b  reason: collision with root package name */
    private final h f16269b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final URL f16270c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f16271d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private String f16272e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private URL f16273f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private volatile byte[] f16274g;

    /* renamed from: h  reason: collision with root package name */
    private int f16275h;

    public g(URL url) {
        this(url, h.f16277b);
    }

    private byte[] d() {
        if (this.f16274g == null) {
            this.f16274g = c().getBytes(f.f14270a);
        }
        return this.f16274g;
    }

    private String f() {
        if (TextUtils.isEmpty(this.f16272e)) {
            String str = this.f16271d;
            if (TextUtils.isEmpty(str)) {
                str = ((URL) j.d(this.f16270c)).toString();
            }
            this.f16272e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f16272e;
    }

    private URL g() throws MalformedURLException {
        if (this.f16273f == null) {
            this.f16273f = new URL(f());
        }
        return this.f16273f;
    }

    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(d());
    }

    public String c() {
        String str = this.f16271d;
        return str != null ? str : ((URL) j.d(this.f16270c)).toString();
    }

    public Map<String, String> e() {
        return this.f16269b.getHeaders();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (!c().equals(gVar.c()) || !this.f16269b.equals(gVar.f16269b)) {
            return false;
        }
        return true;
    }

    public URL h() throws MalformedURLException {
        return g();
    }

    public int hashCode() {
        if (this.f16275h == 0) {
            int hashCode = c().hashCode();
            this.f16275h = hashCode;
            this.f16275h = (hashCode * 31) + this.f16269b.hashCode();
        }
        return this.f16275h;
    }

    public String toString() {
        return c();
    }

    public g(String str) {
        this(str, h.f16277b);
    }

    public g(URL url, h hVar) {
        this.f16270c = (URL) j.d(url);
        this.f16271d = null;
        this.f16269b = (h) j.d(hVar);
    }

    public g(String str, h hVar) {
        this.f16270c = null;
        this.f16271d = j.b(str);
        this.f16269b = (h) j.d(hVar);
    }
}
