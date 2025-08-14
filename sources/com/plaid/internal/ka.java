package com.plaid.internal;

import java.util.HashSet;
import org.jetbrains.annotations.NotNull;

public final class ka {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ch f22632a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final HashSet<String> f22633b = new HashSet<>();

    /* renamed from: c  reason: collision with root package name */
    public boolean f22634c;

    public ka(@NotNull ch chVar) {
        this.f22632a = chVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00cc  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0241  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(com.plaid.internal.ka r35, com.plaid.internal.aa r36, com.plaid.internal.fa r37, kotlin.coroutines.d r38) {
        /*
            r0 = r38
            r35.getClass()
            boolean r1 = r0 instanceof com.plaid.internal.ja
            if (r1 == 0) goto L_0x001a
            r1 = r0
            com.plaid.internal.ja r1 = (com.plaid.internal.ja) r1
            int r2 = r1.f22585h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x001a
            int r2 = r2 - r3
            r1.f22585h = r2
            r2 = r35
            goto L_0x0021
        L_0x001a:
            com.plaid.internal.ja r1 = new com.plaid.internal.ja
            r2 = r35
            r1.<init>(r2, r0)
        L_0x0021:
            java.lang.Object r0 = r1.f22583f
            java.lang.Object r3 = vk.d.f()
            int r4 = r1.f22585h
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L_0x0072
            if (r4 == r7) goto L_0x005c
            if (r4 != r6) goto L_0x0054
            boolean r2 = r1.f22582e
            java.lang.Object r4 = r1.f22581d
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r8 = r1.f22580c
            com.plaid.internal.fa r8 = (com.plaid.internal.fa) r8
            java.lang.Object r9 = r1.f22579b
            com.plaid.internal.aa r9 = (com.plaid.internal.aa) r9
            java.lang.Object r10 = r1.f22578a
            com.plaid.internal.ka r10 = (com.plaid.internal.ka) r10
            sk.u.b(r0)
        L_0x0046:
            r33 = r4
            r4 = r1
            r1 = r8
            r8 = r33
            r34 = r3
            r3 = r2
            r2 = r10
            r10 = r34
            goto L_0x00cf
        L_0x0054:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x005c:
            boolean r2 = r1.f22582e
            java.lang.Object r4 = r1.f22581d
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r8 = r1.f22580c
            com.plaid.internal.fa r8 = (com.plaid.internal.fa) r8
            java.lang.Object r9 = r1.f22579b
            com.plaid.internal.aa r9 = (com.plaid.internal.aa) r9
            java.lang.Object r10 = r1.f22578a
            com.plaid.internal.ka r10 = (com.plaid.internal.ka) r10
            sk.u.b(r0)
            goto L_0x009e
        L_0x0072:
            sk.u.b(r0)
            r0 = r36
            r4 = r3
            r8 = 0
            r3 = r1
            r1 = r37
        L_0x007c:
            boolean r9 = r2.f22634c
            long r10 = r0.f21491c
            r3.f22578a = r2
            r3.f22579b = r0
            r3.f22580c = r1
            r3.f22581d = r8
            r3.f22582e = r9
            r3.f22585h = r7
            java.lang.Object r10 = ln.w0.a(r10, r3)
            if (r10 != r4) goto L_0x0094
            goto L_0x0240
        L_0x0094:
            r10 = r2
            r2 = r9
            r9 = r0
            r33 = r8
            r8 = r1
            r1 = r3
            r3 = r4
            r4 = r33
        L_0x009e:
            com.plaid.internal.ch r0 = r10.f22632a
            com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchRequest$a r11 = com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchRequest.newBuilder()
            java.lang.String r12 = r9.f21489a
            r11.a(r12)
            java.lang.String r12 = r9.f21490b
            r11.b(r12)
            if (r4 != 0) goto L_0x00b1
            goto L_0x00b4
        L_0x00b1:
            r11.c(r4)
        L_0x00b4:
            com.google.protobuf.GeneratedMessageLite r11 = r11.build()
            com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchRequest r11 = (com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchRequest) r11
            r1.f22578a = r10
            r1.f22579b = r9
            r1.f22580c = r8
            r1.f22581d = r4
            r1.f22582e = r2
            r1.f22585h = r6
            java.lang.Object r0 = r0.a((com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchRequest) r11, (kotlin.coroutines.d<? super com.plaid.internal.m9<com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchResponse, ? extends java.lang.Object>>) r1)
            if (r0 != r3) goto L_0x0046
            r4 = r3
            goto L_0x0240
        L_0x00cf:
            com.plaid.internal.m9 r0 = (com.plaid.internal.m9) r0
            boolean r11 = r0 instanceof com.plaid.internal.m9.b
            if (r11 == 0) goto L_0x00e2
            com.plaid.internal.xd$a r11 = com.plaid.internal.xd.f23627a
            com.plaid.internal.m9$b r0 = (com.plaid.internal.m9.b) r0
            java.io.IOException r0 = r0.f22820a
            com.plaid.internal.i9 r11 = com.plaid.internal.xd.f23628b
            r11.b(r0, r7)
            goto L_0x0239
        L_0x00e2:
            boolean r11 = r0 instanceof com.plaid.internal.m9.a
            r12 = 0
            if (r11 == 0) goto L_0x0109
            com.plaid.internal.xd$a r11 = com.plaid.internal.xd.f23627a
            java.lang.String r13 = "HttpError code="
            java.lang.StringBuilder r13 = com.plaid.internal.da.a(r13)
            com.plaid.internal.m9$a r0 = (com.plaid.internal.m9.a) r0
            int r14 = r0.f22819b
            r13.append(r14)
            java.lang.String r14 = ", body="
            r13.append(r14)
            U r0 = r0.f22818a
            r13.append(r0)
            java.lang.String r0 = r13.toString()
            com.plaid.internal.xd.a.c(r11, r0, r12, r6)
            goto L_0x0239
        L_0x0109:
            boolean r11 = r0 instanceof com.plaid.internal.m9.d
            if (r11 == 0) goto L_0x011a
            com.plaid.internal.xd$a r11 = com.plaid.internal.xd.f23627a
            com.plaid.internal.m9$d r0 = (com.plaid.internal.m9.d) r0
            java.lang.Throwable r0 = r0.f22822a
            com.plaid.internal.i9 r11 = com.plaid.internal.xd.f23628b
            r11.b(r0, r7)
            goto L_0x0239
        L_0x011a:
            boolean r11 = r0 instanceof com.plaid.internal.m9.c
            if (r11 == 0) goto L_0x0239
            com.plaid.internal.m9$c r0 = (com.plaid.internal.m9.c) r0
            T r8 = r0.f22821a
            com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchResponse r8 = (com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchResponse) r8
            java.lang.String r8 = r8.getFetchId()
            T r0 = r0.f22821a
            com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchResponse r0 = (com.plaid.internal.core.protos.link.api.Channel$LinkChannelFetchResponse) r0
            r2.getClass()
            java.util.List r0 = r0.getMessagesList()
            java.util.Iterator r0 = r0.iterator()
            r11 = 0
        L_0x0138:
            boolean r13 = r0.hasNext()
            if (r13 == 0) goto L_0x0230
            java.lang.Object r13 = r0.next()
            com.plaid.internal.core.protos.link.channel.Channel$Message r13 = (com.plaid.internal.core.protos.link.channel.Channel$Message) r13
            java.util.HashSet<java.lang.String> r14 = r2.f22633b
            java.lang.String r15 = r13.getMessageId()
            boolean r14 = r14.contains(r15)
            if (r14 == 0) goto L_0x0152
            goto L_0x022d
        L_0x0152:
            java.util.HashSet<java.lang.String> r14 = r2.f22633b
            java.lang.String r15 = r13.getMessageId()
            r14.add(r15)
            boolean r14 = r13.hasEvent()
            if (r14 == 0) goto L_0x020c
            com.plaid.internal.core.protos.link.channel.Channel$Message$SDKEvent r14 = r13.getEvent()
            if (r14 != 0) goto L_0x0169
            goto L_0x020c
        L_0x0169:
            com.plaid.internal.t7 r15 = com.plaid.internal.t7.f23303a
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r16 = r14.getMetadata()
            java.lang.String r28 = r16.getBrandName()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r16 = r14.getMetadata()
            java.lang.String r16 = r16.getErrorCode()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r17 = r14.getMetadata()
            java.lang.String r17 = r17.getErrorMessage()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r18 = r14.getMetadata()
            java.lang.String r18 = r18.getErrorType()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r19 = r14.getMetadata()
            java.lang.String r19 = r19.getExitStatus()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r20 = r14.getMetadata()
            java.lang.String r20 = r20.getInstitutionId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r21 = r14.getMetadata()
            java.lang.String r21 = r21.getInstitutionName()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r22 = r14.getMetadata()
            java.lang.String r22 = r22.getInstitutionSearchQuery()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r23 = r14.getMetadata()
            java.lang.String r23 = r23.getLinkSessionId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r24 = r14.getMetadata()
            java.lang.String r24 = r24.getMfaType()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r25 = r14.getMetadata()
            java.lang.String r25 = r25.getRequestId()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r26 = r14.getMetadata()
            java.lang.String r29 = r26.getSelection()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r26 = r14.getMetadata()
            java.lang.String r26 = r26.getTimestamp()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent$Metadata r27 = r14.getMetadata()
            java.lang.String r27 = r27.getViewName()
            java.lang.String r31 = r14.getMetadataJson()
            r30 = 0
            r32 = 16384(0x4000, float:2.2959E-41)
            com.plaid.link.event.LinkEventMetadata r15 = com.plaid.internal.t7.a(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            java.lang.String r14 = r14.getEventName()
            com.plaid.link.event.LinkEvent r5 = new com.plaid.link.event.LinkEvent
            com.plaid.link.event.LinkEventName$Companion r6 = com.plaid.link.event.LinkEventName.Companion
            com.plaid.link.event.LinkEventName r6 = r6.fromString$link_sdk_release(r14)
            r5.<init>(r6, r15)
            com.plaid.link.event.LinkEventName r6 = r5.getEventName()
            java.lang.String r6 = r6.toString()
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0206
            r6 = 1
            goto L_0x0207
        L_0x0206:
            r6 = 0
        L_0x0207:
            if (r6 != 0) goto L_0x020c
            r1.a((com.plaid.link.event.LinkEvent) r5)
        L_0x020c:
            boolean r5 = r13.hasPreCompletionResult()
            if (r5 == 0) goto L_0x0219
            com.plaid.internal.core.protos.link.channel.Channel$Message$SDKResult r5 = r13.getPreCompletionResult()
            r1.a((com.plaid.internal.core.protos.link.channel.Channel$Message.SDKResult) r5)
        L_0x0219:
            boolean r5 = r13.hasResult()
            if (r5 == 0) goto L_0x022d
            com.plaid.internal.core.protos.link.channel.Channel$Message$SDKResult r5 = r13.getResult()
            if (r5 != 0) goto L_0x0226
            goto L_0x022d
        L_0x0226:
            com.plaid.link.result.LinkResult r5 = com.plaid.internal.re.a(r5)
            if (r5 == 0) goto L_0x022d
            r11 = r5
        L_0x022d:
            r6 = 2
            goto L_0x0138
        L_0x0230:
            if (r11 != 0) goto L_0x0233
            goto L_0x0239
        L_0x0233:
            r1.a((com.plaid.link.result.LinkResult) r11)
            kotlin.Unit r4 = kotlin.Unit.f39065a
            goto L_0x0240
        L_0x0239:
            if (r3 == 0) goto L_0x0241
            r1.a()
            kotlin.Unit r4 = kotlin.Unit.f39065a
        L_0x0240:
            return r4
        L_0x0241:
            r3 = r4
            r0 = r9
            r4 = r10
            r6 = 2
            goto L_0x007c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.ka.a(com.plaid.internal.ka, com.plaid.internal.aa, com.plaid.internal.fa, kotlin.coroutines.d):java.lang.Object");
    }
}
