package y;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public d f16182a;

    /* renamed from: b  reason: collision with root package name */
    public Context f16183b;

    /* renamed from: c  reason: collision with root package name */
    public b f16184c;

    public c(@NonNull Context context) {
        this.f16183b = context;
        this.f16182a = new d(context, "OTT_DEFAULT_USER");
        this.f16184c = new b(context);
    }

    public static String a(String str, String str2) {
        if (b.c.o(str)) {
            return str2;
        }
        return str2 + "~" + str;
    }

    @NonNull
    public static String b(String str, @NonNull ArrayList<Integer> arrayList, int i10, @NonNull String str2) {
        if (b.c.o(str)) {
            return str2;
        }
        arrayList.add(Integer.valueOf(i10));
        return str;
    }

    public static void e(String str, int i10, boolean z10, StringBuilder sb2) {
        if (str.equals(String.valueOf(i10)) && z10) {
            if (!b.c.o(sb2.toString())) {
                sb2.append("_");
            }
            sb2.append(str);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x029e  */
    /* JADX WARNING: Removed duplicated region for block: B:103:0x02a1  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x02a9  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02e5  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x02f1  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x02f5  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x02f8  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0303  */
    /* JADX WARNING: Removed duplicated region for block: B:118:0x0306  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x030f  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0312  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01bd  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01c8  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x01cf  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x01da  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01dd  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x01e5  */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x021f  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x022a  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0231  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x023c  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x0281  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x028c  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0293  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String c(@androidx.annotation.NonNull java.util.ArrayList<java.lang.Integer> r23) {
        /*
            r22 = this;
            r0 = r22
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ""
            r1.<init>(r2)
            h.d r3 = r0.f16182a
            android.content.SharedPreferences r3 = r3.a()
            java.lang.String r4 = "OT_TEMPLATE_TYPE"
            java.lang.String r3 = r3.getString(r4, r2)
            boolean r5 = b.c.o(r3)
            if (r5 == 0) goto L_0x001c
            r3 = r2
        L_0x001c:
            h.d r5 = r0.f16182a
            android.content.SharedPreferences r5 = r5.a()
            java.lang.String r6 = "OT_COMPUTE_CCPA_REGION"
            r7 = 0
            boolean r5 = r5.getBoolean(r6, r7)
            r6 = 0
        L_0x002a:
            int r8 = r23.size()
            if (r6 >= r8) goto L_0x0325
            r8 = r23
            java.lang.Object r9 = r8.get(r6)
            java.lang.Integer r9 = (java.lang.Integer) r9
            java.lang.String r9 = r9.toString()
            r10 = 2
            java.lang.String r10 = java.lang.String.valueOf(r10)
            boolean r10 = r9.equals(r10)
            if (r10 == 0) goto L_0x0050
            boolean r10 = e.f.g(r3)
            if (r10 == 0) goto L_0x0050
            r1.append(r9)
        L_0x0050:
            r10 = 6
            e(r9, r10, r5, r1)
            android.content.Context r11 = r0.f16183b
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "com.onetrust.otpublishers.headless.preference"
            r12.append(r13)
            java.lang.String r14 = "OTT_DEFAULT_USER"
            r12.append(r14)
            java.lang.String r12 = r12.toString()
            android.content.SharedPreferences r12 = r11.getSharedPreferences(r12, r7)
            h.d r15 = new h.d
            r15.<init>(r11, r14, r7)
            android.content.SharedPreferences r15 = r15.a()
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            java.lang.String r10 = r16.toString()
            r17 = r3
            java.lang.String r3 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r10 = r15.getString(r3, r10)
            boolean r10 = e.x.v(r10, r7)
            java.lang.String r15 = "OT_ACTIVE_PROFILE_ID"
            r18 = 0
            r19 = 1
            if (r10 == 0) goto L_0x009b
            java.lang.String r10 = r12.getString(r15, r2)
            h.f r7 = new h.f
            r7.<init>(r11, r12, r10)
            r10 = 1
            goto L_0x009e
        L_0x009b:
            r7 = r18
            r10 = 0
        L_0x009e:
            if (r10 == 0) goto L_0x00a2
            r11 = r7
            goto L_0x00a3
        L_0x00a2:
            r11 = r12
        L_0x00a3:
            java.lang.String r11 = r11.getString(r4, r2)
            boolean r20 = b.c.o(r11)
            if (r20 == 0) goto L_0x00ae
            r11 = r2
        L_0x00ae:
            if (r10 == 0) goto L_0x00b1
            r12 = r7
        L_0x00b1:
            java.lang.String r7 = "OT_USE_GPP_USNATIONAL"
            r10 = 0
            boolean r12 = r12.getBoolean(r7, r10)
            java.lang.String r10 = "USNATIONAL"
            if (r12 == 0) goto L_0x00bd
            r11 = r10
        L_0x00bd:
            boolean r11 = r10.equalsIgnoreCase(r11)
            r12 = 7
            e(r9, r12, r11, r1)
            android.content.Context r12 = r0.f16183b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r13)
            r11.append(r14)
            java.lang.String r11 = r11.toString()
            r20 = r5
            r5 = 0
            android.content.SharedPreferences r11 = r12.getSharedPreferences(r11, r5)
            h.d r8 = new h.d
            r8.<init>(r12, r14, r5)
            android.content.SharedPreferences r8 = r8.a()
            r21 = r10
            java.lang.String r10 = r16.toString()
            java.lang.String r8 = r8.getString(r3, r10)
            boolean r8 = e.x.v(r8, r5)
            if (r8 == 0) goto L_0x0101
            java.lang.String r5 = r11.getString(r15, r2)
            h.f r8 = new h.f
            r8.<init>(r12, r11, r5)
            r5 = 1
            goto L_0x0104
        L_0x0101:
            r8 = r18
            r5 = 0
        L_0x0104:
            if (r5 == 0) goto L_0x0108
            r10 = r8
            goto L_0x0109
        L_0x0108:
            r10 = r11
        L_0x0109:
            java.lang.String r10 = r10.getString(r4, r2)
            boolean r12 = b.c.o(r10)
            if (r12 == 0) goto L_0x0114
            r10 = r2
        L_0x0114:
            if (r5 == 0) goto L_0x0117
            r11 = r8
        L_0x0117:
            r5 = 0
            boolean r8 = r11.getBoolean(r7, r5)
            if (r8 == 0) goto L_0x0120
            r10 = r21
        L_0x0120:
            java.lang.String r5 = "CPRA"
            boolean r5 = r5.equalsIgnoreCase(r10)
            if (r5 != 0) goto L_0x018a
            android.content.Context r5 = r0.f16183b
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r13)
            r8.append(r14)
            java.lang.String r8 = r8.toString()
            r10 = 0
            android.content.SharedPreferences r8 = r5.getSharedPreferences(r8, r10)
            h.d r11 = new h.d
            r11.<init>(r5, r14, r10)
            android.content.SharedPreferences r11 = r11.a()
            java.lang.String r12 = r16.toString()
            java.lang.String r11 = r11.getString(r3, r12)
            boolean r11 = e.x.v(r11, r10)
            if (r11 == 0) goto L_0x0160
            java.lang.String r10 = r8.getString(r15, r2)
            h.f r11 = new h.f
            r11.<init>(r5, r8, r10)
            r5 = 1
            goto L_0x0163
        L_0x0160:
            r11 = r18
            r5 = 0
        L_0x0163:
            if (r5 == 0) goto L_0x0167
            r10 = r11
            goto L_0x0168
        L_0x0167:
            r10 = r8
        L_0x0168:
            java.lang.String r10 = r10.getString(r4, r2)
            boolean r12 = b.c.o(r10)
            if (r12 == 0) goto L_0x0173
            r10 = r2
        L_0x0173:
            if (r5 == 0) goto L_0x0176
            r8 = r11
        L_0x0176:
            r5 = 0
            boolean r8 = r8.getBoolean(r7, r5)
            if (r8 == 0) goto L_0x017f
            r10 = r21
        L_0x017f:
            java.lang.String r5 = "CCPA"
            boolean r5 = r5.equalsIgnoreCase(r10)
            if (r5 == 0) goto L_0x0188
            goto L_0x018a
        L_0x0188:
            r5 = 0
            goto L_0x018b
        L_0x018a:
            r5 = 1
        L_0x018b:
            r8 = 8
            e(r9, r8, r5, r1)
            android.content.Context r8 = r0.f16183b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r13)
            r10.append(r14)
            java.lang.String r10 = r10.toString()
            r11 = 0
            android.content.SharedPreferences r10 = r8.getSharedPreferences(r10, r11)
            h.d r12 = new h.d
            r12.<init>(r8, r14, r11)
            android.content.SharedPreferences r12 = r12.a()
            java.lang.String r5 = r16.toString()
            java.lang.String r5 = r12.getString(r3, r5)
            boolean r5 = e.x.v(r5, r11)
            if (r5 == 0) goto L_0x01c8
            java.lang.String r5 = r10.getString(r15, r2)
            h.f r11 = new h.f
            r11.<init>(r8, r10, r5)
            r5 = 1
            goto L_0x01cb
        L_0x01c8:
            r11 = r18
            r5 = 0
        L_0x01cb:
            if (r5 == 0) goto L_0x01cf
            r8 = r11
            goto L_0x01d0
        L_0x01cf:
            r8 = r10
        L_0x01d0:
            java.lang.String r8 = r8.getString(r4, r2)
            boolean r12 = b.c.o(r8)
            if (r12 == 0) goto L_0x01db
            r8 = r2
        L_0x01db:
            if (r5 == 0) goto L_0x01de
            r10 = r11
        L_0x01de:
            r5 = 0
            boolean r10 = r10.getBoolean(r7, r5)
            if (r10 == 0) goto L_0x01e7
            r8 = r21
        L_0x01e7:
            java.lang.String r5 = "CDPA"
            boolean r5 = r5.equalsIgnoreCase(r8)
            r8 = 9
            e(r9, r8, r5, r1)
            android.content.Context r8 = r0.f16183b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r13)
            r10.append(r14)
            java.lang.String r10 = r10.toString()
            r11 = 0
            android.content.SharedPreferences r10 = r8.getSharedPreferences(r10, r11)
            h.d r12 = new h.d
            r12.<init>(r8, r14, r11)
            android.content.SharedPreferences r12 = r12.a()
            java.lang.String r5 = r16.toString()
            java.lang.String r5 = r12.getString(r3, r5)
            boolean r5 = e.x.v(r5, r11)
            if (r5 == 0) goto L_0x022a
            java.lang.String r5 = r10.getString(r15, r2)
            h.f r11 = new h.f
            r11.<init>(r8, r10, r5)
            r5 = 1
            goto L_0x022d
        L_0x022a:
            r11 = r18
            r5 = 0
        L_0x022d:
            if (r5 == 0) goto L_0x0231
            r8 = r11
            goto L_0x0232
        L_0x0231:
            r8 = r10
        L_0x0232:
            java.lang.String r8 = r8.getString(r4, r2)
            boolean r12 = b.c.o(r8)
            if (r12 == 0) goto L_0x023d
            r8 = r2
        L_0x023d:
            if (r5 == 0) goto L_0x0240
            r10 = r11
        L_0x0240:
            r5 = 0
            boolean r10 = r10.getBoolean(r7, r5)
            if (r10 == 0) goto L_0x0249
            r8 = r21
        L_0x0249:
            java.lang.String r5 = "COLORADO"
            boolean r5 = r5.equalsIgnoreCase(r8)
            r8 = 10
            e(r9, r8, r5, r1)
            android.content.Context r8 = r0.f16183b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r13)
            r10.append(r14)
            java.lang.String r10 = r10.toString()
            r11 = 0
            android.content.SharedPreferences r10 = r8.getSharedPreferences(r10, r11)
            h.d r12 = new h.d
            r12.<init>(r8, r14, r11)
            android.content.SharedPreferences r12 = r12.a()
            java.lang.String r5 = r16.toString()
            java.lang.String r5 = r12.getString(r3, r5)
            boolean r5 = e.x.v(r5, r11)
            if (r5 == 0) goto L_0x028c
            java.lang.String r5 = r10.getString(r15, r2)
            h.f r11 = new h.f
            r11.<init>(r8, r10, r5)
            r5 = 1
            goto L_0x028f
        L_0x028c:
            r11 = r18
            r5 = 0
        L_0x028f:
            if (r5 == 0) goto L_0x0293
            r8 = r11
            goto L_0x0294
        L_0x0293:
            r8 = r10
        L_0x0294:
            java.lang.String r8 = r8.getString(r4, r2)
            boolean r12 = b.c.o(r8)
            if (r12 == 0) goto L_0x029f
            r8 = r2
        L_0x029f:
            if (r5 == 0) goto L_0x02a2
            r10 = r11
        L_0x02a2:
            r5 = 0
            boolean r10 = r10.getBoolean(r7, r5)
            if (r10 == 0) goto L_0x02ab
            r8 = r21
        L_0x02ab:
            java.lang.String r5 = "UCPA"
            boolean r5 = r5.equalsIgnoreCase(r8)
            r8 = 11
            e(r9, r8, r5, r1)
            r5 = 12
            android.content.Context r8 = r0.f16183b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r13)
            r10.append(r14)
            java.lang.String r10 = r10.toString()
            r11 = 0
            android.content.SharedPreferences r10 = r8.getSharedPreferences(r10, r11)
            h.d r12 = new h.d
            r12.<init>(r8, r14, r11)
            android.content.SharedPreferences r12 = r12.a()
            java.lang.String r13 = r16.toString()
            java.lang.String r3 = r12.getString(r3, r13)
            boolean r3 = e.x.v(r3, r11)
            if (r3 == 0) goto L_0x02f1
            java.lang.String r3 = r10.getString(r15, r2)
            h.f r11 = new h.f
            r11.<init>(r8, r10, r3)
            r18 = r11
            goto L_0x02f3
        L_0x02f1:
            r19 = 0
        L_0x02f3:
            if (r19 == 0) goto L_0x02f8
            r3 = r18
            goto L_0x02f9
        L_0x02f8:
            r3 = r10
        L_0x02f9:
            java.lang.String r3 = r3.getString(r4, r2)
            boolean r8 = b.c.o(r3)
            if (r8 == 0) goto L_0x0304
            r3 = r2
        L_0x0304:
            if (r19 == 0) goto L_0x0308
            r10 = r18
        L_0x0308:
            r8 = 0
            boolean r7 = r10.getBoolean(r7, r8)
            if (r7 == 0) goto L_0x0312
            r10 = r21
            goto L_0x0313
        L_0x0312:
            r10 = r3
        L_0x0313:
            java.lang.String r3 = "CTDPA"
            boolean r3 = r3.equalsIgnoreCase(r10)
            e(r9, r5, r3, r1)
            int r6 = r6 + 1
            r3 = r17
            r5 = r20
            r7 = 0
            goto L_0x002a
        L_0x0325:
            java.lang.String r1 = r1.toString()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y.c.c(java.util.ArrayList):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a3, code lost:
        if (b.c.o(r13) != false) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0138, code lost:
        if (b.c.o(r0) != false) goto L_0x013a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d() {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r0 = "IABGPP_6_String"
            java.lang.String r2 = "OneTrust"
            java.lang.String r3 = "IABGPP_2_String"
            java.lang.String r4 = "OTT_DEFAULT_USER"
            java.lang.String r5 = ""
            boolean r7 = r18.g()     // Catch:{ Exception -> 0x024f }
            if (r7 != 0) goto L_0x0019
            java.lang.String r0 = "Gpp disabled for this region, not computing Gpp string."
            r3 = 5
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)     // Catch:{ Exception -> 0x024f }
            return
        L_0x0019:
            java.lang.String r7 = "GPPStringHandler"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x024f }
            r8.<init>()     // Catch:{ Exception -> 0x024f }
            java.lang.String r9 = "Gpp template applied: "
            r8.append(r9)     // Catch:{ Exception -> 0x024f }
            android.content.Context r9 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            h.d r10 = new h.d     // Catch:{ Exception -> 0x024f }
            r10.<init>(r9, r4)     // Catch:{ Exception -> 0x024f }
            h.d r9 = r1.f16182a     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r10 = r9.a()     // Catch:{ Exception -> 0x024f }
            java.lang.String r11 = "OT_TEMPLATE_TYPE"
            java.lang.String r10 = r10.getString(r11, r5)     // Catch:{ Exception -> 0x024f }
            boolean r11 = b.c.o(r10)     // Catch:{ Exception -> 0x024f }
            if (r11 == 0) goto L_0x003f
            r10 = r5
        L_0x003f:
            android.content.SharedPreferences r9 = r9.a()     // Catch:{ Exception -> 0x024f }
            java.lang.String r11 = "OT_USE_GPP_USNATIONAL"
            r12 = 0
            boolean r9 = r9.getBoolean(r11, r12)     // Catch:{ Exception -> 0x024f }
            if (r9 == 0) goto L_0x004e
            java.lang.String r10 = "USNATIONAL"
        L_0x004e:
            r8.append(r10)     // Catch:{ Exception -> 0x024f }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x024f }
            r9 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r7, r8)     // Catch:{ Exception -> 0x024f }
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ Exception -> 0x024f }
            r7.<init>()     // Catch:{ Exception -> 0x024f }
            android.content.Context r8 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r8 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)     // Catch:{ Exception -> 0x024f }
            java.lang.String r9 = r8.getString(r3, r5)     // Catch:{ Exception -> 0x024f }
            boolean r10 = b.c.o(r9)     // Catch:{ Exception -> 0x024f }
            java.lang.String r11 = "IABTCF_TCString"
            if (r10 == 0) goto L_0x0074
            java.lang.String r9 = r8.getString(r11, r5)     // Catch:{ Exception -> 0x024f }
        L_0x0074:
            boolean r8 = b.c.o(r9)     // Catch:{ Exception -> 0x024f }
            if (r8 == 0) goto L_0x007b
            r9 = r5
        L_0x007b:
            boolean r8 = b.c.o(r9)     // Catch:{ Exception -> 0x024f }
            r9 = 1
            r8 = r8 ^ r9
            r10 = 2
            if (r8 == 0) goto L_0x00a5
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x024f }
            r7.add(r8)     // Catch:{ Exception -> 0x024f }
            android.content.Context r8 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r8 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)     // Catch:{ Exception -> 0x024f }
            java.lang.String r13 = r8.getString(r3, r5)     // Catch:{ Exception -> 0x024f }
            boolean r14 = b.c.o(r13)     // Catch:{ Exception -> 0x024f }
            if (r14 == 0) goto L_0x009f
            java.lang.String r13 = r8.getString(r11, r5)     // Catch:{ Exception -> 0x024f }
        L_0x009f:
            boolean r8 = b.c.o(r13)     // Catch:{ Exception -> 0x024f }
            if (r8 == 0) goto L_0x00a6
        L_0x00a5:
            r13 = r5
        L_0x00a6:
            android.content.Context r8 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r14 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)     // Catch:{ Exception -> 0x024f }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x024f }
            r15.<init>()     // Catch:{ Exception -> 0x024f }
            java.lang.String r9 = "com.onetrust.otpublishers.headless.preference"
            r15.append(r9)     // Catch:{ Exception -> 0x024f }
            r15.append(r4)     // Catch:{ Exception -> 0x024f }
            java.lang.String r9 = r15.toString()     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r9 = r8.getSharedPreferences(r9, r12)     // Catch:{ Exception -> 0x024f }
            h.d r15 = new h.d     // Catch:{ Exception -> 0x024f }
            r15.<init>(r8, r4, r12)     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r15 = r15.a()     // Catch:{ Exception -> 0x024f }
            java.lang.Boolean r17 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x024f }
            java.lang.String r10 = r17.toString()     // Catch:{ Exception -> 0x024f }
            java.lang.String r6 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r6 = r15.getString(r6, r10)     // Catch:{ Exception -> 0x024f }
            boolean r6 = e.x.v(r6, r12)     // Catch:{ Exception -> 0x024f }
            if (r6 == 0) goto L_0x00e7
            java.lang.String r6 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r6 = r9.getString(r6, r5)     // Catch:{ Exception -> 0x024f }
            h.f r10 = new h.f     // Catch:{ Exception -> 0x024f }
            r10.<init>(r8, r9, r6)     // Catch:{ Exception -> 0x024f }
        L_0x00e7:
            java.lang.String r6 = r14.getString(r0, r5)     // Catch:{ Exception -> 0x024f }
            boolean r8 = b.c.o(r6)     // Catch:{ Exception -> 0x024f }
            java.lang.String r9 = "IABUSPrivacy_String"
            if (r8 == 0) goto L_0x00f7
            java.lang.String r6 = r14.getString(r9, r5)     // Catch:{ Exception -> 0x024f }
        L_0x00f7:
            boolean r8 = b.c.o(r6)     // Catch:{ Exception -> 0x024f }
            if (r8 == 0) goto L_0x00fe
            r6 = r5
        L_0x00fe:
            boolean r8 = b.c.o(r6)     // Catch:{ Exception -> 0x024f }
            if (r8 != 0) goto L_0x010f
            java.lang.String r8 = "1---"
            boolean r6 = r6.equals(r8)     // Catch:{ Exception -> 0x024f }
            if (r6 != 0) goto L_0x010f
            r16 = 1
            goto L_0x0111
        L_0x010f:
            r16 = 0
        L_0x0111:
            if (r16 == 0) goto L_0x013a
            r6 = 6
            java.lang.Integer r8 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x024f }
            r7.add(r8)     // Catch:{ Exception -> 0x024f }
            android.content.Context r6 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r8 = android.preference.PreferenceManager.getDefaultSharedPreferences(r6)     // Catch:{ Exception -> 0x024f }
            h.d r10 = new h.d     // Catch:{ Exception -> 0x024f }
            r10.<init>(r6, r4)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = r8.getString(r0, r5)     // Catch:{ Exception -> 0x024f }
            boolean r4 = b.c.o(r0)     // Catch:{ Exception -> 0x024f }
            if (r4 == 0) goto L_0x0134
            java.lang.String r0 = r8.getString(r9, r5)     // Catch:{ Exception -> 0x024f }
        L_0x0134:
            boolean r4 = b.c.o(r0)     // Catch:{ Exception -> 0x024f }
            if (r4 == 0) goto L_0x013b
        L_0x013a:
            r0 = r5
        L_0x013b:
            android.content.Context r4 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r4 = android.preference.PreferenceManager.getDefaultSharedPreferences(r4)     // Catch:{ Exception -> 0x024f }
            java.lang.String r6 = "IABGPP_7_String"
            java.lang.String r4 = r4.getString(r6, r5)     // Catch:{ Exception -> 0x024f }
            r6 = 7
            java.lang.String r4 = b(r4, r7, r6, r5)     // Catch:{ Exception -> 0x024f }
            android.content.Context r6 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r6 = android.preference.PreferenceManager.getDefaultSharedPreferences(r6)     // Catch:{ Exception -> 0x024f }
            java.lang.String r8 = "IABGPP_8_String"
            java.lang.String r6 = r6.getString(r8, r5)     // Catch:{ Exception -> 0x024f }
            r8 = 8
            java.lang.String r6 = b(r6, r7, r8, r5)     // Catch:{ Exception -> 0x024f }
            android.content.Context r8 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r8 = android.preference.PreferenceManager.getDefaultSharedPreferences(r8)     // Catch:{ Exception -> 0x024f }
            java.lang.String r9 = "IABGPP_9_String"
            java.lang.String r8 = r8.getString(r9, r5)     // Catch:{ Exception -> 0x024f }
            r9 = 9
            java.lang.String r8 = b(r8, r7, r9, r5)     // Catch:{ Exception -> 0x024f }
            android.content.Context r9 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r9 = android.preference.PreferenceManager.getDefaultSharedPreferences(r9)     // Catch:{ Exception -> 0x024f }
            java.lang.String r10 = "IABGPP_10_String"
            java.lang.String r9 = r9.getString(r10, r5)     // Catch:{ Exception -> 0x024f }
            r10 = 10
            java.lang.String r9 = b(r9, r7, r10, r5)     // Catch:{ Exception -> 0x024f }
            android.content.Context r10 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r10 = android.preference.PreferenceManager.getDefaultSharedPreferences(r10)     // Catch:{ Exception -> 0x024f }
            java.lang.String r14 = "IABGPP_12_String"
            java.lang.String r10 = r10.getString(r14, r5)     // Catch:{ Exception -> 0x024f }
            r14 = 12
            java.lang.String r10 = b(r10, r7, r14, r5)     // Catch:{ Exception -> 0x024f }
            android.content.Context r14 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r14 = android.preference.PreferenceManager.getDefaultSharedPreferences(r14)     // Catch:{ Exception -> 0x024f }
            java.lang.String r15 = "IABGPP_11_String"
            java.lang.String r14 = r14.getString(r15, r5)     // Catch:{ Exception -> 0x024f }
            r15 = 11
            java.lang.String r14 = b(r14, r7, r15, r5)     // Catch:{ Exception -> 0x024f }
            boolean r15 = r7.isEmpty()     // Catch:{ Exception -> 0x024f }
            if (r15 == 0) goto L_0x01b3
            java.lang.String r0 = "createGppString: Cannot create gpp string as no sections found"
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)     // Catch:{ Exception -> 0x024f }
            return
        L_0x01b3:
            y.e r15 = new y.e     // Catch:{ Exception -> 0x024f }
            r15.<init>(r7)     // Catch:{ Exception -> 0x024f }
            java.util.Map<java.lang.String, java.lang.Object> r12 = r15.f16187a     // Catch:{ Exception -> 0x024f }
            java.lang.String[] r15 = r15.f16188b     // Catch:{ Exception -> 0x024f }
            java.lang.String r12 = y.e.a(r12, r15)     // Catch:{ Exception -> 0x024f }
            java.lang.String r12 = y.a.a(r12)     // Catch:{ Exception -> 0x024f }
            boolean r15 = b.c.o(r12)     // Catch:{ Exception -> 0x024f }
            if (r15 != 0) goto L_0x0265
            java.lang.String r12 = a(r13, r12)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = a(r0, r12)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = a(r4, r0)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = a(r6, r0)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = a(r8, r0)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = a(r9, r0)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = a(r14, r0)     // Catch:{ Exception -> 0x024f }
            java.lang.String r0 = a(r10, r0)     // Catch:{ Exception -> 0x024f }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x024f }
            r4.<init>(r5)     // Catch:{ Exception -> 0x024f }
            r12 = 0
        L_0x01f0:
            int r6 = r7.size()     // Catch:{ Exception -> 0x024f }
            if (r12 >= r6) goto L_0x0217
            java.lang.Object r6 = r7.get(r12)     // Catch:{ Exception -> 0x024f }
            java.lang.Integer r6 = (java.lang.Integer) r6     // Catch:{ Exception -> 0x024f }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x024f }
            java.lang.String r8 = r4.toString()     // Catch:{ Exception -> 0x024f }
            boolean r8 = r8.equals(r5)     // Catch:{ Exception -> 0x024f }
            if (r8 == 0) goto L_0x020e
        L_0x020a:
            r4.append(r6)     // Catch:{ Exception -> 0x024f }
            goto L_0x0214
        L_0x020e:
            java.lang.String r8 = "_"
            r4.append(r8)     // Catch:{ Exception -> 0x024f }
            goto L_0x020a
        L_0x0214:
            int r12 = r12 + 1
            goto L_0x01f0
        L_0x0217:
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x024f }
            java.lang.String r6 = r1.c(r7)     // Catch:{ Exception -> 0x024f }
            y.b r8 = r1.f16184c     // Catch:{ Exception -> 0x024f }
            r8.b(r0, r4, r6)     // Catch:{ Exception -> 0x024f }
            android.content.Context r0 = r1.f16183b     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r0)     // Catch:{ Exception -> 0x024f }
            r4 = 2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x024f }
            boolean r4 = r7.contains(r4)     // Catch:{ Exception -> 0x024f }
            if (r4 == 0) goto L_0x0265
            java.lang.String r4 = r0.getString(r3, r5)     // Catch:{ Exception -> 0x024f }
            boolean r4 = b.c.o(r4)     // Catch:{ Exception -> 0x024f }
            if (r4 == 0) goto L_0x0265
            java.lang.String r4 = r0.getString(r11, r5)     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ Exception -> 0x024f }
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r4)     // Catch:{ Exception -> 0x024f }
            r0.apply()     // Catch:{ Exception -> 0x024f }
            goto L_0x0265
        L_0x024f:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "createGppString failed: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)
        L_0x0265:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y.c.d():void");
    }

    @VisibleForTesting
    @NonNull
    public JSONObject f() {
        String string = this.f16182a.a().getString("OT_GPP_DATA_BACKUP", "");
        if (!b.c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "GPPStringHandler", "getGppBackUpData: " + e10);
            }
        }
        return new JSONObject();
    }

    public boolean g() {
        return this.f16182a.a().getBoolean("OT_GPP_IS_ENABLED", false);
    }
}
