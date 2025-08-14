package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$GridSelectionImageItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.GridSelectionPaneOuterClass$GridSelectionPane;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.f5;
import com.plaid.link.R;
import j3.b;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/c5;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/f5;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class c5 extends fh<f5> {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f21587g = 0;

    /* renamed from: e  reason: collision with root package name */
    public hc f21588e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final e5 f21589f = new e5();

    @f(c = "com.plaid.internal.workflow.panes.gridselection.GridSelectionFragment$onViewCreated$1", f = "GridSelectionFragment.kt", l = {48}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f21590a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ c5 f21591b;

        /* renamed from: com.plaid.internal.c5$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0303a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ c5 f21592a;

            public C0303a(c5 c5Var) {
                this.f21592a = c5Var;
            }

            public Object emit(Object obj, d dVar) {
                c5 c5Var = this.f21592a;
                int i10 = c5.f21587g;
                c5Var.a((GridSelectionPaneOuterClass$GridSelectionPane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f21592a, c5.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/GridSelectionPaneOuterClass$GridSelectionPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(c5 c5Var, d<? super a> dVar) {
            super(2, dVar);
            this.f21591b = c5Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f21591b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f21591b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f21590a;
            if (i10 == 0) {
                u.b(obj);
                c5 c5Var = this.f21591b;
                int i11 = c5.f21587g;
                b0<GridSelectionPaneOuterClass$GridSelectionPane.Rendering> a10 = h.a(((f5) c5Var.b()).f22135h);
                C0303a aVar = new C0303a(this.f21591b);
                this.f21590a = 1;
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

    public c5() {
        super(f5.class);
    }

    public nh a(lh lhVar, xa xaVar) {
        return new f5(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_grid_selection_fragment, viewGroup, false);
        int i10 = R.id.plaidGrid;
        RecyclerView recyclerView = (RecyclerView) b.a(inflate, i10);
        if (recyclerView != null) {
            i10 = R.id.plaidHeader;
            TextView textView = (TextView) b.a(inflate, i10);
            if (textView != null) {
                i10 = R.id.plaid_institution;
                PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) b.a(inflate, i10);
                if (plaidInstitutionHeaderItem != null) {
                    i10 = R.id.plaid_navigation;
                    PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) b.a(inflate, i10);
                    if (plaidNavigationBar != null) {
                        i10 = R.id.plaidPrompt;
                        TextView textView2 = (TextView) b.a(inflate, i10);
                        if (textView2 != null) {
                            i10 = R.id.plaidScrollableLayout;
                            LinearLayout linearLayout = (LinearLayout) b.a(inflate, i10);
                            if (linearLayout != null) {
                                i10 = R.id.primaryButton;
                                PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) b.a(inflate, i10);
                                if (plaidPrimaryButton != null) {
                                    LinearLayout linearLayout2 = (LinearLayout) inflate;
                                    hc hcVar = new hc(linearLayout2, recyclerView, textView, plaidInstitutionHeaderItem, plaidNavigationBar, textView2, linearLayout, plaidPrimaryButton, linearLayout2);
                                    this.f21588e = hcVar;
                                    return hcVar.f22270g;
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
        hc hcVar = this.f21588e;
        if (hcVar == null) {
            hcVar = null;
        }
        hcVar.f22265b.setLayoutManager(new GridLayoutManager(getContext(), 3));
        hc hcVar2 = this.f21588e;
        if (hcVar2 == null) {
            hcVar2 = null;
        }
        hcVar2.f22265b.setAdapter(this.f21589f);
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new a(this, (d<? super a>) null), 3, (Object) null);
    }

    public final void a(GridSelectionPaneOuterClass$GridSelectionPane.Rendering rendering) {
        String str = null;
        if (rendering.hasHeader()) {
            hc hcVar = this.f21588e;
            if (hcVar == null) {
                hcVar = null;
            }
            TextView textView = hcVar.f22266c;
            Common$LocalizedString header = rendering.getHeader();
            Resources resources = getResources();
            Context context = getContext();
            textView.setText(g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4));
        }
        if (rendering.hasHeaderAsset()) {
            rendering.getHeaderAsset();
        }
        if (rendering.hasInstitution()) {
            hc hcVar2 = this.f21588e;
            if (hcVar2 == null) {
                hcVar2 = null;
            }
            kc.a(hcVar2.f22267d, rendering.getInstitution());
        }
        if (rendering.hasButton()) {
            hc hcVar3 = this.f21588e;
            if (hcVar3 == null) {
                hcVar3 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = hcVar3.f22269f;
            Common$LocalizedString title = rendering.getButton().getTitle();
            Resources resources2 = getResources();
            Context context2 = getContext();
            plaidPrimaryButton.setText(g9.a(title, resources2, context2 == null ? null : context2.getPackageName(), 0, 4));
            hc hcVar4 = this.f21588e;
            if (hcVar4 == null) {
                hcVar4 = null;
            }
            hcVar4.f22269f.setOnClickListener(new id.a(this));
        }
        if (!rendering.getSelectionsList().isEmpty()) {
            GridSelectionPaneOuterClass$GridSelectionPane.Rendering.Selection selection = rendering.getSelectionsList().get(0);
            Common$LocalizedString prompt = selection.hasPrompt() ? selection.getPrompt() : null;
            hc hcVar5 = this.f21588e;
            if (hcVar5 == null) {
                hcVar5 = null;
            }
            TextView textView2 = hcVar5.f22268e;
            if (prompt != null) {
                Resources resources3 = getResources();
                Context context3 = getContext();
                if (context3 != null) {
                    str = context3.getPackageName();
                }
                str = g9.a(prompt, resources3, str, 0, 4);
            }
            textView2.setText(str);
            e5 e5Var = this.f21589f;
            e2 behavior = selection.getBehavior();
            List<Common$GridSelectionImageItem> itemsList = selection.getItemsList();
            e5Var.getClass();
            e5Var.f22083c = behavior;
            e5Var.f22081a.clear();
            e5Var.f22081a.addAll(itemsList);
            e5Var.notifyDataSetChanged();
        }
    }

    public static final void a(c5 c5Var, View view) {
        f5 f5Var = (f5) c5Var.b();
        Set<String> set = c5Var.f21589f.f22082b;
        f5Var.getClass();
        f5.b bVar = f5.b.f22142a;
        f5.a(f5Var, GridSelectionPaneOuterClass$GridSelectionPane.Actions.newBuilder().a(GridSelectionPaneOuterClass$GridSelectionPane.Actions.SubmitAction.newBuilder().a(q.e(GridSelectionPaneOuterClass$GridSelectionPane.Actions.SubmitAction.Response.newBuilder().a(set).build()))), (Common$SDKEvent) null, 2);
    }
}
