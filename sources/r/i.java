package r;

import androidx.annotation.NonNull;
import org.json.JSONObject;

public class i {
    @NonNull
    public static m d(@NonNull JSONObject jSONObject) {
        m mVar = new m();
        if (jSONObject.has("fontSize")) {
            mVar.f14060b = jSONObject.getString("fontSize");
        }
        return mVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x002c, code lost:
        if (b.c.o(r6) != false) goto L_0x002e;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.c a(@androidx.annotation.NonNull org.json.JSONObject r4, int r5, java.lang.String r6) {
        /*
            r3 = this;
            r.c r0 = new r.c
            r0.<init>()
            boolean r1 = r4.has(r6)
            if (r1 == 0) goto L_0x0038
            org.json.JSONObject r4 = r4.getJSONObject(r6)
            java.lang.String r6 = "textColor"
            java.lang.String r6 = r4.optString(r6)
            java.lang.String r1 = "textColorDark"
            java.lang.String r1 = r4.optString(r1)
            r2 = 11
            if (r5 != r2) goto L_0x0028
            boolean r5 = b.c.o(r1)
            if (r5 == 0) goto L_0x0026
            goto L_0x002e
        L_0x0026:
            r6 = r1
            goto L_0x0030
        L_0x0028:
            boolean r5 = b.c.o(r6)
            if (r5 == 0) goto L_0x0030
        L_0x002e:
            java.lang.String r6 = ""
        L_0x0030:
            r0.f14001c = r6
            r.m r4 = d(r4)
            r0.f13999a = r4
        L_0x0038:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.i.a(org.json.JSONObject, int, java.lang.String):r.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0094, code lost:
        if (b.c.o(r6) != false) goto L_0x0096;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.c b(org.json.JSONObject r4, int r5, boolean r6, @androidx.annotation.Nullable android.content.Context r7) {
        /*
            r3 = this;
            r.c r0 = new r.c
            r0.<init>()
            java.lang.String r1 = "text"
            boolean r2 = r4.has(r1)
            if (r2 == 0) goto L_0x0055
            if (r6 == 0) goto L_0x0055
            if (r7 != 0) goto L_0x0018
            java.lang.String r6 = r4.getString(r1)
            r0.f14003e = r6
            goto L_0x0055
        L_0x0018:
            java.lang.String r6 = r4.getString(r1)
            h.e r1 = new h.e
            r1.<init>((android.content.Context) r7)
            boolean r7 = r1.B()
            if (r7 == 0) goto L_0x0053
            boolean r7 = b.c.o(r6)
            if (r7 != 0) goto L_0x0053
            org.json.JSONObject r7 = r1.y()
            java.lang.String r1 = "activeIabVendorsCount"
            java.lang.String r7 = n.k.h(r7, r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "<b>"
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = "</b> "
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r1 = "[VENDOR_NUMBER]"
            java.lang.String r6 = r6.replace(r1, r7)
        L_0x0053:
            r0.f14003e = r6
        L_0x0055:
            java.lang.String r6 = "textAlign"
            boolean r7 = r4.has(r6)
            if (r7 == 0) goto L_0x0067
            java.lang.String r6 = r4.getString(r6)
            java.lang.String r6 = n.k.e(r6)
            r0.f14000b = r6
        L_0x0067:
            java.lang.String r6 = "show"
            boolean r7 = r4.has(r6)
            if (r7 == 0) goto L_0x0075
            java.lang.String r6 = r4.getString(r6)
            r0.f14002d = r6
        L_0x0075:
            java.lang.String r6 = "textColor"
            java.lang.String r6 = r4.optString(r6)
            java.lang.String r7 = "textColorDark"
            java.lang.String r7 = r4.optString(r7)
            r1 = 11
            java.lang.String r2 = ""
            if (r5 != r1) goto L_0x0090
            boolean r5 = b.c.o(r7)
            if (r5 == 0) goto L_0x008e
            goto L_0x0096
        L_0x008e:
            r6 = r7
            goto L_0x0097
        L_0x0090:
            boolean r5 = b.c.o(r6)
            if (r5 == 0) goto L_0x0097
        L_0x0096:
            r6 = r2
        L_0x0097:
            r0.f14001c = r6
            r.m r4 = d(r4)
            r0.f13999a = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r.i.b(org.json.JSONObject, int, boolean, android.content.Context):r.c");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x004e, code lost:
        if (b.c.o(r0) != false) goto L_0x0050;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0061 A[Catch:{ JSONException -> 0x007b }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x006a A[Catch:{ JSONException -> 0x007b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public r.f c(org.json.JSONObject r6, int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "show"
            java.lang.String r1 = "text"
            java.lang.String r2 = "borderRadius"
            r.f r3 = new r.f
            r3.<init>()
            boolean r4 = r6.has(r2)     // Catch:{ JSONException -> 0x007b }
            if (r4 == 0) goto L_0x0017
            java.lang.String r2 = r6.getString(r2)     // Catch:{ JSONException -> 0x007b }
            r3.f14042f = r2     // Catch:{ JSONException -> 0x007b }
        L_0x0017:
            boolean r2 = r6.has(r1)     // Catch:{ JSONException -> 0x007b }
            if (r2 == 0) goto L_0x0023
            java.lang.String r1 = r6.getString(r1)     // Catch:{ JSONException -> 0x007b }
            r3.f14043g = r1     // Catch:{ JSONException -> 0x007b }
        L_0x0023:
            boolean r1 = r6.has(r0)     // Catch:{ JSONException -> 0x007b }
            if (r1 == 0) goto L_0x002f
            java.lang.String r0 = r6.getString(r0)     // Catch:{ JSONException -> 0x007b }
            r3.f14044h = r0     // Catch:{ JSONException -> 0x007b }
        L_0x002f:
            java.lang.String r0 = "color"
            java.lang.String r0 = r6.optString(r0)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r1 = "colorDark"
            java.lang.String r1 = r6.optString(r1)     // Catch:{ JSONException -> 0x007b }
            r2 = 11
            java.lang.String r4 = ""
            if (r7 != r2) goto L_0x004a
            boolean r0 = b.c.o(r1)     // Catch:{ JSONException -> 0x007b }
            if (r0 == 0) goto L_0x0048
            goto L_0x0050
        L_0x0048:
            r0 = r1
            goto L_0x0051
        L_0x004a:
            boolean r1 = b.c.o(r0)     // Catch:{ JSONException -> 0x007b }
            if (r1 == 0) goto L_0x0051
        L_0x0050:
            r0 = r4
        L_0x0051:
            r3.f14038b = r0     // Catch:{ JSONException -> 0x007b }
            java.lang.String r0 = "textColor"
            java.lang.String r0 = r6.optString(r0)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r1 = "textColorDark"
            java.lang.String r1 = r6.optString(r1)     // Catch:{ JSONException -> 0x007b }
            if (r7 != r2) goto L_0x006a
            boolean r7 = b.c.o(r1)     // Catch:{ JSONException -> 0x007b }
            if (r7 == 0) goto L_0x0068
            goto L_0x0072
        L_0x0068:
            r4 = r1
            goto L_0x0072
        L_0x006a:
            boolean r7 = b.c.o(r0)     // Catch:{ JSONException -> 0x007b }
            if (r7 == 0) goto L_0x0071
            goto L_0x0072
        L_0x0071:
            r4 = r0
        L_0x0072:
            r3.f14039c = r4     // Catch:{ JSONException -> 0x007b }
            r.m r6 = d(r6)     // Catch:{ JSONException -> 0x007b }
            r3.f14037a = r6     // Catch:{ JSONException -> 0x007b }
            goto L_0x0097
        L_0x007b:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Error in parsing button property :"
            r7.append(r0)
            java.lang.String r6 = r6.getMessage()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 6
            java.lang.String r0 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r0, r6)
        L_0x0097:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r.i.c(org.json.JSONObject, int):r.f");
    }

    public void e(@NonNull JSONObject jSONObject, c cVar, @NonNull String str) {
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("text")) {
                cVar.f14003e = jSONObject2.getString("text");
            }
            if (jSONObject2.has("show")) {
                cVar.f14002d = jSONObject2.getString("show");
            }
        }
    }
}
