package com.sumsub.sns.core.data.model;

import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/data/model/g;", "", "Lcom/sumsub/sns/core/data/model/Document;", "documents", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "a", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class k {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f33861a;

        static {
            int[] iArr = new int[ReviewStatusType.values().length];
            iArr[ReviewStatusType.Init.ordinal()] = 1;
            iArr[ReviewStatusType.Queued.ordinal()] = 2;
            iArr[ReviewStatusType.Pending.ordinal()] = 3;
            iArr[ReviewStatusType.Completed.ordinal()] = 4;
            iArr[ReviewStatusType.Unknown.ordinal()] = 5;
            f33861a = iArr;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x0138  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.sumsub.sns.core.data.model.SNSSDKState a(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.data.model.g r5, @org.jetbrains.annotations.NotNull java.util.List<com.sumsub.sns.core.data.model.Document> r6) {
        /*
            com.sumsub.sns.core.data.model.ReviewStatusType r0 = r5.I()
            int[] r1 = com.sumsub.sns.core.data.model.k.a.f33861a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 == r3) goto L_0x007e
            r4 = 2
            if (r0 == r4) goto L_0x0043
            r4 = 3
            if (r0 == r4) goto L_0x0043
            r6 = 4
            if (r0 == r6) goto L_0x0025
            r5 = 5
            if (r0 != r5) goto L_0x001f
            goto L_0x013a
        L_0x001f:
            sk.r r5 = new sk.r
            r5.<init>()
            throw r5
        L_0x0025:
            boolean r6 = r5.K()
            if (r6 == 0) goto L_0x002f
            com.sumsub.sns.core.data.model.SNSSDKState$Approved r1 = com.sumsub.sns.core.data.model.SNSSDKState.Approved.INSTANCE
            goto L_0x013a
        L_0x002f:
            boolean r6 = r5.L()
            if (r6 == 0) goto L_0x0039
            com.sumsub.sns.core.data.model.SNSSDKState$FinallyRejected r1 = com.sumsub.sns.core.data.model.SNSSDKState.FinallyRejected.INSTANCE
            goto L_0x013a
        L_0x0039:
            boolean r5 = r5.M()
            if (r5 == 0) goto L_0x013a
            com.sumsub.sns.core.data.model.SNSSDKState$TemporarilyDeclined r1 = com.sumsub.sns.core.data.model.SNSSDKState.TemporarilyDeclined.INSTANCE
            goto L_0x013a
        L_0x0043:
            com.sumsub.sns.core.data.model.g$c r0 = r5.G()
            boolean r0 = r0.k()
            if (r0 == 0) goto L_0x007a
            java.util.List r5 = com.sumsub.sns.core.common.h.a((java.util.List<com.sumsub.sns.core.data.model.Document>) r6, (com.sumsub.sns.core.data.model.g) r5)
            boolean r6 = r5 instanceof java.util.Collection
            if (r6 == 0) goto L_0x005c
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L_0x005c
            goto L_0x0074
        L_0x005c:
            java.util.Iterator r5 = r5.iterator()
        L_0x0060:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0074
            java.lang.Object r6 = r5.next()
            com.sumsub.sns.core.data.model.Document r6 = (com.sumsub.sns.core.data.model.Document) r6
            boolean r6 = r6.isSubmitted()
            r6 = r6 ^ r3
            if (r6 == 0) goto L_0x0060
            r2 = 1
        L_0x0074:
            if (r2 == 0) goto L_0x007a
            com.sumsub.sns.core.data.model.SNSSDKState$Incomplete r1 = com.sumsub.sns.core.data.model.SNSSDKState.Incomplete.INSTANCE
            goto L_0x013a
        L_0x007a:
            com.sumsub.sns.core.data.model.SNSSDKState$Pending r1 = com.sumsub.sns.core.data.model.SNSSDKState.Pending.INSTANCE
            goto L_0x013a
        L_0x007e:
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L_0x0088
            com.sumsub.sns.core.data.model.SNSSDKState$Failed$ApplicantMisconfigured r1 = com.sumsub.sns.core.data.model.SNSSDKState.Failed.ApplicantMisconfigured.INSTANCE
            goto L_0x013a
        L_0x0088:
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L_0x008f
            goto L_0x00ac
        L_0x008f:
            java.util.Iterator r5 = r6.iterator()
        L_0x0093:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x00ac
            java.lang.Object r0 = r5.next()
            com.sumsub.sns.core.data.model.Document r0 = (com.sumsub.sns.core.data.model.Document) r0
            com.sumsub.sns.core.data.model.Document$b r0 = r0.getResult()
            if (r0 != 0) goto L_0x00a7
            r0 = 1
            goto L_0x00a8
        L_0x00a7:
            r0 = 0
        L_0x00a8:
            if (r0 != 0) goto L_0x0093
            r5 = 0
            goto L_0x00ad
        L_0x00ac:
            r5 = 1
        L_0x00ad:
            if (r5 == 0) goto L_0x00b3
            com.sumsub.sns.core.data.model.SNSSDKState$Initial r1 = com.sumsub.sns.core.data.model.SNSSDKState.Initial.INSTANCE
            goto L_0x013a
        L_0x00b3:
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L_0x00ba
            goto L_0x00d7
        L_0x00ba:
            java.util.Iterator r5 = r6.iterator()
        L_0x00be:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x00d7
            java.lang.Object r0 = r5.next()
            com.sumsub.sns.core.data.model.Document r0 = (com.sumsub.sns.core.data.model.Document) r0
            com.sumsub.sns.core.data.model.Document$b r0 = r0.getResult()
            if (r0 == 0) goto L_0x00d2
            r0 = 1
            goto L_0x00d3
        L_0x00d2:
            r0 = 0
        L_0x00d3:
            if (r0 == 0) goto L_0x00be
            r5 = 1
            goto L_0x00d8
        L_0x00d7:
            r5 = 0
        L_0x00d8:
            if (r5 == 0) goto L_0x0112
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L_0x00e1
            goto L_0x010c
        L_0x00e1:
            java.util.Iterator r5 = r6.iterator()
        L_0x00e5:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L_0x010c
            java.lang.Object r0 = r5.next()
            com.sumsub.sns.core.data.model.Document r0 = (com.sumsub.sns.core.data.model.Document) r0
            com.sumsub.sns.core.data.model.Document$b r0 = r0.getResult()
            if (r0 == 0) goto L_0x0102
            com.sumsub.sns.core.data.model.Document$b$b r0 = r0.j()
            if (r0 == 0) goto L_0x0102
            com.sumsub.sns.core.data.model.ReviewAnswerType r0 = r0.e()
            goto L_0x0103
        L_0x0102:
            r0 = r1
        L_0x0103:
            if (r0 != 0) goto L_0x0107
            r0 = 1
            goto L_0x0108
        L_0x0107:
            r0 = 0
        L_0x0108:
            if (r0 == 0) goto L_0x00e5
            r5 = 1
            goto L_0x010d
        L_0x010c:
            r5 = 0
        L_0x010d:
            if (r5 == 0) goto L_0x0112
            com.sumsub.sns.core.data.model.SNSSDKState$Incomplete r1 = com.sumsub.sns.core.data.model.SNSSDKState.Incomplete.INSTANCE
            goto L_0x013a
        L_0x0112:
            boolean r5 = r6.isEmpty()
            if (r5 == 0) goto L_0x0119
            goto L_0x0135
        L_0x0119:
            java.util.Iterator r5 = r6.iterator()
        L_0x011d:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0135
            java.lang.Object r6 = r5.next()
            com.sumsub.sns.core.data.model.Document r6 = (com.sumsub.sns.core.data.model.Document) r6
            com.sumsub.sns.core.data.model.Document$b r6 = r6.getResult()
            if (r6 == 0) goto L_0x0131
            r6 = 1
            goto L_0x0132
        L_0x0131:
            r6 = 0
        L_0x0132:
            if (r6 != 0) goto L_0x011d
            goto L_0x0136
        L_0x0135:
            r2 = 1
        L_0x0136:
            if (r2 == 0) goto L_0x013a
            com.sumsub.sns.core.data.model.SNSSDKState$Pending r1 = com.sumsub.sns.core.data.model.SNSSDKState.Pending.INSTANCE
        L_0x013a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.data.model.k.a(com.sumsub.sns.core.data.model.g, java.util.List):com.sumsub.sns.core.data.model.SNSSDKState");
    }
}
