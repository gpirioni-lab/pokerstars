package r;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Objects;
import org.json.JSONObject;

public class b0 {

    /* renamed from: a  reason: collision with root package name */
    public g f13993a;

    /* renamed from: b  reason: collision with root package name */
    public r f13994b;

    /* renamed from: c  reason: collision with root package name */
    public e f13995c = new e();

    /* renamed from: d  reason: collision with root package name */
    public j f13996d = new j();

    /* renamed from: e  reason: collision with root package name */
    public b f13997e;

    /* renamed from: f  reason: collision with root package name */
    public d f13998f;

    public b0(@NonNull Context context) {
        this.f13993a = new g(context);
        this.f13994b = new r(context);
        this.f13997e = new b(context);
        this.f13998f = new d(context);
    }

    public b0(@NonNull Context context, int i10) {
        this.f13993a = new g(context);
        this.f13994b = new r(context, i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x0287  */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0297  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x02a7  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02b7  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x02d4  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x02f1  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0301  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x0310  */
    /* JADX WARNING: Removed duplicated region for block: B:129:0x0312  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.s a() {
        /*
            r18 = this;
            r0 = r18
            r.d r1 = r0.f13998f
            android.content.Context r2 = r1.f14016a
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            r4.append(r5)
            java.lang.String r6 = "OT_SDK_APP_CONFIGURATION"
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r7 = 0
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r4, r7)
            java.lang.String r4 = "OTT_UX_PARAMS_JSON"
            java.lang.String r8 = ""
            java.lang.String r2 = r2.getString(r4, r8)
            boolean r9 = b.c.o(r2)
            if (r9 != 0) goto L_0x0036
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>(r2)
        L_0x0036:
            java.lang.String r2 = "UIConfig"
            boolean r9 = r3.has(r2)
            if (r9 == 0) goto L_0x0043
            org.json.JSONObject r2 = r3.getJSONObject(r2)
            goto L_0x0044
        L_0x0043:
            r2 = 0
        L_0x0044:
            if (r2 == 0) goto L_0x0053
            java.lang.String r3 = "permissionConsentTheme"
            boolean r9 = r2.has(r3)
            if (r9 == 0) goto L_0x0053
            org.json.JSONObject r2 = r2.getJSONObject(r3)
            goto L_0x0054
        L_0x0053:
            r2 = 0
        L_0x0054:
            if (r2 == 0) goto L_0x0240
            r.s r3 = new r.s
            r3.<init>()
            java.lang.String r9 = "backgroundColor"
            boolean r11 = r2.has(r9)
            if (r11 == 0) goto L_0x0069
            java.lang.String r11 = r2.getString(r9)
            r3.f14084d = r11
        L_0x0069:
            java.lang.String r11 = "consentSummaryTheme"
            boolean r12 = r2.has(r11)
            java.lang.String r13 = "textColor"
            if (r12 == 0) goto L_0x012d
            org.json.JSONObject r11 = r2.getJSONObject(r11)
            java.lang.String r12 = "title"
            boolean r14 = r11.has(r12)
            java.lang.String r15 = "textAlignment"
            if (r14 == 0) goto L_0x00d3
            org.json.JSONObject r12 = r11.getJSONObject(r12)
            android.content.Context r14 = r1.f14016a
            org.json.JSONObject r16 = new org.json.JSONObject
            r16.<init>()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r5)
            r10.append(r6)
            java.lang.String r10 = r10.toString()
            android.content.SharedPreferences r10 = r14.getSharedPreferences(r10, r7)
            java.lang.String r10 = r10.getString(r4, r8)
            boolean r14 = b.c.o(r10)
            if (r14 != 0) goto L_0x00ae
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>(r10)
        L_0x00ae:
            r.c r10 = new r.c
            r10.<init>()
            r.m r14 = r.g.c(r12)
            r10.f13999a = r14
            boolean r14 = r12.has(r15)
            if (r14 == 0) goto L_0x00c5
            java.lang.String r14 = r12.getString(r15)
            r10.f14000b = r14
        L_0x00c5:
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x00d1
            java.lang.String r12 = r12.getString(r13)
            r10.f14001c = r12
        L_0x00d1:
            r3.f14085e = r10
        L_0x00d3:
            java.lang.String r10 = "description"
            boolean r12 = r11.has(r10)
            if (r12 == 0) goto L_0x012d
            org.json.JSONObject r10 = r11.getJSONObject(r10)
            android.content.Context r11 = r1.f14016a
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r5)
            r12.append(r6)
            java.lang.String r12 = r12.toString()
            android.content.SharedPreferences r11 = r11.getSharedPreferences(r12, r7)
            java.lang.String r11 = r11.getString(r4, r8)
            boolean r12 = b.c.o(r11)
            if (r12 != 0) goto L_0x0108
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>(r11)
        L_0x0108:
            r.c r11 = new r.c
            r11.<init>()
            r.m r12 = r.g.c(r10)
            r11.f13999a = r12
            boolean r12 = r10.has(r15)
            if (r12 == 0) goto L_0x011f
            java.lang.String r12 = r10.getString(r15)
            r11.f14000b = r12
        L_0x011f:
            boolean r12 = r10.has(r13)
            if (r12 == 0) goto L_0x012b
            java.lang.String r10 = r10.getString(r13)
            r11.f14001c = r10
        L_0x012b:
            r3.f14086f = r11
        L_0x012d:
            java.lang.String r10 = "buttons"
            boolean r11 = r2.has(r10)
            if (r11 == 0) goto L_0x0241
            org.json.JSONObject r2 = r2.getJSONObject(r10)
            java.lang.String r10 = "giveConsent"
            boolean r11 = r2.has(r10)
            java.lang.String r12 = "borderRadius"
            java.lang.String r14 = "borderWidth"
            java.lang.String r15 = "borderColor"
            if (r11 == 0) goto L_0x01be
            org.json.JSONObject r10 = r2.getJSONObject(r10)
            android.content.Context r11 = r1.f14016a
            org.json.JSONObject r17 = new org.json.JSONObject
            r17.<init>()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            r0 = 0
            android.content.SharedPreferences r7 = r11.getSharedPreferences(r7, r0)
            java.lang.String r0 = r7.getString(r4, r8)
            boolean r7 = b.c.o(r0)
            if (r7 != 0) goto L_0x0175
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>(r0)
        L_0x0175:
            r.f r0 = new r.f
            r0.<init>()
            r.m r7 = r.g.c(r10)
            r0.f14037a = r7
            boolean r7 = r10.has(r9)
            if (r7 == 0) goto L_0x018c
            java.lang.String r7 = r10.getString(r9)
            r0.f14038b = r7
        L_0x018c:
            boolean r7 = r10.has(r13)
            if (r7 == 0) goto L_0x0198
            java.lang.String r7 = r10.getString(r13)
            r0.f14039c = r7
        L_0x0198:
            boolean r7 = r10.has(r15)
            if (r7 == 0) goto L_0x01a4
            java.lang.String r7 = r10.getString(r15)
            r0.f14040d = r7
        L_0x01a4:
            boolean r7 = r10.has(r14)
            if (r7 == 0) goto L_0x01b0
            java.lang.String r7 = r10.getString(r14)
            r0.f14041e = r7
        L_0x01b0:
            boolean r7 = r10.has(r12)
            if (r7 == 0) goto L_0x01bc
            java.lang.String r7 = r10.getString(r12)
            r0.f14042f = r7
        L_0x01bc:
            r3.f14087g = r0
        L_0x01be:
            java.lang.String r0 = "cancelConsent"
            boolean r0 = r2.has(r0)
            if (r0 == 0) goto L_0x0241
            java.lang.String r0 = "cancelConsent"
            org.json.JSONObject r0 = r2.getJSONObject(r0)
            android.content.Context r1 = r1.f14016a
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r5 = 0
            android.content.SharedPreferences r1 = r1.getSharedPreferences(r2, r5)
            java.lang.String r1 = r1.getString(r4, r8)
            boolean r2 = b.c.o(r1)
            if (r2 != 0) goto L_0x01f6
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r1)
        L_0x01f6:
            r.f r1 = new r.f
            r1.<init>()
            r.m r2 = r.g.c(r0)
            r1.f14037a = r2
            boolean r2 = r0.has(r9)
            if (r2 == 0) goto L_0x020d
            java.lang.String r2 = r0.getString(r9)
            r1.f14038b = r2
        L_0x020d:
            boolean r2 = r0.has(r13)
            if (r2 == 0) goto L_0x0219
            java.lang.String r2 = r0.getString(r13)
            r1.f14039c = r2
        L_0x0219:
            boolean r2 = r0.has(r15)
            if (r2 == 0) goto L_0x0225
            java.lang.String r2 = r0.getString(r15)
            r1.f14040d = r2
        L_0x0225:
            boolean r2 = r0.has(r14)
            if (r2 == 0) goto L_0x0231
            java.lang.String r2 = r0.getString(r14)
            r1.f14041e = r2
        L_0x0231:
            boolean r2 = r0.has(r12)
            if (r2 == 0) goto L_0x023d
            java.lang.String r0 = r0.getString(r12)
            r1.f14042f = r0
        L_0x023d:
            r3.f14088h = r1
            goto L_0x0241
        L_0x0240:
            r3 = 0
        L_0x0241:
            r0 = r18
            r.b r1 = r0.f13997e
            r.r r2 = new r.r
            android.content.Context r4 = r1.f13992a
            r2.<init>(r4)
            org.json.JSONObject r4 = r2.f14079b
            java.lang.String r5 = "prompts"
            boolean r4 = r4.has(r5)
            if (r4 == 0) goto L_0x0269
            org.json.JSONObject r2 = r2.f14079b
            org.json.JSONObject r2 = r2.getJSONObject(r5)
            java.lang.String r4 = "ageGate"
            boolean r5 = r2.has(r4)
            if (r5 == 0) goto L_0x0269
            org.json.JSONObject r10 = r2.optJSONObject(r4)
            goto L_0x026a
        L_0x0269:
            r10 = 0
        L_0x026a:
            r.s r2 = new r.s
            r2.<init>()
            if (r10 == 0) goto L_0x0309
            java.lang.String r4 = "prePrompt"
            boolean r5 = r10.has(r4)
            if (r5 == 0) goto L_0x0309
            org.json.JSONObject r4 = r10.optJSONObject(r4)
            if (r4 == 0) goto L_0x0309
            java.lang.String r5 = "show"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x028f
            java.lang.String r5 = "show"
            java.lang.String r5 = r4.optString(r5)
            r2.f14081a = r5
        L_0x028f:
            java.lang.String r5 = "showLogo"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x029f
            java.lang.String r5 = "showLogo"
            boolean r5 = r4.optBoolean(r5)
            r2.f14082b = r5
        L_0x029f:
            java.lang.String r5 = "logoUrl"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x02af
            java.lang.String r5 = "logoUrl"
            java.lang.String r5 = r4.optString(r5)
            r2.f14083c = r5
        L_0x02af:
            java.lang.String r5 = "titleText"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x02cc
            java.lang.String r5 = "titleText"
            r.c r6 = new r.c
            r6.<init>()
            boolean r7 = r4.has(r5)
            if (r7 == 0) goto L_0x02ca
            java.lang.String r5 = r4.getString(r5)
            r6.f14003e = r5
        L_0x02ca:
            r2.f14085e = r6
        L_0x02cc:
            java.lang.String r5 = "descriptionText"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x02e9
            java.lang.String r5 = "descriptionText"
            r.c r6 = new r.c
            r6.<init>()
            boolean r7 = r4.has(r5)
            if (r7 == 0) goto L_0x02e7
            java.lang.String r5 = r4.getString(r5)
            r6.f14003e = r5
        L_0x02e7:
            r2.f14086f = r6
        L_0x02e9:
            java.lang.String r5 = "primaryButtonText"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x02f9
            java.lang.String r5 = "primaryButtonText"
            r.f r5 = r1.a(r4, r5)
            r2.f14087g = r5
        L_0x02f9:
            java.lang.String r5 = "secondaryButtonText"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x0309
            java.lang.String r5 = "secondaryButtonText"
            r.f r1 = r1.a(r4, r5)
            r2.f14088h = r1
        L_0x0309:
            r.j r1 = r0.f13996d
            r1.getClass()
            if (r3 != 0) goto L_0x0312
            r3 = r2
            goto L_0x034e
        L_0x0312:
            java.lang.String r1 = r2.f14083c
            r3.f14083c = r1
            boolean r1 = r2.f14082b
            r3.f14082b = r1
            java.lang.String r1 = r3.f14084d
            if (r1 == 0) goto L_0x0326
            boolean r4 = b.c.o(r1)
            if (r4 != 0) goto L_0x0326
            r3.f14084d = r1
        L_0x0326:
            r.c r1 = r3.f14085e
            r.c r4 = r2.f14085e
            r.c r1 = r.j.c(r1, r4)
            r3.f14085e = r1
            r.c r1 = r3.f14086f
            r.c r4 = r2.f14086f
            r.c r1 = r.j.c(r1, r4)
            r3.f14086f = r1
            r.f r1 = r3.f14087g
            r.f r4 = r2.f14087g
            r.f r1 = r.j.d(r1, r4)
            r3.f14087g = r1
            r.f r1 = r3.f14088h
            r.f r2 = r2.f14088h
            r.f r1 = r.j.d(r1, r2)
            r3.f14088h = r1
        L_0x034e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r.b0.a():r.s");
    }

    @NonNull
    public x b(int i10) {
        JSONObject jSONObject;
        x xVar;
        g gVar = this.f13993a;
        JSONObject a10 = gVar.a();
        if (a10 == null || !a10.has(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME)) {
            jSONObject = null;
        } else {
            jSONObject = a10.getJSONObject(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME);
        }
        if (jSONObject != null) {
            xVar = new x();
            if (jSONObject.has("backgroundColor")) {
                xVar.f14127a = jSONObject.getString("backgroundColor");
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                xVar.f14128b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                xVar.f14129c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                xVar.f14130d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                xVar.f14131e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                xVar.f14133g = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                p pVar = new p();
                pVar.f14069a = String.valueOf(jSONObject.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC));
                xVar.A = pVar;
            }
            if (jSONObject.has("summary")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("summary");
                if (jSONObject2.has("title")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("title");
                    xVar.f14137k = gVar.g(jSONObject3);
                    xVar.f14145s = gVar.g(jSONObject3);
                    xVar.f14148v = gVar.g(jSONObject3);
                    xVar.f14139m = gVar.g(jSONObject3);
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION);
                    xVar.f14138l = gVar.g(jSONObject4);
                    xVar.f14144r = gVar.g(jSONObject4);
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_PURPOSE_TITLE)) {
                JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_PURPOSE_TITLE);
                xVar.f14146t = gVar.g(jSONObject5);
                xVar.f14140n = gVar.g(jSONObject5);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS)) {
                xVar.f14147u = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject6 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                    String string = jSONObject6.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                    h hVar = new h();
                    hVar.f14054e = string;
                    xVar.f14152z = hVar;
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject7 = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    h hVar2 = xVar.f14152z;
                    f b10 = gVar.b(jSONObject7);
                    if (!c.o(b10.f14038b)) {
                        b10.f14044h = mpsrvConstants.PYRC2LTrue;
                        hVar2.f14055f = b10;
                        xVar.f14152z = hVar2;
                    }
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    xVar.C = jSONObject6.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    xVar.f14149w = gVar.b(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    xVar.f14150x = gVar.b(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE)) {
                    xVar.f14151y = gVar.b(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject8 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    xVar.D = gVar.e(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                }
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    xVar.E = gVar.e(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
            }
        } else {
            xVar = null;
        }
        x h10 = this.f13994b.h(i10);
        j jVar = this.f13996d;
        v d10 = this.f13993a.d();
        jVar.getClass();
        if (xVar == null) {
            if (d10 != null && !c.o(d10.f14110b)) {
                String str = d10.f14110b;
                if (h10 == null) {
                    return null;
                }
                o oVar = h10.D;
                c cVar = oVar.f14064a;
                cVar.f14001c = str;
                oVar.f14064a = cVar;
                h10.D = oVar;
            }
            return h10;
        }
        if (h10 != null) {
            String a11 = j.a(xVar.f14127a, h10.f14127a);
            if (a11 != null && !c.o(a11)) {
                xVar.f14127a = a11;
            }
            String a12 = j.a(xVar.f14134h, h10.f14134h);
            if (a12 != null && !c.o(a12)) {
                xVar.f14134h = a12;
            }
            String a13 = j.a(xVar.f14133g, h10.f14133g);
            if (a13 != null && !c.o(a13)) {
                xVar.f14133g = a13;
            }
            xVar.f14135i = h10.f14135i;
            xVar.f14137k = j.m(xVar.f14137k, h10.f14137k);
            xVar.f14139m = j.m(xVar.f14139m, h10.f14139m);
            xVar.f14143q = j.m(xVar.f14143q, h10.f14143q);
            xVar.f14141o = j.m(xVar.f14141o, h10.f14141o);
            xVar.f14142p = j.m(xVar.f14142p, h10.f14142p);
            xVar.K = j.a(xVar.K, h10.K);
            xVar.f14138l = j.m(xVar.f14138l, h10.f14138l);
            xVar.f14144r = j.m(xVar.f14144r, h10.f14144r);
            xVar.f14145s = j.m(xVar.f14145s, h10.f14145s);
            xVar.f14148v = j.m(xVar.f14148v, h10.f14148v);
            xVar.f14140n = j.m(xVar.f14140n, h10.f14140n);
            xVar.I = j.a(xVar.I, h10.I);
            xVar.J = j.a(xVar.J, h10.J);
            o h11 = j.h(xVar.D, h10.D, d10);
            h11.f14067d = h10.D.f14067d;
            xVar.D = h11;
            xVar.E = j.g(xVar.E, h10.E);
            o g10 = j.g(xVar.F, h10.F);
            c cVar2 = h10.F.f14064a;
            String str2 = cVar2.f14003e;
            if (str2 != null) {
                g10.f14064a.f14003e = str2;
            }
            g10.f14064a.f14004f = cVar2.f14004f;
            xVar.F = g10;
            xVar.f14136j = h10.f14136j;
            xVar.f14149w = j.l(xVar.f14149w, h10.f14149w);
            xVar.f14150x = j.l(xVar.f14150x, h10.f14150x);
            xVar.f14151y = j.l(xVar.f14151y, h10.f14151y);
            xVar.f14152z = j.e(xVar.f14152z, h10.f14152z);
            c k10 = j.k(xVar.f14147u, h10.f14147u);
            if (!c.o(h10.f14147u.f14003e)) {
                k10.f14003e = h10.f14147u.f14003e;
            }
            xVar.f14147u = k10;
            xVar.f14146t = j.k(xVar.f14146t, h10.f14146t);
            xVar.A = j.i(xVar.A, h10.A);
            String a14 = j.a(xVar.f14129c, h10.f14129c);
            if (a14 != null && !c.o(a14)) {
                xVar.f14129c = a14;
            }
            String a15 = j.a(xVar.f14130d, h10.f14130d);
            if (a15 != null && !c.o(a15)) {
                xVar.f14130d = a15;
            }
            String a16 = j.a(xVar.f14128b, h10.f14128b);
            if (a16 != null && !c.o(a16)) {
                xVar.f14128b = a16;
            }
        }
        return xVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0127  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0164  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x01ef  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.a0 c(e.c0 r24, int r25) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            r8 = r25
            java.lang.String r9 = "borderRadius"
            java.lang.String r10 = "purposes"
            java.lang.String r11 = "UCPurposesDataHandler"
            java.lang.String r12 = "general"
            r.e r2 = r1.f13995c
            r.r r3 = r1.f13994b
            org.json.JSONObject r13 = r3.a()
            r2.getClass()
            h.d r2 = r0.f10987a
            android.content.SharedPreferences r2 = r2.a()
            java.lang.String r3 = "OT_UC_PURPOSES_UI_SERVER_DATA"
            java.lang.String r14 = ""
            java.lang.String r2 = r2.getString(r3, r14)
            h.d r3 = r0.f10987a
            android.content.SharedPreferences r3 = r3.a()
            java.lang.String r4 = "OT_UC_PURPOSES_PURPOSE_SERVER_DATA"
            java.lang.String r3 = r3.getString(r4, r14)
            org.json.JSONArray r15 = new org.json.JSONArray
            r15.<init>()
            r16 = 0
            r7 = 3
            r17 = 0
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00ba }
            r5.<init>(r2)     // Catch:{ JSONException -> 0x00ba }
            org.json.JSONObject r2 = r5.optJSONObject(r12)     // Catch:{ JSONException -> 0x00b3 }
            java.lang.String r4 = "topicsLabel"
            java.lang.String r6 = "topics"
            java.lang.String r19 = r2.optString(r4, r6)     // Catch:{ JSONException -> 0x00b3 }
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00b3 }
            r6.<init>(r3)     // Catch:{ JSONException -> 0x00b3 }
            r20 = r17
            r4 = 0
        L_0x0056:
            int r2 = r6.length()     // Catch:{ JSONException -> 0x00b3 }
            if (r4 >= r2) goto L_0x0096
            r2 = r24
            r3 = r15
            r21 = r4
            r4 = r19
            r1 = r5
            r5 = r6
            r18 = r6
            r22 = r9
            r9 = 6
            r6 = r20
            r9 = 3
            r7 = r21
            org.json.JSONArray r2 = r2.d(r3, r4, r5, r6, r7)     // Catch:{ JSONException -> 0x0094 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0094 }
            r3.<init>()     // Catch:{ JSONException -> 0x0094 }
            java.lang.String r4 = "UCP purpose array :"
            r3.append(r4)     // Catch:{ JSONException -> 0x0094 }
            r3.append(r15)     // Catch:{ JSONException -> 0x0094 }
            java.lang.String r3 = r3.toString()     // Catch:{ JSONException -> 0x0094 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r11, r3)     // Catch:{ JSONException -> 0x0094 }
            int r4 = r21 + 1
            r5 = r1
            r20 = r2
            r6 = r18
            r9 = r22
            r7 = 3
            r1 = r23
            goto L_0x0056
        L_0x0094:
            r0 = move-exception
            goto L_0x00b8
        L_0x0096:
            r1 = r5
            r22 = r9
            r9 = 3
            r1.put(r10, r15)     // Catch:{ JSONException -> 0x0094 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0094 }
            r0.<init>()     // Catch:{ JSONException -> 0x0094 }
            java.lang.String r2 = "UCP Object :"
            r0.append(r2)     // Catch:{ JSONException -> 0x0094 }
            r0.append(r1)     // Catch:{ JSONException -> 0x0094 }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x0094 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r11, r0)     // Catch:{ JSONException -> 0x0094 }
            r5 = r1
            goto L_0x00d9
        L_0x00b3:
            r0 = move-exception
            r1 = r5
            r22 = r9
            r9 = 3
        L_0x00b8:
            r5 = r1
            goto L_0x00c0
        L_0x00ba:
            r0 = move-exception
            r22 = r9
            r9 = 3
            r5 = r17
        L_0x00c0:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error in constructing Purposes data :"
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r11, r0)
        L_0x00d9:
            r.a0 r1 = new r.a0
            r1.<init>()
            boolean r0 = r5.has(r12)
            if (r0 == 0) goto L_0x0121
            org.json.JSONObject r0 = r5.getJSONObject(r12)
            java.lang.String r2 = "show"
            boolean r3 = r0.has(r2)
            if (r3 == 0) goto L_0x00f6
            java.lang.String r2 = r0.getString(r2)
            r1.f13984a = r2
        L_0x00f6:
            java.lang.String r2 = "options"
            java.lang.String r2 = r0.optString(r2, r14)
            boolean r3 = b.c.o(r2)
            if (r3 == 0) goto L_0x0104
            java.lang.String r2 = "Options"
        L_0x0104:
            r1.f13985b = r2
            java.lang.String r2 = "pageHeader"
            boolean r3 = r0.has(r2)
            if (r3 == 0) goto L_0x0121
            java.lang.String r3 = r0.getString(r2)
            boolean r3 = b.c.o(r3)
            if (r3 == 0) goto L_0x011b
            java.lang.String r0 = "Consent Purposes"
            goto L_0x011f
        L_0x011b:
            java.lang.String r0 = r0.getString(r2)
        L_0x011f:
            r1.f13986c = r0
        L_0x0121:
            boolean r0 = r13.has(r12)
            if (r0 == 0) goto L_0x0139
            org.json.JSONObject r0 = r13.getJSONObject(r12)
            java.lang.String r2 = "showOTLogo"
            boolean r3 = r0.has(r2)
            if (r3 == 0) goto L_0x0139
            boolean r0 = r0.getBoolean(r2)
            r1.f13987d = r0
        L_0x0139:
            r.i r0 = new r.i
            r0.<init>()
            java.lang.String r2 = "summary"
            org.json.JSONObject r2 = r13.getJSONObject(r2)
            java.lang.String r3 = "title"
            r.c r4 = r0.a(r2, r8, r3)
            r0.e(r5, r4, r3)
            r1.f13988e = r4
            java.lang.String r3 = "description"
            r.c r2 = r0.a(r2, r8, r3)
            r0.e(r5, r2, r3)
            r1.f13989f = r2
            java.lang.String r0 = "buttons"
            boolean r2 = r5.has(r0)
            java.lang.String r3 = "OneTrust"
            if (r2 == 0) goto L_0x01e9
            org.json.JSONObject r2 = r5.getJSONObject(r0)
            java.lang.String r4 = "savePreferencesButton"
            boolean r6 = r13.has(r0)
            if (r6 == 0) goto L_0x017e
            org.json.JSONObject r0 = r13.getJSONObject(r0)
            boolean r6 = r0.has(r4)
            if (r6 == 0) goto L_0x017e
            org.json.JSONObject r17 = r0.getJSONObject(r4)
        L_0x017e:
            r0 = r17
            java.lang.String r4 = "saveChoiceButton"
            boolean r6 = r2.has(r4)
            if (r6 == 0) goto L_0x01e9
            org.json.JSONObject r2 = r2.getJSONObject(r4)
            java.lang.String r4 = "text"
            if (r0 == 0) goto L_0x019a
            r.i r6 = new r.i
            r6.<init>()
            r.f r0 = r6.c(r0, r8)
            goto L_0x01db
        L_0x019a:
            r.f r6 = new r.f
            r6.<init>()
            r7 = r22
            boolean r0 = r2.has(r7)     // Catch:{ JSONException -> 0x01c0 }
            if (r0 == 0) goto L_0x01ad
            java.lang.String r0 = r2.getString(r7)     // Catch:{ JSONException -> 0x01c0 }
            r6.f14042f = r0     // Catch:{ JSONException -> 0x01c0 }
        L_0x01ad:
            boolean r0 = r2.has(r4)     // Catch:{ JSONException -> 0x01c0 }
            if (r0 == 0) goto L_0x01b9
            java.lang.String r0 = r2.getString(r4)     // Catch:{ JSONException -> 0x01c0 }
            r6.f14043g = r0     // Catch:{ JSONException -> 0x01c0 }
        L_0x01b9:
            r.m r0 = r.i.d(r2)     // Catch:{ JSONException -> 0x01c0 }
            r6.f14037a = r0     // Catch:{ JSONException -> 0x01c0 }
            goto L_0x01da
        L_0x01c0:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Error in parsing button property :"
            r7.append(r8)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r3, r0)
        L_0x01da:
            r0 = r6
        L_0x01db:
            boolean r6 = r2.has(r4)
            if (r6 == 0) goto L_0x01e7
            java.lang.String r2 = r2.getString(r4)
            r0.f14043g = r2
        L_0x01e7:
            r1.f13990g = r0
        L_0x01e9:
            boolean r0 = r5.has(r10)
            if (r0 == 0) goto L_0x024b
            org.json.JSONArray r2 = r5.getJSONArray(r10)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = 0
        L_0x01f9:
            int r0 = r2.length()
            if (r5 >= r0) goto L_0x0233
            m.c r0 = new m.c
            r0.<init>()
            org.json.JSONObject r6 = r2.getJSONObject(r5)     // Catch:{ JSONException -> 0x0216 }
            r.e.c(r0, r6)     // Catch:{ JSONException -> 0x0216 }
            r.e.b(r0, r6)     // Catch:{ JSONException -> 0x0216 }
            r.e.a(r0, r6)     // Catch:{ JSONException -> 0x0216 }
            r4.add(r0)     // Catch:{ JSONException -> 0x0216 }
            r6 = 6
            goto L_0x0230
        L_0x0216:
            r0 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "parsePurposeData error :"
            r6.append(r7)
            java.lang.String r0 = r0.getMessage()
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r6 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r3, r0)
        L_0x0230:
            int r5 = r5 + 1
            goto L_0x01f9
        L_0x0233:
            r1.f13991h = r4
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "MOBILE_DATA_TITLE"
            r0.append(r2)
            java.util.ArrayList<m.c> r2 = r1.f13991h
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r3, r0)
        L_0x024b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r.b0.c(e.c0, int):r.a0");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:62:0x016b, code lost:
        if (b.c.o(r4) != false) goto L_0x016d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x018b, code lost:
        if (b.c.o(r4) != false) goto L_0x018d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x017e  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0187  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x01a7  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.w d() {
        /*
            r17 = this;
            r0 = r17
            r.g r1 = r0.f13993a
            org.json.JSONObject r2 = r1.a()
            r3 = 0
            if (r2 == 0) goto L_0x0018
            java.lang.String r4 = "purposeDetailsTheme"
            boolean r5 = r2.has(r4)
            if (r5 == 0) goto L_0x0018
            org.json.JSONObject r2 = r2.getJSONObject(r4)
            goto L_0x0019
        L_0x0018:
            r2 = r3
        L_0x0019:
            java.lang.String r4 = "backgroundColor"
            java.lang.String r5 = "description"
            java.lang.String r6 = "links"
            java.lang.String r7 = "title"
            if (r2 == 0) goto L_0x0132
            r.w r3 = new r.w
            r3.<init>()
            boolean r8 = r2.has(r4)
            if (r8 == 0) goto L_0x0034
            java.lang.String r8 = r2.getString(r4)
            r3.f14111a = r8
        L_0x0034:
            java.lang.String r8 = "lineBreakColor"
            boolean r9 = r2.has(r8)
            if (r9 == 0) goto L_0x0042
            java.lang.String r8 = r2.getString(r8)
            r3.f14112b = r8
        L_0x0042:
            java.lang.String r8 = "toggleThumbColorOn"
            boolean r9 = r2.has(r8)
            if (r9 == 0) goto L_0x0050
            java.lang.String r8 = r2.getString(r8)
            r3.f14113c = r8
        L_0x0050:
            java.lang.String r8 = "toggleThumbColorOff"
            boolean r9 = r2.has(r8)
            if (r9 == 0) goto L_0x005e
            java.lang.String r8 = r2.getString(r8)
            r3.f14114d = r8
        L_0x005e:
            java.lang.String r8 = "toggleTrackColor"
            boolean r9 = r2.has(r8)
            if (r9 == 0) goto L_0x006c
            java.lang.String r8 = r2.getString(r8)
            r3.f14115e = r8
        L_0x006c:
            java.lang.String r8 = "backButtonColor"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x007c
            java.lang.String r8 = "backButtonColor"
            java.lang.String r8 = r2.getString(r8)
            r3.f14116f = r8
        L_0x007c:
            java.lang.String r8 = "groupSummary"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x00b0
            java.lang.String r8 = "groupSummary"
            org.json.JSONObject r8 = r2.getJSONObject(r8)
            boolean r9 = r8.has(r7)
            if (r9 == 0) goto L_0x00a0
            org.json.JSONObject r9 = r8.getJSONObject(r7)
            r.c r10 = r1.g(r9)
            r3.f14117g = r10
            r.c r9 = r1.g(r9)
            r3.f14118h = r9
        L_0x00a0:
            boolean r9 = r8.has(r5)
            if (r9 == 0) goto L_0x00b0
            org.json.JSONObject r8 = r8.getJSONObject(r5)
            r.c r8 = r1.g(r8)
            r3.f14119i = r8
        L_0x00b0:
            java.lang.String r8 = "consentTitle"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x00c4
            java.lang.String r8 = "consentTitle"
            org.json.JSONObject r8 = r2.getJSONObject(r8)
            r.c r8 = r1.g(r8)
            r3.f14120j = r8
        L_0x00c4:
            java.lang.String r8 = "legitInterestTitle"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x00d8
            java.lang.String r8 = "legitInterestTitle"
            org.json.JSONObject r8 = r2.getJSONObject(r8)
            r.c r8 = r1.g(r8)
            r3.f14121k = r8
        L_0x00d8:
            java.lang.String r8 = "purposesAlwaysActiveStatus"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x00ec
            java.lang.String r8 = "purposesAlwaysActiveStatus"
            org.json.JSONObject r8 = r2.getJSONObject(r8)
            r.c r8 = r1.g(r8)
            r3.f14122l = r8
        L_0x00ec:
            boolean r8 = r2.has(r6)
            if (r8 == 0) goto L_0x0132
            org.json.JSONObject r2 = r2.getJSONObject(r6)
            java.lang.String r8 = "vendorList"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x010a
            java.lang.String r8 = "vendorList"
            org.json.JSONObject r8 = r2.getJSONObject(r8)
            r.o r8 = r1.e(r8)
            r3.f14124n = r8
        L_0x010a:
            java.lang.String r8 = "sdkList"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x011e
            java.lang.String r8 = "sdkList"
            org.json.JSONObject r8 = r2.getJSONObject(r8)
            r.o r8 = r1.e(r8)
            r3.f14123m = r8
        L_0x011e:
            java.lang.String r8 = "fullLegalText"
            boolean r8 = r2.has(r8)
            if (r8 == 0) goto L_0x0132
            java.lang.String r8 = "fullLegalText"
            org.json.JSONObject r2 = r2.getJSONObject(r8)
            r.o r1 = r1.e(r2)
            r3.f14125o = r1
        L_0x0132:
            r.r r1 = r0.f13994b
            r1.getClass()
            r.w r2 = new r.w
            r2.<init>()
            org.json.JSONObject r8 = r1.a()
            int r9 = r1.f14078a
            java.lang.String r10 = "general"
            boolean r11 = r8.has(r10)
            if (r11 == 0) goto L_0x01b1
            org.json.JSONObject r10 = r8.getJSONObject(r10)
            java.lang.String r4 = r10.optString(r4)
            java.lang.String r11 = "backgroundColorDark"
            java.lang.String r11 = r10.optString(r11)
            java.lang.String r12 = ""
            r13 = 11
            if (r9 != r13) goto L_0x0167
            boolean r4 = b.c.o(r11)
            if (r4 == 0) goto L_0x0165
            goto L_0x016d
        L_0x0165:
            r4 = r11
            goto L_0x016e
        L_0x0167:
            boolean r11 = b.c.o(r4)
            if (r11 == 0) goto L_0x016e
        L_0x016d:
            r4 = r12
        L_0x016e:
            r2.f14111a = r4
            java.lang.String r4 = "toggleActiveColor"
            java.lang.String r4 = r10.optString(r4)
            java.lang.String r11 = "toggleActiveColorDark"
            java.lang.String r11 = r10.optString(r11)
            if (r9 != r13) goto L_0x0187
            boolean r4 = b.c.o(r11)
            if (r4 == 0) goto L_0x0185
            goto L_0x018d
        L_0x0185:
            r4 = r11
            goto L_0x018e
        L_0x0187:
            boolean r11 = b.c.o(r4)
            if (r11 == 0) goto L_0x018e
        L_0x018d:
            r4 = r12
        L_0x018e:
            r2.f14113c = r4
            java.lang.String r4 = "toggleInactiveColor"
            java.lang.String r4 = r10.optString(r4)
            java.lang.String r11 = "toggleInactiveColorDark"
            java.lang.String r10 = r10.optString(r11)
            if (r9 != r13) goto L_0x01a7
            boolean r4 = b.c.o(r10)
            if (r4 == 0) goto L_0x01a5
            goto L_0x01af
        L_0x01a5:
            r12 = r10
            goto L_0x01af
        L_0x01a7:
            boolean r9 = b.c.o(r4)
            if (r9 == 0) goto L_0x01ae
            goto L_0x01af
        L_0x01ae:
            r12 = r4
        L_0x01af:
            r2.f14114d = r12
        L_0x01b1:
            java.lang.String r4 = "purposeListItem"
            boolean r9 = r8.has(r4)
            java.lang.String r10 = "titleFontSize"
            java.lang.String r11 = "titleTextColorDark"
            java.lang.String r12 = "titleTextColor"
            java.lang.String r13 = "summary"
            java.lang.String r14 = "fontSize"
            if (r9 == 0) goto L_0x01f9
            org.json.JSONObject r9 = r8.getJSONObject(r4)
            int r15 = r1.f14078a
            r.c r9 = r.r.d(r9, r15, r12, r11, r10)
            boolean r15 = r8.has(r13)
            if (r15 == 0) goto L_0x01f7
            org.json.JSONObject r15 = r8.getJSONObject(r13)
            boolean r16 = r15.has(r7)
            if (r16 == 0) goto L_0x01f7
            org.json.JSONObject r7 = r15.getJSONObject(r7)
            boolean r15 = r7.has(r14)
            if (r15 == 0) goto L_0x01f7
            java.lang.String r7 = r7.getString(r14)
            boolean r15 = b.c.o(r7)
            if (r15 != 0) goto L_0x01f7
            r.m r15 = r9.f13999a
            r15.f14060b = r7
            r9.f13999a = r15
        L_0x01f7:
            r2.f14117g = r9
        L_0x01f9:
            boolean r7 = r8.has(r4)
            if (r7 == 0) goto L_0x0213
            org.json.JSONObject r4 = r8.getJSONObject(r4)
            int r7 = r1.f14078a
            r.c r7 = r.r.d(r4, r7, r12, r11, r10)
            r2.f14118h = r7
            int r7 = r1.f14078a
            r.c r4 = r.r.b(r4, r7)
            r2.f14122l = r4
        L_0x0213:
            boolean r4 = r8.has(r13)
            if (r4 == 0) goto L_0x0247
            org.json.JSONObject r4 = r8.getJSONObject(r13)
            boolean r7 = r4.has(r5)
            if (r7 == 0) goto L_0x0247
            org.json.JSONObject r4 = r4.getJSONObject(r5)
            int r5 = r1.f14078a
            java.lang.String r7 = "textColor"
            java.lang.String r9 = "textColorDark"
            r.c r5 = r.r.d(r4, r5, r7, r9, r14)
            int r10 = r1.f14078a
            r.c r10 = r.r.d(r4, r10, r7, r9, r14)
            int r11 = r1.f14078a
            r.c r4 = r.r.d(r4, r11, r7, r9, r14)
            r2.f14119i = r5
            r2.f14120j = r10
            r2.f14121k = r4
            java.lang.String r4 = r5.f14001c
            r2.f14116f = r4
        L_0x0247:
            boolean r4 = r8.has(r6)
            if (r4 == 0) goto L_0x0278
            org.json.JSONObject r4 = r8.getJSONObject(r6)
            java.lang.String r5 = "policyLink"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x0278
            java.lang.String r5 = "policyLink"
            org.json.JSONObject r4 = r4.getJSONObject(r5)
            int r5 = r1.f14078a
            r6 = 0
            r.o r5 = r.r.f(r4, r5, r6)
            int r7 = r1.f14078a
            r.o r7 = r.r.f(r4, r7, r6)
            int r1 = r1.f14078a
            r.o r1 = r.r.f(r4, r1, r6)
            r2.f14123m = r5
            r2.f14124n = r7
            r2.f14125o = r1
        L_0x0278:
            r.j r1 = r0.f13996d
            r.g r4 = r0.f13993a
            r.v r4 = r4.d()
            r1.getClass()
            if (r3 != 0) goto L_0x02af
            if (r4 == 0) goto L_0x02ac
            java.lang.String r1 = r4.f14110b
            boolean r1 = b.c.o(r1)
            if (r1 == 0) goto L_0x0290
            goto L_0x02ac
        L_0x0290:
            java.lang.String r1 = r4.f14110b
            r.o r3 = r2.f14124n
            r.c r4 = r3.f14064a
            r4.f14001c = r1
            r3.f14064a = r4
            r2.f14124n = r3
            r.o r3 = r2.f14123m
            r.c r4 = r3.f14064a
            r3.f14064a = r4
            r2.f14123m = r3
            r.o r3 = r2.f14125o
            r4.f14001c = r1
            r3.f14064a = r4
            r2.f14125o = r3
        L_0x02ac:
            r3 = r2
            goto L_0x033d
        L_0x02af:
            java.lang.String r1 = r3.f14111a
            java.lang.String r5 = r2.f14111a
            java.lang.String r1 = r.j.a(r1, r5)
            if (r1 == 0) goto L_0x02c1
            boolean r5 = b.c.o(r1)
            if (r5 != 0) goto L_0x02c1
            r3.f14111a = r1
        L_0x02c1:
            java.lang.String r1 = r3.f14116f
            java.lang.String r5 = r2.f14116f
            java.lang.String r1 = r.j.a(r1, r5)
            if (r1 == 0) goto L_0x02d3
            boolean r5 = b.c.o(r1)
            if (r5 != 0) goto L_0x02d3
            r3.f14116f = r1
        L_0x02d3:
            java.lang.String r1 = r3.f14113c
            java.lang.String r5 = r2.f14113c
            java.lang.String r1 = r.j.a(r1, r5)
            if (r1 == 0) goto L_0x02e5
            boolean r5 = b.c.o(r1)
            if (r5 != 0) goto L_0x02e5
            r3.f14113c = r1
        L_0x02e5:
            java.lang.String r1 = r3.f14114d
            java.lang.String r5 = r2.f14114d
            java.lang.String r1 = r.j.a(r1, r5)
            if (r1 == 0) goto L_0x02f7
            boolean r5 = b.c.o(r1)
            if (r5 != 0) goto L_0x02f7
            r3.f14114d = r1
        L_0x02f7:
            r.c r1 = r3.f14117g
            r.c r5 = r2.f14117g
            r.c r1 = r.j.m(r1, r5)
            r3.f14117g = r1
            r.c r1 = r3.f14118h
            r.c r5 = r2.f14118h
            r.c r1 = r.j.m(r1, r5)
            r3.f14118h = r1
            r.c r1 = r3.f14119i
            r.c r5 = r2.f14119i
            r.c r1 = r.j.m(r1, r5)
            r3.f14119i = r1
            r.c r1 = r3.f14120j
            r.c r5 = r2.f14120j
            r.c r1 = r.j.m(r1, r5)
            r3.f14120j = r1
            r.o r1 = r3.f14124n
            r.o r5 = r2.f14124n
            r.o r1 = r.j.h(r1, r5, r4)
            r3.f14124n = r1
            r.o r1 = r3.f14123m
            r.o r5 = r2.f14123m
            r.o r1 = r.j.h(r1, r5, r4)
            r3.f14123m = r1
            r.o r1 = r3.f14125o
            r.o r2 = r2.f14125o
            r.o r1 = r.j.h(r1, r2, r4)
            r3.f14125o = r1
        L_0x033d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r.b0.d():r.w");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:118:0x025a, code lost:
        if (b.c.o(r7) != false) goto L_0x025c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x017f, code lost:
        if (b.c.o(r7) != false) goto L_0x0181;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x019e, code lost:
        if (b.c.o(r6) != false) goto L_0x01a0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x01f6, code lost:
        if (b.c.o(r10) != false) goto L_0x01f8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x026e  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x0277  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x019a  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.z e(int r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r.g r2 = r0.f13993a
            org.json.JSONObject r3 = r2.a()
            r4 = 0
            if (r3 == 0) goto L_0x001a
            java.lang.String r5 = "sdkListTheme"
            boolean r6 = r3.has(r5)
            if (r6 == 0) goto L_0x001a
            org.json.JSONObject r3 = r3.getJSONObject(r5)
            goto L_0x001b
        L_0x001a:
            r3 = r4
        L_0x001b:
            org.json.JSONObject r5 = r2.a()
            if (r5 == 0) goto L_0x002e
            java.lang.String r6 = "vendorListTheme"
            boolean r7 = r5.has(r6)
            if (r7 == 0) goto L_0x002e
            org.json.JSONObject r5 = r5.getJSONObject(r6)
            goto L_0x002f
        L_0x002e:
            r5 = r4
        L_0x002f:
            java.lang.String r6 = "lineBreakColor"
            java.lang.String r7 = "backgroundColor"
            java.lang.String r8 = "buttons"
            java.lang.String r9 = "searchBar"
            java.lang.String r10 = "description"
            java.lang.String r11 = "summary"
            if (r3 == 0) goto L_0x0139
            r.z r12 = new r.z
            r12.<init>()
            boolean r13 = r3.has(r7)
            if (r13 == 0) goto L_0x004e
            java.lang.String r13 = r3.getString(r7)
            r12.f14154a = r13
        L_0x004e:
            boolean r13 = r3.has(r6)
            if (r13 == 0) goto L_0x005a
            java.lang.String r13 = r3.getString(r6)
            r12.f14155b = r13
        L_0x005a:
            java.lang.String r13 = "filterOnColor"
            boolean r14 = r3.has(r13)
            if (r14 == 0) goto L_0x0068
            java.lang.String r13 = r3.getString(r13)
            r12.f14156c = r13
        L_0x0068:
            java.lang.String r13 = "filterOffColor"
            boolean r14 = r3.has(r13)
            if (r14 == 0) goto L_0x0076
            java.lang.String r13 = r3.getString(r13)
            r12.f14157d = r13
        L_0x0076:
            boolean r13 = r3.has(r9)
            if (r13 == 0) goto L_0x0086
            org.json.JSONObject r13 = r3.getJSONObject(r9)
            r.a r13 = r.g.f(r13)
            r12.f14162i = r13
        L_0x0086:
            boolean r13 = r3.has(r11)
            if (r13 == 0) goto L_0x00b2
            org.json.JSONObject r13 = r3.getJSONObject(r11)
            java.lang.String r14 = "title"
            boolean r15 = r13.has(r14)
            if (r15 == 0) goto L_0x00a2
            org.json.JSONObject r14 = r13.getJSONObject(r14)
            r.c r14 = r2.g(r14)
            r12.f14159f = r14
        L_0x00a2:
            boolean r14 = r13.has(r10)
            if (r14 == 0) goto L_0x00b2
            org.json.JSONObject r13 = r13.getJSONObject(r10)
            r.c r13 = r2.g(r13)
            r12.f14160g = r13
        L_0x00b2:
            if (r5 == 0) goto L_0x00c6
            java.lang.String r13 = "allowAllToggleText"
            boolean r14 = r5.has(r13)
            if (r14 == 0) goto L_0x00c6
            org.json.JSONObject r5 = r5.getJSONObject(r13)
            r.c r5 = r2.g(r5)
            r12.f14161h = r5
        L_0x00c6:
            java.lang.String r5 = "filterList"
            boolean r13 = r3.has(r5)
            if (r13 == 0) goto L_0x013a
            org.json.JSONObject r3 = r3.getJSONObject(r5)
            java.lang.String r5 = "selectionColor"
            boolean r5 = r3.has(r5)
            if (r5 == 0) goto L_0x00e2
            java.lang.String r5 = "selectionColor"
            java.lang.String r5 = r3.getString(r5)
            r12.f14163j = r5
        L_0x00e2:
            java.lang.String r5 = "navItem"
            boolean r5 = r3.has(r5)
            if (r5 == 0) goto L_0x00f6
            java.lang.String r5 = "navItem"
            org.json.JSONObject r5 = r3.getJSONObject(r5)
            r.c r5 = r2.g(r5)
            r12.f14164k = r5
        L_0x00f6:
            java.lang.String r5 = "sdkItem"
            boolean r5 = r3.has(r5)
            if (r5 == 0) goto L_0x010a
            java.lang.String r5 = "sdkItem"
            org.json.JSONObject r5 = r3.getJSONObject(r5)
            r.c r5 = r2.g(r5)
            r12.f14165l = r5
        L_0x010a:
            boolean r5 = r3.has(r8)
            if (r5 == 0) goto L_0x013a
            org.json.JSONObject r3 = r3.getJSONObject(r8)
            java.lang.String r5 = "backButtonColor"
            boolean r5 = r3.has(r5)
            if (r5 == 0) goto L_0x0124
            java.lang.String r5 = "backButtonColor"
            java.lang.String r5 = r3.getString(r5)
            r12.f14158e = r5
        L_0x0124:
            java.lang.String r5 = "applyFilter"
            boolean r5 = r3.has(r5)
            if (r5 == 0) goto L_0x013a
            java.lang.String r5 = "applyFilter"
            org.json.JSONObject r3 = r3.getJSONObject(r5)
            r.f r2 = r2.b(r3)
            r12.f14166m = r2
            goto L_0x013a
        L_0x0139:
            r12 = r4
        L_0x013a:
            r.r r2 = r0.f13994b
            r2.getClass()
            r.z r3 = new r.z
            r3.<init>()
            org.json.JSONObject r2 = r2.a()
            java.lang.String r5 = "vendorList"
            boolean r13 = r2.has(r5)
            if (r13 == 0) goto L_0x0154
            org.json.JSONObject r4 = r2.getJSONObject(r5)
        L_0x0154:
            java.lang.String r5 = "general"
            boolean r13 = r2.has(r5)
            java.lang.String r14 = ""
            r15 = 11
            if (r13 == 0) goto L_0x01a5
            org.json.JSONObject r13 = r2.getJSONObject(r5)
            java.lang.String r7 = r13.optString(r7)
            r16 = r14
            java.lang.String r14 = "backgroundColorDark"
            java.lang.String r14 = r13.optString(r14)
            if (r1 != r15) goto L_0x017b
            boolean r7 = b.c.o(r14)
            if (r7 == 0) goto L_0x0179
            goto L_0x0181
        L_0x0179:
            r7 = r14
            goto L_0x0183
        L_0x017b:
            boolean r14 = b.c.o(r7)
            if (r14 == 0) goto L_0x0183
        L_0x0181:
            r7 = r16
        L_0x0183:
            r3.f14154a = r7
            java.lang.String r6 = r13.optString(r6)
            java.lang.String r7 = "lineBreakColorDark"
            java.lang.String r7 = r13.optString(r7)
            if (r1 != r15) goto L_0x019a
            boolean r6 = b.c.o(r7)
            if (r6 == 0) goto L_0x0198
            goto L_0x01a0
        L_0x0198:
            r6 = r7
            goto L_0x01a2
        L_0x019a:
            boolean r7 = b.c.o(r6)
            if (r7 == 0) goto L_0x01a2
        L_0x01a0:
            r6 = r16
        L_0x01a2:
            r3.f14155b = r6
            goto L_0x01a7
        L_0x01a5:
            r16 = r14
        L_0x01a7:
            boolean r6 = r2.has(r11)
            if (r6 == 0) goto L_0x01c7
            org.json.JSONObject r6 = r2.getJSONObject(r11)
            boolean r7 = r6.has(r10)
            if (r7 == 0) goto L_0x01c7
            org.json.JSONObject r6 = r6.getJSONObject(r10)
            java.lang.String r7 = "textColor"
            java.lang.String r10 = "textColorDark"
            java.lang.String r11 = "fontSize"
            r.c r6 = r.r.d(r6, r1, r7, r10, r11)
            r3.f14160g = r6
        L_0x01c7:
            java.lang.String r6 = "purposeListItem"
            boolean r7 = r2.has(r6)
            if (r7 == 0) goto L_0x0202
            org.json.JSONObject r7 = r2.getJSONObject(r6)
            java.lang.String r10 = "titleTextColor"
            java.lang.String r11 = "titleTextColorDark"
            java.lang.String r13 = "titleFontSize"
            r.c r13 = r.r.d(r7, r1, r10, r11, r13)
            r3.f14159f = r13
            java.lang.String r10 = r7.optString(r10)
            java.lang.String r7 = r7.optString(r11)
            if (r1 != r15) goto L_0x01f2
            boolean r10 = b.c.o(r7)
            if (r10 == 0) goto L_0x01f0
            goto L_0x01f8
        L_0x01f0:
            r10 = r7
            goto L_0x01fa
        L_0x01f2:
            boolean r7 = b.c.o(r10)
            if (r7 == 0) goto L_0x01fa
        L_0x01f8:
            r10 = r16
        L_0x01fa:
            r3.f14158e = r10
            r3.f14164k = r13
            r3.f14163j = r10
            r3.f14165l = r13
        L_0x0202:
            boolean r7 = r2.has(r8)
            if (r7 == 0) goto L_0x0223
            org.json.JSONObject r7 = r2.getJSONObject(r8)
            java.lang.String r8 = "savePreferencesButton"
            boolean r10 = r7.has(r8)
            if (r10 == 0) goto L_0x0223
            org.json.JSONObject r7 = r7.getJSONObject(r8)
            r.i r8 = new r.i
            r8.<init>()
            r.f r7 = r8.c(r7, r1)
            r3.f14166m = r7
        L_0x0223:
            if (r4 == 0) goto L_0x02a5
            boolean r7 = r4.has(r5)
            if (r7 == 0) goto L_0x02a5
            org.json.JSONObject r4 = r4.getJSONObject(r5)
            if (r4 == 0) goto L_0x0283
            java.lang.String r5 = "filter"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x0283
            java.lang.String r5 = "filter"
            org.json.JSONObject r5 = r4.getJSONObject(r5)
            java.lang.String r7 = "color"
            java.lang.String r7 = r5.optString(r7)
            java.lang.String r8 = "colorDark"
            java.lang.String r8 = r5.optString(r8)
            if (r1 != r15) goto L_0x0256
            boolean r7 = b.c.o(r8)
            if (r7 == 0) goto L_0x0254
            goto L_0x025c
        L_0x0254:
            r7 = r8
            goto L_0x025e
        L_0x0256:
            boolean r8 = b.c.o(r7)
            if (r8 == 0) goto L_0x025e
        L_0x025c:
            r7 = r16
        L_0x025e:
            r3.f14157d = r7
            java.lang.String r7 = "onColor"
            java.lang.String r7 = r5.optString(r7)
            java.lang.String r8 = "onColorDark"
            java.lang.String r5 = r5.optString(r8)
            if (r1 != r15) goto L_0x0277
            boolean r7 = b.c.o(r5)
            if (r7 == 0) goto L_0x0275
            goto L_0x027d
        L_0x0275:
            r14 = r5
            goto L_0x0281
        L_0x0277:
            boolean r5 = b.c.o(r7)
            if (r5 == 0) goto L_0x0280
        L_0x027d:
            r14 = r16
            goto L_0x0281
        L_0x0280:
            r14 = r7
        L_0x0281:
            r3.f14156c = r14
        L_0x0283:
            if (r4 == 0) goto L_0x0295
            boolean r5 = r4.has(r9)
            if (r5 == 0) goto L_0x0295
            org.json.JSONObject r4 = r4.getJSONObject(r9)
            r.a r4 = r.r.n(r4, r1)
            r3.f14162i = r4
        L_0x0295:
            boolean r4 = r2.has(r6)
            if (r4 == 0) goto L_0x02a5
            org.json.JSONObject r2 = r2.getJSONObject(r6)
            r.c r1 = r.r.m(r2, r1)
            r3.f14161h = r1
        L_0x02a5:
            r.j r1 = r0.f13996d
            r1.getClass()
            if (r12 != 0) goto L_0x02af
            r12 = r3
            goto L_0x0345
        L_0x02af:
            java.lang.String r1 = r12.f14154a
            java.lang.String r2 = r3.f14154a
            java.lang.String r1 = r.j.a(r1, r2)
            if (r1 == 0) goto L_0x02c1
            boolean r2 = b.c.o(r1)
            if (r2 != 0) goto L_0x02c1
            r12.f14154a = r1
        L_0x02c1:
            java.lang.String r1 = r12.f14158e
            java.lang.String r2 = r3.f14158e
            java.lang.String r1 = r.j.a(r1, r2)
            if (r1 == 0) goto L_0x02d3
            boolean r2 = b.c.o(r1)
            if (r2 != 0) goto L_0x02d3
            r12.f14158e = r1
        L_0x02d3:
            r.c r1 = r12.f14159f
            r.c r2 = r3.f14159f
            r.c r1 = r.j.m(r1, r2)
            r12.f14159f = r1
            r.c r1 = r12.f14160g
            r.c r2 = r3.f14160g
            r.c r1 = r.j.m(r1, r2)
            r12.f14160g = r1
            r.c r1 = r12.f14164k
            r.c r2 = r3.f14164k
            r.c r1 = r.j.m(r1, r2)
            r12.f14164k = r1
            r.f r1 = r12.f14166m
            r.f r2 = r3.f14166m
            r.f r1 = r.j.l(r1, r2)
            r12.f14166m = r1
            r.c r1 = r12.f14165l
            r.c r2 = r3.f14165l
            r.c r1 = r.j.k(r1, r2)
            r12.f14165l = r1
            java.lang.String r1 = r12.f14163j
            java.lang.String r2 = r3.f14163j
            java.lang.String r1 = r.j.a(r1, r2)
            java.lang.String r2 = r12.f14156c
            java.lang.String r4 = r3.f14156c
            java.lang.String r2 = r.j.a(r2, r4)
            java.util.Objects.requireNonNull(r2)
            r12.f14156c = r2
            java.lang.String r2 = r12.f14157d
            java.lang.String r4 = r3.f14157d
            java.lang.String r2 = r.j.a(r2, r4)
            java.util.Objects.requireNonNull(r2)
            r12.f14157d = r2
            if (r1 == 0) goto L_0x0331
            boolean r2 = b.c.o(r1)
            if (r2 != 0) goto L_0x0331
            r12.f14163j = r1
        L_0x0331:
            r.a r1 = r12.f14162i
            r.a r2 = r3.f14162i
            r.a r1 = r.j.b(r1, r2)
            r12.f14162i = r1
            r.c r1 = r12.f14161h
            r.c r2 = r3.f14161h
            r.c r1 = r.j.m(r1, r2)
            r12.f14161h = r1
        L_0x0345:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: r.b0.e(int):r.z");
    }

    @NonNull
    public c0 f() {
        JSONObject jSONObject;
        g gVar = this.f13993a;
        JSONObject a10 = gVar.a();
        c0 c0Var = null;
        if (a10 == null || !a10.has(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME)) {
            jSONObject = null;
        } else {
            jSONObject = a10.getJSONObject(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME);
        }
        if (jSONObject != null) {
            c0Var = new c0();
            if (jSONObject.has("backgroundColor")) {
                c0Var.f14005a = jSONObject.getString("backgroundColor");
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                c0Var.f14006b = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                c0Var.f14007c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                c0Var.f14008d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                c0Var.f14015k = jSONObject.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
            }
            if (jSONObject.has("title")) {
                c0Var.f14009e = gVar.g(jSONObject.getJSONObject("title"));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY);
                if (jSONObject2.has("title")) {
                    c0Var.f14010f = gVar.g(jSONObject2.getJSONObject("title"));
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                    c0Var.f14011g = gVar.g(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_CONSENT_TITLE)) {
                c0Var.f14012h = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE)) {
                c0Var.f14013i = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON)) {
                    c0Var.f14014j = gVar.e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON));
                }
            }
        }
        r rVar = this.f13994b;
        rVar.getClass();
        k kVar = new k();
        c0 c0Var2 = new c0();
        JSONObject a11 = rVar.a();
        if (a11.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject4 = a11.getJSONObject(OTVendorListMode.GENERAL);
            c0Var2.f14005a = kVar.a(rVar.f14078a, jSONObject4.optString("backgroundColor"), jSONObject4.optString("backgroundColorDark"));
            String a12 = kVar.a(rVar.f14078a, jSONObject4.optString("toggleActiveColor"), jSONObject4.optString("toggleActiveColorDark"));
            String a13 = kVar.a(rVar.f14078a, jSONObject4.optString("toggleInactiveColor"), jSONObject4.optString("toggleInactiveColorDark"));
            c0Var2.f14006b = a12;
            c0Var2.f14007c = a13;
        }
        if (a11.has("summary")) {
            JSONObject jSONObject5 = a11.getJSONObject("summary");
            if (jSONObject5.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION);
                c d10 = r.d(jSONObject6, rVar.f14078a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", "fontSize");
                c0Var2.f14011g = d10;
                c0Var2.f14010f = d10;
                c0Var2.f14012h = d10;
                c0Var2.f14013i = d10;
                c0Var2.f14015k = kVar.a(rVar.f14078a, jSONObject6.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), jSONObject6.optString("textColorDark"));
            }
        }
        JSONObject b10 = kVar.b(a11, OTUXParamsKeys.OT_UX_LINKS, OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
        if (b10 != null) {
            c0Var2.f14014j = r.f(b10, rVar.f14078a, false);
        }
        JSONObject b11 = kVar.b(a11, "summary", "title");
        c cVar = new c();
        if (b11 != null) {
            m mVar = new m();
            if (b11.has("fontSize")) {
                mVar.f14060b = b11.getString("fontSize");
            }
            cVar.f13999a = mVar;
        }
        if (a11.has("purposeListItem")) {
            JSONObject jSONObject7 = a11.getJSONObject("purposeListItem");
            cVar.f14001c = kVar.a(rVar.f14078a, jSONObject7.optString("titleTextColor"), jSONObject7.optString("titleTextColorDark"));
        }
        c0Var2.f14009e = cVar;
        j jVar = this.f13996d;
        v d11 = this.f13993a.d();
        jVar.getClass();
        if (c0Var == null) {
            if (d11 != null && !c.o(d11.f14110b)) {
                String str = d11.f14110b;
                o oVar = c0Var2.f14014j;
                c cVar2 = oVar.f14064a;
                cVar2.f14001c = str;
                oVar.f14064a = cVar2;
                c0Var2.f14014j = oVar;
            }
            return c0Var2;
        }
        String a14 = j.a(c0Var.f14005a, c0Var2.f14005a);
        if (a14 != null && !c.o(a14)) {
            c0Var.f14005a = a14;
        }
        String a15 = j.a(c0Var.f14015k, c0Var2.f14015k);
        if (a15 != null && !c.o(a15)) {
            c0Var.f14015k = a15;
        }
        String a16 = j.a(c0Var.f14006b, c0Var2.f14006b);
        if (a16 != null && !c.o(a16)) {
            c0Var.f14006b = a16;
        }
        String a17 = j.a(c0Var.f14007c, c0Var2.f14007c);
        if (a17 != null && !c.o(a17)) {
            c0Var.f14007c = a17;
        }
        c0Var.f14009e = j.m(c0Var.f14009e, c0Var2.f14009e);
        c0Var.f14010f = j.m(c0Var.f14010f, c0Var2.f14011g);
        c0Var.f14011g = j.m(c0Var.f14011g, c0Var2.f14011g);
        c0Var.f14014j = j.h(c0Var.f14014j, c0Var2.f14014j, d11);
        c0Var.f14012h = j.m(c0Var.f14012h, c0Var2.f14012h);
        c0Var.f14013i = j.m(c0Var.f14013i, c0Var2.f14013i);
        return c0Var;
    }

    @Nullable
    public d0 g(int i10) {
        JSONObject jSONObject;
        d0 d0Var;
        JSONObject jSONObject2;
        d0 d0Var2;
        g gVar = this.f13993a;
        JSONObject a10 = gVar.a();
        y yVar = null;
        if (a10 == null || !a10.has(OTUXParamsKeys.OT_VENDOR_LIST_THEME)) {
            jSONObject = null;
        } else {
            jSONObject = a10.getJSONObject(OTUXParamsKeys.OT_VENDOR_LIST_THEME);
        }
        if (jSONObject != null) {
            d0Var = new d0();
            if (jSONObject.has("backgroundColor")) {
                d0Var.f14017a = jSONObject.getString("backgroundColor");
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                d0Var.f14018b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON)) {
                d0Var.f14022f = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF)) {
                d0Var.f14023g = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR)) {
                d0Var.f14024h = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                d0Var.f14019c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                d0Var.f14020d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                d0Var.f14021e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                d0Var.f14025i = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                d0Var.f14030n = g.f(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT)) {
                d0Var.f14026j = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT));
            }
            if (jSONObject.has("title")) {
                d0Var.f14027k = gVar.g(jSONObject.getJSONObject("title"));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT)) {
                d0Var.f14028l = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT)) {
                d0Var.f14029m = gVar.g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    d0Var.f14033q = jSONObject3.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE)) {
                    d0Var.f14031o = gVar.b(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE));
                }
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
                    d0Var.f14032p = gVar.b(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON));
                }
            }
        } else {
            d0Var = null;
        }
        JSONObject a11 = gVar.a();
        if (a11 == null || !a11.has("pageHeader")) {
            jSONObject2 = null;
        } else {
            jSONObject2 = a11.getJSONObject("pageHeader");
        }
        if (jSONObject2 != null) {
            yVar = new y();
            c cVar = new c();
            cVar.f13999a = g.c(jSONObject2);
            if (jSONObject2.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                cVar.f14001c = jSONObject2.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            }
            yVar.f14153a = cVar;
        }
        if (yVar != null) {
            if (d0Var == null) {
                d0Var2 = new d0();
            } else {
                d0Var2 = d0Var;
            }
            d0Var2.f14034r = yVar;
        }
        d0 k10 = this.f13994b.k(i10);
        this.f13996d.getClass();
        if (d0Var == null) {
            return k10;
        }
        if (k10 == null) {
            return d0Var;
        }
        String a12 = j.a(d0Var.f14033q, k10.f14033q);
        if (a12 != null && !c.o(a12)) {
            d0Var.f14033q = a12;
        }
        String a13 = j.a(d0Var.f14017a, k10.f14017a);
        if (a13 != null && !c.o(a13)) {
            d0Var.f14017a = a13;
        }
        String a14 = j.a(d0Var.f14025i, k10.f14025i);
        if (a14 != null && !c.o(a14)) {
            d0Var.f14025i = a14;
        }
        d0Var.f14027k = j.m(d0Var.f14027k, k10.f14027k);
        d0Var.f14026j = j.m(d0Var.f14026j, k10.f14026j);
        d0Var.f14029m = j.k(d0Var.f14029m, k10.f14029m);
        String a15 = j.a(d0Var.f14024h, k10.f14024h);
        Objects.requireNonNull(a15);
        d0Var.f14024h = a15;
        d0Var.f14030n = j.b(d0Var.f14030n, k10.f14030n);
        d0Var.f14031o = j.l(d0Var.f14031o, k10.f14031o);
        d0Var.f14032p = j.l(d0Var.f14032p, k10.f14032p);
        String a16 = j.a(d0Var.f14022f, k10.f14022f);
        Objects.requireNonNull(a16);
        d0Var.f14022f = a16;
        String a17 = j.a(d0Var.f14023g, k10.f14023g);
        Objects.requireNonNull(a17);
        d0Var.f14023g = a17;
        d0Var.f14028l = j.m(d0Var.f14028l, k10.f14028l);
        String a18 = j.a(d0Var.f14019c, k10.f14019c);
        if (a18 != null && !c.o(a18)) {
            d0Var.f14019c = a18;
        }
        String a19 = j.a(d0Var.f14020d, k10.f14020d);
        if (a19 == null || c.o(a19)) {
            return d0Var;
        }
        d0Var.f14020d = a19;
        return d0Var;
    }
}
