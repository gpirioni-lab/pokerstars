package se;

import com.google.common.net.HttpHeaders;
import java.util.Map;
import le.s0;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import sk.y;
import xo.f;
import xo.j;
import xo.u;

public interface n1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28257a = a.f28258a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28258a = new a();

        private a() {
        }

        @NotNull
        public final String a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            return "WBID=" + str + "; SBSG=" + str3 + "; SBTK=" + str2 + ";";
        }

        @NotNull
        public final Map<String, String> b(@NotNull String str, @NotNull String str2) {
            return n0.l(y.a("Content-Type", "application/x-www-form-urlencoded"), y.a(HttpHeaders.COOKIE, str), y.a(HttpHeaders.ORIGIN, str2));
        }
    }

    @NotNull
    @f
    b<s0> a(@NotNull @xo.y String str, @NotNull @j Map<String, String> map, @NotNull @u Map<String, String> map2);
}
