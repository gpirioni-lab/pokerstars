package com.pokerstars.mf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f30946a = new b((DefaultConstructorMarker) null);

    /* renamed from: com.pokerstars.mf.a$a  reason: collision with other inner class name */
    public static final class C0479a {

        /* renamed from: a  reason: collision with root package name */
        private final String f30947a;

        /* renamed from: b  reason: collision with root package name */
        private final String f30948b;

        public C0479a(String str, String str2) {
            this.f30947a = str;
            this.f30948b = str2;
        }

        public final String a() {
            return this.f30948b;
        }

        public final String b() {
            return this.f30947a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0479a)) {
                return false;
            }
            C0479a aVar = (C0479a) obj;
            return Intrinsics.a(this.f30947a, aVar.f30947a) && Intrinsics.a(this.f30948b, aVar.f30948b);
        }

        public int hashCode() {
            String str = this.f30947a;
            int i10 = 0;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f30948b;
            if (str2 != null) {
                i10 = str2.hashCode();
            }
            return hashCode + i10;
        }

        @NotNull
        public String toString() {
            String str = this.f30947a;
            String str2 = this.f30948b;
            return "AlternativeGeocoderData(countryCode=" + str + ", adminArea=" + str2 + ")";
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0060, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        al.c.a(r1, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        throw r13;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0059 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0065 A[Catch:{ Exception -> 0x0054 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007f A[SYNTHETIC, Splitter:B:31:0x007f] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00bc  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.pokerstars.mf.a.C0479a a(double r10, double r12, @org.jetbrains.annotations.NotNull java.lang.String r14) {
        /*
            r9 = this;
            java.lang.String r0 = "-"
            java.util.Locale r1 = java.util.Locale.US
            r2 = 2
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Double r10 = java.lang.Double.valueOf(r10)
            r11 = 0
            r3[r11] = r10
            java.lang.Double r10 = java.lang.Double.valueOf(r12)
            r12 = 1
            r3[r12] = r10
            java.lang.Object[] r10 = java.util.Arrays.copyOf(r3, r2)
            java.lang.String r10 = java.lang.String.format(r1, r14, r10)
            java.net.URL r12 = new java.net.URL
            r12.<init>(r10)
            r10 = 0
            java.net.URLConnection r12 = r12.openConnection()     // Catch:{ Exception -> 0x00b3, all -> 0x00b1 }
            java.lang.Object r12 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r12)     // Catch:{ Exception -> 0x00b3, all -> 0x00b1 }
            java.net.URLConnection r12 = (java.net.URLConnection) r12     // Catch:{ Exception -> 0x00b3, all -> 0x00b1 }
            boolean r13 = r12 instanceof javax.net.ssl.HttpsURLConnection     // Catch:{ Exception -> 0x00b3, all -> 0x00b1 }
            if (r13 == 0) goto L_0x0034
            javax.net.ssl.HttpsURLConnection r12 = (javax.net.ssl.HttpsURLConnection) r12     // Catch:{ Exception -> 0x00b3, all -> 0x00b1 }
            goto L_0x0035
        L_0x0034:
            r12 = r10
        L_0x0035:
            if (r12 == 0) goto L_0x0056
            java.io.InputStream r13 = r12.getInputStream()     // Catch:{ Exception -> 0x0054 }
            if (r13 == 0) goto L_0x0056
            java.nio.charset.Charset r14 = kotlin.text.b.f43366b     // Catch:{ Exception -> 0x0054 }
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x0054 }
            r1.<init>(r13, r14)     // Catch:{ Exception -> 0x0054 }
            r13 = 8192(0x2000, float:1.14794E-41)
            boolean r14 = r1 instanceof java.io.BufferedReader     // Catch:{ Exception -> 0x0054 }
            if (r14 == 0) goto L_0x004d
            java.io.BufferedReader r1 = (java.io.BufferedReader) r1     // Catch:{ Exception -> 0x0054 }
            goto L_0x0057
        L_0x004d:
            java.io.BufferedReader r14 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0054 }
            r14.<init>(r1, r13)     // Catch:{ Exception -> 0x0054 }
            r1 = r14
            goto L_0x0057
        L_0x0054:
            r11 = move-exception
            goto L_0x00b5
        L_0x0056:
            r1 = r10
        L_0x0057:
            if (r1 == 0) goto L_0x0065
            java.lang.String r13 = al.m.f(r1)     // Catch:{ all -> 0x005e }
            goto L_0x0066
        L_0x005e:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x0060 }
        L_0x0060:
            r13 = move-exception
            al.c.a(r1, r11)     // Catch:{ Exception -> 0x0054 }
            throw r13     // Catch:{ Exception -> 0x0054 }
        L_0x0065:
            r13 = r10
        L_0x0066:
            al.c.a(r1, r10)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r13 = java.lang.String.valueOf(r13)     // Catch:{ Exception -> 0x0054 }
            com.google.gson.JsonObject r13 = com.pokerstars.mf.w1.G(r13)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r14 = "region_code"
            com.google.gson.JsonElement r14 = r13.get(r14)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r3 = com.pokerstars.mf.w1.N(r14)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r14 = ""
            if (r3 == 0) goto L_0x009b
            boolean r11 = kotlin.text.s.W(r3, r0, r11, r2, r10)     // Catch:{ Exception -> 0x0054 }
            if (r11 == 0) goto L_0x009b
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch:{ Exception -> 0x0054 }
            r5 = 0
            r6 = 0
            r7 = 6
            r8 = 0
            java.util.List r11 = kotlin.text.s.O0(r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0054 }
            java.lang.Object r11 = kotlin.collections.z.v0(r11)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x0054 }
            if (r11 != 0) goto L_0x009a
            goto L_0x009b
        L_0x009a:
            r14 = r11
        L_0x009b:
            java.lang.String r11 = "country_a2"
            com.google.gson.JsonElement r11 = r13.get(r11)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r11 = com.pokerstars.mf.w1.N(r11)     // Catch:{ Exception -> 0x0054 }
            com.pokerstars.mf.a$a r13 = new com.pokerstars.mf.a$a     // Catch:{ Exception -> 0x0054 }
            r13.<init>(r11, r14)     // Catch:{ Exception -> 0x0054 }
            if (r12 == 0) goto L_0x00af
            r12.disconnect()
        L_0x00af:
            r10 = r13
            goto L_0x00bf
        L_0x00b1:
            r11 = move-exception
            goto L_0x00c2
        L_0x00b3:
            r11 = move-exception
            r12 = r10
        L_0x00b5:
            java.lang.String r13 = "getCountryCode() - Alternative provider threw exception"
            com.pokerstars.mf.d1.g(r11, r13)     // Catch:{ all -> 0x00c0 }
            if (r12 == 0) goto L_0x00bf
            r12.disconnect()
        L_0x00bf:
            return r10
        L_0x00c0:
            r11 = move-exception
            r10 = r12
        L_0x00c2:
            if (r10 == 0) goto L_0x00c7
            r10.disconnect()
        L_0x00c7:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.a.a(double, double, java.lang.String):com.pokerstars.mf.a$a");
    }
}
