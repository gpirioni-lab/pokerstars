package com.plaid.internal;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.ui_components.PlaidInput;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidTertiaryButton;
import com.plaid.internal.h4;
import com.plaid.link.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.y1;
import on.b0;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/f4;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/h4;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class f4 extends fh<h4> {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f22129f = 0;

    /* renamed from: e  reason: collision with root package name */
    public cc f22130e;

    public static final class a extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ f4 f22131a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(f4 f4Var) {
            super(1);
            this.f22131a = f4Var;
        }

        public Object invoke(Object obj) {
            f4 f4Var = this.f22131a;
            f4Var.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new e4(f4Var));
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.credentials.CredentialsFragment$onViewCreated$1", f = "CredentialsFragment.kt", l = {53}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22132a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ f4 f22133b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ f4 f22134a;

            public a(f4 f4Var) {
                this.f22134a = f4Var;
            }

            public Object emit(Object obj, d dVar) {
                f4 f4Var = this.f22134a;
                int i10 = f4.f22129f;
                f4Var.a((CredentialsPaneOuterClass$CredentialsPane.Rendering) obj);
                Unit unit = Unit.f39065a;
                Object unused = d.f();
                return unit;
            }

            public final boolean equals(Object obj) {
                if (!(obj instanceof g) || !(obj instanceof m)) {
                    return false;
                }
                return Intrinsics.a(getFunctionDelegate(), ((m) obj).getFunctionDelegate());
            }

            @NotNull
            public final sk.g<?> getFunctionDelegate() {
                return new kotlin.jvm.internal.a(2, this.f22134a, f4.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/CredentialsPaneOuterClass$CredentialsPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(f4 f4Var, d<? super b> dVar) {
            super(2, dVar);
            this.f22133b = f4Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f22133b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f22133b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22132a;
            if (i10 == 0) {
                u.b(obj);
                f4 f4Var = this.f22133b;
                int i11 = f4.f22129f;
                b0<CredentialsPaneOuterClass$CredentialsPane.Rendering> a10 = h.a(((h4) f4Var.b()).f22229k);
                a aVar = new a(this.f22133b);
                this.f22132a = 1;
                if (a10.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                u.b(obj);
            }
            throw new i();
        }
    }

    public f4() {
        super(h4.class);
    }

    public static final void b(f4 f4Var, View view) {
        f4Var.d();
    }

    public nh a(lh lhVar, xa xaVar) {
        return new h4(lhVar, xaVar);
    }

    public final void c() {
        cc ccVar = this.f22130e;
        if (ccVar == null) {
            ccVar = null;
        }
        ccVar.f21628j.setOnClickListener(new id.l(this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x024c  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x00e0 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x01a7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r22 = this;
            r0 = r22
            r1 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            com.plaid.internal.cc r3 = r0.f22130e
            r4 = 0
            if (r3 != 0) goto L_0x000b
            r3 = r4
        L_0x000b:
            com.plaid.internal.core.ui_components.PlaidInput r3 = r3.f21623e
            kotlin.Pair r3 = com.plaid.internal.jc.a(r3)
            r5 = 0
            r2[r5] = r3
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x0019
            r3 = r4
        L_0x0019:
            com.plaid.internal.core.ui_components.PlaidInput r3 = r3.f21625g
            kotlin.Pair r3 = com.plaid.internal.jc.a(r3)
            r6 = 1
            r2[r6] = r3
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x0027
            r3 = r4
        L_0x0027:
            com.plaid.internal.core.ui_components.PlaidInput r3 = r3.f21624f
            kotlin.Pair r3 = com.plaid.internal.jc.a(r3)
            r7 = 2
            r2[r7] = r3
            java.util.List r2 = kotlin.collections.r.o(r2)
            java.util.Map r3 = kotlin.collections.n0.t(r2)
            com.plaid.internal.core.ui_components.PlaidInput[] r1 = new com.plaid.internal.core.ui_components.PlaidInput[r1]
            com.plaid.internal.cc r8 = r0.f22130e
            if (r8 != 0) goto L_0x003f
            r8 = r4
        L_0x003f:
            com.plaid.internal.core.ui_components.PlaidInput r8 = r8.f21623e
            r1[r5] = r8
            com.plaid.internal.cc r8 = r0.f22130e
            if (r8 != 0) goto L_0x0048
            r8 = r4
        L_0x0048:
            com.plaid.internal.core.ui_components.PlaidInput r8 = r8.f21625g
            r1[r6] = r8
            com.plaid.internal.cc r8 = r0.f22130e
            if (r8 != 0) goto L_0x0051
            r8 = r4
        L_0x0051:
            com.plaid.internal.core.ui_components.PlaidInput r8 = r8.f21624f
            r1[r7] = r8
            java.util.List r1 = kotlin.collections.r.m(r1)
            java.util.Iterator r7 = r1.iterator()
            r8 = 1
        L_0x005e:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x0087
            java.lang.Object r9 = r7.next()
            com.plaid.internal.core.ui_components.PlaidInput r9 = (com.plaid.internal.core.ui_components.PlaidInput) r9
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r10 = com.plaid.internal.jc.a((com.plaid.internal.core.ui_components.PlaidInput) r9, (java.util.Map<java.lang.String, java.lang.String>) r3)
            if (r10 != 0) goto L_0x0071
            goto L_0x005e
        L_0x0071:
            android.content.res.Resources r8 = r22.getResources()
            android.content.Context r11 = r22.requireContext()
            java.lang.String r11 = r11.getPackageName()
            r12 = 4
            java.lang.String r8 = com.plaid.internal.g9.a(r10, r8, r11, r5, r12)
            r9.setError(r8)
            r8 = 0
            goto L_0x005e
        L_0x0087:
            if (r8 == 0) goto L_0x0257
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x008e
            r3 = r4
        L_0x008e:
            android.widget.TextView r3 = r3.f21622d
            r7 = 8
            r3.setVisibility(r7)
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x009a
            r3 = r4
        L_0x009a:
            com.plaid.internal.core.ui_components.PlaidInput r3 = r3.f21623e
            r3.setLoading(r6)
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x00a4
            r3 = r4
        L_0x00a4:
            com.plaid.internal.core.ui_components.PlaidInput r3 = r3.f21625g
            r3.setLoading(r6)
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x00ae
            r3 = r4
        L_0x00ae:
            com.plaid.internal.core.ui_components.PlaidInput r3 = r3.f21624f
            r3.setLoading(r6)
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x00b8
            r3 = r4
        L_0x00b8:
            com.plaid.internal.core.ui_components.PlaidPrimaryButton r3 = r3.f21628j
            r3.setVisibility(r7)
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x00c2
            r3 = r4
        L_0x00c2:
            com.plaid.internal.core.ui_components.PlaidTertiaryButton r3 = r3.f21630l
            r3.setVisibility(r7)
            com.plaid.internal.cc r3 = r0.f22130e
            if (r3 != 0) goto L_0x00cc
            r3 = r4
        L_0x00cc:
            android.widget.TextView r3 = r3.f21621c
            r3.setVisibility(r7)
            com.plaid.internal.nh r3 = r22.b()
            com.plaid.internal.h4 r3 = (com.plaid.internal.h4) r3
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x00e0:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L_0x011b
            java.lang.Object r9 = r1.next()
            com.plaid.internal.core.ui_components.PlaidInput r9 = (com.plaid.internal.core.ui_components.PlaidInput) r9
            if (r9 == 0) goto L_0x0113
            int r10 = r9.getVisibility()
            if (r10 != r7) goto L_0x00f5
            goto L_0x0113
        L_0x00f5:
            int r10 = com.plaid.link.R.id.plaid_input_encryption
            java.lang.Object r10 = r9.getTag(r10)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata r10 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata) r10
            if (r10 != 0) goto L_0x0100
            r10 = r4
        L_0x0100:
            if (r10 != 0) goto L_0x0103
            goto L_0x0113
        L_0x0103:
            kotlin.Pair r11 = new kotlin.Pair
            int r12 = com.plaid.link.R.id.plaid_input_id
            java.lang.Object r9 = r9.getTag(r12)
            java.lang.String r9 = r9.toString()
            r11.<init>(r9, r10)
            goto L_0x0114
        L_0x0113:
            r11 = r4
        L_0x0114:
            if (r11 != 0) goto L_0x0117
            goto L_0x00e0
        L_0x0117:
            r8.add(r11)
            goto L_0x00e0
        L_0x011b:
            r3.getClass()
            com.plaid.internal.t5 r1 = r3.f22230l
            if (r1 == 0) goto L_0x0123
            goto L_0x0124
        L_0x0123:
            r1 = r4
        L_0x0124:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Rendering$Encryption r7 = r3.f22228j
            r1.getClass()
            if (r7 != 0) goto L_0x012c
            goto L_0x0134
        L_0x012c:
            boolean r9 = r7.hasMetadata()
            if (r9 != r6) goto L_0x0134
            r9 = 1
            goto L_0x0135
        L_0x0134:
            r9 = 0
        L_0x0135:
            if (r9 == 0) goto L_0x0190
            if (r7 != 0) goto L_0x013b
            r9 = r4
            goto L_0x013f
        L_0x013b:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata r9 = r7.getMetadata()
        L_0x013f:
            if (r7 != 0) goto L_0x0143
            r10 = r4
            goto L_0x0147
        L_0x0143:
            java.lang.String r10 = r7.getResponseTemplate()
        L_0x0147:
            int r10 = r10.length()
            if (r10 <= 0) goto L_0x014f
            r10 = 1
            goto L_0x0150
        L_0x014f:
            r10 = 0
        L_0x0150:
            if (r10 == 0) goto L_0x0190
            if (r7 != 0) goto L_0x0156
            r10 = r4
            goto L_0x015b
        L_0x0156:
            java.lang.String r7 = r7.getResponseTemplate()
            r10 = r7
        L_0x015b:
            java.lang.Object r5 = r2.get(r5)
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r5 = r5.d()
            r12 = r5
            java.lang.String r12 = (java.lang.String) r12
            r13 = 0
            r14 = 4
            r15 = 0
            java.lang.String r11 = "$1"
            java.lang.String r16 = kotlin.text.r.L(r10, r11, r12, r13, r14, r15)
            java.lang.Object r5 = r2.get(r6)
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r5 = r5.d()
            r18 = r5
            java.lang.String r18 = (java.lang.String) r18
            r19 = 0
            r20 = 4
            r21 = 0
            java.lang.String r17 = "$2"
            java.lang.String r5 = kotlin.text.r.L(r16, r17, r18, r19, r20, r21)
            java.lang.String r1 = r1.a(r5, r9)
            goto L_0x0191
        L_0x0190:
            r1 = r4
        L_0x0191:
            if (r1 == 0) goto L_0x01a7
            com.plaid.internal.h4$b r2 = com.plaid.internal.h4.b.f22235a
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$b r2 = com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$a r5 = com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ButtonTapAction.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$a r1 = r5.a((java.lang.String) r1)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$b r1 = r2.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ButtonTapAction.a) r1)
            goto L_0x0247
        L_0x01a7:
            com.plaid.internal.t5 r1 = r3.f22230l
            if (r1 == 0) goto L_0x01ac
            goto L_0x01ad
        L_0x01ac:
            r1 = r4
        L_0x01ad:
            r1.getClass()
            boolean r5 = r8.isEmpty()
            r6 = 10
            if (r5 == 0) goto L_0x01b9
            goto L_0x01fa
        L_0x01b9:
            java.util.Map r5 = kotlin.collections.n0.t(r8)
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = kotlin.collections.s.u(r2, r6)
            r7.<init>(r8)
            java.util.Iterator r2 = r2.iterator()
        L_0x01ca:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L_0x01f9
            java.lang.Object r8 = r2.next()
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r9 = r8.a()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.b()
            java.lang.String r8 = (java.lang.String) r8
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.Object r11 = r5.get(r9)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata r11 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEncryptionMetadata) r11
            java.lang.String r8 = r1.a(r8, r11)
            java.lang.String r8 = java.lang.String.valueOf(r8)
            r10.<init>(r9, r8)
            r7.add(r10)
            goto L_0x01ca
        L_0x01f9:
            r2 = r7
        L_0x01fa:
            com.plaid.internal.h4$b r1 = com.plaid.internal.h4.b.f22235a
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$b r1 = com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane.Actions.newBuilder()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$a r5 = com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ButtonTapAction.newBuilder()
            java.util.ArrayList r7 = new java.util.ArrayList
            int r6 = kotlin.collections.s.u(r2, r6)
            r7.<init>(r6)
            java.util.Iterator r2 = r2.iterator()
        L_0x0211:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L_0x023f
            java.lang.Object r6 = r2.next()
            kotlin.Pair r6 = (kotlin.Pair) r6
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$Response$a r8 = com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ButtonTapAction.Response.newBuilder()
            java.lang.Object r9 = r6.c()
            java.lang.String r9 = (java.lang.String) r9
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$Response$a r8 = r8.a(r9)
            java.lang.Object r6 = r6.d()
            java.lang.String r6 = (java.lang.String) r6
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$Response$a r6 = r8.b(r6)
            com.google.protobuf.GeneratedMessageLite r6 = r6.build()
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$Response r6 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ButtonTapAction.Response) r6
            r7.add(r6)
            goto L_0x0211
        L_0x023f:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$ButtonTapAction$a r2 = r5.a((java.lang.Iterable<? extends com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ButtonTapAction.Response>) r7)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Actions$b r1 = r1.a((com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass.CredentialsPane.Actions.ButtonTapAction.a) r2)
        L_0x0247:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.CredentialsPaneOuterClass$CredentialsPane$Rendering$Events r2 = r3.f22227i
            if (r2 != 0) goto L_0x024c
            goto L_0x0250
        L_0x024c:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent r4 = r2.getOnButtonTap()
        L_0x0250:
            java.util.List r2 = kotlin.collections.r.n(r4)
            r3.a(r1, r2)
        L_0x0257:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.f4.d():void");
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_credentials_fragment, viewGroup, false);
        int i10 = R.id.content;
        TextView textView = (TextView) j3.b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.footer;
            TextView textView2 = (TextView) j3.b.a(inflate, i10);
            if (textView2 != null) {
                i10 = R.id.header;
                TextView textView3 = (TextView) j3.b.a(inflate, i10);
                if (textView3 != null) {
                    i10 = R.id.inputOne;
                    PlaidInput plaidInput = (PlaidInput) j3.b.a(inflate, i10);
                    if (plaidInput != null) {
                        i10 = R.id.inputThree;
                        PlaidInput plaidInput2 = (PlaidInput) j3.b.a(inflate, i10);
                        if (plaidInput2 != null) {
                            i10 = R.id.inputTwo;
                            PlaidInput plaidInput3 = (PlaidInput) j3.b.a(inflate, i10);
                            if (plaidInput3 != null) {
                                i10 = R.id.plaidInputsLayout;
                                LinearLayout linearLayout = (LinearLayout) j3.b.a(inflate, i10);
                                if (linearLayout != null) {
                                    i10 = R.id.plaid_institution;
                                    PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) j3.b.a(inflate, i10);
                                    if (plaidInstitutionHeaderItem != null) {
                                        i10 = R.id.plaid_navigation;
                                        PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                                        if (plaidNavigationBar != null) {
                                            i10 = R.id.primaryButton;
                                            PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) j3.b.a(inflate, i10);
                                            if (plaidPrimaryButton != null) {
                                                LinearLayout linearLayout2 = (LinearLayout) inflate;
                                                i10 = R.id.secondaryButton;
                                                PlaidTertiaryButton plaidTertiaryButton = (PlaidTertiaryButton) j3.b.a(inflate, i10);
                                                if (plaidTertiaryButton != null) {
                                                    cc ccVar = new cc(linearLayout2, textView, textView2, textView3, plaidInput, plaidInput2, plaidInput3, linearLayout, plaidInstitutionHeaderItem, plaidNavigationBar, plaidPrimaryButton, linearLayout2, plaidTertiaryButton);
                                                    this.f22130e = ccVar;
                                                    return ccVar.f21629k;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        c();
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new b(this, (d<? super b>) null), 3, (Object) null);
    }

    public final void a(CredentialsPaneOuterClass$CredentialsPane.Rendering rendering) {
        String str;
        String str2;
        Common$LocalizedString title;
        String str3;
        Common$LocalizedString title2;
        String str4;
        cc ccVar = null;
        if (rendering.hasInstitution()) {
            cc ccVar2 = this.f22130e;
            if (ccVar2 == null) {
                ccVar2 = null;
            }
            kc.a(ccVar2.f21627i, rendering.getInstitution());
        }
        if (rendering.hasHeader()) {
            cc ccVar3 = this.f22130e;
            if (ccVar3 == null) {
                ccVar3 = null;
            }
            TextView textView = ccVar3.f21622d;
            Common$LocalizedString header = rendering.getHeader();
            if (header == null) {
                str4 = null;
            } else {
                Resources resources = getResources();
                Context context = getContext();
                str4 = g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4);
            }
            rf.a(textView, str4);
        }
        if (rendering.hasContent()) {
            cc ccVar4 = this.f22130e;
            if (ccVar4 == null) {
                ccVar4 = null;
            }
            qf.a(ccVar4.f21620b, rendering.getContent(), (Function1<? super Common$LocalAction, Unit>) new a(this));
        }
        if (rendering.hasInputOne()) {
            cc ccVar5 = this.f22130e;
            if (ccVar5 == null) {
                ccVar5 = null;
            }
            jc.a(ccVar5.f21623e, rendering.getInputOne());
        }
        if (rendering.hasInputTwo()) {
            cc ccVar6 = this.f22130e;
            if (ccVar6 == null) {
                ccVar6 = null;
            }
            jc.a(ccVar6.f21625g, rendering.getInputTwo());
        }
        if (rendering.hasInputThree()) {
            cc ccVar7 = this.f22130e;
            if (ccVar7 == null) {
                ccVar7 = null;
            }
            jc.a(ccVar7.f21624f, rendering.getInputThree());
        }
        if (rendering.hasButton()) {
            cc ccVar8 = this.f22130e;
            if (ccVar8 == null) {
                ccVar8 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = ccVar8.f21628j;
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title2 = button.getTitle()) == null) {
                str3 = null;
            } else {
                Resources resources2 = getResources();
                Context context2 = getContext();
                str3 = g9.a(title2, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str3);
        }
        if (rendering.hasSecondaryButton()) {
            cc ccVar9 = this.f22130e;
            if (ccVar9 == null) {
                ccVar9 = null;
            }
            PlaidTertiaryButton plaidTertiaryButton = ccVar9.f21630l;
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (secondaryButton == null || (title = secondaryButton.getTitle()) == null) {
                str2 = null;
            } else {
                Resources resources3 = getResources();
                Context context3 = getContext();
                str2 = g9.a(title, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
            }
            rf.a(plaidTertiaryButton, str2);
            cc ccVar10 = this.f22130e;
            if (ccVar10 == null) {
                ccVar10 = null;
            }
            ccVar10.f21630l.setOnClickListener(new id.m(this));
        }
        if (rendering.hasFooter()) {
            cc ccVar11 = this.f22130e;
            if (ccVar11 == null) {
                ccVar11 = null;
            }
            TextView textView2 = ccVar11.f21621c;
            Common$LocalizedString footer = rendering.getFooter();
            if (footer == null) {
                str = null;
            } else {
                Resources resources4 = getResources();
                Context context4 = getContext();
                str = g9.a(footer, resources4, context4 == null ? null : context4.getPackageName(), 0, 4);
            }
            rf.a(textView2, str);
        }
        cc ccVar12 = this.f22130e;
        if (ccVar12 != null) {
            ccVar = ccVar12;
        }
        LinearLayout linearLayout = ccVar.f21626h;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(3, 0);
        layoutTransition.setStartDelay(1, 800);
        layoutTransition.setDuration(1, 800);
        linearLayout.setLayoutTransition(layoutTransition);
    }

    public static final void a(f4 f4Var, View view) {
        h4 h4Var = (h4) f4Var.b();
        Pane$PaneRendering pane$PaneRendering = h4Var.f22226h;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        CredentialsPaneOuterClass$CredentialsPane.Rendering credentials = pane$PaneRendering.getCredentials();
        if (h4Var.a(credentials == null ? null : credentials.getSecondaryButton(), (Function1<? super Common$LocalAction, Boolean>) null)) {
            CredentialsPaneOuterClass$CredentialsPane.Actions.b bVar = h4.b.f22237c;
            CredentialsPaneOuterClass$CredentialsPane.Rendering.Events events = h4Var.f22227i;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            h4Var.a(bVar, r.n(common$SDKEvent));
        }
    }
}
