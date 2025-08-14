package wf;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.a1;
import com.pokerstars.mf.w1;
import com.pokerstars.mpsrv.Error;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import retrofit2.d;
import retrofit2.u;
import se.r0;
import we.p1;

public final class c0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c0 f40605a = new c0();

    public static final class a implements d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a1 f40606a;

        a(a1 a1Var) {
            this.f40606a = a1Var;
        }

        public void onFailure(@NotNull retrofit2.b<JsonObject> bVar, @NotNull Throwable th2) {
            a1 a1Var = this.f40606a;
            Request request = bVar.request();
            a1Var.a((Object) null, (Object) null, new Error(-1, "Cannot fetch data from URL: " + request));
        }

        public void onResponse(@NotNull retrofit2.b<JsonObject> bVar, @NotNull u<JsonObject> uVar) {
            if (uVar.f()) {
                this.f40606a.a((Object) null, uVar.a(), (Error) null);
            } else if (uVar.b() == 408) {
                this.f40606a.a((Object) null, (Object) null, (Error) null);
            } else {
                a1 a1Var = this.f40606a;
                a1Var.a((Object) null, (Object) null, new Error(-1, "Cannot fetch data from URL: " + uVar));
            }
        }
    }

    static final class b extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f40607l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ a1 f40608m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, a1 a1Var) {
            super(1);
            this.f40607l = str;
            this.f40608m = a1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (z10) {
                String X0 = MfLobbyService.n1().X0("italy_birth_place_suffix");
                if (X0 == null) {
                    X0 = "";
                }
                c0.f40605a.b(q0.f40701a.g(X0), this.f40607l, this.f40608m);
                return;
            }
            this.f40608m.a((Object) null, (Object) null, (Error) null);
        }
    }

    static final class c extends t implements Function1<Boolean, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f40609l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ a1 f40610m;

        public static final class a implements a1 {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ a1 f40611a;

            a(a1 a1Var) {
                this.f40611a = a1Var;
            }

            public void a(Object obj, Object obj2, Error error) {
                if (error != null || !(obj2 instanceof JsonObject)) {
                    this.f40611a.a((Object) null, Boolean.FALSE, (Error) null);
                    return;
                }
                JsonObject L = w1.L((JsonElement) obj2);
                String O = w1.O(L.get("status"), "");
                boolean I = w1.I(L.get("unique"), false);
                if (!Intrinsics.a(O, FirebaseAnalytics.Param.SUCCESS) || !I) {
                    this.f40611a.a((Object) null, Boolean.FALSE, (Error) null);
                } else {
                    this.f40611a.a((Object) null, Boolean.TRUE, (Error) null);
                }
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, a1 a1Var) {
            super(1);
            this.f40609l = str;
            this.f40610m = a1Var;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Boolean) obj).booleanValue());
            return Unit.f39065a;
        }

        public final void invoke(boolean z10) {
            if (z10) {
                String X0 = MfLobbyService.n1().X0("fiscal_code_suffix");
                if (X0 == null) {
                    X0 = "";
                }
                c0.f40605a.b(q0.f40701a.g(X0), this.f40609l, new a(this.f40610m));
                return;
            }
            this.f40610m.a((Object) null, (Object) null, (Error) null);
        }
    }

    private c0() {
    }

    /* access modifiers changed from: private */
    public final void b(String str, String str2, a1 a1Var) {
        r0.f0().b(p1.C(q0.f40701a.k()), str, str2).enqueue(new a(a1Var));
    }

    public final void c(@NotNull String str, @NotNull a1 a1Var) {
        q0.f40701a.f(new b(str, a1Var));
    }

    public final void d(@NotNull String str, @NotNull a1 a1Var) {
        q0.f40701a.f(new c(str, a1Var));
    }
}
