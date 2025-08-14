package zf;

import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.b2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import zf.o;

public final class f implements o {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f40957b = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f40958a = "_";

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @NotNull
    public String getKey() {
        return this.f40958a;
    }

    public boolean staticTransformer() {
        return o.a.a(this);
    }

    @NotNull
    public String transform(@NotNull String str) {
        String str2;
        MfLobbyService n12 = MfLobbyService.n1();
        if (r.R(str, "title_", false, 2, (Object) null)) {
            String substring = str.substring(6);
            str2 = n12.X0("_." + substring + ".title");
        } else if (r.R(str, "sn_", false, 2, (Object) null)) {
            String substring2 = str.substring(3);
            str2 = n12.X0("_." + substring2 + ".sn");
        } else {
            str2 = String.valueOf(b2.k("_." + str, false, false, 4, (Object) null));
        }
        if (str2 == null) {
            return str;
        }
        return str2;
    }
}
