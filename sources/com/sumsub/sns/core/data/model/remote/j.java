package com.sumsub.sns.core.data.model.remote;

import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/sumsub/sns/core/data/model/remote/i;", "Lcom/sumsub/sns/core/data/model/e;", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class j {
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01a8  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0275  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x028b  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x0291  */
    /* JADX WARNING: Removed duplicated region for block: B:166:0x0298  */
    /* JADX WARNING: Removed duplicated region for block: B:210:0x034e  */
    /* JADX WARNING: Removed duplicated region for block: B:260:0x041f  */
    /* JADX WARNING: Removed duplicated region for block: B:263:0x042c  */
    /* JADX WARNING: Removed duplicated region for block: B:269:0x0036 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:281:0x01ab A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:290:0x0278 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:299:0x0351 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x0422 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00c5  */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.core.data.model.e a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.remote.i r23) {
        /*
            java.lang.String r0 = r23.t()
            if (r0 != 0) goto L_0x0008
            java.lang.String r0 = "<unknown>"
        L_0x0008:
            r2 = r0
            java.lang.String r5 = r23.p()
            com.sumsub.sns.core.data.model.FlowActionType r0 = r23.r()
            if (r0 != 0) goto L_0x0015
            com.sumsub.sns.core.data.model.FlowActionType r0 = com.sumsub.sns.core.data.model.FlowActionType.None
        L_0x0015:
            r6 = r0
            com.sumsub.sns.core.data.model.FlowType r0 = r23.F()
            if (r0 != 0) goto L_0x001e
            com.sumsub.sns.core.data.model.FlowType r0 = com.sumsub.sns.core.data.model.FlowType.Standalone
        L_0x001e:
            r3 = r0
            java.lang.String r4 = r23.H()
            java.util.Map r0 = r23.N()
            if (r0 == 0) goto L_0x00d0
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0036:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x00ca
            java.lang.Object r8 = r0.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            boolean r10 = r9 instanceof java.lang.String
            if (r10 != 0) goto L_0x004b
            r9 = 0
        L_0x004b:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x0051
            goto L_0x00c2
        L_0x0051:
            java.lang.Object r8 = r8.getValue()
            boolean r10 = r8 instanceof java.util.Map
            if (r10 == 0) goto L_0x005c
            java.util.Map r8 = (java.util.Map) r8
            goto L_0x005d
        L_0x005c:
            r8 = 0
        L_0x005d:
            if (r8 == 0) goto L_0x00c2
            java.util.Set r10 = r8.keySet()
            if (r10 == 0) goto L_0x00c2
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r10 = r10.iterator()
        L_0x006e:
            boolean r12 = r10.hasNext()
            if (r12 == 0) goto L_0x0080
            java.lang.Object r12 = r10.next()
            boolean r13 = r12 instanceof java.lang.Object
            if (r13 == 0) goto L_0x006e
            r11.add(r12)
            goto L_0x006e
        L_0x0080:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r11 = r11.iterator()
        L_0x0089:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x00ab
            java.lang.Object r12 = r11.next()
            java.lang.Object r13 = r8.get(r12)
            boolean r14 = r13 instanceof java.lang.Object
            if (r14 == 0) goto L_0x009c
            goto L_0x009d
        L_0x009c:
            r13 = 0
        L_0x009d:
            if (r13 == 0) goto L_0x00a4
            kotlin.Pair r12 = sk.y.a(r12, r13)
            goto L_0x00a5
        L_0x00a4:
            r12 = 0
        L_0x00a5:
            if (r12 == 0) goto L_0x0089
            r10.add(r12)
            goto L_0x0089
        L_0x00ab:
            boolean r8 = r10.isEmpty()
            r8 = r8 ^ 1
            if (r8 == 0) goto L_0x00b4
            goto L_0x00b5
        L_0x00b4:
            r10 = 0
        L_0x00b5:
            if (r10 == 0) goto L_0x00c2
            java.util.Map r8 = kotlin.collections.n0.t(r10)
            if (r8 == 0) goto L_0x00c2
            kotlin.Pair r8 = sk.y.a(r9, r8)
            goto L_0x00c3
        L_0x00c2:
            r8 = 0
        L_0x00c3:
            if (r8 == 0) goto L_0x0036
            r7.add(r8)
            goto L_0x0036
        L_0x00ca:
            java.util.Map r0 = kotlin.collections.n0.t(r7)
            r7 = r0
            goto L_0x00d1
        L_0x00d0:
            r7 = 0
        L_0x00d1:
            java.util.Map r8 = r23.v()
            java.util.Map r9 = r23.R()
            java.util.Map r10 = r23.L()
            java.util.Map r11 = r23.J()
            java.util.Map r0 = r23.P()
            if (r0 == 0) goto L_0x00ed
            java.util.Map r0 = com.sumsub.sns.core.common.h.c((java.util.Map<java.lang.String, ? extends java.lang.Object>) r0)
            r12 = r0
            goto L_0x00ee
        L_0x00ed:
            r12 = 0
        L_0x00ee:
            java.util.Map r0 = r23.N()
            if (r0 == 0) goto L_0x0282
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0101:
            boolean r14 = r0.hasNext()
            if (r14 == 0) goto L_0x01b1
            java.lang.Object r14 = r0.next()
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r15 = r14.getKey()
            boolean r1 = r15 instanceof java.lang.String
            if (r1 != 0) goto L_0x0116
            r15 = 0
        L_0x0116:
            java.lang.String r15 = (java.lang.String) r15
            if (r15 != 0) goto L_0x0120
        L_0x011a:
            r17 = r0
            r18 = r12
            goto L_0x01a5
        L_0x0120:
            java.lang.Object r1 = r14.getValue()
            boolean r14 = r1 instanceof java.util.Map
            if (r14 == 0) goto L_0x012b
            java.util.Map r1 = (java.util.Map) r1
            goto L_0x012c
        L_0x012b:
            r1 = 0
        L_0x012c:
            if (r1 == 0) goto L_0x011a
            java.util.Set r14 = r1.keySet()
            if (r14 == 0) goto L_0x011a
            r17 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x013f:
            boolean r18 = r14.hasNext()
            if (r18 == 0) goto L_0x0159
            r18 = r12
            java.lang.Object r12 = r14.next()
            r19 = r14
            boolean r14 = r12 instanceof java.lang.Object
            if (r14 == 0) goto L_0x0154
            r0.add(r12)
        L_0x0154:
            r12 = r18
            r14 = r19
            goto L_0x013f
        L_0x0159:
            r18 = r12
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0164:
            boolean r14 = r0.hasNext()
            if (r14 == 0) goto L_0x018e
            java.lang.Object r14 = r0.next()
            r19 = r0
            java.lang.Object r0 = r1.get(r14)
            r20 = r1
            boolean r1 = r0 instanceof java.lang.Object
            if (r1 == 0) goto L_0x017b
            goto L_0x017c
        L_0x017b:
            r0 = 0
        L_0x017c:
            if (r0 == 0) goto L_0x0183
            kotlin.Pair r0 = sk.y.a(r14, r0)
            goto L_0x0184
        L_0x0183:
            r0 = 0
        L_0x0184:
            if (r0 == 0) goto L_0x0189
            r12.add(r0)
        L_0x0189:
            r0 = r19
            r1 = r20
            goto L_0x0164
        L_0x018e:
            boolean r0 = r12.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0197
            goto L_0x0198
        L_0x0197:
            r12 = 0
        L_0x0198:
            if (r12 == 0) goto L_0x01a5
            java.util.Map r0 = kotlin.collections.n0.t(r12)
            if (r0 == 0) goto L_0x01a5
            kotlin.Pair r0 = sk.y.a(r15, r0)
            goto L_0x01a6
        L_0x01a5:
            r0 = 0
        L_0x01a6:
            if (r0 == 0) goto L_0x01ab
            r13.add(r0)
        L_0x01ab:
            r0 = r17
            r12 = r18
            goto L_0x0101
        L_0x01b1:
            r18 = r12
            java.util.Map r0 = kotlin.collections.n0.t(r13)
            if (r0 == 0) goto L_0x0284
            java.lang.String r1 = "countryStates"
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x0284
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x01d0:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L_0x027c
            java.lang.Object r12 = r0.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getKey()
            boolean r14 = r13 instanceof java.lang.String
            if (r14 != 0) goto L_0x01e5
            r13 = 0
        L_0x01e5:
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L_0x01ed
        L_0x01e9:
            r17 = r0
            goto L_0x0272
        L_0x01ed:
            java.lang.Object r12 = r12.getValue()
            boolean r14 = r12 instanceof java.util.Map
            if (r14 == 0) goto L_0x01f8
            java.util.Map r12 = (java.util.Map) r12
            goto L_0x01f9
        L_0x01f8:
            r12 = 0
        L_0x01f9:
            if (r12 == 0) goto L_0x01e9
            java.util.Set r14 = r12.keySet()
            if (r14 == 0) goto L_0x01e9
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x020a:
            boolean r17 = r14.hasNext()
            if (r17 == 0) goto L_0x0224
            r17 = r0
            java.lang.Object r0 = r14.next()
            r19 = r14
            boolean r14 = r0 instanceof java.lang.String
            if (r14 == 0) goto L_0x021f
            r15.add(r0)
        L_0x021f:
            r0 = r17
            r14 = r19
            goto L_0x020a
        L_0x0224:
            r17 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r14 = r15.iterator()
        L_0x022f:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x025b
            java.lang.Object r15 = r14.next()
            r19 = r14
            java.lang.Object r14 = r12.get(r15)
            r20 = r12
            boolean r12 = r14 instanceof java.lang.String
            if (r12 == 0) goto L_0x0246
            goto L_0x0247
        L_0x0246:
            r14 = 0
        L_0x0247:
            if (r14 == 0) goto L_0x0250
            java.lang.String r14 = (java.lang.String) r14
            kotlin.Pair r12 = sk.y.a(r15, r14)
            goto L_0x0251
        L_0x0250:
            r12 = 0
        L_0x0251:
            if (r12 == 0) goto L_0x0256
            r0.add(r12)
        L_0x0256:
            r14 = r19
            r12 = r20
            goto L_0x022f
        L_0x025b:
            boolean r12 = r0.isEmpty()
            r12 = r12 ^ 1
            if (r12 == 0) goto L_0x0264
            goto L_0x0265
        L_0x0264:
            r0 = 0
        L_0x0265:
            if (r0 == 0) goto L_0x0272
            java.util.Map r0 = kotlin.collections.n0.t(r0)
            if (r0 == 0) goto L_0x0272
            kotlin.Pair r0 = sk.y.a(r13, r0)
            goto L_0x0273
        L_0x0272:
            r0 = 0
        L_0x0273:
            if (r0 == 0) goto L_0x0278
            r1.add(r0)
        L_0x0278:
            r0 = r17
            goto L_0x01d0
        L_0x027c:
            java.util.Map r0 = kotlin.collections.n0.t(r1)
            r13 = r0
            goto L_0x0285
        L_0x0282:
            r18 = r12
        L_0x0284:
            r13 = 0
        L_0x0285:
            com.sumsub.sns.core.data.model.remote.a r0 = r23.x()
            if (r0 == 0) goto L_0x0291
            java.util.Map r0 = com.sumsub.sns.core.data.model.f.a((com.sumsub.sns.core.data.model.remote.a) r0)
            r14 = r0
            goto L_0x0292
        L_0x0291:
            r14 = 0
        L_0x0292:
            java.util.Map r0 = r23.N()
            if (r0 == 0) goto L_0x042c
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x02a5:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L_0x0359
            java.lang.Object r12 = r0.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r15 = r12.getKey()
            r17 = r0
            boolean r0 = r15 instanceof java.lang.String
            if (r0 != 0) goto L_0x02bc
            r15 = 0
        L_0x02bc:
            java.lang.String r15 = (java.lang.String) r15
            if (r15 != 0) goto L_0x02c6
        L_0x02c0:
            r20 = r13
            r19 = r14
            goto L_0x034b
        L_0x02c6:
            java.lang.Object r0 = r12.getValue()
            boolean r12 = r0 instanceof java.util.Map
            if (r12 == 0) goto L_0x02d1
            java.util.Map r0 = (java.util.Map) r0
            goto L_0x02d2
        L_0x02d1:
            r0 = 0
        L_0x02d2:
            if (r0 == 0) goto L_0x02c0
            java.util.Set r12 = r0.keySet()
            if (r12 == 0) goto L_0x02c0
            r19 = r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r12 = r12.iterator()
        L_0x02e5:
            boolean r20 = r12.hasNext()
            if (r20 == 0) goto L_0x02ff
            r20 = r13
            java.lang.Object r13 = r12.next()
            r21 = r12
            boolean r12 = r13 instanceof java.lang.Object
            if (r12 == 0) goto L_0x02fa
            r14.add(r13)
        L_0x02fa:
            r13 = r20
            r12 = r21
            goto L_0x02e5
        L_0x02ff:
            r20 = r13
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            java.util.Iterator r13 = r14.iterator()
        L_0x030a:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L_0x0334
            java.lang.Object r14 = r13.next()
            r21 = r13
            java.lang.Object r13 = r0.get(r14)
            r22 = r0
            boolean r0 = r13 instanceof java.lang.Object
            if (r0 == 0) goto L_0x0321
            goto L_0x0322
        L_0x0321:
            r13 = 0
        L_0x0322:
            if (r13 == 0) goto L_0x0329
            kotlin.Pair r0 = sk.y.a(r14, r13)
            goto L_0x032a
        L_0x0329:
            r0 = 0
        L_0x032a:
            if (r0 == 0) goto L_0x032f
            r12.add(r0)
        L_0x032f:
            r13 = r21
            r0 = r22
            goto L_0x030a
        L_0x0334:
            boolean r0 = r12.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x033d
            goto L_0x033e
        L_0x033d:
            r12 = 0
        L_0x033e:
            if (r12 == 0) goto L_0x034b
            java.util.Map r0 = kotlin.collections.n0.t(r12)
            if (r0 == 0) goto L_0x034b
            kotlin.Pair r0 = sk.y.a(r15, r0)
            goto L_0x034c
        L_0x034b:
            r0 = 0
        L_0x034c:
            if (r0 == 0) goto L_0x0351
            r1.add(r0)
        L_0x0351:
            r0 = r17
            r14 = r19
            r13 = r20
            goto L_0x02a5
        L_0x0359:
            r20 = r13
            r19 = r14
            java.util.Map r0 = kotlin.collections.n0.t(r1)
            if (r0 == 0) goto L_0x0430
            java.lang.String r1 = "countryDependingFields"
            java.lang.Object r0 = r0.get(r1)
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L_0x0430
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x037a:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L_0x0426
            java.lang.Object r12 = r0.next()
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12
            java.lang.Object r13 = r12.getKey()
            boolean r14 = r13 instanceof java.lang.String
            if (r14 != 0) goto L_0x038f
            r13 = 0
        L_0x038f:
            java.lang.String r13 = (java.lang.String) r13
            if (r13 != 0) goto L_0x0397
        L_0x0393:
            r17 = r0
            goto L_0x041c
        L_0x0397:
            java.lang.Object r12 = r12.getValue()
            boolean r14 = r12 instanceof java.util.Map
            if (r14 == 0) goto L_0x03a2
            java.util.Map r12 = (java.util.Map) r12
            goto L_0x03a3
        L_0x03a2:
            r12 = 0
        L_0x03a3:
            if (r12 == 0) goto L_0x0393
            java.util.Set r14 = r12.keySet()
            if (r14 == 0) goto L_0x0393
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x03b4:
            boolean r17 = r14.hasNext()
            if (r17 == 0) goto L_0x03ce
            r17 = r0
            java.lang.Object r0 = r14.next()
            r21 = r14
            boolean r14 = r0 instanceof java.lang.String
            if (r14 == 0) goto L_0x03c9
            r15.add(r0)
        L_0x03c9:
            r0 = r17
            r14 = r21
            goto L_0x03b4
        L_0x03ce:
            r17 = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r14 = r15.iterator()
        L_0x03d9:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L_0x0405
            java.lang.Object r15 = r14.next()
            r21 = r14
            java.lang.Object r14 = r12.get(r15)
            r22 = r12
            boolean r12 = r14 instanceof java.lang.String
            if (r12 == 0) goto L_0x03f0
            goto L_0x03f1
        L_0x03f0:
            r14 = 0
        L_0x03f1:
            if (r14 == 0) goto L_0x03fa
            java.lang.String r14 = (java.lang.String) r14
            kotlin.Pair r12 = sk.y.a(r15, r14)
            goto L_0x03fb
        L_0x03fa:
            r12 = 0
        L_0x03fb:
            if (r12 == 0) goto L_0x0400
            r0.add(r12)
        L_0x0400:
            r14 = r21
            r12 = r22
            goto L_0x03d9
        L_0x0405:
            boolean r12 = r0.isEmpty()
            r12 = r12 ^ 1
            if (r12 == 0) goto L_0x040e
            goto L_0x040f
        L_0x040e:
            r0 = 0
        L_0x040f:
            if (r0 == 0) goto L_0x041c
            java.util.Map r0 = kotlin.collections.n0.t(r0)
            if (r0 == 0) goto L_0x041c
            kotlin.Pair r0 = sk.y.a(r13, r0)
            goto L_0x041d
        L_0x041c:
            r0 = 0
        L_0x041d:
            if (r0 == 0) goto L_0x0422
            r1.add(r0)
        L_0x0422:
            r0 = r17
            goto L_0x037a
        L_0x0426:
            java.util.Map r0 = kotlin.collections.n0.t(r1)
            r15 = r0
            goto L_0x0431
        L_0x042c:
            r20 = r13
            r19 = r14
        L_0x0430:
            r15 = 0
        L_0x0431:
            com.sumsub.sns.core.data.model.v$a r0 = com.sumsub.sns.core.data.model.v.f34127c
            java.util.Map r1 = r23.N()
            java.util.Map r16 = r0.b(r1)
            com.sumsub.sns.core.data.model.e r0 = new com.sumsub.sns.core.data.model.e
            r1 = r0
            r12 = r18
            r13 = r20
            r14 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.remote.j.a(com.sumsub.sns.core.data.model.remote.i):com.sumsub.sns.core.data.model.e");
    }
}
