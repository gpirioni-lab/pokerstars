package se;

import android.net.Uri;
import com.google.gson.GsonBuilder;
import com.pokerstars.mf.MfRAMService;
import okhttp3.OkHttpClient;
import retrofit2.v;
import uo.a;
import we.j;
import we.n0;
import we.p1;

public class l1 {

    /* renamed from: a  reason: collision with root package name */
    private static final l1 f28251a = new l1();

    /* renamed from: b  reason: collision with root package name */
    private static volatile m1 f28252b;

    private l1() {
    }

    public static m1 a() {
        if (f28252b == null) {
            synchronized (l1.class) {
                if (f28252b == null) {
                    b();
                }
            }
        }
        return f28252b;
    }

    private static void b() {
        String str;
        OkHttpClient f10 = n0.f();
        Uri G1 = MfRAMService.R1().G1();
        if (G1 != null) {
            str = G1.toString();
        } else {
            str = "";
        }
        j.f(p1.u(str));
        f28252b = (m1) new v.b().g(f10).b(a.g(new GsonBuilder().setLenient().create())).c(str).e().b(m1.class);
    }
}
