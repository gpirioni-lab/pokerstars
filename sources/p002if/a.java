package p002if;

import ag.g;
import com.google.android.gms.tagmanager.DataLayer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.w1;
import com.pokerstars.mpbba.api.components.WebComponentsEnums;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import we.p1;

/* renamed from: if.a  reason: invalid package */
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0670a f38733a = new C0670a((DefaultConstructorMarker) null);

    /* renamed from: if.a$a  reason: collision with other inner class name */
    public static final class C0670a {
        private C0670a() {
        }

        public /* synthetic */ C0670a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return false;
        }
    }

    private final List<WebComponentsEnums.RamOnCloseActions> a(JsonObject jsonObject) {
        List<String> O0;
        ArrayList arrayList = new ArrayList();
        String z10 = w1.z(jsonObject, "onCloseActions");
        if (!(z10 == null || (O0 = s.O0(z10, new String[]{"|"}, false, 0, 6, (Object) null)) == null)) {
            for (String str : O0) {
                if (Intrinsics.a(str, mpsrvConstants.PYRErrorContextUserInfo)) {
                    arrayList.add(WebComponentsEnums.RamOnCloseActions.UPDATE_USER_INFO);
                } else if (Intrinsics.a(str, "resumeLogout")) {
                    arrayList.add(WebComponentsEnums.RamOnCloseActions.RESUME_LOGOUT);
                }
            }
        }
        return arrayList;
    }

    private final JsonObject c(String str, String str2, JsonObject jsonObject) {
        String str3 = str2;
        JsonObject jsonObject2 = null;
        if (p1.u(str)) {
            JsonElement s10 = w1.s(jsonObject, "ram2");
            JsonObject u10 = w1.u(s10, "defaultRule");
            if (!g.c(u10.get("on"), false, 2, (Object) null) || !g.c(u10.get("visibility"), false, 2, (Object) null)) {
                return null;
            }
            List O0 = s.O0(str, new String[]{"sn."}, false, 0, 6, (Object) null);
            boolean z10 = true;
            if (O0.size() > 1) {
                JsonObject u11 = w1.u(w1.u(s10, "rules"), r.L((String) O0.get(1), ".", "~", false, 4, (Object) null));
                if (u11.size() > 0 && g.c(u11.get("visibility"), false, 2, (Object) null)) {
                    if (str3 != null) {
                        z10 = g.c(w1.u(w1.u(u11, DataLayer.EVENT_KEY), str3).get("on"), false, 2, (Object) null);
                    }
                    if (z10) {
                        jsonObject2 = u10.deepCopy();
                        for (String next : u11.keySet()) {
                            jsonObject2.addProperty(next, w1.A(u11.get(next), new String[0]));
                        }
                    }
                }
            }
        }
        return jsonObject2;
    }

    public final boolean b(@NotNull String str) {
        return c(str, (String) null, MfLobbyService.n1().t0()) != null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0021, code lost:
        if (r4 == true) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.pokerstars.mpbba.api.components.WebRamFragment d(@org.jetbrains.annotations.NotNull java.lang.String r8, @org.jetbrains.annotations.NotNull com.google.gson.JsonObject r9, @org.jetbrains.annotations.NotNull com.google.gson.JsonObject r10) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r9, r0)
            com.google.gson.JsonObject r10 = r7.c(r8, r0, r10)
            if (r10 != 0) goto L_0x000e
            r8 = 0
            return r8
        L_0x000e:
            java.lang.String r0 = "params"
            java.lang.String r1 = com.pokerstars.mf.w1.z(r9, r0)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L_0x0024
            int r4 = r1.length()
            if (r4 <= 0) goto L_0x0020
            r4 = 1
            goto L_0x0021
        L_0x0020:
            r4 = 0
        L_0x0021:
            if (r4 != r2) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r2 = 0
        L_0x0025:
            if (r2 == 0) goto L_0x002a
            r10.addProperty((java.lang.String) r0, (java.lang.String) r1)
        L_0x002a:
            java.lang.String r0 = "title"
            java.lang.String r0 = com.pokerstars.mf.w1.z(r9, r0)
            java.lang.String r1 = "path"
            java.lang.String r1 = com.pokerstars.mf.w1.z(r10, r1)
            com.pokerstars.casinog.fragments.p9 r2 = new com.pokerstars.casinog.fragments.p9
            r2.<init>()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r5 = r10.toString()
            java.lang.String r6 = "RamScreen_PAYLOAD"
            r4.putString(r6, r5)
            java.lang.String r5 = "RamScreen_TITLE"
            r4.putString(r5, r0)
            java.lang.String r0 = "RamScreen_TYPE"
            boolean r5 = r9.has(r0)
            if (r5 == 0) goto L_0x0062
            com.google.gson.JsonElement r5 = r9.get(r0)
            int r5 = r5.getAsInt()
            r4.putInt(r0, r5)
            goto L_0x006b
        L_0x0062:
            com.pokerstars.mpsrv.PYRWebClientDialogType r5 = com.pokerstars.mpsrv.PYRWebClientDialogType.PYRW_Undefined
            int r5 = r5.swigValue()
            r4.putInt(r0, r5)
        L_0x006b:
            java.lang.String r0 = "RamScreen_IS_SETTINGS_PRESENTATION_SCREEN"
            boolean r5 = r9.has(r0)
            if (r5 == 0) goto L_0x007e
            com.google.gson.JsonElement r9 = r9.get(r0)
            boolean r9 = r9.getAsBoolean()
            r4.putBoolean(r0, r9)
        L_0x007e:
            java.lang.String r9 = "RamScreen_PATH"
            r4.putString(r9, r1)
            r0 = 0
            java.lang.String r9 = "mask"
            long r0 = com.pokerstars.mf.w1.w(r10, r9, r0)
            java.lang.String r9 = "RamScreen_DF_BITMAP"
            r4.putLong(r9, r0)
            java.lang.String r9 = "auth"
            boolean r9 = com.pokerstars.mf.w1.p(r10, r9, r3)
            java.lang.String r0 = "RamScreen_AUTH"
            r4.putBoolean(r0, r9)
            java.lang.String r9 = "SCREEN_NAME_ID"
            r4.putString(r9, r8)
            com.pokerstars.mpbba.api.components.WebComponentsEnums$WebRamMode r8 = com.pokerstars.mpbba.api.components.WebComponentsEnums.WebRamMode.GENERIC_SW
            com.pokerstars.mpbba.api.components.WebRamFragment.addModeToBundle(r4, r8)
            r2.initImpl((android.os.Bundle) r4)
            java.util.List r8 = r7.a(r10)
            java.util.Iterator r8 = r8.iterator()
        L_0x00b0:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x00c0
            java.lang.Object r9 = r8.next()
            com.pokerstars.mpbba.api.components.WebComponentsEnums$RamOnCloseActions r9 = (com.pokerstars.mpbba.api.components.WebComponentsEnums.RamOnCloseActions) r9
            r2.addOnCloseOperation(r9)
            goto L_0x00b0
        L_0x00c0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p002if.a.d(java.lang.String, com.google.gson.JsonObject, com.google.gson.JsonObject):com.pokerstars.mpbba.api.components.WebRamFragment");
    }
}
