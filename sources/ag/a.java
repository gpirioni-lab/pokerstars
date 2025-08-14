package ag;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRWebTokenType;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import we.p1;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29155a = new a();

    /* renamed from: ag.a$a  reason: collision with other inner class name */
    public static final class C0460a implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f29156a;

        C0460a(a1 a1Var) {
            this.f29156a = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !(obj2 instanceof JsonObject)) {
                a1 a1Var = this.f29156a;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JsonElement jsonElement = (JsonElement) obj2;
            linkedHashMap.put("u", p1.C(w1.z(jsonElement, "u")));
            linkedHashMap.put("token", p1.C(w1.z(jsonElement, "token")));
            linkedHashMap.put("signature", p1.C(w1.z(jsonElement, "signature")));
            this.f29156a.a((Object) null, linkedHashMap, (Error) null);
        }
    }

    public static final class b implements a1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MfRAMService f29157a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PYRWebTokenType f29158b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ a1 f29159c;

        b(MfRAMService mfRAMService, PYRWebTokenType pYRWebTokenType, a1 a1Var) {
            this.f29157a = mfRAMService;
            this.f29158b = pYRWebTokenType;
            this.f29159c = a1Var;
        }

        public void a(Object obj, Object obj2, Error error) {
            String str;
            if (error != null || !this.f29157a.B3()) {
                a1 a1Var = this.f29159c;
                if (error != null) {
                    str = error.getErrStr();
                } else {
                    str = null;
                }
                a1Var.a((Object) null, (Object) null, new Error(-1, str));
                return;
            }
            this.f29159c.a((Object) null, this.f29157a.w1(this.f29158b), (Error) null);
        }
    }

    private a() {
    }

    public final void a(@NotNull a1 a1Var) {
        if (MfRAMService.R1().B3()) {
            b(new C0460a(a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }

    public final void b(@NotNull a1 a1Var) {
        MfRAMService R1 = MfRAMService.R1();
        PYRWebTokenType pYRWebTokenType = PYRWebTokenType.PYRT_RationalWebServices;
        if (R1.B3()) {
            MfRAMService.R1().v1(pYRWebTokenType, true, new b(R1, pYRWebTokenType, a1Var));
        } else {
            a1Var.a((Object) null, (Object) null, new Error(-1, "Not logged in!"));
        }
    }
}
