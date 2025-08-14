package te;

import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.common.net.HttpHeaders;
import java.util.Map;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import sk.y;
import xo.j;
import xo.o;

public interface b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28412a = a.f28413a;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f28413a = new a();

        private a() {
        }

        @NotNull
        public final Map<String, String> a(String str) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = y.a("Content-Type", "application/json");
            pairArr[1] = y.a("x-sw-version", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            if (str == null) {
                str = "";
            }
            pairArr[2] = y.a(HttpHeaders.ORIGIN, str);
            return n0.l(pairArr);
        }
    }

    @NotNull
    @o("/api/v1-preview/tierupdown")
    retrofit2.b<String> a(@NotNull @j Map<String, String> map, @NotNull @xo.a String str);
}
