package se;

import java.util.Map;
import le.q;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.b;
import sk.y;
import xo.j;
import xo.o;

public interface j1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28239a = a.f28240a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28240a = new a();

        private a() {
        }

        @NotNull
        public final Map<String, String> a() {
            return n0.l(y.a("Content-Type", "application/x-www-form-urlencoded"), y.a("X-FI-PS-APP-TYPE-ID", "32768"));
        }
    }

    @NotNull
    @o
    b<ResponseBody> a(@NotNull @xo.y String str, @NotNull @j Map<String, String> map, @NotNull @xo.a String str2);

    @NotNull
    @o
    b<q> b(@NotNull @xo.y String str, @NotNull @j Map<String, String> map, @NotNull @xo.a String str2);
}
