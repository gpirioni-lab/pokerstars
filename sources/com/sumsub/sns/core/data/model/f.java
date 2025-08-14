package com.sumsub.sns.core.data.model;

import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.model.remote.c;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0014\u001a4\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u0002*\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000j\u0002`\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u001a\u001e\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0000*\u00020\u0006H\u0000\u001a\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u001a\u0012\u0010\u000e\u001a\u00020\r*\u00020\t2\u0006\u0010\f\u001a\u00020\u0001\u001a\u001a\u0010\u0005\u001a\u00020\r*\u00020\t2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\r\u001a\u0012\u0010\u0005\u001a\u00020\r*\u00020\t2\u0006\u0010\f\u001a\u00020\u0001\")\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\u0004\u0018\u0001`\u0002*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0010\"#\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010\"#\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010\"#\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010\"#\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0000*\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010\"\u001b\u0010\u001f\u001a\u00020\r*\u00020\t8F¢\u0006\f\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c\"\u001b\u0010!\u001a\u00020\r*\u00020\t8F¢\u0006\f\u0012\u0004\b \u0010\u001e\u001a\u0004\b\u000e\u0010\u001c\"\u001b\u0010#\u001a\u00020\r*\u00020\t8F¢\u0006\f\u0012\u0004\b\"\u0010\u001e\u001a\u0004\b\u000b\u0010\u001c\"\u001b\u0010&\u001a\u00020\r*\u00020\t8F¢\u0006\f\u0012\u0004\b%\u0010\u001e\u001a\u0004\b$\u0010\u001c\"\u001b\u0010)\u001a\u00020\r*\u00020\t8F¢\u0006\f\u0012\u0004\b(\u0010\u001e\u001a\u0004\b'\u0010\u001c*\"\u0010*\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000*\"\u0010+\"\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00180\u00002\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00180\u0000¨\u0006,"}, d2 = {"", "", "Lcom/sumsub/sns/core/data/model/CountryCodeToNameMap;", "Lcom/sumsub/sns/core/data/model/g;", "applicant", "a", "Lcom/sumsub/sns/core/data/model/remote/a;", "", "Lcom/sumsub/sns/core/data/model/j;", "Lcom/sumsub/sns/core/data/model/e;", "titleKey", "b", "documentType", "", "d", "isBack", "(Lcom/sumsub/sns/core/data/model/e;)Ljava/util/Map;", "countries", "k", "genders", "o", "warnings", "j", "errors", "Lcom/sumsub/sns/core/data/model/remote/c;", "n", "phoneMasks", "f", "(Lcom/sumsub/sns/core/data/model/e;)Z", "getDisableStepsScreen$annotations", "(Lcom/sumsub/sns/core/data/model/e;)V", "disableStepsScreen", "getDisablePendingScreen$annotations", "disablePendingScreen", "getDisableFinalStateStatusScreen$annotations", "disableFinalStateStatusScreen", "h", "getDisableTemporarilyDeclinedStatusScreen$annotations", "disableTemporarilyDeclinedStatusScreen", "l", "getLivenessSaveMode$annotations", "livenessSaveMode", "CountryCodeToNameMap", "PhoneCountryCodeWithMasks", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class f {
    @NotNull
    public static final Map<String, String> a(@NotNull Map<String, String> map, g gVar) {
        g.c G;
        List<String> h10;
        LinkedHashMap linkedHashMap;
        g.c G2;
        List<String> i10;
        List<String> list = null;
        if (!(gVar == null || (G2 = gVar.G()) == null || (i10 = G2.i()) == null)) {
            if (!(!i10.isEmpty())) {
                i10 = null;
            }
            if (i10 != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry next : map.entrySet()) {
                    if (i10.contains(next.getKey())) {
                        linkedHashMap.put(next.getKey(), next.getValue());
                    }
                }
                return linkedHashMap;
            }
        }
        if (gVar == null || (G = gVar.G()) == null || (h10 = G.h()) == null) {
            return map;
        }
        if (!h10.isEmpty()) {
            list = h10;
        }
        if (list == null) {
            return map;
        }
        linkedHashMap = new LinkedHashMap();
        for (Map.Entry next2 : map.entrySet()) {
            if (!list.contains(next2.getKey())) {
                linkedHashMap.put(next2.getKey(), next2.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final String b(@NotNull e eVar, String str) {
        Object B;
        if (str == null || (B = eVar.B()) == null) {
            return null;
        }
        List<String> O0 = s.O0(str, new String[]{"."}, false, 0, 6, (Object) null);
        if (O0.isEmpty()) {
            return null;
        }
        for (String str2 : O0) {
            if (B instanceof Map) {
                B = ((Map) B).get(str2);
            }
            if (B instanceof String) {
                return (String) B;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x008c A[Catch:{ Exception -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x005f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean d(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r9, @org.jetbrains.annotations.NotNull java.lang.String r10) {
        /*
            r0 = 1
            java.util.Map r1 = r9.D()     // Catch:{ Exception -> 0x00b5 }
            r2 = 0
            if (r1 == 0) goto L_0x00ae
            r3 = 3
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch:{ Exception -> 0x00b5 }
            java.lang.String r4 = "steps"
            r5 = 0
            r3[r5] = r4     // Catch:{ Exception -> 0x00b5 }
            r3[r0] = r10     // Catch:{ Exception -> 0x00b5 }
            r10 = 2
            java.lang.String r4 = "documentSelectorMode"
            r3[r10] = r4     // Catch:{ Exception -> 0x00b5 }
            java.util.List r10 = kotlin.collections.r.m(r3)     // Catch:{ Exception -> 0x00b5 }
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00b5 }
            r3.<init>()     // Catch:{ Exception -> 0x00b5 }
            r3.f39149a = r1     // Catch:{ Exception -> 0x00b5 }
            int r1 = r10.size()     // Catch:{ Exception -> 0x00b5 }
            int r1 = r1 - r0
            kotlin.ranges.IntRange r1 = hl.m.r(r5, r1)     // Catch:{ Exception -> 0x00b5 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00b5 }
        L_0x002f:
            boolean r4 = r1.hasNext()     // Catch:{ Exception -> 0x00b5 }
            if (r4 == 0) goto L_0x009a
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x00b5 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x00b5 }
            T r5 = r3.f39149a     // Catch:{ Exception -> 0x00b5 }
            java.util.Map r5 = (java.util.Map) r5     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r4 = r10.get(r4)     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r4 = r5.get(r4)     // Catch:{ Exception -> 0x00b5 }
            boolean r5 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x00b5 }
            if (r5 == 0) goto L_0x004f
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00b5 }
            goto L_0x0050
        L_0x004f:
            r4 = r2
        L_0x0050:
            if (r4 == 0) goto L_0x00ae
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x00b5 }
            r5.<init>()     // Catch:{ Exception -> 0x00b5 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00b5 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00b5 }
        L_0x005f:
            boolean r6 = r4.hasNext()     // Catch:{ Exception -> 0x00b5 }
            if (r6 == 0) goto L_0x0090
            java.lang.Object r6 = r4.next()     // Catch:{ Exception -> 0x00b5 }
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r7 = r6.getKey()     // Catch:{ Exception -> 0x00b5 }
            boolean r8 = r7 instanceof java.lang.String     // Catch:{ Exception -> 0x00b5 }
            if (r8 != 0) goto L_0x0074
            r7 = r2
        L_0x0074:
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x00b5 }
            if (r7 != 0) goto L_0x0079
            goto L_0x0084
        L_0x0079:
            java.lang.Object r6 = r6.getValue()     // Catch:{ Exception -> 0x00b5 }
            boolean r8 = r6 instanceof java.lang.Object     // Catch:{ Exception -> 0x00b5 }
            if (r8 != 0) goto L_0x0082
            r6 = r2
        L_0x0082:
            if (r6 != 0) goto L_0x0086
        L_0x0084:
            r6 = r2
            goto L_0x008a
        L_0x0086:
            kotlin.Pair r6 = sk.y.a(r7, r6)     // Catch:{ Exception -> 0x00b5 }
        L_0x008a:
            if (r6 == 0) goto L_0x005f
            r5.add(r6)     // Catch:{ Exception -> 0x00b5 }
            goto L_0x005f
        L_0x0090:
            java.util.Map r4 = kotlin.collections.n0.t(r5)     // Catch:{ Exception -> 0x00b5 }
            if (r4 != 0) goto L_0x0097
            goto L_0x00ae
        L_0x0097:
            r3.f39149a = r4     // Catch:{ Exception -> 0x00b5 }
            goto L_0x002f
        L_0x009a:
            T r1 = r3.f39149a     // Catch:{ Exception -> 0x00b5 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r10 = kotlin.collections.z.v0(r10)     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r10 = r1.get(r10)     // Catch:{ Exception -> 0x00b5 }
            boolean r1 = r10 instanceof java.lang.String     // Catch:{ Exception -> 0x00b5 }
            if (r1 != 0) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r2 = r10
        L_0x00ac:
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x00b5 }
        L_0x00ae:
            java.lang.String r10 = "disabled"
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r2, r10)     // Catch:{ Exception -> 0x00b5 }
            goto L_0x00d4
        L_0x00b5:
            r10 = move-exception
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = com.sumsub.log.c.a(r9)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Can't parse documentSelectorMode "
            r3.append(r4)
            java.util.Map r9 = r9.D()
            r3.append(r9)
            java.lang.String r9 = r3.toString()
            com.sumsub.log.b.b(r1, r2, r9, r10)
        L_0x00d4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.d(com.sumsub.sns.core.data.model.e, java.lang.String):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0080 A[Catch:{ Exception -> 0x00a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0053 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean f(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r10) {
        /*
            r0 = 0
            java.util.Map r1 = r10.D()     // Catch:{ Exception -> 0x00a9 }
            if (r1 == 0) goto L_0x00c8
            java.lang.String r2 = "disableStepsScreen"
            java.util.List r2 = kotlin.collections.q.e(r2)     // Catch:{ Exception -> 0x00a9 }
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00a9 }
            r3.<init>()     // Catch:{ Exception -> 0x00a9 }
            r3.f39149a = r1     // Catch:{ Exception -> 0x00a9 }
            int r1 = r2.size()     // Catch:{ Exception -> 0x00a9 }
            int r1 = r1 + -1
            kotlin.ranges.IntRange r1 = hl.m.r(r0, r1)     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0022:
            boolean r4 = r1.hasNext()     // Catch:{ Exception -> 0x00a9 }
            r5 = 0
            if (r4 == 0) goto L_0x008e
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x00a9 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x00a9 }
            T r6 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r2.get(r4)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r6.get(r4)     // Catch:{ Exception -> 0x00a9 }
            boolean r6 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x00a9 }
            if (r6 == 0) goto L_0x0043
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0044
        L_0x0043:
            r4 = r5
        L_0x0044:
            if (r4 == 0) goto L_0x00a2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0053:
            boolean r7 = r4.hasNext()     // Catch:{ Exception -> 0x00a9 }
            if (r7 == 0) goto L_0x0084
            java.lang.Object r7 = r4.next()     // Catch:{ Exception -> 0x00a9 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r8 = r7.getKey()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r8 instanceof java.lang.String     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0068
            r8 = r5
        L_0x0068:
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x00a9 }
            if (r8 != 0) goto L_0x006d
            goto L_0x0078
        L_0x006d:
            java.lang.Object r7 = r7.getValue()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r7 instanceof java.lang.Object     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0076
            r7 = r5
        L_0x0076:
            if (r7 != 0) goto L_0x007a
        L_0x0078:
            r7 = r5
            goto L_0x007e
        L_0x007a:
            kotlin.Pair r7 = sk.y.a(r8, r7)     // Catch:{ Exception -> 0x00a9 }
        L_0x007e:
            if (r7 == 0) goto L_0x0053
            r6.add(r7)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0053
        L_0x0084:
            java.util.Map r4 = kotlin.collections.n0.t(r6)     // Catch:{ Exception -> 0x00a9 }
            if (r4 != 0) goto L_0x008b
            goto L_0x00a2
        L_0x008b:
            r3.f39149a = r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0022
        L_0x008e:
            T r1 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r2 = kotlin.collections.z.v0(r2)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x00a9 }
            boolean r2 = r1 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x00a9 }
            if (r2 != 0) goto L_0x009f
            goto L_0x00a0
        L_0x009f:
            r5 = r1
        L_0x00a0:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x00a9 }
        L_0x00a2:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00a9 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r1)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00c8
        L_0x00a9:
            r1 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Can't parse "
            r4.append(r5)
            java.util.Map r10 = r10.D()
            r4.append(r10)
            java.lang.String r10 = r4.toString()
            com.sumsub.log.b.b(r2, r3, r10, r1)
        L_0x00c8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.f(com.sumsub.sns.core.data.model.e):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0080 A[Catch:{ Exception -> 0x00a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0053 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean h(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r10) {
        /*
            r0 = 0
            java.util.Map r1 = r10.D()     // Catch:{ Exception -> 0x00a9 }
            if (r1 == 0) goto L_0x00c8
            java.lang.String r2 = "disableTemporarilyDeclinedStatusScreen"
            java.util.List r2 = kotlin.collections.q.e(r2)     // Catch:{ Exception -> 0x00a9 }
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00a9 }
            r3.<init>()     // Catch:{ Exception -> 0x00a9 }
            r3.f39149a = r1     // Catch:{ Exception -> 0x00a9 }
            int r1 = r2.size()     // Catch:{ Exception -> 0x00a9 }
            int r1 = r1 + -1
            kotlin.ranges.IntRange r1 = hl.m.r(r0, r1)     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0022:
            boolean r4 = r1.hasNext()     // Catch:{ Exception -> 0x00a9 }
            r5 = 0
            if (r4 == 0) goto L_0x008e
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x00a9 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x00a9 }
            T r6 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r2.get(r4)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r6.get(r4)     // Catch:{ Exception -> 0x00a9 }
            boolean r6 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x00a9 }
            if (r6 == 0) goto L_0x0043
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0044
        L_0x0043:
            r4 = r5
        L_0x0044:
            if (r4 == 0) goto L_0x00a2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0053:
            boolean r7 = r4.hasNext()     // Catch:{ Exception -> 0x00a9 }
            if (r7 == 0) goto L_0x0084
            java.lang.Object r7 = r4.next()     // Catch:{ Exception -> 0x00a9 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r8 = r7.getKey()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r8 instanceof java.lang.String     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0068
            r8 = r5
        L_0x0068:
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x00a9 }
            if (r8 != 0) goto L_0x006d
            goto L_0x0078
        L_0x006d:
            java.lang.Object r7 = r7.getValue()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r7 instanceof java.lang.Object     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0076
            r7 = r5
        L_0x0076:
            if (r7 != 0) goto L_0x007a
        L_0x0078:
            r7 = r5
            goto L_0x007e
        L_0x007a:
            kotlin.Pair r7 = sk.y.a(r8, r7)     // Catch:{ Exception -> 0x00a9 }
        L_0x007e:
            if (r7 == 0) goto L_0x0053
            r6.add(r7)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0053
        L_0x0084:
            java.util.Map r4 = kotlin.collections.n0.t(r6)     // Catch:{ Exception -> 0x00a9 }
            if (r4 != 0) goto L_0x008b
            goto L_0x00a2
        L_0x008b:
            r3.f39149a = r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0022
        L_0x008e:
            T r1 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r2 = kotlin.collections.z.v0(r2)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x00a9 }
            boolean r2 = r1 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x00a9 }
            if (r2 != 0) goto L_0x009f
            goto L_0x00a0
        L_0x009f:
            r5 = r1
        L_0x00a0:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x00a9 }
        L_0x00a2:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00a9 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r1)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00c8
        L_0x00a9:
            r1 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Can't parse disableTemporarilyDeclinedStatusScreen "
            r4.append(r5)
            java.util.Map r10 = r10.D()
            r4.append(r10)
            java.lang.String r10 = r4.toString()
            com.sumsub.log.b.b(r2, r3, r10, r1)
        L_0x00c8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.h(com.sumsub.sns.core.data.model.e):boolean");
    }

    public static final Map<String, String> j(@NotNull e eVar) {
        Object obj;
        Map map;
        LinkedHashMap linkedHashMap;
        boolean z10;
        Map<String, Object> B = eVar.B();
        if (B != null) {
            obj = B.get("idDocErrors");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        boolean z11 = false;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!(entry.getKey() instanceof String) || !(entry.getValue() instanceof String)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null && (!linkedHashMap.isEmpty())) {
            z11 = true;
        }
        if (!z11) {
            linkedHashMap = null;
        }
        if (linkedHashMap instanceof Map) {
            return linkedHashMap;
        }
        return null;
    }

    public static final Map<String, String> k(@NotNull e eVar) {
        Object obj;
        Map map;
        LinkedHashMap linkedHashMap;
        boolean z10;
        Map<String, Object> B = eVar.B();
        if (B != null) {
            obj = B.get("genders");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        boolean z11 = false;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!(entry.getKey() instanceof String) || !(entry.getValue() instanceof String)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null && (!linkedHashMap.isEmpty())) {
            z11 = true;
        }
        if (!z11) {
            linkedHashMap = null;
        }
        if (linkedHashMap instanceof Map) {
            return linkedHashMap;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0080 A[Catch:{ Exception -> 0x00a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0053 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean l(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r10) {
        /*
            r0 = 0
            java.util.Map r1 = r10.D()     // Catch:{ Exception -> 0x00a9 }
            if (r1 == 0) goto L_0x00c8
            java.lang.String r2 = "livenessSaveMode"
            java.util.List r2 = kotlin.collections.q.e(r2)     // Catch:{ Exception -> 0x00a9 }
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00a9 }
            r3.<init>()     // Catch:{ Exception -> 0x00a9 }
            r3.f39149a = r1     // Catch:{ Exception -> 0x00a9 }
            int r1 = r2.size()     // Catch:{ Exception -> 0x00a9 }
            int r1 = r1 + -1
            kotlin.ranges.IntRange r1 = hl.m.r(r0, r1)     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0022:
            boolean r4 = r1.hasNext()     // Catch:{ Exception -> 0x00a9 }
            r5 = 0
            if (r4 == 0) goto L_0x008e
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x00a9 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x00a9 }
            T r6 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r2.get(r4)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r6.get(r4)     // Catch:{ Exception -> 0x00a9 }
            boolean r6 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x00a9 }
            if (r6 == 0) goto L_0x0043
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0044
        L_0x0043:
            r4 = r5
        L_0x0044:
            if (r4 == 0) goto L_0x00a2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0053:
            boolean r7 = r4.hasNext()     // Catch:{ Exception -> 0x00a9 }
            if (r7 == 0) goto L_0x0084
            java.lang.Object r7 = r4.next()     // Catch:{ Exception -> 0x00a9 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r8 = r7.getKey()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r8 instanceof java.lang.String     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0068
            r8 = r5
        L_0x0068:
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x00a9 }
            if (r8 != 0) goto L_0x006d
            goto L_0x0078
        L_0x006d:
            java.lang.Object r7 = r7.getValue()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r7 instanceof java.lang.Object     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0076
            r7 = r5
        L_0x0076:
            if (r7 != 0) goto L_0x007a
        L_0x0078:
            r7 = r5
            goto L_0x007e
        L_0x007a:
            kotlin.Pair r7 = sk.y.a(r8, r7)     // Catch:{ Exception -> 0x00a9 }
        L_0x007e:
            if (r7 == 0) goto L_0x0053
            r6.add(r7)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0053
        L_0x0084:
            java.util.Map r4 = kotlin.collections.n0.t(r6)     // Catch:{ Exception -> 0x00a9 }
            if (r4 != 0) goto L_0x008b
            goto L_0x00a2
        L_0x008b:
            r3.f39149a = r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0022
        L_0x008e:
            T r1 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r2 = kotlin.collections.z.v0(r2)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x00a9 }
            boolean r2 = r1 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x00a9 }
            if (r2 != 0) goto L_0x009f
            goto L_0x00a0
        L_0x009f:
            r5 = r1
        L_0x00a0:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x00a9 }
        L_0x00a2:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00a9 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r1)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00c8
        L_0x00a9:
            r1 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Can't parse livenessSaveMode "
            r4.append(r5)
            java.util.Map r10 = r10.D()
            r4.append(r10)
            java.lang.String r10 = r4.toString()
            com.sumsub.log.b.b(r2, r3, r10, r1)
        L_0x00c8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.l(com.sumsub.sns.core.data.model.e):boolean");
    }

    public static final Map<String, c> n(@NotNull e eVar) {
        Map<String, c> A = eVar.A();
        if (A == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(A.size()));
        for (Map.Entry entry : A.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((c) entry.getValue()).h());
        }
        return linkedHashMap;
    }

    public static final Map<String, String> o(@NotNull e eVar) {
        Object obj;
        Map map;
        LinkedHashMap linkedHashMap;
        boolean z10;
        Map<String, Object> B = eVar.B();
        if (B != null) {
            obj = B.get("idDocWarnings");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        boolean z11 = false;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (!(entry.getKey() instanceof String) || !(entry.getValue() instanceof String)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null && (!linkedHashMap.isEmpty())) {
            z11 = true;
        }
        if (!z11) {
            linkedHashMap = null;
        }
        if (linkedHashMap instanceof Map) {
            return linkedHashMap;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0080 A[Catch:{ Exception -> 0x00a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0053 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean b(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r10) {
        /*
            r0 = 0
            java.util.Map r1 = r10.D()     // Catch:{ Exception -> 0x00a9 }
            if (r1 == 0) goto L_0x00c8
            java.lang.String r2 = "disableFinalStateStatusScreen"
            java.util.List r2 = kotlin.collections.q.e(r2)     // Catch:{ Exception -> 0x00a9 }
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00a9 }
            r3.<init>()     // Catch:{ Exception -> 0x00a9 }
            r3.f39149a = r1     // Catch:{ Exception -> 0x00a9 }
            int r1 = r2.size()     // Catch:{ Exception -> 0x00a9 }
            int r1 = r1 + -1
            kotlin.ranges.IntRange r1 = hl.m.r(r0, r1)     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0022:
            boolean r4 = r1.hasNext()     // Catch:{ Exception -> 0x00a9 }
            r5 = 0
            if (r4 == 0) goto L_0x008e
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x00a9 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x00a9 }
            T r6 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r2.get(r4)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r6.get(r4)     // Catch:{ Exception -> 0x00a9 }
            boolean r6 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x00a9 }
            if (r6 == 0) goto L_0x0043
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0044
        L_0x0043:
            r4 = r5
        L_0x0044:
            if (r4 == 0) goto L_0x00a2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0053:
            boolean r7 = r4.hasNext()     // Catch:{ Exception -> 0x00a9 }
            if (r7 == 0) goto L_0x0084
            java.lang.Object r7 = r4.next()     // Catch:{ Exception -> 0x00a9 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r8 = r7.getKey()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r8 instanceof java.lang.String     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0068
            r8 = r5
        L_0x0068:
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x00a9 }
            if (r8 != 0) goto L_0x006d
            goto L_0x0078
        L_0x006d:
            java.lang.Object r7 = r7.getValue()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r7 instanceof java.lang.Object     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0076
            r7 = r5
        L_0x0076:
            if (r7 != 0) goto L_0x007a
        L_0x0078:
            r7 = r5
            goto L_0x007e
        L_0x007a:
            kotlin.Pair r7 = sk.y.a(r8, r7)     // Catch:{ Exception -> 0x00a9 }
        L_0x007e:
            if (r7 == 0) goto L_0x0053
            r6.add(r7)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0053
        L_0x0084:
            java.util.Map r4 = kotlin.collections.n0.t(r6)     // Catch:{ Exception -> 0x00a9 }
            if (r4 != 0) goto L_0x008b
            goto L_0x00a2
        L_0x008b:
            r3.f39149a = r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0022
        L_0x008e:
            T r1 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r2 = kotlin.collections.z.v0(r2)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x00a9 }
            boolean r2 = r1 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x00a9 }
            if (r2 != 0) goto L_0x009f
            goto L_0x00a0
        L_0x009f:
            r5 = r1
        L_0x00a0:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x00a9 }
        L_0x00a2:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00a9 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r1)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00c8
        L_0x00a9:
            r1 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Can't parse disableFinalStateStatusScreen "
            r4.append(r5)
            java.util.Map r10 = r10.D()
            r4.append(r10)
            java.lang.String r10 = r4.toString()
            com.sumsub.log.b.b(r2, r3, r10, r1)
        L_0x00c8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.b(com.sumsub.sns.core.data.model.e):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r1 = r1.d().f();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.Map<java.lang.String, java.util.List<com.sumsub.sns.core.data.model.j>> a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.remote.a r23) {
        /*
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.sumsub.ff.a r1 = com.sumsub.ff.a.f32415a
            com.sumsub.ff.core.a r2 = r1.d()
            boolean r2 = r2.g()
            r3 = 0
            if (r2 == 0) goto L_0x0022
            com.sumsub.ff.core.a r1 = r1.d()
            java.lang.String r1 = r1.f()
            if (r1 == 0) goto L_0x0022
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r1)
            goto L_0x0023
        L_0x0022:
            r2 = r3
        L_0x0023:
            java.util.Map r1 = r23.b()
            if (r1 == 0) goto L_0x00ea
            java.util.Set r1 = r1.entrySet()
            if (r1 == 0) goto L_0x00ea
            java.util.Iterator r1 = r1.iterator()
            if (r1 == 0) goto L_0x00ea
        L_0x0035:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x00ea
            java.lang.Object r4 = r1.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.Object r6 = r4.getKey()
            java.lang.String r6 = (java.lang.String) r6
            if (r2 == 0) goto L_0x0053
            org.json.JSONObject r7 = r2.optJSONObject(r6)
            goto L_0x0054
        L_0x0053:
            r7 = r3
        L_0x0054:
            java.lang.Object r4 = r4.getValue()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x005e:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x00e5
            java.lang.Object r8 = r4.next()
            com.sumsub.sns.core.data.model.remote.h r8 = (com.sumsub.sns.core.data.model.remote.h) r8
            if (r7 == 0) goto L_0x0075
            java.lang.String r9 = r8.k()
            org.json.JSONObject r9 = r7.optJSONObject(r9)
            goto L_0x0076
        L_0x0075:
            r9 = r3
        L_0x0076:
            if (r9 == 0) goto L_0x00cb
            java.util.List r10 = r8.i()
            if (r10 == 0) goto L_0x00c9
            java.util.ArrayList r11 = new java.util.ArrayList
            r12 = 10
            int r12 = kotlin.collections.s.u(r10, r12)
            r11.<init>(r12)
            java.util.Iterator r10 = r10.iterator()
        L_0x008d:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x00cf
            java.lang.Object r12 = r10.next()
            r13 = r12
            com.sumsub.sns.core.data.model.h$d r13 = (com.sumsub.sns.core.data.model.h.d) r13
            com.sumsub.sns.core.data.model.FieldName r12 = r13.q()
            java.lang.String r12 = r12.getValue()
            org.json.JSONArray r12 = r9.optJSONArray(r12)
            if (r12 == 0) goto L_0x00af
            java.util.List r12 = com.sumsub.sns.core.theme.c.b(r12)
            r18 = r12
            goto L_0x00b1
        L_0x00af:
            r18 = r3
        L_0x00b1:
            if (r18 == 0) goto L_0x00c5
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 103(0x67, float:1.44E-43)
            r22 = 0
            com.sumsub.sns.core.data.model.h$d r13 = com.sumsub.sns.core.data.model.h.d.a(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
        L_0x00c5:
            r11.add(r13)
            goto L_0x008d
        L_0x00c9:
            r11 = r3
            goto L_0x00cf
        L_0x00cb:
            java.util.List r11 = r8.i()
        L_0x00cf:
            com.sumsub.sns.core.data.model.j r9 = new com.sumsub.sns.core.data.model.j
            java.lang.String r10 = r8.k()
            java.lang.String r12 = r8.g()
            com.sumsub.sns.core.data.source.applicant.remote.ConfirmationType r8 = r8.e()
            r9.<init>(r10, r12, r8, r11)
            r5.add(r9)
            goto L_0x005e
        L_0x00e5:
            r0.put(r6, r5)
            goto L_0x0035
        L_0x00ea:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.a(com.sumsub.sns.core.data.model.remote.a):java.util.Map");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0080 A[Catch:{ Exception -> 0x00a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0053 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean d(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r10) {
        /*
            r0 = 0
            java.util.Map r1 = r10.D()     // Catch:{ Exception -> 0x00a9 }
            if (r1 == 0) goto L_0x00c8
            java.lang.String r2 = "disablePendingScreen"
            java.util.List r2 = kotlin.collections.q.e(r2)     // Catch:{ Exception -> 0x00a9 }
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00a9 }
            r3.<init>()     // Catch:{ Exception -> 0x00a9 }
            r3.f39149a = r1     // Catch:{ Exception -> 0x00a9 }
            int r1 = r2.size()     // Catch:{ Exception -> 0x00a9 }
            int r1 = r1 + -1
            kotlin.ranges.IntRange r1 = hl.m.r(r0, r1)     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0022:
            boolean r4 = r1.hasNext()     // Catch:{ Exception -> 0x00a9 }
            r5 = 0
            if (r4 == 0) goto L_0x008e
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x00a9 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x00a9 }
            T r6 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r6 = (java.util.Map) r6     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r2.get(r4)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r4 = r6.get(r4)     // Catch:{ Exception -> 0x00a9 }
            boolean r6 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x00a9 }
            if (r6 == 0) goto L_0x0043
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0044
        L_0x0043:
            r4 = r5
        L_0x0044:
            if (r4 == 0) goto L_0x00a2
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ Exception -> 0x00a9 }
            r6.<init>()     // Catch:{ Exception -> 0x00a9 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00a9 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00a9 }
        L_0x0053:
            boolean r7 = r4.hasNext()     // Catch:{ Exception -> 0x00a9 }
            if (r7 == 0) goto L_0x0084
            java.lang.Object r7 = r4.next()     // Catch:{ Exception -> 0x00a9 }
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r8 = r7.getKey()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r8 instanceof java.lang.String     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0068
            r8 = r5
        L_0x0068:
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x00a9 }
            if (r8 != 0) goto L_0x006d
            goto L_0x0078
        L_0x006d:
            java.lang.Object r7 = r7.getValue()     // Catch:{ Exception -> 0x00a9 }
            boolean r9 = r7 instanceof java.lang.Object     // Catch:{ Exception -> 0x00a9 }
            if (r9 != 0) goto L_0x0076
            r7 = r5
        L_0x0076:
            if (r7 != 0) goto L_0x007a
        L_0x0078:
            r7 = r5
            goto L_0x007e
        L_0x007a:
            kotlin.Pair r7 = sk.y.a(r8, r7)     // Catch:{ Exception -> 0x00a9 }
        L_0x007e:
            if (r7 == 0) goto L_0x0053
            r6.add(r7)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0053
        L_0x0084:
            java.util.Map r4 = kotlin.collections.n0.t(r6)     // Catch:{ Exception -> 0x00a9 }
            if (r4 != 0) goto L_0x008b
            goto L_0x00a2
        L_0x008b:
            r3.f39149a = r4     // Catch:{ Exception -> 0x00a9 }
            goto L_0x0022
        L_0x008e:
            T r1 = r3.f39149a     // Catch:{ Exception -> 0x00a9 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r2 = kotlin.collections.z.v0(r2)     // Catch:{ Exception -> 0x00a9 }
            java.lang.Object r1 = r1.get(r2)     // Catch:{ Exception -> 0x00a9 }
            boolean r2 = r1 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x00a9 }
            if (r2 != 0) goto L_0x009f
            goto L_0x00a0
        L_0x009f:
            r5 = r1
        L_0x00a0:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ Exception -> 0x00a9 }
        L_0x00a2:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00a9 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r5, r1)     // Catch:{ Exception -> 0x00a9 }
            goto L_0x00c8
        L_0x00a9:
            r1 = move-exception
            com.sumsub.log.a r2 = com.sumsub.log.a.f32454a
            java.lang.String r3 = com.sumsub.log.c.a(r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Can't parse disablePendingScreen "
            r4.append(r5)
            java.util.Map r10 = r10.D()
            r4.append(r10)
            java.lang.String r10 = r4.toString()
            com.sumsub.log.b.b(r2, r3, r10, r1)
        L_0x00c8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.d(com.sumsub.sns.core.data.model.e):boolean");
    }

    public static final Map<String, String> a(@NotNull e eVar) {
        LinkedHashMap linkedHashMap;
        Map<String, Object> B = eVar.B();
        Object obj = B != null ? B.get("countries") : null;
        Map map = obj instanceof Map ? (Map) obj : null;
        boolean z10 = false;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if ((entry.getKey() instanceof String) && (entry.getValue() instanceof String)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap != null && (!linkedHashMap.isEmpty())) {
            z10 = true;
        }
        if (!z10) {
            linkedHashMap = null;
        }
        if (linkedHashMap instanceof Map) {
            return linkedHashMap;
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0091 A[Catch:{ Exception -> 0x00ba }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0064 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r8, @org.jetbrains.annotations.NotNull java.lang.String r9, boolean r10) {
        /*
            r0 = 0
            java.util.Map r1 = r8.D()     // Catch:{ Exception -> 0x00ba }
            r2 = 0
            if (r1 == 0) goto L_0x00b3
            r3 = 3
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch:{ Exception -> 0x00ba }
            java.lang.String r4 = "steps"
            r3[r0] = r4     // Catch:{ Exception -> 0x00ba }
            r4 = 1
            r3[r4] = r9     // Catch:{ Exception -> 0x00ba }
            r9 = 2
            if (r10 == 0) goto L_0x0018
            java.lang.String r10 = "backsideInstructionsScreen"
            goto L_0x001a
        L_0x0018:
            java.lang.String r10 = "introScreen"
        L_0x001a:
            r3[r9] = r10     // Catch:{ Exception -> 0x00ba }
            java.util.List r9 = kotlin.collections.r.m(r3)     // Catch:{ Exception -> 0x00ba }
            kotlin.jvm.internal.m0 r10 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00ba }
            r10.<init>()     // Catch:{ Exception -> 0x00ba }
            r10.f39149a = r1     // Catch:{ Exception -> 0x00ba }
            int r1 = r9.size()     // Catch:{ Exception -> 0x00ba }
            int r1 = r1 - r4
            kotlin.ranges.IntRange r1 = hl.m.r(r0, r1)     // Catch:{ Exception -> 0x00ba }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00ba }
        L_0x0034:
            boolean r3 = r1.hasNext()     // Catch:{ Exception -> 0x00ba }
            if (r3 == 0) goto L_0x009f
            r3 = r1
            kotlin.collections.h0 r3 = (kotlin.collections.h0) r3     // Catch:{ Exception -> 0x00ba }
            int r3 = r3.nextInt()     // Catch:{ Exception -> 0x00ba }
            T r4 = r10.f39149a     // Catch:{ Exception -> 0x00ba }
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r3 = r9.get(r3)     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r3 = r4.get(r3)     // Catch:{ Exception -> 0x00ba }
            boolean r4 = r3 instanceof java.util.Map     // Catch:{ Exception -> 0x00ba }
            if (r4 == 0) goto L_0x0054
            java.util.Map r3 = (java.util.Map) r3     // Catch:{ Exception -> 0x00ba }
            goto L_0x0055
        L_0x0054:
            r3 = r2
        L_0x0055:
            if (r3 == 0) goto L_0x00b3
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Exception -> 0x00ba }
            r4.<init>()     // Catch:{ Exception -> 0x00ba }
            java.util.Set r3 = r3.entrySet()     // Catch:{ Exception -> 0x00ba }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ Exception -> 0x00ba }
        L_0x0064:
            boolean r5 = r3.hasNext()     // Catch:{ Exception -> 0x00ba }
            if (r5 == 0) goto L_0x0095
            java.lang.Object r5 = r3.next()     // Catch:{ Exception -> 0x00ba }
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r6 = r5.getKey()     // Catch:{ Exception -> 0x00ba }
            boolean r7 = r6 instanceof java.lang.String     // Catch:{ Exception -> 0x00ba }
            if (r7 != 0) goto L_0x0079
            r6 = r2
        L_0x0079:
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x00ba }
            if (r6 != 0) goto L_0x007e
            goto L_0x0089
        L_0x007e:
            java.lang.Object r5 = r5.getValue()     // Catch:{ Exception -> 0x00ba }
            boolean r7 = r5 instanceof java.lang.Object     // Catch:{ Exception -> 0x00ba }
            if (r7 != 0) goto L_0x0087
            r5 = r2
        L_0x0087:
            if (r5 != 0) goto L_0x008b
        L_0x0089:
            r5 = r2
            goto L_0x008f
        L_0x008b:
            kotlin.Pair r5 = sk.y.a(r6, r5)     // Catch:{ Exception -> 0x00ba }
        L_0x008f:
            if (r5 == 0) goto L_0x0064
            r4.add(r5)     // Catch:{ Exception -> 0x00ba }
            goto L_0x0064
        L_0x0095:
            java.util.Map r3 = kotlin.collections.n0.t(r4)     // Catch:{ Exception -> 0x00ba }
            if (r3 != 0) goto L_0x009c
            goto L_0x00b3
        L_0x009c:
            r10.f39149a = r3     // Catch:{ Exception -> 0x00ba }
            goto L_0x0034
        L_0x009f:
            T r10 = r10.f39149a     // Catch:{ Exception -> 0x00ba }
            java.util.Map r10 = (java.util.Map) r10     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r9 = kotlin.collections.z.v0(r9)     // Catch:{ Exception -> 0x00ba }
            java.lang.Object r9 = r10.get(r9)     // Catch:{ Exception -> 0x00ba }
            boolean r10 = r9 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x00ba }
            if (r10 != 0) goto L_0x00b0
            goto L_0x00b1
        L_0x00b0:
            r2 = r9
        L_0x00b1:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ Exception -> 0x00ba }
        L_0x00b3:
            java.lang.Boolean r9 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00ba }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r2, r9)     // Catch:{ Exception -> 0x00ba }
            goto L_0x00d9
        L_0x00ba:
            r9 = move-exception
            com.sumsub.log.a r10 = com.sumsub.log.a.f32454a
            java.lang.String r1 = com.sumsub.log.c.a(r8)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Can't parse showIntroScreen "
            r2.append(r3)
            java.util.Map r8 = r8.D()
            r2.append(r8)
            java.lang.String r8 = r2.toString()
            com.sumsub.log.b.b(r10, r1, r8, r9)
        L_0x00d9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.a(com.sumsub.sns.core.data.model.e, java.lang.String, boolean):boolean");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x008c A[Catch:{ Exception -> 0x00b5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x005f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final boolean a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.e r9, @org.jetbrains.annotations.NotNull java.lang.String r10) {
        /*
            r0 = 0
            java.util.Map r1 = r9.D()     // Catch:{ Exception -> 0x00b5 }
            r2 = 0
            if (r1 == 0) goto L_0x00ae
            r3 = 3
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch:{ Exception -> 0x00b5 }
            java.lang.String r4 = "steps"
            r3[r0] = r4     // Catch:{ Exception -> 0x00b5 }
            r4 = 1
            r3[r4] = r10     // Catch:{ Exception -> 0x00b5 }
            r10 = 2
            java.lang.String r5 = "allowManualUpload"
            r3[r10] = r5     // Catch:{ Exception -> 0x00b5 }
            java.util.List r10 = kotlin.collections.r.m(r3)     // Catch:{ Exception -> 0x00b5 }
            kotlin.jvm.internal.m0 r3 = new kotlin.jvm.internal.m0     // Catch:{ Exception -> 0x00b5 }
            r3.<init>()     // Catch:{ Exception -> 0x00b5 }
            r3.f39149a = r1     // Catch:{ Exception -> 0x00b5 }
            int r1 = r10.size()     // Catch:{ Exception -> 0x00b5 }
            int r1 = r1 - r4
            kotlin.ranges.IntRange r1 = hl.m.r(r0, r1)     // Catch:{ Exception -> 0x00b5 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ Exception -> 0x00b5 }
        L_0x002f:
            boolean r4 = r1.hasNext()     // Catch:{ Exception -> 0x00b5 }
            if (r4 == 0) goto L_0x009a
            r4 = r1
            kotlin.collections.h0 r4 = (kotlin.collections.h0) r4     // Catch:{ Exception -> 0x00b5 }
            int r4 = r4.nextInt()     // Catch:{ Exception -> 0x00b5 }
            T r5 = r3.f39149a     // Catch:{ Exception -> 0x00b5 }
            java.util.Map r5 = (java.util.Map) r5     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r4 = r10.get(r4)     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r4 = r5.get(r4)     // Catch:{ Exception -> 0x00b5 }
            boolean r5 = r4 instanceof java.util.Map     // Catch:{ Exception -> 0x00b5 }
            if (r5 == 0) goto L_0x004f
            java.util.Map r4 = (java.util.Map) r4     // Catch:{ Exception -> 0x00b5 }
            goto L_0x0050
        L_0x004f:
            r4 = r2
        L_0x0050:
            if (r4 == 0) goto L_0x00ae
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x00b5 }
            r5.<init>()     // Catch:{ Exception -> 0x00b5 }
            java.util.Set r4 = r4.entrySet()     // Catch:{ Exception -> 0x00b5 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x00b5 }
        L_0x005f:
            boolean r6 = r4.hasNext()     // Catch:{ Exception -> 0x00b5 }
            if (r6 == 0) goto L_0x0090
            java.lang.Object r6 = r4.next()     // Catch:{ Exception -> 0x00b5 }
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r7 = r6.getKey()     // Catch:{ Exception -> 0x00b5 }
            boolean r8 = r7 instanceof java.lang.String     // Catch:{ Exception -> 0x00b5 }
            if (r8 != 0) goto L_0x0074
            r7 = r2
        L_0x0074:
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x00b5 }
            if (r7 != 0) goto L_0x0079
            goto L_0x0084
        L_0x0079:
            java.lang.Object r6 = r6.getValue()     // Catch:{ Exception -> 0x00b5 }
            boolean r8 = r6 instanceof java.lang.Object     // Catch:{ Exception -> 0x00b5 }
            if (r8 != 0) goto L_0x0082
            r6 = r2
        L_0x0082:
            if (r6 != 0) goto L_0x0086
        L_0x0084:
            r6 = r2
            goto L_0x008a
        L_0x0086:
            kotlin.Pair r6 = sk.y.a(r7, r6)     // Catch:{ Exception -> 0x00b5 }
        L_0x008a:
            if (r6 == 0) goto L_0x005f
            r5.add(r6)     // Catch:{ Exception -> 0x00b5 }
            goto L_0x005f
        L_0x0090:
            java.util.Map r4 = kotlin.collections.n0.t(r5)     // Catch:{ Exception -> 0x00b5 }
            if (r4 != 0) goto L_0x0097
            goto L_0x00ae
        L_0x0097:
            r3.f39149a = r4     // Catch:{ Exception -> 0x00b5 }
            goto L_0x002f
        L_0x009a:
            T r1 = r3.f39149a     // Catch:{ Exception -> 0x00b5 }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r10 = kotlin.collections.z.v0(r10)     // Catch:{ Exception -> 0x00b5 }
            java.lang.Object r10 = r1.get(r10)     // Catch:{ Exception -> 0x00b5 }
            boolean r1 = r10 instanceof java.lang.Boolean     // Catch:{ Exception -> 0x00b5 }
            if (r1 != 0) goto L_0x00ab
            goto L_0x00ac
        L_0x00ab:
            r2 = r10
        L_0x00ac:
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ Exception -> 0x00b5 }
        L_0x00ae:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x00b5 }
            boolean r0 = kotlin.jvm.internal.Intrinsics.a(r2, r10)     // Catch:{ Exception -> 0x00b5 }
            goto L_0x00d4
        L_0x00b5:
            r10 = move-exception
            com.sumsub.log.a r1 = com.sumsub.log.a.f32454a
            java.lang.String r2 = com.sumsub.log.c.a(r9)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Can't parse allowManualUpload "
            r3.append(r4)
            java.util.Map r9 = r9.D()
            r3.append(r9)
            java.lang.String r9 = r3.toString()
            com.sumsub.log.b.b(r1, r2, r9, r10)
        L_0x00d4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.f.a(com.sumsub.sns.core.data.model.e, java.lang.String):boolean");
    }
}
