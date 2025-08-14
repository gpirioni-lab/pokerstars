package eg;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import lg.i;
import okhttp3.CookieJar;
import okhttp3.OkHttpClient;
import sg.c;
import sg.d;
import sg.g;

public class e implements i, a {

    /* renamed from: h  reason: collision with root package name */
    private static final String f38306h = e.class.getSimpleName();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f38307a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private c f38308b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private g f38309c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public d f38310d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    public String f38311e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public OkHttpClient f38312f;

    /* renamed from: g  reason: collision with root package name */
    public CookieJar f38313g;

    public e(@NonNull String str, @NonNull c cVar) {
        Objects.requireNonNull(cVar);
        this.f38308b = cVar;
        Objects.requireNonNull(str);
        String scheme = Uri.parse(str).getScheme();
        if (scheme == null) {
            this.f38309c = g.HTTPS;
            this.f38307a = "https://" + str;
        } else if (scheme.equals("http")) {
            this.f38309c = g.HTTP;
            this.f38307a = str;
        } else if (!scheme.equals("https")) {
            this.f38309c = g.HTTPS;
            this.f38307a = "https://" + str;
        } else {
            this.f38309c = g.HTTPS;
            this.f38307a = str;
        }
    }

    @Nullable
    public CookieJar a() {
        return this.f38313g;
    }

    @Nullable
    public String b() {
        return this.f38311e;
    }

    @Nullable
    public d c() {
        return this.f38310d;
    }

    @Nullable
    public String d() {
        return this.f38307a;
    }

    @Nullable
    public OkHttpClient e() {
        return this.f38312f;
    }

    @Nullable
    public c getMethod() {
        return this.f38308b;
    }

    @Nullable
    public g getProtocol() {
        return this.f38309c;
    }
}
