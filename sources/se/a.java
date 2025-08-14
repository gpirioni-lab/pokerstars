package se;

import androidx.annotation.NonNull;
import com.google.gson.GsonBuilder;
import com.pokerstars.mf.MfRAMService;
import okhttp3.OkHttpClient;
import retrofit2.v;
import we.j;
import we.n0;
import we.p1;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile b f28175a;

    @NonNull
    public static b a() {
        if (f28175a == null) {
            synchronized (a.class) {
                if (f28175a == null) {
                    b();
                }
            }
        }
        return f28175a;
    }

    private static void b() {
        OkHttpClient f10 = n0.f();
        String uri = MfRAMService.R1().D1().toString();
        j.f(p1.u(uri));
        f28175a = (b) new v.b().g(f10).b(uo.a.g(new GsonBuilder().setLenient().create())).c(uri).e().b(b.class);
    }
}
