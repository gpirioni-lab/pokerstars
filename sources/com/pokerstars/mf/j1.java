package com.pokerstars.mf;

import androidx.fragment.app.Fragment;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.JsonObject;
import com.pokerstars.mf.y6;
import com.pokerstars.mpsrv.LicenseMismatchInfo;
import com.pokerstars.mpsrv.UserInfo;
import com.urbanairship.util.Attributes;
import hf.i;
import hf.u0;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import org.jetbrains.annotations.NotNull;
import tf.q;
import we.p1;
import we.q0;

public final class j1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final j1 f31238a = new j1();

    /* renamed from: b  reason: collision with root package name */
    private static MfDialogServiceDelegate f31239b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap<String, Boolean> f31240c = new HashMap<>();

    public static final class a extends MfDialogServiceDelegate {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f31241a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f31242b;

        a(int i10, String str) {
            this.f31241a = i10;
            this.f31242b = str;
        }

        public void c(int i10, @NotNull String str) {
            if (i10 == this.f31241a && Intrinsics.a(str, "EVENT_LEAVE_ACCEPTED")) {
                String A = w1.A(MfLobbyService.n1().h2(this.f31242b), "migration", q.f39874p0.c().o());
                if (p1.u(A)) {
                    f0.A0().w1(A);
                }
            }
        }
    }

    private j1() {
    }

    public static final boolean a(LicenseMismatchInfo licenseMismatchInfo) {
        String str;
        boolean z10;
        String str2;
        String str3;
        boolean z11;
        boolean z12;
        if (licenseMismatchInfo == null || (str = licenseMismatchInfo.getCountryCode()) == null) {
            UserInfo F2 = MfRAMService.R1().F2();
            if (F2 != null) {
                str = F2.getCountryCode();
            } else {
                str = null;
            }
        }
        if (!k1.UNI_CLIENT.off() || !k1.SIGNUP_MIGRATION.on() || !o8.l()) {
            q c10 = q.f39874p0.c();
            if (licenseMismatchInfo != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c10.x0(str, z10)) {
                j1 j1Var = f31238a;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty(Attributes.USERNAME, f4.f31157e.a().r("mfprefs_starsid"));
                jsonObject.addProperty("playstore", Boolean.valueOf(q0.d()));
                Unit unit = Unit.f39065a;
                return j1Var.c(108, "migrate-ruso", "sn.prompt-migrate-ruso", jsonObject);
            }
            String o10 = q.f39879u0.o();
            if (k1.MIGRATE_TO_POKER.on()) {
                str3 = MfLobbyService.n1().w1(o10, "migrate-to-poker");
                str2 = "sn.migrate-to-poker";
            } else {
                str2 = "";
                str3 = null;
            }
            if (str3 == null || str3.length() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 && k1.SELF_HOSTED_2_PLAY_STORE.on()) {
                str3 = MfLobbyService.n1().w1(o10, "selfHosted2playStore");
                str2 = "sn.migrate-playstore";
            }
            if (str3 == null || str3.length() == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                return false;
            }
            i.j().g((Fragment) null, u0.I(str2));
            return true;
        }
        j1 j1Var2 = f31238a;
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty(RemoteConfigConstants.ResponseFieldKey.STATE, o8.f31506c.x());
        Unit unit2 = Unit.f39065a;
        return j1Var2.c(107, "uni_migrate", "sn.prompt-migrate-state", jsonObject2);
    }

    public static /* synthetic */ boolean b(LicenseMismatchInfo licenseMismatchInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            licenseMismatchInfo = null;
        }
        return a(licenseMismatchInfo);
    }

    private final boolean c(int i10, String str, String str2, JsonObject jsonObject) {
        f31239b = new a(i10, str);
        JsonObject J = u0.J(str2, y6.b.OVERLAY);
        J.addProperty("caller_id", (Number) Integer.valueOf(i10));
        if (jsonObject != null) {
            J.add("ngData", jsonObject);
        }
        i.j().g((Fragment) null, J);
        return true;
    }

    public static final void d(boolean z10, @NotNull String str) {
    }
}
