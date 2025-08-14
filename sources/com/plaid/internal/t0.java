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
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithCardsPaneOuterClass$ButtonWithCardsPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidTertiaryButton;
import com.plaid.internal.w0;
import com.plaid.link.R;
import id.d0;
import id.e0;
import j3.b;
import java.util.List;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/t0;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/w0;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class t0 extends fh<w0> {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f23285g = 0;

    /* renamed from: e  reason: collision with root package name */
    public lb f23286e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final u0 f23287f = new u0();

    @f(c = "com.plaid.internal.workflow.panes.buttonwithcards.ButtonWithCardsFragment$onViewCreated$1", f = "ButtonWithCardsFragment.kt", l = {46}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23288a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ t0 f23289b;

        /* renamed from: com.plaid.internal.t0$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0338a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ t0 f23290a;

            public C0338a(t0 t0Var) {
                this.f23290a = t0Var;
            }

            public Object emit(Object obj, d dVar) {
                t0 t0Var = this.f23290a;
                int i10 = t0.f23285g;
                t0Var.a((ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f23290a, t0.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ButtonWithCardsPaneOuterClass$ButtonWithCardsPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(t0 t0Var, d<? super a> dVar) {
            super(2, dVar);
            this.f23289b = t0Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23289b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23289b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23288a;
            if (i10 == 0) {
                u.b(obj);
                t0 t0Var = this.f23289b;
                int i11 = t0.f23285g;
                b0<ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering> a10 = h.a(((w0) t0Var.b()).f23499h);
                C0338a aVar = new C0338a(this.f23289b);
                this.f23288a = 1;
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

    public t0() {
        super(w0.class);
    }

    public static final void b(t0 t0Var, View view) {
        Common$SDKEvent common$SDKEvent;
        w0 w0Var = (w0) t0Var.b();
        w0Var.getClass();
        ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b bVar = w0.b.f23508c;
        ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.Events events = w0Var.f23501j;
        if (events == null) {
            common$SDKEvent = null;
        } else {
            common$SDKEvent = events.getOnSecondaryButtonTap();
        }
        w0Var.a(bVar, r.n(common$SDKEvent));
    }

    public nh a(lh lhVar, xa xaVar) {
        return new w0(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_button_with_cards_fragment, viewGroup, false);
        int i10 = R.id.button_with_cards_header;
        TextView textView = (TextView) b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.button_with_cards_header_image;
            ImageView imageView = (ImageView) b.a(inflate, i10);
            if (imageView != null) {
                i10 = R.id.button_with_cards_recycler;
                RecyclerView recyclerView = (RecyclerView) b.a(inflate, i10);
                if (recyclerView != null) {
                    i10 = R.id.plaid_institution;
                    PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) b.a(inflate, i10);
                    if (plaidInstitutionHeaderItem != null) {
                        i10 = R.id.plaid_navigation;
                        PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) b.a(inflate, i10);
                        if (plaidNavigationBar != null) {
                            i10 = R.id.primaryButton;
                            PlaidPrimaryButton plaidPrimaryButton = (PlaidPrimaryButton) b.a(inflate, i10);
                            if (plaidPrimaryButton != null) {
                                i10 = R.id.scrollable_content;
                                LinearLayout linearLayout = (LinearLayout) b.a(inflate, i10);
                                if (linearLayout != null) {
                                    i10 = R.id.secondaryButton;
                                    PlaidTertiaryButton plaidTertiaryButton = (PlaidTertiaryButton) b.a(inflate, i10);
                                    if (plaidTertiaryButton != null) {
                                        LinearLayout linearLayout2 = (LinearLayout) inflate;
                                        this.f23286e = new lb(linearLayout2, textView, imageView, recyclerView, plaidInstitutionHeaderItem, plaidNavigationBar, plaidPrimaryButton, linearLayout, plaidTertiaryButton);
                                        return linearLayout2;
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
        lb lbVar = this.f23286e;
        if (lbVar == null) {
            lbVar = null;
        }
        lbVar.f22761d.setAdapter(this.f23287f);
        lb lbVar2 = this.f23286e;
        if (lbVar2 == null) {
            lbVar2 = null;
        }
        RecyclerView recyclerView = lbVar2.f22761d;
        recyclerView.setHasFixedSize(true);
        recyclerView.addItemDecoration(new rd(recyclerView.getResources().getDimensionPixelSize(R.dimen.plaid_space_1x)));
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new a(this, (d<? super a>) null), 3, (Object) null);
    }

    public final void a(ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering rendering) {
        Common$LocalizedString title;
        String str;
        Common$LocalizedString title2;
        String str2;
        String str3 = null;
        if (rendering.hasInstitution()) {
            lb lbVar = this.f23286e;
            if (lbVar == null) {
                lbVar = null;
            }
            kc.a(lbVar.f22762e, rendering.getInstitution());
        }
        if (rendering.hasHeaderAsset()) {
            lb lbVar2 = this.f23286e;
            if (lbVar2 == null) {
                lbVar2 = null;
            }
            p5.a(lbVar2.f22760c, rendering.getHeaderAsset());
        }
        if (rendering.hasHeader()) {
            lb lbVar3 = this.f23286e;
            if (lbVar3 == null) {
                lbVar3 = null;
            }
            TextView textView = lbVar3.f22759b;
            Common$LocalizedString header = rendering.getHeader();
            if (header == null) {
                str2 = null;
            } else {
                Resources resources = getResources();
                Context context = getContext();
                str2 = g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4);
            }
            rf.a(textView, str2);
        }
        u0 u0Var = this.f23287f;
        List<ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.Card> cardsList = rendering.getCardsList();
        u0Var.getClass();
        u0Var.f23356a.clear();
        u0Var.f23356a.addAll(cardsList);
        u0Var.notifyDataSetChanged();
        if (rendering.hasButton()) {
            lb lbVar4 = this.f23286e;
            if (lbVar4 == null) {
                lbVar4 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = lbVar4.f22763f;
            plaidPrimaryButton.setOnClickListener(new d0(this));
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title2 = button.getTitle()) == null) {
                str = null;
            } else {
                Resources resources2 = plaidPrimaryButton.getResources();
                Context context2 = plaidPrimaryButton.getContext();
                str = g9.a(title2, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str);
        }
        if (rendering.hasSecondaryButton()) {
            lb lbVar5 = this.f23286e;
            if (lbVar5 == null) {
                lbVar5 = null;
            }
            PlaidTertiaryButton plaidTertiaryButton = lbVar5.f22764g;
            plaidTertiaryButton.setOnClickListener(new e0(this));
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (!(secondaryButton == null || (title = secondaryButton.getTitle()) == null)) {
                Resources resources3 = plaidTertiaryButton.getResources();
                Context context3 = plaidTertiaryButton.getContext();
                if (context3 != null) {
                    str3 = context3.getPackageName();
                }
                str3 = g9.a(title, resources3, str3, 0, 4);
            }
            rf.a(plaidTertiaryButton, str3);
        }
    }

    public static final void a(t0 t0Var, View view) {
        w0 w0Var = (w0) t0Var.b();
        w0Var.getClass();
        ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Actions.b bVar = w0.b.f23507b;
        ButtonWithCardsPaneOuterClass$ButtonWithCardsPane.Rendering.Events events = w0Var.f23501j;
        w0Var.a(bVar, r.n(events == null ? null : events.getOnButtonTap()));
    }
}
