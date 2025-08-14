package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.v0;
import androidx.lifecycle.w;
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$AttributedLocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ListItem;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.SearchAndSelectPaneOuterClass$SearchAndSelectPane;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidSearchView;
import com.plaid.internal.we;
import com.plaid.internal.xd;
import com.plaid.internal.ze;
import com.plaid.link.R;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/te;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/we;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class te extends fh<we> {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f23332g = 0;

    /* renamed from: e  reason: collision with root package name */
    public qd f23333e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final ze f23334f;

    @f(c = "com.plaid.internal.workflow.panes.searchandselect.SearchAndSelectFragment$onViewCreated$1", f = "SearchAndSelectFragment.kt", l = {110}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23344a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ te f23345b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23346a;

            public a(te teVar) {
                this.f23346a = teVar;
            }

            public Object emit(Object obj, d dVar) {
                Common$LocalizedString common$LocalizedString;
                Common$ButtonContent common$ButtonContent;
                Common$AttributedLocalizedString common$AttributedLocalizedString;
                Common$ButtonContent common$ButtonContent2;
                String str;
                String str2;
                SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering rendering = (SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering) obj;
                te teVar = this.f23346a;
                int i10 = te.f23332g;
                teVar.getClass();
                qd qdVar = null;
                if (rendering.hasTitle()) {
                    qd qdVar2 = teVar.f23333e;
                    if (qdVar2 == null) {
                        qdVar2 = null;
                    }
                    TextView textView = qdVar2.f23203d;
                    Common$LocalizedString title = rendering.getTitle();
                    if (title == null) {
                        str = null;
                    } else {
                        Resources resources = teVar.getResources();
                        Context context = teVar.getContext();
                        if (context == null) {
                            str2 = null;
                        } else {
                            str2 = context.getPackageName();
                        }
                        str = g9.a(title, resources, str2, 0, 4);
                    }
                    textView.setText(str);
                }
                qd qdVar3 = teVar.f23333e;
                if (qdVar3 == null) {
                    qdVar3 = null;
                }
                qdVar3.f23202c.addTextChangedListener(new ue(teVar, rendering));
                teVar.f23334f.a(rendering.getInitialItemsList());
                if (rendering.hasSearchNoResults()) {
                    common$LocalizedString = rendering.getSearchNoResults();
                } else {
                    common$LocalizedString = null;
                }
                if (rendering.hasSearchNoResultsButton()) {
                    common$ButtonContent = rendering.getSearchNoResultsButton();
                } else {
                    common$ButtonContent = null;
                }
                ze zeVar = teVar.f23334f;
                zeVar.getClass();
                zeVar.f23700c = new Pair<>(common$LocalizedString, common$ButtonContent);
                zeVar.notifyItemChanged(zeVar.getItemCount() - 1);
                if (rendering.hasEndOfResultsButtonText()) {
                    common$AttributedLocalizedString = rendering.getEndOfResultsButtonText();
                } else {
                    common$AttributedLocalizedString = null;
                }
                if (rendering.hasEndOfResultsButton()) {
                    common$ButtonContent2 = rendering.getEndOfResultsButton();
                } else {
                    common$ButtonContent2 = null;
                }
                ze zeVar2 = teVar.f23334f;
                zeVar2.getClass();
                zeVar2.f23701d = new Pair<>(common$AttributedLocalizedString, common$ButtonContent2);
                zeVar2.notifyItemChanged(zeVar2.getItemCount() - 1);
                qd qdVar4 = teVar.f23333e;
                if (qdVar4 != null) {
                    qdVar = qdVar4;
                }
                qdVar.f23201b.scheduleLayoutAnimation();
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
                return new kotlin.jvm.internal.a(2, this.f23346a, te.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/SearchAndSelectPaneOuterClass$SearchAndSelectPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(te teVar, d<? super b> dVar) {
            super(2, dVar);
            this.f23345b = teVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f23345b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f23345b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23344a;
            if (i10 == 0) {
                u.b(obj);
                te teVar = this.f23345b;
                int i11 = te.f23332g;
                b0<SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering> a10 = h.a(((we) teVar.b()).f23541k);
                a aVar = new a(this.f23345b);
                this.f23344a = 1;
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

    @f(c = "com.plaid.internal.workflow.panes.searchandselect.SearchAndSelectFragment$onViewCreated$2", f = "SearchAndSelectFragment.kt", l = {113}, m = "invokeSuspend")
    public static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23347a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ te f23348b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ze f23349a;

            public a(ze zeVar) {
                this.f23349a = zeVar;
            }

            public Object emit(Object obj, d dVar) {
                this.f23349a.a((List<Common$ListItem>) (List) obj);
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
                return new kotlin.jvm.internal.a(2, this.f23349a, ze.class, "setData", "setData(Ljava/util/List;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(te teVar, d<? super c> dVar) {
            super(2, dVar);
            this.f23348b = teVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f23348b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new c(this.f23348b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23347a;
            if (i10 == 0) {
                u.b(obj);
                te teVar = this.f23348b;
                int i11 = te.f23332g;
                b0<List<Common$ListItem>> a10 = h.a(((we) teVar.b()).f23545o);
                a aVar = new a(this.f23348b.f23334f);
                this.f23347a = 1;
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

    public te() {
        super(we.class);
        ze zeVar = new ze();
        zeVar.a((ze.d) new a(this));
        this.f23334f = zeVar;
    }

    public nh a(lh lhVar, xa xaVar) {
        return new we(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_search_and_select_fragment, viewGroup, false);
        int i10 = R.id.plaid_institution_recycler;
        RecyclerView recyclerView = (RecyclerView) j3.b.a(inflate, i10);
        if (recyclerView != null) {
            i10 = R.id.plaid_institution_search_view;
            PlaidSearchView plaidSearchView = (PlaidSearchView) j3.b.a(inflate, i10);
            if (plaidSearchView != null) {
                i10 = R.id.plaid_navigation;
                PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                if (plaidNavigationBar != null) {
                    i10 = R.id.plaid_search_title;
                    TextView textView = (TextView) j3.b.a(inflate, i10);
                    if (textView != null) {
                        LinearLayout linearLayout = (LinearLayout) inflate;
                        this.f23333e = new qd(linearLayout, recyclerView, plaidSearchView, plaidNavigationBar, textView);
                        return linearLayout;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i10)));
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        Resources.Theme theme;
        super.onViewCreated(view, bundle);
        qd qdVar = this.f23333e;
        if (qdVar == null) {
            qdVar = null;
        }
        qdVar.f23201b.setAdapter(this.f23334f);
        qd qdVar2 = this.f23333e;
        if (qdVar2 == null) {
            qdVar2 = null;
        }
        qdVar2.f23201b.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(getContext(), R.anim.plaid_layout_animation_cascade_down));
        qd qdVar3 = this.f23333e;
        if (qdVar3 == null) {
            qdVar3 = null;
        }
        RecyclerView recyclerView = qdVar3.f23201b;
        androidx.recyclerview.widget.i iVar = new androidx.recyclerview.widget.i(getContext(), 1);
        Resources resources = getResources();
        int i10 = R.drawable.plaid_inset_line_divider;
        Context context = getContext();
        if (context == null) {
            theme = null;
        } else {
            theme = context.getTheme();
        }
        iVar.setDrawable(resources.getDrawable(i10, theme));
        recyclerView.addItemDecoration(iVar);
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new b(this, (d<? super b>) null), 3, (Object) null);
        y1 unused2 = k.d(w.a(this), (CoroutineContext) null, (o0) null, new c(this, (d<? super c>) null), 3, (Object) null);
    }

    public static final boolean a(te teVar, m2 m2Var, String str) {
        teVar.getClass();
        if (str == null || str.length() == 0) {
            return false;
        }
        we weVar = (we) teVar.b();
        weVar.getClass();
        SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.Events events = weVar.f23548r;
        Pane$PaneRendering pane$PaneRendering = null;
        weVar.a((Collection<Common$SDKEvent>) r.n(events == null ? null : events.getOnSearch()));
        int i10 = we.c.f23558a[m2Var.ordinal()];
        if (i10 == 1) {
            weVar.a(str, true);
        } else if (i10 != 2) {
            xd.a aVar = xd.f23627a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("searchBehavior: ");
            sb2.append(m2Var);
            sb2.append(" was not supported for ");
            Pane$PaneRendering pane$PaneRendering2 = weVar.f23546p;
            if (pane$PaneRendering2 != null) {
                pane$PaneRendering = pane$PaneRendering2;
            }
            sb2.append(pane$PaneRendering.getPaneNodeId());
            xd.a.c(aVar, sb2.toString(), false, 2);
            weVar.a(str, true);
        } else {
            y1 y1Var = weVar.f23542l;
            if (y1Var != null) {
                y1.a.a(y1Var, (CancellationException) null, 1, (Object) null);
            }
            weVar.f23542l = k.d(v0.a(weVar), (CoroutineContext) null, (o0) null, new xe(weVar, str, (d<? super xe>) null), 3, (Object) null);
        }
        return true;
    }

    public static final class a implements ze.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ te f23335a;

        /* renamed from: com.plaid.internal.te$a$a  reason: collision with other inner class name */
        public static final class C0339a extends t implements Function0<Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23336a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0339a(te teVar) {
                super(0);
                this.f23336a = teVar;
            }

            public Object invoke() {
                te teVar = this.f23336a;
                int i10 = te.f23332g;
                we weVar = (we) teVar.b();
                weVar.getClass();
                weVar.a(we.b.f23557d, (Common$SDKEvent) null);
                return Unit.f39065a;
            }
        }

        public static final class b extends t implements Function1<String, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23337a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(te teVar) {
                super(1);
                this.f23337a = teVar;
            }

            public Object invoke(Object obj) {
                String str = (String) obj;
                te.a(this.f23337a);
                return Unit.f39065a;
            }
        }

        public static final class c extends t implements Function1<String, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23338a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public c(te teVar) {
                super(1);
                this.f23338a = teVar;
            }

            public Object invoke(Object obj) {
                String str = (String) obj;
                te.a(this.f23338a);
                return Unit.f39065a;
            }
        }

        public static final class d extends t implements Function0<Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23339a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public d(te teVar) {
                super(0);
                this.f23339a = teVar;
            }

            public Object invoke() {
                te teVar = this.f23339a;
                int i10 = te.f23332g;
                we weVar = (we) teVar.b();
                weVar.getClass();
                weVar.a(we.b.f23557d, (Common$SDKEvent) null);
                return Unit.f39065a;
            }
        }

        public static final class e extends t implements Function0<Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23340a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ String f23341b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public e(te teVar, String str, Common$LocalAction common$LocalAction) {
                super(0);
                this.f23340a = teVar;
                this.f23341b = str;
            }

            public Object invoke() {
                te teVar = this.f23340a;
                int i10 = te.f23332g;
                ((we) teVar.b()).a(this.f23341b);
                return Unit.f39065a;
            }
        }

        public static final class f extends t implements Function0<Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23342a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public f(te teVar) {
                super(0);
                this.f23342a = teVar;
            }

            public Object invoke() {
                Common$SDKEvent common$SDKEvent;
                te teVar = this.f23342a;
                int i10 = te.f23332g;
                we weVar = (we) teVar.b();
                weVar.getClass();
                SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b bVar = we.b.f23555b;
                SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.Events events = weVar.f23548r;
                if (events == null) {
                    common$SDKEvent = null;
                } else {
                    common$SDKEvent = events.getOnTapNoResults();
                }
                weVar.a(bVar, common$SDKEvent);
                return Unit.f39065a;
            }
        }

        public static final class g extends t implements Function1<String, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ te f23343a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public g(te teVar) {
                super(1);
                this.f23343a = teVar;
            }

            public Object invoke(Object obj) {
                String str = (String) obj;
                te.a(this.f23343a);
                return Unit.f39065a;
            }
        }

        public a(te teVar) {
            this.f23335a = teVar;
        }

        public void a(@NotNull String str, Common$LocalAction common$LocalAction) {
            if (common$LocalAction != null) {
                te teVar = this.f23335a;
                teVar.a(common$LocalAction, (Function1<? super String, Unit>) null, (Function0<Unit>) new e(teVar, str, common$LocalAction));
                return;
            }
            te teVar2 = this.f23335a;
            int i10 = te.f23332g;
            ((we) teVar2.b()).a(str);
        }

        public void b(Common$ButtonContent common$ButtonContent) {
            Common$SDKEvent common$SDKEvent;
            if (common$ButtonContent == null) {
                te teVar = this.f23335a;
                int i10 = te.f23332g;
                we weVar = (we) teVar.b();
                weVar.getClass();
                SearchAndSelectPaneOuterClass$SearchAndSelectPane.Actions.b bVar = we.b.f23555b;
                SearchAndSelectPaneOuterClass$SearchAndSelectPane.Rendering.Events events = weVar.f23548r;
                if (events == null) {
                    common$SDKEvent = null;
                } else {
                    common$SDKEvent = events.getOnTapNoResults();
                }
                weVar.a(bVar, common$SDKEvent);
                return;
            }
            te teVar2 = this.f23335a;
            teVar2.a(common$ButtonContent, (Function0<Unit>) new f(teVar2), (Function1<? super String, Unit>) new g(this.f23335a));
        }

        public void a(Common$ButtonContent common$ButtonContent) {
            if (common$ButtonContent == null) {
                te teVar = this.f23335a;
                int i10 = te.f23332g;
                we weVar = (we) teVar.b();
                weVar.getClass();
                weVar.a(we.b.f23557d, (Common$SDKEvent) null);
                return;
            }
            te teVar2 = this.f23335a;
            teVar2.a(common$ButtonContent, (Function0<Unit>) new C0339a(teVar2), (Function1<? super String, Unit>) new b(this.f23335a));
        }

        public void a(@NotNull Common$LocalAction common$LocalAction) {
            te teVar = this.f23335a;
            teVar.a(common$LocalAction, (Function1<? super String, Unit>) new c(teVar), (Function0<Unit>) new d(this.f23335a));
        }
    }

    public static final void a(te teVar) {
        qd qdVar = teVar.f23333e;
        qd qdVar2 = null;
        if (qdVar == null) {
            qdVar = null;
        }
        qdVar.f23202c.requestFocus();
        qd qdVar3 = teVar.f23333e;
        if (qdVar3 != null) {
            qdVar2 = qdVar3;
        }
        qdVar2.f23202c.requestFocusFromTouch();
    }
}
