package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.OrderedListPaneOuterClass$OrderedListPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.link.R;
import id.k0;
import j3.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import ln.m0;
import ln.o0;
import ln.y1;
import on.b0;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.i;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/x9;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/z9;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class x9 extends fh<z9> {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f23610f = 0;

    /* renamed from: e  reason: collision with root package name */
    public id f23611e;

    @f(c = "com.plaid.internal.workflow.panes.orderedlist.OrderedListFragment$onViewCreated$1", f = "OrderedListFragment.kt", l = {42}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23612a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ x9 f23613b;

        /* renamed from: com.plaid.internal.x9$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0340a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ x9 f23614a;

            public C0340a(x9 x9Var) {
                this.f23614a = x9Var;
            }

            public Object emit(Object obj, d dVar) {
                x9 x9Var = this.f23614a;
                int i10 = x9.f23610f;
                x9Var.a((OrderedListPaneOuterClass$OrderedListPane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f23614a, x9.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/OrderedListPaneOuterClass$OrderedListPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(x9 x9Var, d<? super a> dVar) {
            super(2, dVar);
            this.f23613b = x9Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23613b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23613b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23612a;
            if (i10 == 0) {
                u.b(obj);
                x9 x9Var = this.f23613b;
                int i11 = x9.f23610f;
                b0<OrderedListPaneOuterClass$OrderedListPane.Rendering> a10 = h.a(((z9) x9Var.b()).f23680h);
                C0340a aVar = new C0340a(this.f23613b);
                this.f23612a = 1;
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

    public x9() {
        super(z9.class);
    }

    public nh a(lh lhVar, xa xaVar) {
        return new z9(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_ordered_list_fragment, viewGroup, false);
        int i10 = R.id.header;
        TextView textView = (TextView) b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.ordered_list_content;
            LinearLayout linearLayout = (LinearLayout) b.a(inflate, i10);
            if (linearLayout != null) {
                i10 = R.id.ordered_list_disclaimer;
                TextView textView2 = (TextView) b.a(inflate, i10);
                if (textView2 != null) {
                    i10 = R.id.ordered_list_items;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(inflate, i10);
                    if (linearLayout2 != null) {
                        i10 = R.id.plaid_institution;
                        PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) b.a(inflate, i10);
                        if (plaidInstitutionHeaderItem != null) {
                            i10 = R.id.plaid_navigation;
                            PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) b.a(inflate, i10);
                            if (plaidNavigationBar != null) {
                                i10 = R.id.primaryButton;
                                PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) b.a(inflate, i10);
                                if (plaidPrimaryButton != null) {
                                    i10 = R.id.rendered_asset;
                                    ImageView imageView = (ImageView) b.a(inflate, i10);
                                    if (imageView != null) {
                                        i10 = R.id.scrollable_content;
                                        LinearLayout linearLayout3 = (LinearLayout) b.a(inflate, i10);
                                        if (linearLayout3 != null) {
                                            LinearLayout linearLayout4 = (LinearLayout) inflate;
                                            this.f23611e = new id(linearLayout4, textView, linearLayout, textView2, linearLayout2, plaidInstitutionHeaderItem, plaidNavigationBar, plaidPrimaryButton, imageView, linearLayout3);
                                            return linearLayout4;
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
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new a(this, (d<? super a>) null), 3, (Object) null);
    }

    public final void a(OrderedListPaneOuterClass$OrderedListPane.Rendering rendering) {
        String str;
        Common$LocalizedString title;
        String str2;
        String str3;
        String str4;
        String str5;
        id idVar = null;
        if (rendering.hasInstitution()) {
            id idVar2 = this.f23611e;
            if (idVar2 == null) {
                idVar2 = null;
            }
            kc.a(idVar2.f22384e, rendering.getInstitution());
        }
        if (rendering.hasHeaderAsset()) {
            id idVar3 = this.f23611e;
            if (idVar3 == null) {
                idVar3 = null;
            }
            p5.a(idVar3.f22386g, rendering.getHeaderAsset());
        }
        if (rendering.hasHeader()) {
            id idVar4 = this.f23611e;
            if (idVar4 == null) {
                idVar4 = null;
            }
            TextView textView = idVar4.f22381b;
            Common$LocalizedString header = rendering.getHeader();
            if (header == null) {
                str5 = null;
            } else {
                Resources resources = getResources();
                Context context = getContext();
                str5 = g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4);
            }
            rf.a(textView, str5);
        }
        int i10 = 0;
        for (T next : rendering.getItemsList()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            OrderedListPaneOuterClass$OrderedListPane.Rendering.ListItem listItem = (OrderedListPaneOuterClass$OrderedListPane.Rendering.ListItem) next;
            id idVar5 = this.f23611e;
            if (idVar5 == null) {
                idVar5 = null;
            }
            LinearLayout linearLayout = idVar5.f22383d;
            LayoutInflater layoutInflater = getLayoutInflater();
            id idVar6 = this.f23611e;
            if (idVar6 == null) {
                idVar6 = null;
            }
            jd a10 = jd.a(layoutInflater, idVar6.f22387h, false);
            TextView textView2 = a10.f22596d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i11);
            sb2.append('.');
            textView2.setText(sb2.toString());
            if (listItem.hasLabel()) {
                TextView textView3 = a10.f22595c;
                Common$LocalizedString label = listItem.getLabel();
                if (label == null) {
                    str4 = null;
                } else {
                    Resources resources2 = getResources();
                    Context context2 = getContext();
                    str4 = g9.a(label, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
                }
                rf.a(textView3, str4);
            }
            if (listItem.hasDetail()) {
                TextView textView4 = a10.f22594b;
                Common$LocalizedString detail = listItem.getDetail();
                if (detail == null) {
                    str3 = null;
                } else {
                    Resources resources3 = getResources();
                    Context context3 = getContext();
                    str3 = g9.a(detail, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
                }
                rf.a(textView4, str3);
            }
            linearLayout.addView(a10.f22593a, i10);
            i10 = i11;
        }
        if (rendering.hasDisclaimer()) {
            id idVar7 = this.f23611e;
            if (idVar7 == null) {
                idVar7 = null;
            }
            TextView textView5 = idVar7.f22382c;
            Common$LocalizedString disclaimer = rendering.getDisclaimer();
            if (disclaimer == null) {
                str2 = null;
            } else {
                Resources resources4 = getResources();
                Context context4 = getContext();
                str2 = g9.a(disclaimer, resources4, context4 == null ? null : context4.getPackageName(), 0, 4);
            }
            rf.a(textView5, str2);
        }
        if (rendering.hasButton()) {
            id idVar8 = this.f23611e;
            if (idVar8 == null) {
                idVar8 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = idVar8.f22385f;
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title = button.getTitle()) == null) {
                str = null;
            } else {
                Resources resources5 = getResources();
                Context context5 = getContext();
                str = g9.a(title, resources5, context5 == null ? null : context5.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str);
            id idVar9 = this.f23611e;
            if (idVar9 != null) {
                idVar = idVar9;
            }
            idVar.f22385f.setOnClickListener(new k0(this));
        }
    }

    public static final void a(x9 x9Var, View view) {
        z9 z9Var = (z9) x9Var.b();
        Pane$PaneRendering pane$PaneRendering = z9Var.f23683k;
        Common$SDKEvent common$SDKEvent = null;
        if (pane$PaneRendering == null) {
            pane$PaneRendering = null;
        }
        OrderedListPaneOuterClass$OrderedListPane.Rendering orderedList = pane$PaneRendering.getOrderedList();
        if (z9Var.a(orderedList == null ? null : orderedList.getButton(), (Function1<? super Common$LocalAction, Boolean>) null)) {
            OrderedListPaneOuterClass$OrderedListPane.Actions.b bVar = (OrderedListPaneOuterClass$OrderedListPane.Actions.b) z9Var.f23681i.getValue();
            OrderedListPaneOuterClass$OrderedListPane.Rendering.Events events = z9Var.f23684l;
            if (events != null) {
                common$SDKEvent = events.getOnButtonTap();
            }
            z9Var.a(bVar, common$SDKEvent);
        }
    }
}
