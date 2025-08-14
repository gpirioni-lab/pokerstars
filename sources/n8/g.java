package n8;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0000*\u00020\u0001\u001a\u001e\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002\u001a%\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lorg/json/JSONObject;", "Ln8/h;", "a", "d", "", "key", "value", "c", "", "b", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Integer;)Lorg/json/JSONObject;", "infra_release"}, k = 2, mv = {1, 6, 0})
public final class g {
    @NotNull
    public static final h a(@NotNull JSONObject jSONObject) {
        boolean z10 = false;
        boolean optBoolean = jSONObject.optBoolean(TtmlNode.BOLD, false);
        boolean optBoolean2 = jSONObject.optBoolean(TtmlNode.ITALIC, false);
        String optString = jSONObject.optString("color");
        String optString2 = jSONObject.optString("border-color");
        Integer valueOf = Integer.valueOf(jSONObject.optInt("border-radius", -1));
        if (valueOf.intValue() < 0) {
            z10 = true;
        }
        if (z10) {
            valueOf = null;
        }
        return new h(optBoolean, optBoolean2, optString, optString2, valueOf, jSONObject.optString("background-color"));
    }

    private static final JSONObject b(JSONObject jSONObject, String str, Integer num) {
        return num != null ? jSONObject.put(str, num.intValue()) : jSONObject;
    }

    private static final JSONObject c(JSONObject jSONObject, String str, String str2) {
        return str2 != null ? jSONObject.put(str, str2) : jSONObject;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0044, code lost:
        if (r5 == false) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002b, code lost:
        if (r5 == false) goto L_0x002f;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final org.json.JSONObject d(@org.jetbrains.annotations.NotNull n8.h r6) {
        /*
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            boolean r1 = r6.b()
            java.lang.String r2 = "bold"
            org.json.JSONObject r0 = r0.put(r2, r1)
            boolean r1 = r6.e()
            java.lang.String r2 = "italic"
            org.json.JSONObject r0 = r0.put(r2, r1)
            java.lang.String r1 = r6.f()
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L_0x002e
            int r5 = r1.length()
            if (r5 != 0) goto L_0x002a
            r5 = 1
            goto L_0x002b
        L_0x002a:
            r5 = 0
        L_0x002b:
            if (r5 != 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r1 = r4
        L_0x002f:
            java.lang.String r5 = "color"
            org.json.JSONObject r0 = c(r0, r5, r1)
            java.lang.String r1 = r6.a()
            if (r1 == 0) goto L_0x0047
            int r5 = r1.length()
            if (r5 != 0) goto L_0x0043
            r5 = 1
            goto L_0x0044
        L_0x0043:
            r5 = 0
        L_0x0044:
            if (r5 != 0) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r1 = r4
        L_0x0048:
            java.lang.String r5 = "background-color"
            org.json.JSONObject r0 = c(r0, r5, r1)
            java.lang.String r1 = r6.c()
            if (r1 == 0) goto L_0x005f
            int r5 = r1.length()
            if (r5 != 0) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r2 = 0
        L_0x005c:
            if (r2 != 0) goto L_0x005f
            r4 = r1
        L_0x005f:
            java.lang.String r1 = "border-color"
            org.json.JSONObject r0 = c(r0, r1, r4)
            java.lang.Integer r6 = r6.d()
            java.lang.String r1 = "border-radius"
            org.json.JSONObject r6 = b(r0, r1, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: n8.g.d(n8.h):org.json.JSONObject");
    }
}
