package r;

import android.content.Context;
import androidx.annotation.NonNull;
import b.c;
import com.google.android.gms.common.internal.ImagesContract;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;
import org.json.JSONException;
import org.json.JSONObject;

public class r {

    /* renamed from: a  reason: collision with root package name */
    public final int f14078a;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f14079b;

    /* renamed from: c  reason: collision with root package name */
    public Context f14080c;

    public r(@NonNull Context context) {
        JSONObject jSONObject;
        this.f14080c = context;
        try {
            String string = new d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
            if (!c.o(string)) {
                jSONObject = new JSONObject(string);
                this.f14079b = jSONObject;
                this.f14078a = 22;
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e10.getMessage());
        }
        jSONObject = new JSONObject();
        this.f14079b = jSONObject;
        this.f14078a = 22;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        if (b.c.o(r1) != false) goto L_0x0026;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.c b(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            r.c r0 = new r.c
            r0.<init>()
            java.lang.String r1 = "alwaysActiveLabelColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "alwaysActiveLabelColorDark"
            java.lang.String r2 = r5.optString(r2)
            java.lang.String r3 = ""
            r4 = 11
            if (r6 != r4) goto L_0x0020
            boolean r6 = b.c.o(r2)
            if (r6 == 0) goto L_0x001e
            goto L_0x0026
        L_0x001e:
            r1 = r2
            goto L_0x0027
        L_0x0020:
            boolean r6 = b.c.o(r1)
            if (r6 == 0) goto L_0x0027
        L_0x0026:
            r1 = r3
        L_0x0027:
            r0.f14001c = r1
            java.lang.String r6 = "alwaysActiveLabelText"
            boolean r1 = r5.has(r6)
            if (r1 == 0) goto L_0x0037
            java.lang.String r6 = r5.getString(r6)
            r0.f14003e = r6
        L_0x0037:
            java.lang.String r6 = "alwaysActiveLabelFontSize"
            r.m r1 = new r.m
            r1.<init>()
            boolean r2 = r5.has(r6)
            if (r2 == 0) goto L_0x004a
            java.lang.String r5 = r5.getString(r6)
            r1.f14060b = r5
        L_0x004a:
            r0.f13999a = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.b(org.json.JSONObject, int):r.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0038, code lost:
        if (b.c.o(r6) != false) goto L_0x003a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x004a  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.c c(@androidx.annotation.NonNull org.json.JSONObject r4, int r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            r.c r0 = new r.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r4.has(r1)
            if (r2 == 0) goto L_0x0017
            java.lang.String r1 = r4.getString(r1)
            java.lang.String r1 = n.k.e(r1)
            r0.f14000b = r1
        L_0x0017:
            r0.f14003e = r6
            java.lang.String r6 = "textColor"
            java.lang.String r6 = r4.optString(r6)
            java.lang.String r1 = "textColorDark"
            java.lang.String r1 = r4.optString(r1)
            r2 = 11
            java.lang.String r3 = ""
            if (r5 != r2) goto L_0x0034
            boolean r5 = b.c.o(r1)
            if (r5 == 0) goto L_0x0032
            goto L_0x003a
        L_0x0032:
            r6 = r1
            goto L_0x003b
        L_0x0034:
            boolean r5 = b.c.o(r6)
            if (r5 == 0) goto L_0x003b
        L_0x003a:
            r6 = r3
        L_0x003b:
            r0.f14001c = r6
            java.lang.String r5 = "titleFontSize"
            r.m r6 = new r.m
            r6.<init>()
            boolean r1 = r4.has(r5)
            if (r1 == 0) goto L_0x0050
            java.lang.String r4 = r4.getString(r5)
            r6.f14060b = r4
        L_0x0050:
            r0.f13999a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.c(org.json.JSONObject, int, java.lang.String):r.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x001e, code lost:
        if (b.c.o(r4) != false) goto L_0x0020;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002f  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.c d(@androidx.annotation.NonNull org.json.JSONObject r2, int r3, @androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull java.lang.String r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            r.c r0 = new r.c
            r0.<init>()
            java.lang.String r4 = r2.optString(r4)
            java.lang.String r5 = r2.optString(r5)
            r1 = 11
            if (r3 != r1) goto L_0x001a
            boolean r3 = b.c.o(r5)
            if (r3 == 0) goto L_0x0018
            goto L_0x0020
        L_0x0018:
            r4 = r5
            goto L_0x0022
        L_0x001a:
            boolean r3 = b.c.o(r4)
            if (r3 == 0) goto L_0x0022
        L_0x0020:
            java.lang.String r4 = ""
        L_0x0022:
            r0.f14001c = r4
            r.m r3 = new r.m
            r3.<init>()
            boolean r4 = r2.has(r6)
            if (r4 == 0) goto L_0x0035
            java.lang.String r2 = r2.getString(r6)
            r3.f14060b = r2
        L_0x0035:
            r0.f13999a = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.d(org.json.JSONObject, int, java.lang.String, java.lang.String, java.lang.String):r.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0040, code lost:
        if (b.c.o(r4) != false) goto L_0x0042;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0053  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.c e(@androidx.annotation.NonNull org.json.JSONObject r3, @androidx.annotation.NonNull org.json.JSONObject r4, int r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            r.c r0 = new r.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L_0x0017
            java.lang.String r1 = r3.getString(r1)
            java.lang.String r1 = n.k.e(r1)
            r0.f14000b = r1
        L_0x0017:
            boolean r1 = r4.has(r6)
            if (r1 == 0) goto L_0x0023
            java.lang.String r4 = r4.getString(r6)
            r0.f14003e = r4
        L_0x0023:
            java.lang.String r4 = "titleTextColor"
            java.lang.String r4 = r3.optString(r4)
            java.lang.String r6 = "titleTextColorDark"
            java.lang.String r6 = r3.optString(r6)
            r1 = 11
            if (r5 != r1) goto L_0x003c
            boolean r4 = b.c.o(r6)
            if (r4 == 0) goto L_0x003a
            goto L_0x0042
        L_0x003a:
            r4 = r6
            goto L_0x0044
        L_0x003c:
            boolean r5 = b.c.o(r4)
            if (r5 == 0) goto L_0x0044
        L_0x0042:
            java.lang.String r4 = ""
        L_0x0044:
            r0.f14001c = r4
            java.lang.String r4 = "titleFontSize"
            r.m r5 = new r.m
            r5.<init>()
            boolean r6 = r3.has(r4)
            if (r6 == 0) goto L_0x0059
            java.lang.String r3 = r3.getString(r4)
            r5.f14060b = r3
        L_0x0059:
            r0.f13999a = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.e(org.json.JSONObject, org.json.JSONObject, int, java.lang.String):r.c");
    }

    @NonNull
    public static o f(JSONObject jSONObject, int i10, boolean z10) {
        o oVar = new o();
        if (jSONObject.has(ImagesContract.URL)) {
            oVar.f14065b = jSONObject.getString(ImagesContract.URL);
        }
        if (jSONObject.has("show")) {
            oVar.f14067d = String.valueOf(jSONObject.getBoolean("show"));
        }
        oVar.f14064a = new i().b(jSONObject, i10, z10, (Context) null);
        return oVar;
    }

    @NonNull
    public static p g(@NonNull JSONObject jSONObject) {
        p pVar = new p();
        if (jSONObject.has("show")) {
            pVar.f14069a = jSONObject.getString("show");
        }
        if (jSONObject.has(ImagesContract.URL)) {
            pVar.f14070b = jSONObject.getString(ImagesContract.URL);
        }
        return pVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0040, code lost:
        if (b.c.o(r1) != false) goto L_0x0042;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ac  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.h i(@androidx.annotation.NonNull org.json.JSONObject r6, int r7) {
        /*
            r.h r0 = new r.h
            r0.<init>()
            java.lang.String r1 = "show"
            boolean r2 = r6.has(r1)
            if (r2 == 0) goto L_0x0013
            java.lang.String r1 = r6.getString(r1)
            r0.f14053d = r1
        L_0x0013:
            java.lang.String r1 = "showText"
            boolean r2 = r6.has(r1)
            if (r2 == 0) goto L_0x0021
            java.lang.String r1 = r6.getString(r1)
            r0.f14052c = r1
        L_0x0021:
            java.lang.String r1 = "textColor"
            java.lang.String r1 = r6.optString(r1)
            java.lang.String r2 = "textColorDark"
            java.lang.String r2 = r6.optString(r2)
            java.lang.String r3 = ""
            r4 = 11
            if (r7 != r4) goto L_0x003c
            boolean r1 = b.c.o(r2)
            if (r1 == 0) goto L_0x003a
            goto L_0x0042
        L_0x003a:
            r1 = r2
            goto L_0x0043
        L_0x003c:
            boolean r2 = b.c.o(r1)
            if (r2 == 0) goto L_0x0043
        L_0x0042:
            r1 = r3
        L_0x0043:
            r0.f14050a = r1
            r0.f14054e = r1
            r.f r1 = new r.f
            r1.<init>()
            java.lang.String r2 = "color"
            java.lang.String r2 = r6.optString(r2)
            java.lang.String r5 = "colorDark"
            java.lang.String r5 = r6.optString(r5)
            if (r7 != r4) goto L_0x0063
            boolean r7 = b.c.o(r5)
            if (r7 == 0) goto L_0x0061
            goto L_0x006b
        L_0x0061:
            r3 = r5
            goto L_0x006b
        L_0x0063:
            boolean r7 = b.c.o(r2)
            if (r7 == 0) goto L_0x006a
            goto L_0x006b
        L_0x006a:
            r3 = r2
        L_0x006b:
            r1.f14038b = r3
            java.lang.String r7 = "fontSize"
            r.m r2 = new r.m
            r2.<init>()
            boolean r3 = r6.has(r7)
            if (r3 == 0) goto L_0x0080
            java.lang.String r7 = r6.getString(r7)
            r2.f14060b = r7
        L_0x0080:
            r1.f14037a = r2
            java.lang.String r7 = "borderRadius"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto L_0x0090
            java.lang.String r7 = r6.getString(r7)
            r1.f14042f = r7
        L_0x0090:
            java.lang.String r7 = "showAsLink"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto L_0x00a4
            boolean r7 = r6.getBoolean(r7)
            r7 = r7 ^ 1
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r1.f14044h = r7
        L_0x00a4:
            java.lang.String r7 = "text"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto L_0x00b2
            java.lang.String r6 = r6.getString(r7)
            r1.f14043g = r6
        L_0x00b2:
            r0.f14055f = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.i(org.json.JSONObject, int):r.h");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        if (b.c.o(r1) != false) goto L_0x0046;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.c l(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            r.c r0 = new r.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L_0x0017
            java.lang.String r1 = r5.getString(r1)
            java.lang.String r1 = n.k.e(r1)
            r0.f14000b = r1
        L_0x0017:
            java.lang.String r1 = "titleText"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L_0x0025
            java.lang.String r1 = r5.getString(r1)
            r0.f14003e = r1
        L_0x0025:
            java.lang.String r1 = "titleTextColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "titleTextColorDark"
            java.lang.String r2 = r5.optString(r2)
            r3 = 11
            java.lang.String r4 = ""
            if (r6 != r3) goto L_0x0040
            boolean r6 = b.c.o(r2)
            if (r6 == 0) goto L_0x003e
            goto L_0x0046
        L_0x003e:
            r1 = r2
            goto L_0x0047
        L_0x0040:
            boolean r6 = b.c.o(r1)
            if (r6 == 0) goto L_0x0047
        L_0x0046:
            r1 = r4
        L_0x0047:
            r0.f14001c = r1
            java.lang.String r6 = "titleFontSize"
            r.m r1 = new r.m
            r1.<init>()
            boolean r2 = r5.has(r6)
            if (r2 == 0) goto L_0x005c
            java.lang.String r5 = r5.getString(r6)
            r1.f14060b = r5
        L_0x005c:
            r0.f13999a = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.l(org.json.JSONObject, int):r.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0024, code lost:
        if (b.c.o(r1) != false) goto L_0x0026;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.c m(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            r.c r0 = new r.c
            r0.<init>()
            java.lang.String r1 = "titleTextColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "titleTextColorDark"
            java.lang.String r2 = r5.optString(r2)
            java.lang.String r3 = ""
            r4 = 11
            if (r6 != r4) goto L_0x0020
            boolean r6 = b.c.o(r2)
            if (r6 == 0) goto L_0x001e
            goto L_0x0026
        L_0x001e:
            r1 = r2
            goto L_0x0027
        L_0x0020:
            boolean r6 = b.c.o(r1)
            if (r6 == 0) goto L_0x0027
        L_0x0026:
            r1 = r3
        L_0x0027:
            r0.f14001c = r1
            java.lang.String r6 = "titleShow"
            boolean r1 = r5.has(r6)
            if (r1 == 0) goto L_0x0037
            java.lang.String r6 = r5.getString(r6)
            r0.f14002d = r6
        L_0x0037:
            java.lang.String r6 = "titleFontSize"
            r.m r1 = new r.m
            r1.<init>()
            boolean r2 = r5.has(r6)
            if (r2 == 0) goto L_0x004a
            java.lang.String r5 = r5.getString(r6)
            r1.f14060b = r5
        L_0x004a:
            r0.f13999a = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.m(org.json.JSONObject, int):r.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002a, code lost:
        if (b.c.o(r1) != false) goto L_0x002c;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static r.a n(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            r.a r0 = new r.a
            r0.<init>()
            java.lang.String r1 = "textColor"
            boolean r2 = r5.has(r1)
            r3 = 11
            java.lang.String r4 = ""
            if (r2 == 0) goto L_0x0035
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "textColorDark"
            java.lang.String r2 = r5.optString(r2)
            if (r6 != r3) goto L_0x0026
            boolean r1 = b.c.o(r2)
            if (r1 == 0) goto L_0x0024
            goto L_0x002c
        L_0x0024:
            r1 = r2
            goto L_0x002d
        L_0x0026:
            boolean r2 = b.c.o(r1)
            if (r2 == 0) goto L_0x002d
        L_0x002c:
            r1 = r4
        L_0x002d:
            r0.f13976b = r1
            r0.f13977c = r1
            r0.f13978d = r1
            r0.f13980f = r1
        L_0x0035:
            java.lang.String r1 = "backgroundColorDark"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L_0x005c
            java.lang.String r2 = "backgroundColor"
            java.lang.String r2 = r5.optString(r2)
            java.lang.String r5 = r5.optString(r1)
            if (r6 != r3) goto L_0x0052
            boolean r6 = b.c.o(r5)
            if (r6 == 0) goto L_0x0050
            goto L_0x005a
        L_0x0050:
            r4 = r5
            goto L_0x005a
        L_0x0052:
            boolean r5 = b.c.o(r2)
            if (r5 == 0) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r4 = r2
        L_0x005a:
            r0.f13975a = r4
        L_0x005c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.n(org.json.JSONObject, int):r.a");
    }

    @NonNull
    public JSONObject a() {
        return this.f14079b.has("preferenceCenterData") ? this.f14079b.getJSONObject("preferenceCenterData") : new JSONObject();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003c, code lost:
        if (b.c.o(r6) != false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e0, code lost:
        if (b.c.o(r6) != false) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0100, code lost:
        if (b.c.o(r6) != false) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0120, code lost:
        if (b.c.o(r6) != false) goto L_0x0122;
     */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0059  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0113  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x011c  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.x h(int r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            org.json.JSONObject r2 = r20.a()
            r3 = 0
            if (r2 == 0) goto L_0x0596
            r.x r4 = new r.x
            r4.<init>()
            java.lang.String r5 = "general"
            boolean r6 = r2.has(r5)
            java.lang.String r7 = ""
            r8 = 0
            if (r6 == 0) goto L_0x0125
            org.json.JSONObject r5 = r2.getJSONObject(r5)
            java.lang.String r6 = "backgroundColor"
            java.lang.String r6 = r5.optString(r6)
            java.lang.String r9 = "backgroundColorDark"
            java.lang.String r9 = r5.optString(r9)
            r10 = 11
            if (r1 != r10) goto L_0x0038
            boolean r6 = b.c.o(r9)
            if (r6 == 0) goto L_0x0036
            goto L_0x003e
        L_0x0036:
            r6 = r9
            goto L_0x003f
        L_0x0038:
            boolean r9 = b.c.o(r6)
            if (r9 == 0) goto L_0x003f
        L_0x003e:
            r6 = r7
        L_0x003f:
            r4.f14127a = r6
            java.lang.String r6 = "showLogoOnPC"
            boolean r6 = r5.has(r6)
            if (r6 == 0) goto L_0x0051
            java.lang.String r6 = "showLogoOnPC"
            boolean r6 = r5.getBoolean(r6)
            r4.f14132f = r6
        L_0x0051:
            java.lang.String r6 = "showOTLogo"
            boolean r6 = r5.has(r6)
            if (r6 == 0) goto L_0x0061
            java.lang.String r6 = "showOTLogo"
            boolean r6 = r5.getBoolean(r6)
            r4.f14135i = r6
        L_0x0061:
            java.lang.String r6 = "sdkLevelOptOutShow"
            boolean r6 = r5.has(r6)
            if (r6 == 0) goto L_0x0078
            java.lang.String r6 = "sdkLevelOptOutShow"
            boolean r6 = r5.getBoolean(r6)
            if (r6 == 0) goto L_0x0074
            java.lang.String r6 = "true"
            goto L_0x0076
        L_0x0074:
            java.lang.String r6 = "false"
        L_0x0076:
            r4.f14134h = r6
        L_0x0078:
            java.lang.String r6 = "sdkListManageServicesLabel"
            boolean r6 = r5.has(r6)
            if (r6 == 0) goto L_0x008a
            r.c r6 = r4.f14148v
            java.lang.String r9 = "sdkListManageServicesLabel"
            java.lang.String r9 = r5.getString(r9)
            r6.f14003e = r9
        L_0x008a:
            r.c r6 = r4.f14148v
            java.lang.String r6 = r6.f14003e
            boolean r6 = b.c.o(r6)
            if (r6 == 0) goto L_0x0098
            r.c r6 = r4.f14148v
            r6.f14003e = r7
        L_0x0098:
            java.lang.String r6 = "sdkListLabel"
            boolean r6 = r5.has(r6)
            if (r6 == 0) goto L_0x00ab
            r.o r6 = r4.F
            r.c r6 = r6.f14064a
            java.lang.String r9 = "sdkListLabel"
            java.lang.String r9 = r5.getString(r9)
            goto L_0x00b1
        L_0x00ab:
            r.o r6 = r4.F
            r.c r6 = r6.f14064a
            java.lang.String r9 = "SDKs List"
        L_0x00b1:
            r6.f14003e = r9
            r4.f14136j = r8
            java.lang.String r6 = "sdkListShow"
            boolean r6 = r5.has(r6)
            if (r6 == 0) goto L_0x00c5
            java.lang.String r6 = "sdkListShow"
            boolean r6 = r5.getBoolean(r6)
            r4.f14136j = r6
        L_0x00c5:
            java.lang.String r6 = "lineBreakColor"
            java.lang.String r6 = r5.optString(r6)
            java.lang.String r9 = "lineBreakColorDark"
            java.lang.String r9 = r5.optString(r9)
            if (r1 != r10) goto L_0x00dc
            boolean r6 = b.c.o(r9)
            if (r6 == 0) goto L_0x00da
            goto L_0x00e2
        L_0x00da:
            r6 = r9
            goto L_0x00e3
        L_0x00dc:
            boolean r9 = b.c.o(r6)
            if (r9 == 0) goto L_0x00e3
        L_0x00e2:
            r6 = r7
        L_0x00e3:
            r4.f14128b = r6
            java.lang.String r6 = "toggleActiveColor"
            java.lang.String r6 = r5.optString(r6)
            java.lang.String r9 = "toggleActiveColorDark"
            java.lang.String r9 = r5.optString(r9)
            if (r1 != r10) goto L_0x00fc
            boolean r6 = b.c.o(r9)
            if (r6 == 0) goto L_0x00fa
            goto L_0x0102
        L_0x00fa:
            r6 = r9
            goto L_0x0103
        L_0x00fc:
            boolean r9 = b.c.o(r6)
            if (r9 == 0) goto L_0x0103
        L_0x0102:
            r6 = r7
        L_0x0103:
            r4.f14129c = r6
            java.lang.String r6 = "toggleInactiveColor"
            java.lang.String r6 = r5.optString(r6)
            java.lang.String r9 = "toggleInactiveColorDark"
            java.lang.String r5 = r5.optString(r9)
            if (r1 != r10) goto L_0x011c
            boolean r6 = b.c.o(r5)
            if (r6 == 0) goto L_0x011a
            goto L_0x0122
        L_0x011a:
            r6 = r5
            goto L_0x0123
        L_0x011c:
            boolean r5 = b.c.o(r6)
            if (r5 == 0) goto L_0x0123
        L_0x0122:
            r6 = r7
        L_0x0123:
            r4.f14130d = r6
        L_0x0125:
            java.lang.String r5 = "logo"
            boolean r6 = r2.has(r5)
            if (r6 == 0) goto L_0x0137
            org.json.JSONObject r5 = r2.getJSONObject(r5)
            r.p r5 = g(r5)
            r4.A = r5
        L_0x0137:
            java.lang.String r5 = "summary"
            boolean r6 = r2.has(r5)
            java.lang.String r9 = "description"
            r10 = 1
            if (r6 == 0) goto L_0x0184
            org.json.JSONObject r6 = r2.getJSONObject(r5)
            java.lang.String r11 = "title"
            boolean r12 = r6.has(r11)
            if (r12 == 0) goto L_0x015d
            org.json.JSONObject r11 = r6.getJSONObject(r11)
            r.i r12 = new r.i
            r12.<init>()
            r.c r11 = r12.b(r11, r1, r10, r3)
            r4.f14137k = r11
        L_0x015d:
            boolean r11 = r6.has(r9)
            if (r11 == 0) goto L_0x0184
            org.json.JSONObject r6 = r6.getJSONObject(r9)
            r.i r11 = new r.i
            r11.<init>()
            r.c r11 = r11.b(r6, r1, r10, r3)
            r4.f14138l = r11
            r.o r11 = new r.o
            r11.<init>()
            r.i r12 = new r.i
            r12.<init>()
            r.c r6 = r12.b(r6, r1, r8, r3)
            r11.f14064a = r6
            r4.E = r11
        L_0x0184:
            java.lang.String r6 = "buttons"
            boolean r11 = r2.has(r6)
            if (r11 == 0) goto L_0x01ef
            org.json.JSONObject r6 = r2.getJSONObject(r6)
            java.lang.String r11 = "acceptAll"
            boolean r11 = r6.has(r11)
            if (r11 == 0) goto L_0x01a9
            java.lang.String r11 = "acceptAll"
            org.json.JSONObject r11 = r6.getJSONObject(r11)
            r.i r12 = new r.i
            r12.<init>()
            r.f r11 = r12.c(r11, r1)
            r4.f14149w = r11
        L_0x01a9:
            java.lang.String r11 = "rejectAll"
            boolean r11 = r6.has(r11)
            if (r11 == 0) goto L_0x01c2
            java.lang.String r11 = "rejectAll"
            org.json.JSONObject r11 = r6.getJSONObject(r11)
            r.i r12 = new r.i
            r12.<init>()
            r.f r11 = r12.c(r11, r1)
            r4.f14150x = r11
        L_0x01c2:
            java.lang.String r11 = "savePreferencesButton"
            boolean r11 = r6.has(r11)
            if (r11 == 0) goto L_0x01db
            java.lang.String r11 = "savePreferencesButton"
            org.json.JSONObject r11 = r6.getJSONObject(r11)
            r.i r12 = new r.i
            r12.<init>()
            r.f r11 = r12.c(r11, r1)
            r4.f14151y = r11
        L_0x01db:
            java.lang.String r11 = "closeButton"
            boolean r11 = r6.has(r11)
            if (r11 == 0) goto L_0x01ef
            java.lang.String r11 = "closeButton"
            org.json.JSONObject r6 = r6.getJSONObject(r11)
            r.h r6 = i(r6, r1)
            r4.f14152z = r6
        L_0x01ef:
            java.lang.String r6 = "links"
            boolean r6 = r2.has(r6)
            if (r6 == 0) goto L_0x0211
            java.lang.String r6 = "links"
            org.json.JSONObject r6 = r2.getJSONObject(r6)
            java.lang.String r11 = "policyLink"
            boolean r11 = r6.has(r11)
            if (r11 == 0) goto L_0x0211
            java.lang.String r11 = "policyLink"
            org.json.JSONObject r6 = r6.getJSONObject(r11)
            r.o r6 = f(r6, r1, r10)
            r4.D = r6
        L_0x0211:
            java.lang.String r6 = "purposeListItem"
            boolean r11 = r2.has(r6)
            if (r11 == 0) goto L_0x022f
            org.json.JSONObject r11 = r2.getJSONObject(r6)
            r.c r12 = b(r11, r1)
            r4.f14147u = r12
            r.c r11 = m(r11, r1)
            r4.f14146t = r11
            java.lang.String r11 = r11.f14001c
            if (r11 == 0) goto L_0x022f
            r4.f14133g = r11
        L_0x022f:
            java.lang.String r11 = "purposeList"
            boolean r12 = r2.has(r11)
            if (r12 == 0) goto L_0x029c
            org.json.JSONObject r12 = r2.getJSONObject(r11)
            r.c r13 = l(r12, r1)
            r4.f14145s = r13
            r.c r13 = r4.f14148v
            java.lang.String r13 = r13.f14003e
            r.c r14 = l(r12, r1)
            r4.f14148v = r14
            java.lang.String r15 = java.lang.String.valueOf(r10)
            r14.f14002d = r15
            r.c r14 = r4.f14148v
            java.util.Objects.requireNonNull(r13)
            r14.f14003e = r13
            r.o r13 = r4.F
            r.c r14 = r13.f14064a
            java.lang.String r14 = r14.f14003e
            r.c r15 = l(r12, r1)
            r13.f14064a = r15
            java.util.Objects.requireNonNull(r14)
            r15.f14003e = r14
            r.o r14 = r4.E
            r.c r15 = r14.f14064a
            java.lang.String r15 = r15.f14003e
            r.c r12 = l(r12, r1)
            r14.f14064a = r12
            r12.f14003e = r15
            boolean r12 = r4.f14136j
            if (r12 == 0) goto L_0x028a
            java.lang.String r12 = java.lang.String.valueOf(r10)
            r13.f14067d = r12
            r.c r12 = r13.f14064a
            r12.f14004f = r8
            java.lang.String r13 = java.lang.String.valueOf(r10)
            goto L_0x029a
        L_0x028a:
            java.lang.String r12 = java.lang.String.valueOf(r8)
            r13.f14067d = r12
            r.c r12 = r13.f14064a
            r13 = 8
            r12.f14004f = r13
            java.lang.String r13 = java.lang.String.valueOf(r8)
        L_0x029a:
            r12.f14002d = r13
        L_0x029c:
            java.lang.String r12 = "dsIdDetails"
            boolean r12 = r2.has(r12)
            if (r12 == 0) goto L_0x0594
            java.lang.String r12 = "dsIdDetails"
            org.json.JSONObject r12 = r2.optJSONObject(r12)
            java.lang.String r13 = "show"
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x0594
            boolean r14 = r12.optBoolean(r13)
            if (r14 == 0) goto L_0x0594
            boolean r13 = r12.optBoolean(r13)
            java.lang.String r13 = java.lang.Boolean.toString(r13)
            r4.I = r13
            org.json.JSONObject r13 = r2.getJSONObject(r11)
            java.lang.String r14 = "titleText"
            r.c r13 = e(r13, r12, r1, r14)
            r4.f14139m = r13
            java.lang.String r13 = "showDescription"
            boolean r14 = r12.has(r13)
            if (r14 == 0) goto L_0x02f2
            boolean r14 = r12.optBoolean(r13)
            if (r14 == 0) goto L_0x02f2
            boolean r13 = r12.optBoolean(r13)
            java.lang.String r13 = java.lang.Boolean.toString(r13)
            r4.J = r13
            org.json.JSONObject r6 = r2.getJSONObject(r6)
            java.lang.String r13 = "descriptionText"
            r.c r6 = e(r6, r12, r1, r13)
            r4.f14144r = r6
        L_0x02f2:
            java.lang.String r6 = "showTimestamp"
            boolean r13 = r12.has(r6)
            java.lang.String r14 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r15 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r10 = "com.onetrust.otpublishers.headless.preference"
            java.lang.String r3 = "OTT_DEFAULT_USER"
            if (r13 == 0) goto L_0x042d
            boolean r13 = r12.optBoolean(r6)
            if (r13 == 0) goto L_0x042d
            boolean r13 = r12.optBoolean(r6)
            java.lang.String r13 = java.lang.Boolean.toString(r13)
            r4.K = r13
            java.lang.String r6 = r12.optString(r6)
            r4.K = r6
            java.lang.String r6 = "notYetConsentedText"
            boolean r6 = r12.has(r6)
            if (r6 == 0) goto L_0x032c
            org.json.JSONObject r6 = r2.getJSONObject(r11)
            java.lang.String r13 = "notYetConsentedText"
            r.c r6 = e(r6, r12, r1, r13)
            r4.f14143q = r6
        L_0x032c:
            java.lang.String r6 = "timestampTitleText"
            boolean r6 = r12.has(r6)
            if (r6 == 0) goto L_0x0340
            org.json.JSONObject r6 = r2.getJSONObject(r11)
            java.lang.String r11 = "timestampTitleText"
            r.c r6 = e(r6, r12, r1, r11)
            r4.f14141o = r6
        L_0x0340:
            org.json.JSONObject r6 = r2.getJSONObject(r5)
            org.json.JSONObject r6 = r6.getJSONObject(r9)
            android.content.Context r11 = r0.f14080c
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r10)
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r13 = r11.getSharedPreferences(r13, r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r10)
            r8.append(r3)
            java.lang.String r8 = r8.toString()
            r17 = r12
            r12 = 0
            android.content.SharedPreferences r8 = r11.getSharedPreferences(r8, r12)
            java.lang.Boolean r18 = java.lang.Boolean.FALSE
            r19 = r9
            java.lang.String r9 = r18.toString()
            java.lang.String r8 = r8.getString(r15, r9)
            boolean r8 = e.x.v(r8, r12)
            if (r8 == 0) goto L_0x0390
            java.lang.String r8 = r13.getString(r14, r7)
            h.f r9 = new h.f
            r9.<init>(r11, r13, r8)
            r8 = 1
            goto L_0x0392
        L_0x0390:
            r8 = 0
            r9 = 0
        L_0x0392:
            if (r8 == 0) goto L_0x0395
            r13 = r9
        L_0x0395:
            java.lang.String r8 = "OTT_LAST_GIVEN_CONSENT"
            java.lang.String r9 = "0"
            java.lang.String r8 = r13.getString(r8, r9)
            boolean r9 = b.c.o(r8)
            r11 = 0
            if (r9 == 0) goto L_0x03a7
            r8 = r11
            goto L_0x03ab
        L_0x03a7:
            long r8 = java.lang.Long.parseLong(r8)
        L_0x03ab:
            int r13 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r13 == 0) goto L_0x0425
            android.content.Context r8 = r0.f14080c
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r10)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            r13 = 0
            android.content.SharedPreferences r9 = r8.getSharedPreferences(r9, r13)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            r11.append(r3)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r8.getSharedPreferences(r11, r13)
            java.lang.String r12 = r18.toString()
            java.lang.String r11 = r11.getString(r15, r12)
            boolean r11 = e.x.v(r11, r13)
            if (r11 == 0) goto L_0x03f1
            java.lang.String r11 = r9.getString(r14, r7)
            h.f r12 = new h.f
            r12.<init>(r8, r9, r11)
            r8 = 1
            goto L_0x03f3
        L_0x03f1:
            r8 = 0
            r12 = 0
        L_0x03f3:
            if (r8 == 0) goto L_0x03f6
            r9 = r12
        L_0x03f6:
            java.lang.String r8 = "OTT_LAST_GIVEN_CONSENT"
            java.lang.String r11 = "0"
            java.lang.String r8 = r9.getString(r8, r11)
            boolean r9 = b.c.o(r8)
            if (r9 == 0) goto L_0x0407
            r11 = 0
            goto L_0x040b
        L_0x0407:
            long r11 = java.lang.Long.parseLong(r8)
        L_0x040b:
            java.util.TimeZone r8 = java.util.TimeZone.getDefault()
            java.lang.String r9 = "yyyy-MM-dd HH:mm:ss"
            java.text.SimpleDateFormat r9 = b.c.z(r9)
            r9.setTimeZone(r8)
            java.util.Date r8 = new java.util.Date
            r8.<init>()
            r8.setTime(r11)
            java.lang.String r8 = r9.format(r8)
            goto L_0x0426
        L_0x0425:
            r8 = r7
        L_0x0426:
            r.c r6 = c(r6, r1, r8)
            r4.f14142p = r6
            goto L_0x0431
        L_0x042d:
            r19 = r9
            r17 = r12
        L_0x0431:
            org.json.JSONObject r2 = r2.getJSONObject(r5)
            r5 = r19
            org.json.JSONObject r2 = r2.getJSONObject(r5)
            android.content.Context r5 = r0.f14080c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r10)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            r8 = 0
            android.content.SharedPreferences r6 = r5.getSharedPreferences(r6, r8)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r10)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            android.content.SharedPreferences r9 = r5.getSharedPreferences(r9, r8)
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r12 = r11.toString()
            java.lang.String r9 = r9.getString(r15, r12)
            boolean r9 = e.x.v(r9, r8)
            if (r9 == 0) goto L_0x047f
            java.lang.String r8 = r6.getString(r14, r7)
            h.f r9 = new h.f
            r9.<init>(r5, r6, r8)
            r5 = 1
            goto L_0x0481
        L_0x047f:
            r5 = 0
            r9 = 0
        L_0x0481:
            if (r5 == 0) goto L_0x0484
            r6 = r9
        L_0x0484:
            java.lang.String r5 = "OTT_DATA_SUBJECT_IDENTIFIER"
            java.lang.String r6 = r6.getString(r5, r7)
            if (r6 != 0) goto L_0x048d
            r6 = r7
        L_0x048d:
            boolean r6 = b.c.o(r6)
            if (r6 != 0) goto L_0x04e8
            android.content.Context r6 = r0.f14080c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r10)
            r8.append(r3)
            java.lang.String r8 = r8.toString()
            r9 = 0
            android.content.SharedPreferences r8 = r6.getSharedPreferences(r8, r9)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r10)
            r12.append(r3)
            java.lang.String r3 = r12.toString()
            android.content.SharedPreferences r3 = r6.getSharedPreferences(r3, r9)
            java.lang.String r10 = r11.toString()
            java.lang.String r3 = r3.getString(r15, r10)
            boolean r3 = e.x.v(r3, r9)
            if (r3 == 0) goto L_0x04d7
            java.lang.String r3 = r8.getString(r14, r7)
            h.f r9 = new h.f
            r9.<init>(r6, r8, r3)
            r3 = r9
            r16 = 1
            goto L_0x04da
        L_0x04d7:
            r3 = 0
            r16 = 0
        L_0x04da:
            if (r16 == 0) goto L_0x04dd
            r8 = r3
        L_0x04dd:
            java.lang.String r3 = r8.getString(r5, r7)
            if (r3 != 0) goto L_0x04e5
            goto L_0x057c
        L_0x04e5:
            r7 = r3
            goto L_0x057c
        L_0x04e8:
            android.content.Context r6 = r0.f14080c
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r10)
            r8.append(r3)
            java.lang.String r8 = r8.toString()
            r9 = 0
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r8, r9)
            java.lang.String r8 = "OT_GENERIC_PROFILE_IDENTIFIER"
            r9 = 0
            java.lang.String r8 = r6.getString(r8, r9)
            boolean r12 = b.c.o(r8)
            if (r12 == 0) goto L_0x0520
            java.util.UUID r8 = java.util.UUID.randomUUID()
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences$Editor r6 = r6.edit()
            java.lang.String r12 = "OT_GENERIC_PROFILE_IDENTIFIER"
            android.content.SharedPreferences$Editor r6 = r6.putString(r12, r8)
            r6.apply()
        L_0x0520:
            android.content.Context r6 = r0.f14080c
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r10)
            r12.append(r3)
            java.lang.String r10 = r12.toString()
            r12 = 0
            android.content.SharedPreferences r10 = r6.getSharedPreferences(r10, r12)
            h.d r13 = new h.d
            r13.<init>(r6, r3, r12)
            android.content.SharedPreferences r3 = r13.a()
            java.lang.String r11 = r11.toString()
            java.lang.String r3 = r3.getString(r15, r11)
            boolean r3 = e.x.v(r3, r12)
            if (r3 == 0) goto L_0x0559
            java.lang.String r3 = r10.getString(r14, r7)
            h.f r7 = new h.f
            r7.<init>(r6, r10, r3)
            r3 = r7
            r12 = 1
            goto L_0x055a
        L_0x0559:
            r3 = r9
        L_0x055a:
            if (r12 == 0) goto L_0x055e
            r6 = r3
            goto L_0x055f
        L_0x055e:
            r6 = r10
        L_0x055f:
            android.content.SharedPreferences$Editor r6 = r6.edit()
            android.content.SharedPreferences$Editor r5 = r6.putString(r5, r8)
            r5.apply()
            if (r12 == 0) goto L_0x056d
            r10 = r3
        L_0x056d:
            android.content.SharedPreferences$Editor r3 = r10.edit()
            java.lang.String r5 = "OTT_DATA_SUBJECT_IDENTIFIER_TYPE"
            r6 = 1
            android.content.SharedPreferences$Editor r3 = r3.putInt(r5, r6)
            r3.apply()
            r7 = r8
        L_0x057c:
            r.c r1 = c(r2, r1, r7)
            r4.f14140n = r1
            java.lang.String r1 = "showDividerBar"
            r2 = r17
            boolean r1 = r2.has(r1)
            if (r1 == 0) goto L_0x0594
            java.lang.String r1 = "showDividerBar"
            boolean r1 = r2.getBoolean(r1)
            r4.L = r1
        L_0x0594:
            r3 = r4
            goto L_0x0597
        L_0x0596:
            r9 = r3
        L_0x0597:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.h(int):r.x");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0058, code lost:
        if (b.c.o(r8) != false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00cc, code lost:
        if (b.c.o(r15) != false) goto L_0x00ce;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0136, code lost:
        if (b.c.o(r13) != false) goto L_0x0138;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01ef, code lost:
        if (b.c.o(r10) != false) goto L_0x01f1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0149  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.u j() {
        /*
            r17 = this;
            r0 = r17
            org.json.JSONObject r1 = r0.f14079b
            java.lang.String r2 = "bannerData"
            boolean r1 = r1.has(r2)
            r3 = 0
            if (r1 == 0) goto L_0x0014
            org.json.JSONObject r1 = r0.f14079b
            org.json.JSONObject r1 = r1.getJSONObject(r2)
            goto L_0x0015
        L_0x0014:
            r1 = r3
        L_0x0015:
            if (r1 != 0) goto L_0x0018
            return r3
        L_0x0018:
            r.u r2 = new r.u
            r2.<init>()
            java.lang.String r4 = "general"
            boolean r5 = r1.has(r4)
            r6 = 11
            java.lang.String r7 = ""
            if (r5 == 0) goto L_0x005d
            org.json.JSONObject r4 = r1.getJSONObject(r4)
            java.lang.String r5 = "layoutHeight"
            boolean r8 = r4.has(r5)
            if (r8 == 0) goto L_0x003b
            java.lang.String r5 = r4.getString(r5)
            r2.f14095b = r5
        L_0x003b:
            int r5 = r0.f14078a
            java.lang.String r8 = "backgroundColor"
            java.lang.String r8 = r4.optString(r8)
            java.lang.String r9 = "backgroundColorDark"
            java.lang.String r4 = r4.optString(r9)
            if (r5 != r6) goto L_0x0054
            boolean r5 = b.c.o(r4)
            if (r5 == 0) goto L_0x0052
            goto L_0x005a
        L_0x0052:
            r8 = r4
            goto L_0x005b
        L_0x0054:
            boolean r4 = b.c.o(r8)
            if (r4 == 0) goto L_0x005b
        L_0x005a:
            r8 = r7
        L_0x005b:
            r2.f14094a = r8
        L_0x005d:
            java.lang.String r4 = "logo"
            boolean r5 = r1.has(r4)
            if (r5 == 0) goto L_0x006f
            org.json.JSONObject r4 = r1.getJSONObject(r4)
            r.p r4 = g(r4)
            r2.f14107n = r4
        L_0x006f:
            java.lang.String r4 = "summary"
            boolean r5 = r1.has(r4)
            java.lang.String r8 = "text"
            java.lang.String r9 = "textColorDark"
            java.lang.String r10 = "textColor"
            r11 = 1
            if (r5 == 0) goto L_0x0170
            org.json.JSONObject r4 = r1.getJSONObject(r4)
            java.lang.String r5 = "title"
            boolean r12 = r4.has(r5)
            java.lang.String r13 = "textAlign"
            if (r12 == 0) goto L_0x00ed
            org.json.JSONObject r5 = r4.getJSONObject(r5)
            r.i r12 = new r.i
            r12.<init>()
            int r14 = r0.f14078a
            r.c r12 = r12.b(r5, r14, r11, r3)
            r2.f14096c = r12
            int r12 = r0.f14078a
            r.c r14 = new r.c
            r14.<init>()
            boolean r15 = r5.has(r13)
            if (r15 == 0) goto L_0x00b4
            java.lang.String r15 = r5.getString(r13)
            java.lang.String r15 = n.k.e(r15)
            r14.f14000b = r15
        L_0x00b4:
            java.lang.String r15 = r5.optString(r10)
            java.lang.String r16 = r5.optString(r9)
            if (r12 != r6) goto L_0x00c8
            boolean r12 = b.c.o(r16)
            if (r12 == 0) goto L_0x00c5
            goto L_0x00ce
        L_0x00c5:
            r15 = r16
            goto L_0x00cf
        L_0x00c8:
            boolean r12 = b.c.o(r15)
            if (r12 == 0) goto L_0x00cf
        L_0x00ce:
            r15 = r7
        L_0x00cf:
            r14.f14001c = r15
            r.m r5 = r.i.d(r5)
            r14.f13999a = r5
            java.lang.String r5 = "dpdTitle"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x00eb
            java.lang.String r5 = "dpdTitle"
            org.json.JSONObject r5 = r4.getJSONObject(r5)
            java.lang.String r5 = r5.optString(r8)
            r14.f14003e = r5
        L_0x00eb:
            r2.f14097d = r14
        L_0x00ed:
            java.lang.String r5 = "description"
            boolean r12 = r4.has(r5)
            if (r12 == 0) goto L_0x0157
            org.json.JSONObject r5 = r4.getJSONObject(r5)
            r.i r12 = new r.i
            r12.<init>()
            int r14 = r0.f14078a
            android.content.Context r15 = r0.f14080c
            r.c r12 = r12.b(r5, r14, r11, r15)
            r2.f14098e = r12
            int r12 = r0.f14078a
            r.c r14 = new r.c
            r14.<init>()
            boolean r15 = r5.has(r13)
            if (r15 == 0) goto L_0x011f
            java.lang.String r13 = r5.getString(r13)
            java.lang.String r13 = n.k.e(r13)
            r14.f14000b = r13
        L_0x011f:
            java.lang.String r13 = r5.optString(r10)
            java.lang.String r15 = r5.optString(r9)
            if (r12 != r6) goto L_0x0132
            boolean r12 = b.c.o(r15)
            if (r12 == 0) goto L_0x0130
            goto L_0x0138
        L_0x0130:
            r13 = r15
            goto L_0x0139
        L_0x0132:
            boolean r12 = b.c.o(r13)
            if (r12 == 0) goto L_0x0139
        L_0x0138:
            r13 = r7
        L_0x0139:
            r14.f14001c = r13
            r.m r5 = r.i.d(r5)
            r14.f13999a = r5
            java.lang.String r5 = "dpdDescription"
            boolean r5 = r4.has(r5)
            if (r5 == 0) goto L_0x0155
            java.lang.String r5 = "dpdDescription"
            org.json.JSONObject r5 = r4.getJSONObject(r5)
            java.lang.String r5 = r5.optString(r8)
            r14.f14003e = r5
        L_0x0155:
            r2.f14099f = r14
        L_0x0157:
            java.lang.String r5 = "additionalDescription"
            boolean r12 = r4.has(r5)
            if (r12 == 0) goto L_0x0170
            org.json.JSONObject r4 = r4.getJSONObject(r5)
            r.i r5 = new r.i
            r5.<init>()
            int r12 = r0.f14078a
            r.c r3 = r5.b(r4, r12, r11, r3)
            r2.f14100g = r3
        L_0x0170:
            java.lang.String r3 = "buttons"
            boolean r4 = r1.has(r3)
            if (r4 == 0) goto L_0x0238
            org.json.JSONObject r3 = r1.getJSONObject(r3)
            java.lang.String r4 = "acceptAll"
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto L_0x0195
            org.json.JSONObject r4 = r3.getJSONObject(r4)
            r.i r5 = new r.i
            r5.<init>()
            int r12 = r0.f14078a
            r.f r4 = r5.c(r4, r12)
            r2.f14102i = r4
        L_0x0195:
            java.lang.String r4 = "rejectAll"
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto L_0x01ae
            org.json.JSONObject r4 = r3.getJSONObject(r4)
            r.i r5 = new r.i
            r5.<init>()
            int r12 = r0.f14078a
            r.f r4 = r5.c(r4, r12)
            r2.f14103j = r4
        L_0x01ae:
            java.lang.String r4 = "showPreferences"
            boolean r5 = r3.has(r4)
            if (r5 == 0) goto L_0x01f6
            org.json.JSONObject r4 = r3.getJSONObject(r4)
            r.i r5 = new r.i
            r5.<init>()
            int r12 = r0.f14078a
            r.f r5 = r5.c(r4, r12)
            java.lang.String r12 = "showAsLink"
            boolean r12 = r4.has(r12)
            if (r12 == 0) goto L_0x01d6
            java.lang.String r12 = "showAsLink"
            boolean r12 = r4.getBoolean(r12)
            java.lang.String.valueOf(r12)
        L_0x01d6:
            int r12 = r0.f14078a
            java.lang.String r10 = r4.optString(r10)
            java.lang.String r4 = r4.optString(r9)
            if (r12 != r6) goto L_0x01eb
            boolean r6 = b.c.o(r4)
            if (r6 == 0) goto L_0x01e9
            goto L_0x01f1
        L_0x01e9:
            r10 = r4
            goto L_0x01f2
        L_0x01eb:
            boolean r4 = b.c.o(r10)
            if (r4 == 0) goto L_0x01f2
        L_0x01f1:
            r10 = r7
        L_0x01f2:
            r5.f14040d = r10
            r2.f14104k = r5
        L_0x01f6:
            java.lang.String r4 = "closeButton"
            boolean r4 = r3.has(r4)
            if (r4 == 0) goto L_0x020c
            java.lang.String r4 = "closeButton"
            org.json.JSONObject r4 = r3.getJSONObject(r4)
            int r5 = r0.f14078a
            r.h r4 = i(r4, r5)
            r2.f14101h = r4
        L_0x020c:
            java.lang.String r4 = "vendorList"
            boolean r4 = r3.has(r4)
            if (r4 == 0) goto L_0x0238
            java.lang.String r4 = "vendorList"
            org.json.JSONObject r3 = r3.getJSONObject(r4)
            int r4 = r0.f14078a
            r.o r4 = f(r3, r4, r11)
            java.lang.String r5 = "textNonIAB"
            java.lang.String r5 = r3.optString(r5, r7)
            java.lang.String r3 = r3.optString(r8, r7)
            boolean r6 = b.c.o(r5)
            if (r6 != 0) goto L_0x0231
            goto L_0x0232
        L_0x0231:
            r5 = r3
        L_0x0232:
            r.c r3 = r4.f14064a
            r3.f14003e = r5
            r2.f14106m = r4
        L_0x0238:
            java.lang.String r3 = "links"
            boolean r4 = r1.has(r3)
            if (r4 == 0) goto L_0x0262
            org.json.JSONObject r1 = r1.getJSONObject(r3)
            java.lang.String r3 = "policyLink"
            boolean r4 = r1.has(r3)
            if (r4 == 0) goto L_0x0262
            org.json.JSONObject r1 = r1.getJSONObject(r3)
            int r3 = r0.f14078a
            r.o r1 = f(r1, r3, r11)
            r2.f14105l = r1
            r.o r3 = r2.f14106m
            r.c r3 = r3.f14064a
            r.c r1 = r1.f14064a
            java.lang.String r1 = r1.f14000b
            r3.f14000b = r1
        L_0x0262:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.j():r.u");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:109:0x01fd, code lost:
        if (b.c.o(r6) != false) goto L_0x01ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x0226, code lost:
        if (b.c.o(r6) != false) goto L_0x0228;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x0267, code lost:
        if (b.c.o(r5) != false) goto L_0x0269;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x029a, code lost:
        if (b.c.o(r3) != false) goto L_0x029c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0076, code lost:
        if (b.c.o(r14) != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0098, code lost:
        if (b.c.o(r13) != false) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00e6, code lost:
        if (b.c.o(r12) != false) goto L_0x00e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0114, code lost:
        if (b.c.o(r6) != false) goto L_0x0116;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0137, code lost:
        if (b.c.o(r6) != false) goto L_0x0139;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0173, code lost:
        if (b.c.o(r11) != false) goto L_0x017c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x01a0, code lost:
        if (b.c.o(r6) != false) goto L_0x01a2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x02b0  */
    /* JADX WARNING: Removed duplicated region for block: B:151:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x019c  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01a7  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.d0 k(int r21) {
        /*
            r20 = this;
            r0 = r21
            r.d0 r1 = new r.d0
            r1.<init>()
            org.json.JSONObject r2 = r20.a()
            r3 = 0
            if (r2 == 0) goto L_0x001b
            java.lang.String r4 = "vendorList"
            boolean r5 = r2.has(r4)
            if (r5 == 0) goto L_0x001b
            org.json.JSONObject r4 = r2.getJSONObject(r4)
            goto L_0x001c
        L_0x001b:
            r4 = r3
        L_0x001c:
            if (r4 != 0) goto L_0x001f
            return r3
        L_0x001f:
            java.lang.String r3 = "general"
            boolean r5 = r4.has(r3)
            java.lang.String r6 = "onColorDark"
            java.lang.String r7 = "colorDark"
            java.lang.String r8 = "onColor"
            java.lang.String r9 = "color"
            java.lang.String r10 = "filter"
            java.lang.String r11 = ""
            r12 = 11
            if (r5 == 0) goto L_0x00af
            org.json.JSONObject r5 = r4.getJSONObject(r3)
            java.lang.String r13 = "pageHeaderTitle"
            boolean r14 = r5.has(r13)
            if (r14 == 0) goto L_0x0044
            r5.getString(r13)
        L_0x0044:
            java.lang.String r13 = "allowAllConsentText"
            boolean r14 = r5.has(r13)
            if (r14 == 0) goto L_0x004f
            r5.getString(r13)
        L_0x004f:
            boolean r13 = r5.has(r10)
            if (r13 == 0) goto L_0x009d
            org.json.JSONObject r13 = r5.getJSONObject(r10)
            boolean r14 = r13.has(r8)
            if (r14 == 0) goto L_0x007b
            java.lang.String r14 = r13.optString(r8)
            java.lang.String r15 = r5.optString(r6)
            if (r0 != r12) goto L_0x0072
            boolean r14 = b.c.o(r15)
            if (r14 == 0) goto L_0x0070
            goto L_0x0078
        L_0x0070:
            r14 = r15
            goto L_0x0079
        L_0x0072:
            boolean r15 = b.c.o(r14)
            if (r15 == 0) goto L_0x0079
        L_0x0078:
            r14 = r11
        L_0x0079:
            r1.f14022f = r14
        L_0x007b:
            boolean r14 = r13.has(r9)
            if (r14 == 0) goto L_0x009d
            java.lang.String r13 = r13.optString(r9)
            java.lang.String r14 = r5.optString(r7)
            if (r0 != r12) goto L_0x0094
            boolean r13 = b.c.o(r14)
            if (r13 == 0) goto L_0x0092
            goto L_0x009a
        L_0x0092:
            r13 = r14
            goto L_0x009b
        L_0x0094:
            boolean r14 = b.c.o(r13)
            if (r14 == 0) goto L_0x009b
        L_0x009a:
            r13 = r11
        L_0x009b:
            r1.f14023g = r13
        L_0x009d:
            java.lang.String r13 = "searchBar"
            boolean r14 = r5.has(r13)
            if (r14 == 0) goto L_0x00af
            org.json.JSONObject r5 = r5.getJSONObject(r13)
            r.a r5 = n(r5, r0)
            r1.f14030n = r5
        L_0x00af:
            boolean r5 = r2.has(r3)
            java.lang.String r13 = "titleTextColorDark"
            java.lang.String r14 = "titleTextColor"
            java.lang.String r15 = "purposeListItem"
            if (r5 == 0) goto L_0x01aa
            org.json.JSONObject r5 = r2.getJSONObject(r3)
            java.lang.String r12 = "toggleActiveColor"
            boolean r16 = r5.has(r12)
            if (r16 == 0) goto L_0x00ed
            java.lang.String r12 = r5.optString(r12)
            r16 = r11
            java.lang.String r11 = "toggleActiveColorDark"
            java.lang.String r11 = r5.optString(r11)
            r17 = r6
            r6 = 11
            if (r0 != r6) goto L_0x00e2
            boolean r6 = b.c.o(r11)
            if (r6 == 0) goto L_0x00e0
            goto L_0x00e8
        L_0x00e0:
            r12 = r11
            goto L_0x00ea
        L_0x00e2:
            boolean r6 = b.c.o(r12)
            if (r6 == 0) goto L_0x00ea
        L_0x00e8:
            r12 = r16
        L_0x00ea:
            r1.f14019c = r12
            goto L_0x00f1
        L_0x00ed:
            r17 = r6
            r16 = r11
        L_0x00f1:
            java.lang.String r6 = "toggleInactiveColor"
            boolean r11 = r5.has(r6)
            if (r11 == 0) goto L_0x011a
            java.lang.String r6 = r5.optString(r6)
            java.lang.String r11 = "toggleInactiveColorDark"
            java.lang.String r11 = r5.optString(r11)
            r12 = 11
            if (r0 != r12) goto L_0x0110
            boolean r6 = b.c.o(r11)
            if (r6 == 0) goto L_0x010e
            goto L_0x0116
        L_0x010e:
            r6 = r11
            goto L_0x0118
        L_0x0110:
            boolean r11 = b.c.o(r6)
            if (r11 == 0) goto L_0x0118
        L_0x0116:
            r6 = r16
        L_0x0118:
            r1.f14020d = r6
        L_0x011a:
            java.lang.String r6 = "backgroundColor"
            java.lang.String r6 = r5.optString(r6)
            java.lang.String r11 = "backgroundColorDark"
            java.lang.String r5 = r5.optString(r11)
            r11 = 11
            if (r0 != r11) goto L_0x0133
            boolean r6 = b.c.o(r5)
            if (r6 == 0) goto L_0x0131
            goto L_0x0139
        L_0x0131:
            r6 = r5
            goto L_0x013b
        L_0x0133:
            boolean r5 = b.c.o(r6)
            if (r5 == 0) goto L_0x013b
        L_0x0139:
            r6 = r16
        L_0x013b:
            r1.f14017a = r6
            boolean r5 = r2.has(r15)
            if (r5 == 0) goto L_0x01a7
            org.json.JSONObject r5 = r2.getJSONObject(r15)
            r.c r6 = m(r5, r0)
            r1.f14027k = r6
            r.c r6 = m(r5, r0)
            r1.f14028l = r6
            r.y r6 = new r.y
            r6.<init>()
            org.json.JSONObject r11 = r2.getJSONObject(r15)
            r.c r12 = new r.c
            r12.<init>()
            java.lang.String r18 = r11.optString(r14)
            java.lang.String r11 = r11.optString(r13)
            r19 = r8
            r8 = 11
            if (r0 != r8) goto L_0x0176
            boolean r8 = b.c.o(r11)
            if (r8 == 0) goto L_0x0181
            goto L_0x017c
        L_0x0176:
            boolean r8 = b.c.o(r18)
            if (r8 == 0) goto L_0x017f
        L_0x017c:
            r11 = r16
            goto L_0x0181
        L_0x017f:
            r11 = r18
        L_0x0181:
            r12.f14001c = r11
            r6.f14153a = r12
            r1.f14034r = r6
            java.lang.String r6 = r5.optString(r14)
            java.lang.String r5 = r5.optString(r13)
            r8 = 11
            if (r0 != r8) goto L_0x019c
            boolean r6 = b.c.o(r5)
            if (r6 == 0) goto L_0x019a
            goto L_0x01a2
        L_0x019a:
            r6 = r5
            goto L_0x01a4
        L_0x019c:
            boolean r5 = b.c.o(r6)
            if (r5 == 0) goto L_0x01a4
        L_0x01a2:
            r6 = r16
        L_0x01a4:
            r1.f14033q = r6
            goto L_0x01b0
        L_0x01a7:
            r19 = r8
            goto L_0x01b0
        L_0x01aa:
            r17 = r6
            r19 = r8
            r16 = r11
        L_0x01b0:
            java.lang.String r5 = "buttons"
            boolean r6 = r2.has(r5)
            if (r6 == 0) goto L_0x0203
            org.json.JSONObject r5 = r2.getJSONObject(r5)
            java.lang.String r6 = "savePreferencesButton"
            boolean r8 = r5.has(r6)
            if (r8 == 0) goto L_0x0203
            boolean r8 = r5.has(r6)
            if (r8 == 0) goto L_0x0203
            org.json.JSONObject r5 = r5.getJSONObject(r6)
            r.i r6 = new r.i
            r6.<init>()
            r.f r6 = r6.c(r5, r0)
            r1.f14031o = r6
            r.i r6 = new r.i
            r6.<init>()
            r.f r6 = r6.c(r5, r0)
            r1.f14032p = r6
            java.lang.String r6 = r5.optString(r9)
            java.lang.String r5 = r5.optString(r7)
            r8 = 11
            if (r0 != r8) goto L_0x01f9
            boolean r6 = b.c.o(r5)
            if (r6 == 0) goto L_0x01f7
            goto L_0x01ff
        L_0x01f7:
            r6 = r5
            goto L_0x0201
        L_0x01f9:
            boolean r5 = b.c.o(r6)
            if (r5 == 0) goto L_0x0201
        L_0x01ff:
            r6 = r16
        L_0x0201:
            r1.f14024h = r6
        L_0x0203:
            boolean r5 = r2.has(r15)
            if (r5 == 0) goto L_0x0240
            org.json.JSONObject r5 = r2.getJSONObject(r15)
            java.lang.String r6 = r5.optString(r14)
            java.lang.String r8 = r5.optString(r13)
            r11 = 11
            if (r0 != r11) goto L_0x0222
            boolean r6 = b.c.o(r8)
            if (r6 == 0) goto L_0x0220
            goto L_0x0228
        L_0x0220:
            r6 = r8
            goto L_0x022a
        L_0x0222:
            boolean r8 = b.c.o(r6)
            if (r8 == 0) goto L_0x022a
        L_0x0228:
            r6 = r16
        L_0x022a:
            r1.f14024h = r6
            r.c r8 = m(r5, r0)
            r1.f14027k = r8
            r.c r8 = m(r5, r0)
            r1.f14029m = r8
            r.c r5 = m(r5, r0)
            r1.f14026j = r5
            r1.f14025i = r6
        L_0x0240:
            boolean r5 = r2.has(r3)
            if (r5 == 0) goto L_0x026d
            org.json.JSONObject r2 = r2.getJSONObject(r3)
            java.lang.String r5 = "lineBreakColor"
            java.lang.String r5 = r2.optString(r5)
            java.lang.String r6 = "lineBreakColorDark"
            java.lang.String r2 = r2.optString(r6)
            r6 = 11
            if (r0 != r6) goto L_0x0263
            boolean r5 = b.c.o(r2)
            if (r5 == 0) goto L_0x0261
            goto L_0x0269
        L_0x0261:
            r5 = r2
            goto L_0x026b
        L_0x0263:
            boolean r2 = b.c.o(r5)
            if (r2 == 0) goto L_0x026b
        L_0x0269:
            r5 = r16
        L_0x026b:
            r1.f14018b = r5
        L_0x026d:
            boolean r2 = r4.has(r3)
            if (r2 == 0) goto L_0x02c5
            org.json.JSONObject r2 = r4.getJSONObject(r3)
            boolean r3 = r2.has(r10)
            if (r3 == 0) goto L_0x02c5
            org.json.JSONObject r2 = r2.getJSONObject(r10)
            java.lang.String r3 = r2.optString(r9)
            java.lang.String r4 = r2.optString(r7)
            r5 = 11
            if (r0 != r5) goto L_0x0296
            boolean r3 = b.c.o(r4)
            if (r3 == 0) goto L_0x0294
            goto L_0x029c
        L_0x0294:
            r3 = r4
            goto L_0x029e
        L_0x0296:
            boolean r4 = b.c.o(r3)
            if (r4 == 0) goto L_0x029e
        L_0x029c:
            r3 = r16
        L_0x029e:
            r1.f14023g = r3
            r3 = r19
            java.lang.String r3 = r2.optString(r3)
            r4 = r17
            java.lang.String r2 = r2.optString(r4)
            r4 = 11
            if (r0 != r4) goto L_0x02b9
            boolean r0 = b.c.o(r2)
            if (r0 == 0) goto L_0x02b7
            goto L_0x02bf
        L_0x02b7:
            r11 = r2
            goto L_0x02c3
        L_0x02b9:
            boolean r0 = b.c.o(r3)
            if (r0 == 0) goto L_0x02c2
        L_0x02bf:
            r11 = r16
            goto L_0x02c3
        L_0x02c2:
            r11 = r3
        L_0x02c3:
            r1.f14022f = r11
        L_0x02c5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r.r.k(int):r.d0");
    }

    public r(@NonNull Context context, int i10) {
        JSONObject jSONObject;
        this.f14080c = context;
        try {
            String string = new d(context, "OTT_DEFAULT_USER").a().getString("OT_MOBILE_DATA", "");
            if (!c.o(string)) {
                jSONObject = new JSONObject(string);
                this.f14079b = jSONObject;
                this.f14078a = i10;
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e10.getMessage());
        }
        jSONObject = new JSONObject();
        this.f14079b = jSONObject;
        this.f14078a = i10;
    }
}
