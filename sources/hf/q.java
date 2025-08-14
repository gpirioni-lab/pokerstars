package hf;

import android.webkit.URLUtil;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.g9;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import nf.d;
import org.jetbrains.annotations.NotNull;

public final class q extends b {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f38636c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f38637a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f38638b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final JsonObject a(@NotNull JsonObject jsonObject) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("uuid", "action-generic-open-url");
            jsonObject2.add("d", jsonObject);
            return jsonObject2;
        }
    }

    public static final class b implements a1 {
        b() {
        }

        public void a(Object obj, Object obj2, Error error) {
            if (g9.o(error, obj2)) {
                d.o(obj2);
            }
        }
    }

    public q(@NotNull JsonObject jsonObject) {
        String str;
        JsonObject u10 = w1.u(jsonObject, "d");
        if (u10.has("resolverTag")) {
            str = w1.z(u10, "resolverTag");
        } else {
            str = w1.z(u10, "d");
        }
        this.f38637a = str;
        this.f38638b = w1.I(u10.get("login"), false);
    }

    /* access modifiers changed from: protected */
    public void a(Fragment fragment) {
        if (this.f38638b && !MfRAMService.R1().B3()) {
            i.q(this, fragment);
        } else if (URLUtil.isValidUrl(this.f38637a)) {
            d.o(this.f38637a);
        } else {
            String str = this.f38637a;
            if (str != null) {
                g9.n().z(str, PYRWebTokenType.PYRT_None, true, new b());
            }
        }
    }
}
