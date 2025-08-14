package com.pokerstars.mf;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.firebase.messaging.Constants;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.pokerstars.casinog.fragments.r5;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpsrv.Error;
import com.pokerstars.mpsrv.PYRLoginAction;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import retrofit2.d;
import retrofit2.u;
import se.r0;
import vf.k0;
import we.g0;
import we.i2;
import we.j;
import we.p1;

public class o9 {

    /* renamed from: f  reason: collision with root package name */
    private static final o9 f31519f = new o9();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public m1 f31520a;

    /* renamed from: b  reason: collision with root package name */
    private final t6 f31521b = new a();
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f31522c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private JsonObject f31523d;

    /* renamed from: e  reason: collision with root package name */
    private Map<String, String> f31524e = new HashMap();

    class a extends t6 {
        a() {
        }

        public void H(@NonNull String str) {
            if (o9.this.f31520a != null) {
                o9 o9Var = o9.this;
                o9Var.v(o9Var.f31520a);
            }
        }

        public void I() {
            if (o9.this.f31520a != null) {
                o9.this.f31520a = null;
            }
        }

        public void b0(@NonNull Error error, @NonNull PYRLoginAction pYRLoginAction, @NonNull String str) {
            o9.this.f31520a = null;
        }
    }

    class b implements d<JsonObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m1 f31526a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ a1 f31527b;

        b(m1 m1Var, a1 a1Var) {
            this.f31526a = m1Var;
            this.f31527b = a1Var;
        }

        public void onFailure(@NonNull retrofit2.b<JsonObject> bVar, @NonNull Throwable th2) {
            o9.k(this.f31526a, this.f31527b);
        }

        public void onResponse(@NonNull retrofit2.b<JsonObject> bVar, @NonNull u<JsonObject> uVar) {
            JsonObject a10 = uVar.a();
            if (a10 != null && uVar.f()) {
                this.f31526a.m(a10);
            }
            o9.k(this.f31526a, this.f31527b);
        }
    }

    private o9() {
    }

    private void j(@NonNull JsonObject jsonObject, @Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            jsonObject.addProperty("xtk", str);
        }
    }

    /* access modifiers changed from: private */
    public static void k(@NonNull m1 m1Var, @NonNull a1 a1Var) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        JsonObject e10 = m1Var.e();
        long currentTimeMillis = System.currentTimeMillis();
        String i12 = MfRAMService.R1().i1(w1.z(e10, "cur"));
        hashMap.put("gt", Long.toString(w1.w(e10, "gType", 0)));
        hashMap.put("gp", Long.toString(m1Var.j()));
        hashMap.put("vt", Long.toString(w1.w(e10, "vType", 0)));
        hashMap.put(CmcdHeadersFactory.STREAM_TYPE_LIVE, Long.toString((long) MfRAMService.R1().w2().getLocale().swigValue()));
        hashMap.put("pff", Long.toString(w1.w(e10, "pFF", 0)));
        hashMap.put("platform", Long.toString(4));
        hashMap.put("v", Long.toString(w1.w(e10, "vId", 0)));
        hashMap.put("postMsg", Long.toString(1));
        hashMap.put("tech", Long.toString(2));
        hashMap.put("scheme", r5.f24403h0);
        hashMap.put("currency", i12);
        hashMap.put("time", Long.toString(currentTimeMillis));
        hashMap.put("tid", k0.C(e10));
        hashMap.put("pver", Long.toString(1));
        hashMap.put("cVer", w.r() + "." + w.q());
        hashMap.put("ftrs", Long.toString(w1.w(e10, "ftrs", 0)));
        if (v1.a()) {
            str = "debug";
        } else {
            str = Constants.IPC_BUNDLE_KEY_SEND_ERROR;
        }
        hashMap.put("ll", str);
        if (k1.PYR_69010.on()) {
            if (g0.D()) {
                str2 = "portrait";
            } else {
                str2 = "landscape";
            }
            hashMap.put("im", str2);
        }
        a3.f30956a.t(o9.class, f.UGC, new k9(hashMap));
        a1Var.a(m1Var, hashMap, (Error) null);
    }

    @Nullable
    private JsonElement m(@NonNull JsonArray jsonArray, @Nullable String str) {
        JsonArray jsonArray2 = new JsonArray();
        List<String> p10 = p();
        Iterator<JsonElement> it = jsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            o3 q10 = s1.q(w1.w(next, "gType", 0), w1.w(next, "vType", 0));
            if (q10 == null || !p10.contains(q10.E())) {
                jsonArray2.add(next);
            }
        }
        if (!TextUtils.isEmpty(str)) {
            Iterator<JsonElement> it2 = jsonArray2.iterator();
            while (it2.hasNext()) {
                JsonElement next2 = it2.next();
                if (str.equals(w1.z(next2, "ttId"))) {
                    return next2;
                }
            }
        }
        return w1.i(jsonArray2);
    }

    @NonNull
    public static o9 n() {
        return f31519f;
    }

    @NonNull
    private List<String> p() {
        ArrayList<vf.b> A = k0.A();
        LinkedList linkedList = new LinkedList();
        for (vf.b f10 : A) {
            linkedList.add(f10.f());
        }
        return linkedList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String q(Map map) {
        return "Mf - UGC: web container/fragment with params: " + map.toString();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r(m1 m1Var, Object obj, Object obj2, Error error) {
        if (error != null) {
            r0.A0(m1Var, error, obj2, m1Var.h(), false);
        }
        a1 a10 = m1Var.a();
        if (a10 != null) {
            a10.a(obj, obj2, error);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(ViewGroup viewGroup, View view) {
        viewGroup.removeView(view);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r3v1 */
    /* JADX WARNING: type inference failed for: r3v2, types: [com.google.gson.JsonElement] */
    /* JADX WARNING: type inference failed for: r3v7 */
    /* JADX WARNING: type inference failed for: r3v8 */
    /* JADX WARNING: type inference failed for: r3v9 */
    /* JADX WARNING: type inference failed for: r3v10 */
    /* JADX WARNING: type inference failed for: r3v11 */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void t(com.pokerstars.mf.m1 r9, android.view.View r10, android.view.ViewGroup r11, java.lang.Object r12, java.lang.Object r13, com.pokerstars.mpsrv.Error r14) {
        /*
            r8 = this;
            com.pokerstars.mf.MfRAMService r12 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mpsrv.PYRWebTokenType r0 = com.pokerstars.mpsrv.PYRWebTokenType.PYRT_RationalWebServices
            com.google.gson.JsonObject r12 = r12.w1(r0)
            r0 = 0
            r1 = 1
            if (r14 != 0) goto L_0x0012
            if (r12 == 0) goto L_0x0012
            r14 = 1
            goto L_0x0013
        L_0x0012:
            r14 = 0
        L_0x0013:
            if (r14 == 0) goto L_0x0102
            boolean r14 = r13 instanceof com.google.gson.JsonElement
            if (r14 == 0) goto L_0x0102
            com.google.gson.JsonElement r13 = (com.google.gson.JsonElement) r13
            java.lang.String r14 = "data"
            com.google.gson.JsonArray r13 = com.pokerstars.mf.w1.n(r13, r14)
            com.google.gson.JsonElement r14 = com.pokerstars.mf.w1.i(r13)
            java.lang.String r2 = "intGms"
            com.google.gson.JsonArray r2 = com.pokerstars.mf.w1.n(r14, r2)
            java.lang.String r3 = "liveT"
            com.google.gson.JsonArray r14 = com.pokerstars.mf.w1.n(r14, r3)
            r9.k(r12)
            int r12 = r2.size()
            r3 = 0
            if (r12 <= 0) goto L_0x0050
            com.google.gson.JsonElement r12 = com.pokerstars.mf.w1.i(r2)
            com.google.gson.JsonObject r3 = com.pokerstars.mf.w1.L(r12)
            int r12 = r3.size()
            if (r12 <= 0) goto L_0x00aa
            r9.m(r3)
            r9.o(r1)
            goto L_0x00aa
        L_0x0050:
            int r12 = r14.size()
            if (r12 <= 0) goto L_0x00a0
            com.google.gson.JsonObject r12 = r9.c()
            java.lang.String r2 = "ttId"
            boolean r4 = r12.has(r2)
            if (r4 == 0) goto L_0x006a
            com.google.gson.JsonElement r12 = r12.get(r2)
            java.lang.String r3 = r12.getAsString()
        L_0x006a:
            com.google.gson.JsonElement r12 = r8.m(r14, r3)
            com.google.gson.JsonObject r3 = com.pokerstars.mf.w1.L(r12)
            java.lang.String r12 = "gType"
            r4 = 0
            long r6 = com.pokerstars.mf.w1.w(r3, r12, r4)
            java.lang.String r12 = "vType"
            long r4 = com.pokerstars.mf.w1.w(r3, r12, r4)
            com.pokerstars.mf.o3 r12 = com.pokerstars.mf.s1.q(r6, r4)
            if (r12 == 0) goto L_0x0095
            com.google.gson.JsonObject r12 = r12.I()
            r9.l(r12)
            r9.m(r3)
            r12 = 2
            r9.o(r12)
            goto L_0x00aa
        L_0x0095:
            com.google.gson.JsonObject r12 = r9.c()
            r9.m(r12)
            r9.o(r0)
            goto L_0x00aa
        L_0x00a0:
            com.google.gson.JsonObject r12 = r9.c()
            r9.m(r12)
            r9.o(r0)
        L_0x00aa:
            boolean r12 = com.pokerstars.mf.w1.D(r3)
            if (r12 == 0) goto L_0x00e3
            java.lang.String r12 = "TXTCLI_Your_game_was_interruptedX_You_ELL"
            java.lang.String r12 = com.pokerstars.mf.z2.n(r12)
            boolean r14 = we.p1.u(r12)
            if (r14 == 0) goto L_0x00e3
            java.lang.String r14 = "vName"
            java.lang.String r14 = com.pokerstars.mf.w1.z(r3, r14)
            boolean r2 = we.p1.u(r14)
            if (r2 != 0) goto L_0x00cc
            java.lang.String r14 = r9.h()
        L_0x00cc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r14)
            java.lang.String r14 = "\n\n"
            r2.append(r14)
            r2.append(r12)
            java.lang.String r12 = r2.toString()
            ld.f0.N1(r12, r1)
        L_0x00e3:
            int r12 = r13.size()
            if (r1 > r12) goto L_0x0102
            com.google.gson.JsonElement r12 = r13.get(r1)
            java.lang.String r12 = com.pokerstars.mf.w1.N(r12)
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 != 0) goto L_0x0102
            com.google.gson.JsonObject r13 = r9.e()
            if (r13 == 0) goto L_0x0102
            java.lang.String r14 = "xtk"
            r13.addProperty((java.lang.String) r14, (java.lang.String) r12)
        L_0x0102:
            com.pokerstars.mf.m9 r12 = new com.pokerstars.mf.m9
            r12.<init>(r9)
            se.r0.D1(r9, r12)
            if (r10 == 0) goto L_0x0122
            java.lang.Object[] r9 = new java.lang.Object[r1]
            r9[r0] = r11
            boolean r9 = we.j.e(r9)
            if (r9 == 0) goto L_0x0122
            android.os.Handler r9 = ld.f0.M
            com.pokerstars.mf.n9 r12 = new com.pokerstars.mf.n9
            r12.<init>(r8, r11, r10)
            r10 = 2850(0xb22, double:1.408E-320)
            r9.postDelayed(r12, r10)
        L_0x0122:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.o9.t(com.pokerstars.mf.m1, android.view.View, android.view.ViewGroup, java.lang.Object, java.lang.Object, com.pokerstars.mpsrv.Error):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u(CharSequence charSequence, Navigator.ActionResult actionResult) {
        z(charSequence);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: android.view.ViewGroup} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: android.view.View} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: android.view.ViewGroup} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void v(@androidx.annotation.NonNull com.pokerstars.mf.m1 r6) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.pokerstars.mf.t6 r2 = r5.f31521b
            r3 = 0
            r1[r3] = r2
            boolean r1 = we.j.e(r1)
            if (r1 == 0) goto L_0x0063
            com.pokerstars.mf.m1 r1 = r5.f31520a
            if (r6 != r1) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            boolean r0 = we.j.f(r0)
            if (r0 == 0) goto L_0x0063
            r0 = 0
            r5.f31520a = r0
            com.pokerstars.mf.k1 r1 = com.pokerstars.mf.k1.GAME_LOADER_OVERLAY
            boolean r1 = r1.on()
            if (r1 == 0) goto L_0x0056
            android.content.Context r1 = ld.f0.y0()
            androidx.fragment.app.Fragment r2 = com.pokerstars.mf.g3.r()
            if (r2 == 0) goto L_0x0034
            android.view.View r2 = r2.getView()
            goto L_0x0035
        L_0x0034:
            r2 = r0
        L_0x0035:
            boolean r4 = r2 instanceof android.widget.FrameLayout
            if (r4 == 0) goto L_0x003c
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            goto L_0x0044
        L_0x003c:
            boolean r4 = r2 instanceof android.widget.RelativeLayout
            if (r4 == 0) goto L_0x0043
            android.widget.RelativeLayout r2 = (android.widget.RelativeLayout) r2
            goto L_0x0044
        L_0x0043:
            r2 = r0
        L_0x0044:
            if (r2 == 0) goto L_0x0053
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r1)
            int r1 = ld.o1.game_launcher_progress
            android.view.View r0 = r0.inflate(r1, r2, r3)
            r2.addView(r0)
        L_0x0053:
            r1 = r0
            r0 = r2
            goto L_0x0057
        L_0x0056:
            r1 = r0
        L_0x0057:
            com.pokerstars.mf.MfRAMService r2 = com.pokerstars.mf.MfRAMService.R1()
            com.pokerstars.mf.j9 r3 = new com.pokerstars.mf.j9
            r3.<init>(r5, r6, r1, r0)
            r2.M6(r3)
        L_0x0063:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.o9.v(com.pokerstars.mf.m1):void");
    }

    private void z(@Nullable CharSequence charSequence) {
        SpannableString spannableString;
        String n10 = z2.n("TXTCLI_Your_game_was_interruptedX_You_ELL");
        if (TextUtils.isEmpty(charSequence)) {
            spannableString = new SpannableString(n10);
        } else {
            SpannableString spannableString2 = new SpannableString(charSequence + "\n\n" + n10);
            spannableString2.setSpan(new StyleSpan(1), 0, charSequence.length(), 33);
            spannableString = spannableString2;
        }
        i2.w(spannableString, "alert-snackbar-green-style", (View.OnClickListener) null);
    }

    @Nullable
    public String l(int i10) {
        Map<String, String> map = this.f31524e;
        String str = map.get("errcode." + i10);
        if (p1.u(str)) {
            return z2.f31909a.t(str);
        }
        return null;
    }

    @NonNull
    public Map<String, String> o() {
        return this.f31524e;
    }

    /* JADX WARNING: type inference failed for: r5v1 */
    /* JADX WARNING: type inference failed for: r5v2, types: [com.pokerstars.mpbba.api.Navigator$OnCompletedListener] */
    /* JADX WARNING: type inference failed for: r5v3, types: [java.lang.CharSequence] */
    /* JADX WARNING: type inference failed for: r5v4 */
    /* JADX WARNING: type inference failed for: r5v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void w(@androidx.annotation.NonNull com.google.gson.JsonObject r2, @androidx.annotation.NonNull java.lang.String r3, int r4, @androidx.annotation.NonNull com.pokerstars.mf.a1 r5) {
        /*
            r1 = this;
            com.pokerstars.mf.m1 r0 = new com.pokerstars.mf.m1
            r0.<init>(r2, r3, r4, r5)
            r1.f31520a = r0
            com.pokerstars.mf.MfRAMService r2 = com.pokerstars.mf.MfRAMService.R1()
            boolean r2 = r2.B3()
            if (r2 != 0) goto L_0x001a
            jf.l r2 = jf.l.j0()
            r3 = 0
            r2.P(r3)
            goto L_0x0077
        L_0x001a:
            com.pokerstars.mf.m1 r2 = r1.f31520a
            java.lang.String r2 = r2.d()
            r3 = 2
            r4 = -1
            if (r2 == 0) goto L_0x0029
            int r2 = vf.k0.z(r2, r3)
            goto L_0x002a
        L_0x0029:
            r2 = -1
        L_0x002a:
            r5 = 0
            if (r2 != r4) goto L_0x0055
            vf.i0 r4 = vf.i0.f40201a
            boolean r4 = r4.a()
            if (r4 != 0) goto L_0x0055
            int r2 = vf.k0.z(r5, r3)
            if (r2 < 0) goto L_0x0055
            java.util.ArrayList r3 = vf.k0.A()
            java.lang.Object r3 = r3.get(r2)
            vf.b r3 = (vf.b) r3
            com.pokerstars.mf.m1 r3 = r3.g()
            if (r3 == 0) goto L_0x004f
            java.lang.String r5 = r3.h()
        L_0x004f:
            com.pokerstars.mf.l9 r3 = new com.pokerstars.mf.l9
            r3.<init>(r1, r5)
            r5 = r3
        L_0x0055:
            if (r2 < 0) goto L_0x0072
            boolean r3 = com.pokerstars.casinog.fragments.c7.J1()
            if (r3 == 0) goto L_0x0061
            vf.k0.c0(r2)
            goto L_0x006e
        L_0x0061:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            com.pokerstars.casinog.fragments.c7 r2 = com.pokerstars.casinog.fragments.c7.N1(r2)
            com.pokerstars.mpbba.api.Navigator$AnimationType r3 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT
            com.pokerstars.mf.g3.D(r2, r3, r5)
        L_0x006e:
            se.r0.V()
            goto L_0x0077
        L_0x0072:
            com.pokerstars.mf.m1 r2 = r1.f31520a
            r1.v(r2)
        L_0x0077:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.o9.w(com.google.gson.JsonObject, java.lang.String, int, com.pokerstars.mf.a1):void");
    }

    public void x(@NonNull m1 m1Var, @Nullable String str, @NonNull a1 a1Var) {
        String str2;
        JsonObject e10 = m1Var.e();
        boolean z10 = false;
        if (e10 != null) {
            if (this.f31523d == null || (str2 = this.f31522c) == null || !str2.equals(m1Var.d())) {
                z10 = true;
            }
            j(e10, str);
            if (z10) {
                k(m1Var, a1Var);
                return;
            }
            long M = w1.M(this.f31523d.get("userRollId"), 0);
            long M2 = w1.M(m1Var.c().get("ttId"), 0);
            if (M == 0 || M2 == 0) {
                k(m1Var, a1Var);
                return;
            }
            y((String) null, (JsonObject) null);
            Map<String, String> d02 = r0.d0(m1Var.b(), 0, (String) null);
            d02.put("fsbId", String.valueOf(M));
            d02.put("ttId", String.valueOf(M2));
            r0.f0().c(d02).enqueue(new b(m1Var, a1Var));
            return;
        }
        j.g(false, "Game launch arguments error.");
        a1Var.a((Object) null, (Object) null, new Error(-3, "Unexpected"));
    }

    public void y(@Nullable String str, @Nullable JsonObject jsonObject) {
        this.f31522c = str;
        this.f31523d = jsonObject;
    }
}
