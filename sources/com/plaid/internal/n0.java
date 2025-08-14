package com.plaid.internal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.internal.q0;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/n0;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/q0;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class n0 extends fh<q0> {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f22865f = 0;

    /* renamed from: e  reason: collision with root package name */
    public kb f22866e;

    public static final class a extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n0 f22867a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(n0 n0Var) {
            super(1);
            this.f22867a = n0Var;
        }

        public Object invoke(Object obj) {
            n0 n0Var = this.f22867a;
            n0Var.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new m0(n0Var));
            return Unit.f39065a;
        }
    }

    public static final class b extends t implements Function1<Common$LocalAction, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n0 f22868a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(n0 n0Var) {
            super(1);
            this.f22868a = n0Var;
        }

        public Object invoke(Object obj) {
            n0 n0Var = this.f22868a;
            n0Var.a((Common$LocalAction) obj, (Function1<? super String, Unit>) null, (Function0<Unit>) new o0(n0Var));
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.buttonwithaccordion.ButtonWithAccordionFragment$onViewCreated$1", f = "ButtonWithAccordionFragment.kt", l = {46}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22869a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ n0 f22870b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ n0 f22871a;

            public a(n0 n0Var) {
                this.f22871a = n0Var;
            }

            public Object emit(Object obj, d dVar) {
                n0 n0Var = this.f22871a;
                int i10 = n0.f22865f;
                n0Var.a((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f22871a, n0.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(n0 n0Var, d<? super c> dVar) {
            super(2, dVar);
            this.f22870b = n0Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f22870b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f22870b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22869a;
            if (i10 == 0) {
                u.b(obj);
                n0 n0Var = this.f22870b;
                int i11 = n0.f22865f;
                b0<ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering> a10 = h.a(((q0) n0Var.b()).f23134h);
                a aVar = new a(this.f22870b);
                this.f22869a = 1;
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

    public n0() {
        super(q0.class);
    }

    public static final void b(n0 n0Var, View view) {
        Common$ButtonContent common$ButtonContent;
        q0 q0Var = (q0) n0Var.b();
        q0Var.getClass();
        Common$SDKEvent common$SDKEvent = null;
        ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering rendering = (ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering) j.b((CoroutineContext) null, new r0(q0Var, (d<? super r0>) null), 1, (Object) null);
        if (rendering == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = rendering.getSecondaryButton();
        }
        if (q0Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b bVar = (ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b) q0.b.f23143c.getValue();
            ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.Events events = q0Var.f23136j;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            q0Var.a(bVar, common$SDKEvent);
        }
    }

    public nh a(lh lhVar, xa xaVar) {
        return new q0(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_button_with_accordion_fragment, viewGroup, false);
        int i10 = R.id.header_asset;
        ImageView imageView = (ImageView) j3.b.a(inflate, i10);
        if (imageView != null) {
            i10 = R.id.plaid_button_disclaimer;
            TextView textView = (TextView) j3.b.a(inflate, i10);
            if (textView != null) {
                i10 = R.id.plaid_institution;
                PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) j3.b.a(inflate, i10);
                if (plaidInstitutionHeaderItem != null) {
                    i10 = R.id.plaid_items_layout;
                    LinearLayout linearLayout = (LinearLayout) j3.b.a(inflate, i10);
                    if (linearLayout != null) {
                        i10 = R.id.plaid_navigation;
                        PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                        if (plaidNavigationBar != null) {
                            i10 = R.id.plaid_pane_header;
                            TextView textView2 = (TextView) j3.b.a(inflate, i10);
                            if (textView2 != null) {
                                i10 = R.id.primaryButton;
                                PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) j3.b.a(inflate, i10);
                                if (plaidPrimaryButton != null) {
                                    i10 = R.id.scrollable_content;
                                    LinearLayout linearLayout2 = (LinearLayout) j3.b.a(inflate, i10);
                                    if (linearLayout2 != null) {
                                        i10 = R.id.secondaryButton;
                                        PlaidSecondaryButton plaidSecondaryButton = (PlaidSecondaryButton) j3.b.a(inflate, i10);
                                        if (plaidSecondaryButton != null) {
                                            kb kbVar = new kb((LinearLayout) inflate, imageView, textView, plaidInstitutionHeaderItem, linearLayout, plaidNavigationBar, textView2, plaidPrimaryButton, linearLayout2, plaidSecondaryButton);
                                            this.f22866e = kbVar;
                                            return kbVar.f22635a;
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
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new c(this, (d<? super c>) null), 3, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:95:0x015e, code lost:
        if (r8 == null) goto L_0x0160;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering r13) {
        /*
            r12 = this;
            boolean r0 = r13.hasInstitution()
            r1 = 0
            if (r0 == 0) goto L_0x0015
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x000c
            r0 = r1
        L_0x000c:
            com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem r0 = r0.f22638d
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedInstitution r2 = r13.getInstitution()
            com.plaid.internal.kc.a(r0, r2)
        L_0x0015:
            boolean r0 = r13.hasHeaderAsset()
            if (r0 == 0) goto L_0x0029
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x0020
            r0 = r1
        L_0x0020:
            android.widget.ImageView r0 = r0.f22636b
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance r2 = r13.getHeaderAsset()
            com.plaid.internal.p5.a((android.widget.ImageView) r0, (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance) r2)
        L_0x0029:
            boolean r0 = r13.hasButton()
            r2 = 4
            r3 = 0
            if (r0 == 0) goto L_0x006d
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x0036
            r0 = r1
        L_0x0036:
            com.plaid.internal.core.ui_components.PlaidPrimaryButton r0 = r0.f22641g
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent r4 = r13.getButton()
            if (r4 != 0) goto L_0x003f
            goto L_0x0045
        L_0x003f:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = r4.getTitle()
            if (r4 != 0) goto L_0x0047
        L_0x0045:
            r4 = r1
            goto L_0x005b
        L_0x0047:
            android.content.res.Resources r5 = r12.getResources()
            android.content.Context r6 = r12.getContext()
            if (r6 != 0) goto L_0x0053
            r6 = r1
            goto L_0x0057
        L_0x0053:
            java.lang.String r6 = r6.getPackageName()
        L_0x0057:
            java.lang.String r4 = com.plaid.internal.g9.a(r4, r5, r6, r3, r2)
        L_0x005b:
            com.plaid.internal.rf.a(r0, r4)
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x0063
            r0 = r1
        L_0x0063:
            com.plaid.internal.core.ui_components.PlaidPrimaryButton r0 = r0.f22641g
            id.s r4 = new id.s
            r4.<init>(r12)
            r0.setOnClickListener(r4)
        L_0x006d:
            boolean r0 = r13.hasSecondaryButton()
            if (r0 == 0) goto L_0x00af
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x0078
            r0 = r1
        L_0x0078:
            com.plaid.internal.core.ui_components.PlaidSecondaryButton r0 = r0.f22642h
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent r4 = r13.getSecondaryButton()
            if (r4 != 0) goto L_0x0081
            goto L_0x0087
        L_0x0081:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = r4.getTitle()
            if (r4 != 0) goto L_0x0089
        L_0x0087:
            r4 = r1
            goto L_0x009d
        L_0x0089:
            android.content.res.Resources r5 = r12.getResources()
            android.content.Context r6 = r12.getContext()
            if (r6 != 0) goto L_0x0095
            r6 = r1
            goto L_0x0099
        L_0x0095:
            java.lang.String r6 = r6.getPackageName()
        L_0x0099:
            java.lang.String r4 = com.plaid.internal.g9.a(r4, r5, r6, r3, r2)
        L_0x009d:
            com.plaid.internal.rf.a(r0, r4)
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x00a5
            r0 = r1
        L_0x00a5:
            com.plaid.internal.core.ui_components.PlaidSecondaryButton r0 = r0.f22642h
            id.t r4 = new id.t
            r4.<init>(r12)
            r0.setOnClickListener(r4)
        L_0x00af:
            boolean r0 = r13.hasButtonDisclaimer()
            if (r0 == 0) goto L_0x00c9
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x00ba
            r0 = r1
        L_0x00ba:
            android.widget.TextView r0 = r0.f22637c
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$HyperlinkContent r4 = r13.getButtonDisclaimer()
            com.plaid.internal.n0$a r5 = new com.plaid.internal.n0$a
            r5.<init>(r12)
            com.plaid.internal.qf.a((android.widget.TextView) r0, (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$HyperlinkContent) r4, (kotlin.jvm.functions.Function1<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction, kotlin.Unit>) r5)
            goto L_0x00e2
        L_0x00c9:
            boolean r0 = r13.hasButtonDisclaimerText()
            if (r0 == 0) goto L_0x00e2
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x00d4
            r0 = r1
        L_0x00d4:
            android.widget.TextView r0 = r0.f22637c
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString r4 = r13.getButtonDisclaimerText()
            com.plaid.internal.n0$b r5 = new com.plaid.internal.n0$b
            r5.<init>(r12)
            com.plaid.internal.qf.a((android.widget.TextView) r0, (com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString) r4, (kotlin.jvm.functions.Function1<? super com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction, kotlin.Unit>) r5)
        L_0x00e2:
            boolean r0 = r13.hasHeader()
            if (r0 == 0) goto L_0x010e
            com.plaid.internal.kb r0 = r12.f22866e
            if (r0 != 0) goto L_0x00ed
            r0 = r1
        L_0x00ed:
            android.widget.TextView r0 = r0.f22640f
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = r13.getHeader()
            if (r4 != 0) goto L_0x00f7
            r4 = r1
            goto L_0x010b
        L_0x00f7:
            android.content.res.Resources r5 = r12.getResources()
            android.content.Context r6 = r12.getContext()
            if (r6 != 0) goto L_0x0103
            r6 = r1
            goto L_0x0107
        L_0x0103:
            java.lang.String r6 = r6.getPackageName()
        L_0x0107:
            java.lang.String r4 = com.plaid.internal.g9.a(r4, r5, r6, r3, r2)
        L_0x010b:
            com.plaid.internal.rf.a(r0, r4)
        L_0x010e:
            java.util.List r13 = r13.getItemsList()
            java.util.Iterator r13 = r13.iterator()
            r0 = 0
        L_0x0117:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L_0x01ba
            java.lang.Object r4 = r13.next()
            int r5 = r0 + 1
            if (r0 >= 0) goto L_0x0128
            kotlin.collections.r.t()
        L_0x0128:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering$AccordionItem r4 = (com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass.ButtonWithAccordionPane.Rendering.AccordionItem) r4
            com.plaid.internal.kb r6 = r12.f22866e
            if (r6 != 0) goto L_0x012f
            r6 = r1
        L_0x012f:
            android.widget.LinearLayout r6 = r6.f22639e
            com.plaid.internal.nc r7 = new com.plaid.internal.nc
            com.plaid.internal.kb r8 = r12.f22866e
            if (r8 != 0) goto L_0x0138
            r8 = r1
        L_0x0138:
            android.widget.LinearLayout r8 = r8.f22635a
            android.content.Context r8 = r8.getContext()
            r7.<init>(r8, r1, r3)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r8 = r4.getLabel()
            java.lang.String r9 = ""
            if (r8 != 0) goto L_0x014a
            goto L_0x0160
        L_0x014a:
            android.content.res.Resources r10 = r7.getResources()
            android.content.Context r11 = r7.getContext()
            if (r11 != 0) goto L_0x0156
            r11 = r1
            goto L_0x015a
        L_0x0156:
            java.lang.String r11 = r11.getPackageName()
        L_0x015a:
            java.lang.String r8 = com.plaid.internal.g9.a(r8, r10, r11, r3, r2)
            if (r8 != 0) goto L_0x0161
        L_0x0160:
            r8 = r9
        L_0x0161:
            r7.setTitle(r8)
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAssetAppearance r8 = r4.getIcon()
            if (r8 != 0) goto L_0x016b
            goto L_0x0192
        L_0x016b:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$RenderedAsset r8 = r8.getDarkAppearance()
            if (r8 != 0) goto L_0x0172
            goto L_0x0192
        L_0x0172:
            com.google.protobuf.ByteString r8 = r8.getBytes()
            if (r8 != 0) goto L_0x0179
            goto L_0x0192
        L_0x0179:
            byte[] r10 = r8.toByteArray()
            byte[] r8 = r8.toByteArray()
            int r8 = r8.length
            android.graphics.Bitmap r8 = android.graphics.BitmapFactory.decodeByteArray(r10, r3, r8)
            android.graphics.drawable.BitmapDrawable r10 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r11 = r7.getResources()
            r10.<init>(r11, r8)
            r7.setIcon(r10)
        L_0x0192:
            com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString r4 = r4.getDetail()
            if (r4 != 0) goto L_0x0199
            goto L_0x01b1
        L_0x0199:
            android.content.res.Resources r8 = r7.getResources()
            android.content.Context r10 = r7.getContext()
            if (r10 != 0) goto L_0x01a5
            r10 = r1
            goto L_0x01a9
        L_0x01a5:
            java.lang.String r10 = r10.getPackageName()
        L_0x01a9:
            java.lang.String r4 = com.plaid.internal.g9.a(r4, r8, r10, r3, r2)
            if (r4 != 0) goto L_0x01b0
            goto L_0x01b1
        L_0x01b0:
            r9 = r4
        L_0x01b1:
            r7.setInfo(r9)
            r6.addView(r7, r0)
            r0 = r5
            goto L_0x0117
        L_0x01ba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.n0.a(com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane$Rendering):void");
    }

    public static final void a(n0 n0Var, View view) {
        Common$ButtonContent common$ButtonContent;
        q0 q0Var = (q0) n0Var.b();
        q0Var.getClass();
        Common$SDKEvent common$SDKEvent = null;
        ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering rendering = (ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering) j.b((CoroutineContext) null, new r0(q0Var, (d<? super r0>) null), 1, (Object) null);
        if (rendering == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = rendering.getButton();
        }
        if (q0Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b bVar = (ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b) q0.b.f23142b.getValue();
            ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering.Events events = q0Var.f23136j;
            if (events != null) {
                common$SDKEvent = events.getOnButtonTap();
            }
            q0Var.a(bVar, common$SDKEvent);
        }
    }
}
