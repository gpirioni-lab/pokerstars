package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult;
import com.plaid.internal.n4;
import com.plaid.link.exception.LinkException;
import com.plaid.link.result.LinkError;
import com.plaid.link.result.LinkErrorCode;
import com.plaid.link.result.LinkExit;
import com.plaid.link.result.LinkExitMetadata;
import com.plaid.link.result.LinkExitMetadataStatus;
import com.plaid.link.result.LinkInstitution;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class p4 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final fe f23022a;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f23023a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f23024b;

        static {
            int[] iArr = new int[Pane$PaneRendering.b.values().length];
            iArr[Pane$PaneRendering.b.SINK.ordinal()] = 1;
            iArr[Pane$PaneRendering.b.CONSENT.ordinal()] = 2;
            iArr[Pane$PaneRendering.b.CREDENTIALS.ordinal()] = 3;
            iArr[Pane$PaneRendering.b.BUTTON.ordinal()] = 4;
            iArr[Pane$PaneRendering.b.BUTTON_LIST.ordinal()] = 5;
            iArr[Pane$PaneRendering.b.BUTTON_WITH_ACCORDION.ordinal()] = 6;
            iArr[Pane$PaneRendering.b.BUTTON_WITH_CARDS.ordinal()] = 7;
            iArr[Pane$PaneRendering.b.BUTTON_WITH_TABLE.ordinal()] = 8;
            iArr[Pane$PaneRendering.b.BUTTON_WITH_WEBVIEW.ordinal()] = 9;
            iArr[Pane$PaneRendering.b.GRID_SELECTION.ordinal()] = 10;
            iArr[Pane$PaneRendering.b.OAUTH.ordinal()] = 11;
            iArr[Pane$PaneRendering.b.USER_INPUT.ordinal()] = 12;
            iArr[Pane$PaneRendering.b.USER_SELECTION.ordinal()] = 13;
            iArr[Pane$PaneRendering.b.SEARCH_AND_SELECT.ordinal()] = 14;
            iArr[Pane$PaneRendering.b.ORDERED_LIST.ordinal()] = 15;
            iArr[Pane$PaneRendering.b.HEADLESS_O_AUTH.ordinal()] = 16;
            iArr[Pane$PaneRendering.b.CHALLENGE.ordinal()] = 17;
            iArr[Pane$PaneRendering.b.SOURCE.ordinal()] = 18;
            iArr[Pane$PaneRendering.b.QR_CODE.ordinal()] = 19;
            iArr[Pane$PaneRendering.b.RENDERING_NOT_SET.ordinal()] = 20;
            iArr[Pane$PaneRendering.b.BETA_UPLOAD.ordinal()] = 21;
            iArr[Pane$PaneRendering.b.BETA_SWITCH_SEARCH_AND_SELECT.ordinal()] = 22;
            iArr[Pane$PaneRendering.b.BETA_BUTTON_WITH_MULTI_TABLE.ordinal()] = 23;
            iArr[Pane$PaneRendering.b.BETA_ASSETS_USER_SELECTION.ordinal()] = 24;
            iArr[Pane$PaneRendering.b.BETA_BUTTON_WITH_TABULAR_LIST.ordinal()] = 25;
            iArr[Pane$PaneRendering.b.BETA_BUTTON_WITH_ACCOUNT_LIST.ordinal()] = 26;
            iArr[Pane$PaneRendering.b.BETA_CARD_DETAILS_ENTRY.ordinal()] = 27;
            iArr[Pane$PaneRendering.b.BETA_EXTERNAL_EXTRACTION.ordinal()] = 28;
            iArr[Pane$PaneRendering.b.BETA_UNIFIED_CONSENT.ordinal()] = 29;
            iArr[Pane$PaneRendering.b.BETA_USER_INPUT_WITH_SEARCHER.ordinal()] = 30;
            iArr[Pane$PaneRendering.b.BETA_WEB3_SIGNATURE.ordinal()] = 31;
            iArr[Pane$PaneRendering.b.BETA_WEB3_WALLET.ordinal()] = 32;
            iArr[Pane$PaneRendering.b.FLEXIBLE.ordinal()] = 33;
            iArr[Pane$PaneRendering.b.LOADING.ordinal()] = 34;
            iArr[Pane$PaneRendering.b.BETA_BUTTON_WITH_MULTI_TABLE_ROW.ordinal()] = 35;
            iArr[Pane$PaneRendering.b.BETA_USER_INPUT_RUX_ENROLLMENT.ordinal()] = 36;
            iArr[Pane$PaneRendering.b.SESSION_HANDOFF.ordinal()] = 37;
            iArr[Pane$PaneRendering.b.BETA_USER_INPUT_SUCCESS_ENROLLMENT.ordinal()] = 38;
            iArr[Pane$PaneRendering.b.BETA_BUTTON_SUCCESS_ENROLLMENT.ordinal()] = 39;
            iArr[Pane$PaneRendering.b.BETA_USER_INPUT_ENROLLMENT.ordinal()] = 40;
            f23023a = iArr;
            int[] iArr2 = new int[SdkResult$SDKResult.b.values().length];
            iArr2[SdkResult$SDKResult.b.SDK_RESULT_CALLBACK_SUCCESS.ordinal()] = 1;
            iArr2[SdkResult$SDKResult.b.SDK_RESULT_CALLBACK_ERROR.ordinal()] = 2;
            f23024b = iArr2;
        }
    }

    @f(c = "com.plaid.internal.workflow.DestinationFactory", f = "DestinationFactory.kt", l = {51}, m = "create")
    public static final class b extends d {

        /* renamed from: a  reason: collision with root package name */
        public Object f23025a;

        /* renamed from: b  reason: collision with root package name */
        public Object f23026b;

        /* renamed from: c  reason: collision with root package name */
        public Object f23027c;

        /* renamed from: d  reason: collision with root package name */
        public /* synthetic */ Object f23028d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ p4 f23029e;

        /* renamed from: f  reason: collision with root package name */
        public int f23030f;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(p4 p4Var, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f23029e = p4Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f23028d = obj;
            this.f23030f |= Integer.MIN_VALUE;
            return this.f23029e.a((j8) null, (kotlin.coroutines.d<? super n4>) this);
        }
    }

    public p4(@NotNull fe feVar) {
        this.f23022a = feVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull com.plaid.internal.j8 r10, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.plaid.internal.n4> r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof com.plaid.internal.p4.b
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.plaid.internal.p4$b r0 = (com.plaid.internal.p4.b) r0
            int r1 = r0.f23030f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f23030f = r1
            goto L_0x0018
        L_0x0013:
            com.plaid.internal.p4$b r0 = new com.plaid.internal.p4$b
            r0.<init>(r9, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f23028d
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f23030f
            r3 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 != r3) goto L_0x003a
            java.lang.Object r10 = r0.f23027c
            com.plaid.internal.lh r10 = (com.plaid.internal.lh) r10
            java.lang.Object r1 = r0.f23026b
            com.plaid.internal.j8 r1 = (com.plaid.internal.j8) r1
            java.lang.Object r0 = r0.f23025a
            com.plaid.internal.p4 r0 = (com.plaid.internal.p4) r0
            sk.u.b(r11)
            r8 = r11
            r11 = r10
            r10 = r1
            r1 = r0
            r0 = r8
            goto L_0x009c
        L_0x003a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0042:
            sk.u.b(r11)
            boolean r11 = r10 instanceof com.plaid.internal.j8.e
            if (r11 == 0) goto L_0x0053
            com.plaid.internal.n4$c r11 = new com.plaid.internal.n4$c
            com.plaid.internal.j8$e r10 = (com.plaid.internal.j8.e) r10
            com.plaid.link.result.LinkExit r10 = r10.f22540d
            r11.<init>(r10)
            return r11
        L_0x0053:
            boolean r11 = r10 instanceof com.plaid.internal.j8.k
            if (r11 == 0) goto L_0x0078
            com.plaid.internal.j8$k r10 = (com.plaid.internal.j8.k) r10
            com.plaid.internal.aa r11 = r10.f22563i
            if (r11 != 0) goto L_0x0067
            com.plaid.internal.n4$i r11 = new com.plaid.internal.n4$i
            java.lang.String r0 = r10.f22561g
            java.lang.String r10 = r10.f22562h
            r11.<init>(r0, r10)
            return r11
        L_0x0067:
            com.plaid.internal.n4$f r0 = new com.plaid.internal.n4$f
            java.lang.String r2 = r10.f22561g
            java.lang.String r3 = r11.f21489a
            java.lang.String r4 = r11.f21490b
            long r5 = r11.f21491c
            java.lang.String r7 = r10.f22562h
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r7)
            return r0
        L_0x0078:
            boolean r11 = r10 instanceof com.plaid.internal.j8.d
            if (r11 == 0) goto L_0x0086
            com.plaid.internal.n4$b r11 = new com.plaid.internal.n4$b
            com.plaid.internal.j8$d r10 = (com.plaid.internal.j8.d) r10
            boolean r10 = r10.f22536f
            r11.<init>(r10)
            return r11
        L_0x0086:
            com.plaid.internal.lh r11 = r10.f()
            com.plaid.internal.fe r2 = r9.f23022a
            r0.f23025a = r9
            r0.f23026b = r10
            r0.f23027c = r11
            r0.f23030f = r3
            java.lang.Object r0 = r2.a(r11, r0)
            if (r0 != r1) goto L_0x009b
            return r1
        L_0x009b:
            r1 = r9
        L_0x009c:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering r0 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering) r0
            r2 = 0
            if (r0 != 0) goto L_0x00b1
            com.plaid.internal.v7 r11 = new com.plaid.internal.v7
            java.lang.String r0 = "No pane in response"
            r11.<init>(r0, r2, r2)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a((java.lang.Throwable) r11, (java.lang.String) r10)
            return r10
        L_0x00b1:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering$b r4 = r0.getRenderingCase()
            r5 = -1
            if (r4 != 0) goto L_0x00ba
            r4 = -1
            goto L_0x00c2
        L_0x00ba:
            int[] r6 = com.plaid.internal.p4.a.f23023a
            int r4 = r4.ordinal()
            r4 = r6[r4]
        L_0x00c2:
            java.lang.String r6 = "pane.paneNodeId"
            java.lang.String r7 = "pane.id"
            switch(r4) {
                case -1: goto L_0x03a6;
                case 0: goto L_0x00c9;
                case 1: goto L_0x02dd;
                case 2: goto L_0x02d6;
                case 3: goto L_0x02cf;
                case 4: goto L_0x02c8;
                case 5: goto L_0x02c1;
                case 6: goto L_0x02ba;
                case 7: goto L_0x02b3;
                case 8: goto L_0x02ac;
                case 9: goto L_0x02a5;
                case 10: goto L_0x029e;
                case 11: goto L_0x0297;
                case 12: goto L_0x0290;
                case 13: goto L_0x0289;
                case 14: goto L_0x0282;
                case 15: goto L_0x027b;
                case 16: goto L_0x0274;
                case 17: goto L_0x026d;
                case 18: goto L_0x025b;
                case 19: goto L_0x0249;
                case 20: goto L_0x0237;
                case 21: goto L_0x0225;
                case 22: goto L_0x0213;
                case 23: goto L_0x0201;
                case 24: goto L_0x01ef;
                case 25: goto L_0x01dd;
                case 26: goto L_0x01cb;
                case 27: goto L_0x01b9;
                case 28: goto L_0x01a7;
                case 29: goto L_0x0195;
                case 30: goto L_0x0183;
                case 31: goto L_0x0171;
                case 32: goto L_0x015f;
                case 33: goto L_0x014d;
                case 34: goto L_0x013b;
                case 35: goto L_0x0129;
                case 36: goto L_0x0117;
                case 37: goto L_0x0105;
                case 38: goto L_0x00f3;
                case 39: goto L_0x00e1;
                case 40: goto L_0x00cf;
                default: goto L_0x00c9;
            }
        L_0x00c9:
            sk.r r10 = new sk.r
            r10.<init>()
            throw r10
        L_0x00cf:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x00e1:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x00f3:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0105:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0117:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0129:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x013b:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x014d:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x015f:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0171:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0183:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0195:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x01a7:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x01b9:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x01cb:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x01dd:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x01ef:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0201:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0213:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0225:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0237:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x0249:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x025b:
            java.lang.String r11 = r0.getId()
            java.lang.String r0 = com.plaid.internal.o4.a(r11, r7, r0, r6)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a(r11, r0, r10)
            goto L_0x03b5
        L_0x026d:
            com.plaid.internal.n4$g$g r10 = new com.plaid.internal.n4$g$g
            r10.<init>(r11)
            goto L_0x03b5
        L_0x0274:
            com.plaid.internal.n4$g$k r10 = new com.plaid.internal.n4$g$k
            r10.<init>(r11)
            goto L_0x03b5
        L_0x027b:
            com.plaid.internal.n4$g$m r10 = new com.plaid.internal.n4$g$m
            r10.<init>(r11)
            goto L_0x03b5
        L_0x0282:
            com.plaid.internal.n4$g$n r10 = new com.plaid.internal.n4$g$n
            r10.<init>(r11)
            goto L_0x03b5
        L_0x0289:
            com.plaid.internal.n4$g$p r10 = new com.plaid.internal.n4$g$p
            r10.<init>(r11)
            goto L_0x03b5
        L_0x0290:
            com.plaid.internal.n4$g$o r10 = new com.plaid.internal.n4$g$o
            r10.<init>(r11)
            goto L_0x03b5
        L_0x0297:
            com.plaid.internal.n4$g$l r10 = new com.plaid.internal.n4$g$l
            r10.<init>(r11)
            goto L_0x03b5
        L_0x029e:
            com.plaid.internal.n4$g$j r10 = new com.plaid.internal.n4$g$j
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02a5:
            com.plaid.internal.n4$g$f r10 = new com.plaid.internal.n4$g$f
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02ac:
            com.plaid.internal.n4$g$e r10 = new com.plaid.internal.n4$g$e
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02b3:
            com.plaid.internal.n4$g$d r10 = new com.plaid.internal.n4$g$d
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02ba:
            com.plaid.internal.n4$g$c r10 = new com.plaid.internal.n4$g$c
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02c1:
            com.plaid.internal.n4$g$b r10 = new com.plaid.internal.n4$g$b
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02c8:
            com.plaid.internal.n4$g$a r10 = new com.plaid.internal.n4$g$a
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02cf:
            com.plaid.internal.n4$g$i r10 = new com.plaid.internal.n4$g$i
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02d6:
            com.plaid.internal.n4$g$h r10 = new com.plaid.internal.n4$g$h
            r10.<init>(r11)
            goto L_0x03b5
        L_0x02dd:
            r1.getClass()
            boolean r11 = r0.hasSink()
            if (r11 == 0) goto L_0x038e
            com.plaid.internal.core.protos.link.workflow.nodes.panes.SinkPaneOuterClass$SinkPane$Rendering r11 = r0.getSink()
            boolean r2 = r11.hasResult()
            if (r2 == 0) goto L_0x0376
            com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult r0 = r11.getResult()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.SinkPaneOuterClass$SinkPane$Rendering$Events r2 = r11.getEvents()
            if (r2 != 0) goto L_0x02fb
            goto L_0x0323
        L_0x02fb:
            java.util.List r2 = r2.getOnAppearList()
            if (r2 != 0) goto L_0x0302
            goto L_0x0323
        L_0x0302:
            java.util.Iterator r2 = r2.iterator()
        L_0x0306:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x0323
            java.lang.Object r4 = r2.next()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent r4 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent) r4
            com.plaid.link.Plaid r6 = com.plaid.link.Plaid.INSTANCE
            kotlin.jvm.functions.Function1 r6 = r6.getLinkEventListenerInternal$link_sdk_release()
            if (r6 != 0) goto L_0x031b
            goto L_0x0306
        L_0x031b:
            com.plaid.link.event.LinkEvent r4 = com.plaid.internal.oe.a(r4)
            r6.invoke(r4)
            goto L_0x0306
        L_0x0323:
            com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult$b r2 = r0.getCallback()     // Catch:{ all -> 0x036c }
            if (r2 != 0) goto L_0x032a
            goto L_0x0332
        L_0x032a:
            int[] r4 = com.plaid.internal.p4.a.f23024b     // Catch:{ all -> 0x036c }
            int r2 = r2.ordinal()     // Catch:{ all -> 0x036c }
            r5 = r4[r2]     // Catch:{ all -> 0x036c }
        L_0x0332:
            if (r5 == r3) goto L_0x035d
            r2 = 2
            if (r5 != r2) goto L_0x034d
            com.plaid.internal.n4$c r2 = new com.plaid.internal.n4$c     // Catch:{ all -> 0x036c }
            java.lang.String r3 = com.plaid.internal.k8.a(r10)     // Catch:{ all -> 0x036c }
            java.lang.String r4 = r11.getErrorJson()     // Catch:{ all -> 0x036c }
            java.lang.String r11 = r11.getMetadataJson()     // Catch:{ all -> 0x036c }
            com.plaid.link.result.LinkExit r11 = r1.a(r0, r3, r4, r11)     // Catch:{ all -> 0x036c }
            r2.<init>(r11)     // Catch:{ all -> 0x036c }
            goto L_0x036a
        L_0x034d:
            com.plaid.link.exception.LinkInvalidResultException r11 = new com.plaid.link.exception.LinkInvalidResultException     // Catch:{ all -> 0x036c }
            java.lang.String r2 = "Result type not supported by client: "
            com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult$b r0 = r0.getCallback()     // Catch:{ all -> 0x036c }
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.i(r2, r0)     // Catch:{ all -> 0x036c }
            r11.<init>(r0)     // Catch:{ all -> 0x036c }
            throw r11     // Catch:{ all -> 0x036c }
        L_0x035d:
            com.plaid.internal.n4$h r2 = new com.plaid.internal.n4$h     // Catch:{ all -> 0x036c }
            java.lang.String r11 = r11.getMetadataJson()     // Catch:{ all -> 0x036c }
            com.plaid.link.result.LinkSuccess r11 = r1.a((com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult) r0, (java.lang.String) r11)     // Catch:{ all -> 0x036c }
            r2.<init>(r11)     // Catch:{ all -> 0x036c }
        L_0x036a:
            r10 = r2
            goto L_0x03b5
        L_0x036c:
            r11 = move-exception
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a((java.lang.Throwable) r11, (java.lang.String) r10)
            goto L_0x03b5
        L_0x0376:
            com.plaid.internal.v7 r11 = new com.plaid.internal.v7
            java.lang.String r2 = r0.getId()
            java.lang.String r0 = r0.getPaneNodeId()
            java.lang.String r3 = "Tried to convert sink pane but result was null"
            r11.<init>(r3, r2, r0)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a((java.lang.Throwable) r11, (java.lang.String) r10)
            goto L_0x03b5
        L_0x038e:
            com.plaid.internal.v7 r11 = new com.plaid.internal.v7
            java.lang.String r2 = r0.getId()
            java.lang.String r0 = r0.getPaneNodeId()
            java.lang.String r3 = "Tried to get sink but didn't exist"
            r11.<init>(r3, r2, r0)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a((java.lang.Throwable) r11, (java.lang.String) r10)
            goto L_0x03b5
        L_0x03a6:
            com.plaid.internal.w7 r11 = new com.plaid.internal.w7
            java.lang.String r0 = "Can't render pane because rendering is null"
            r11.<init>(r0, r2, r2)
            java.lang.String r10 = r10.h()
            com.plaid.internal.n4 r10 = r1.a((java.lang.Throwable) r11, (java.lang.String) r10)
        L_0x03b5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p4.a(com.plaid.internal.j8, kotlin.coroutines.d):java.lang.Object");
    }

    public final n4 a(String str, String str2, String str3) {
        return a((Throwable) new v7("Invalid pane returned by backend", str, str2), str3);
    }

    @NotNull
    public final LinkExit a(@NotNull SdkResult$SDKResult sdkResult$SDKResult, @NotNull String str, @NotNull String str2, @NotNull String str3) {
        LinkExitMetadata linkExitMetadata;
        String str4;
        String str5;
        LinkInstitution linkInstitution;
        if (sdkResult$SDKResult.hasError() && !Intrinsics.a(sdkResult$SDKResult.getError().getRequestId(), "")) {
            str = sdkResult$SDKResult.getError().getRequestId();
        }
        String str6 = str;
        LinkError linkError = null;
        if (sdkResult$SDKResult.hasMetadata()) {
            SdkResult$SDKResult.Metadata.Institution institution = sdkResult$SDKResult.getMetadata().hasInstitution() ? sdkResult$SDKResult.getMetadata().getInstitution() : null;
            String linkSessionId = sdkResult$SDKResult.getMetadata().getLinkSessionId();
            if (institution == null) {
                str4 = null;
            } else {
                str4 = institution.getName();
            }
            if (institution == null) {
                str5 = null;
            } else {
                str5 = institution.getInstitutionId();
            }
            LinkExitMetadataStatus fromString = LinkExitMetadataStatus.Companion.fromString(sdkResult$SDKResult.getMetadata().getStatus());
            boolean z10 = false;
            if (!(str5 == null || str5.length() == 0)) {
                if (str4 == null || str4.length() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    linkInstitution = new LinkInstitution(str5, str4);
                    linkExitMetadata = new LinkExitMetadata(fromString, linkInstitution, linkSessionId, str6, str3);
                }
            }
            linkInstitution = null;
            linkExitMetadata = new LinkExitMetadata(fromString, linkInstitution, linkSessionId, str6, str3);
        } else {
            linkExitMetadata = h8.a(h8.f22245a, (String) null, (String) null, (String) null, str6, (LinkExitMetadataStatus) null, (String) null, 55);
        }
        SdkResult$SDKResult.Error error = sdkResult$SDKResult.hasError() ? sdkResult$SDKResult.getError() : null;
        if (error != null) {
            linkError = new LinkError(LinkErrorCode.Companion.convert(error.getErrorCode()), error.getErrorMessage(), error.getDisplayMessage(), str2);
        }
        return new LinkExit(linkError, linkExitMetadata);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: com.plaid.link.result.LinkInstitution} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r6v0 */
    /* JADX WARNING: type inference failed for: r6v5 */
    /* JADX WARNING: type inference failed for: r6v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.plaid.link.result.LinkSuccess a(@org.jetbrains.annotations.NotNull com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult r17, @org.jetbrains.annotations.NotNull java.lang.String r18) {
        /*
            r16 = this;
            boolean r0 = r17.hasMetadata()
            if (r0 == 0) goto L_0x00be
            com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult$Metadata r0 = r17.getMetadata()
            java.util.List r1 = r0.getAccountsList()
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.s.u(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L_0x001d:
            boolean r3 = r1.hasNext()
            r4 = 0
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L_0x006e
            java.lang.Object r3 = r1.next()
            com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult$Metadata$Account r3 = (com.plaid.internal.core.protos.link.workflow.primitives.SdkResult.SDKResult.Metadata.Account) r3
            java.lang.String r8 = r3.getId()
            java.lang.String r9 = r3.getName()
            java.lang.String r10 = r3.getMask()
            com.plaid.link.result.LinkAccountSubtype$Companion r7 = com.plaid.link.result.LinkAccountSubtype.Companion
            java.lang.String r11 = r3.getSubtype()
            java.lang.String r12 = r3.getType()
            com.plaid.link.result.LinkAccountSubtype r11 = r7.convert(r11, r12)
            java.lang.String r7 = r3.getVerificationStatus()
            if (r7 == 0) goto L_0x0052
            int r7 = r7.length()
            if (r7 != 0) goto L_0x0053
        L_0x0052:
            r4 = 1
        L_0x0053:
            if (r4 == 0) goto L_0x0056
            goto L_0x005a
        L_0x0056:
            java.lang.String r6 = r3.getVerificationStatus()
        L_0x005a:
            com.plaid.link.result.LinkAccount r3 = new com.plaid.link.result.LinkAccount
            com.plaid.link.result.LinkAccountVerificationStatus$Companion r4 = com.plaid.link.result.LinkAccountVerificationStatus.Companion
            com.plaid.link.result.LinkAccountVerificationStatus r12 = r4.convert(r6)
            r13 = 0
            r14 = 32
            r15 = 0
            r7 = r3
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15)
            r2.add(r3)
            goto L_0x001d
        L_0x006e:
            boolean r1 = r0.hasInstitution()
            if (r1 == 0) goto L_0x0079
            com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult$Metadata$Institution r1 = r0.getInstitution()
            goto L_0x007a
        L_0x0079:
            r1 = r6
        L_0x007a:
            if (r1 != 0) goto L_0x007e
            r3 = r6
            goto L_0x0082
        L_0x007e:
            java.lang.String r3 = r1.getInstitutionId()
        L_0x0082:
            if (r1 != 0) goto L_0x0086
            r1 = r6
            goto L_0x008a
        L_0x0086:
            java.lang.String r1 = r1.getName()
        L_0x008a:
            java.lang.String r0 = r0.getLinkSessionId()
            com.plaid.link.result.LinkSuccessMetadata r7 = new com.plaid.link.result.LinkSuccessMetadata
            if (r3 == 0) goto L_0x009b
            int r8 = r3.length()
            if (r8 != 0) goto L_0x0099
            goto L_0x009b
        L_0x0099:
            r8 = 0
            goto L_0x009c
        L_0x009b:
            r8 = 1
        L_0x009c:
            if (r8 != 0) goto L_0x00af
            if (r1 == 0) goto L_0x00a6
            int r8 = r1.length()
            if (r8 != 0) goto L_0x00a7
        L_0x00a6:
            r4 = 1
        L_0x00a7:
            if (r4 == 0) goto L_0x00aa
            goto L_0x00af
        L_0x00aa:
            com.plaid.link.result.LinkInstitution r6 = new com.plaid.link.result.LinkInstitution
            r6.<init>(r3, r1)
        L_0x00af:
            r1 = r18
            r7.<init>(r6, r2, r0, r1)
            java.lang.String r0 = r17.getPublicToken()
            com.plaid.link.result.LinkSuccess r1 = new com.plaid.link.result.LinkSuccess
            r1.<init>(r0, r7)
            return r1
        L_0x00be:
            com.plaid.link.exception.LinkException r0 = new com.plaid.link.exception.LinkException
            java.lang.String r1 = "Was successful but returned no data: "
            r2 = r17
            java.lang.String r1 = kotlin.jvm.internal.Intrinsics.i(r1, r2)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.p4.a(com.plaid.internal.core.protos.link.workflow.primitives.SdkResult$SDKResult, java.lang.String):com.plaid.link.result.LinkSuccess");
    }

    public final n4 a(Throwable th2, String str) {
        LinkError linkError;
        boolean z10 = true;
        xd.f23628b.a(th2, true);
        if (th2 instanceof u7) {
            xd.f23628b.a(th2, true);
            String str2 = "Link has exited unexpectedly please report this to support via https://dashboard.plaid.com/support with the session id if it persists";
            if (!(str == null || str.length() == 0)) {
                z10 = false;
            }
            if (!z10) {
                str2 = str2 + 10 + str;
            }
            linkError = LinkError.Companion.fromException$link_sdk_release(new LinkException(str2));
        } else {
            linkError = LinkError.Companion.fromException$link_sdk_release(th2);
        }
        return new n4.c(new LinkExit(linkError, (LinkExitMetadata) null, 2, (DefaultConstructorMarker) null));
    }
}
