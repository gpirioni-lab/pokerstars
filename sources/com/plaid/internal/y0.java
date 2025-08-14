package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.w;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithTablePaneOuterClass$ButtonWithTablePane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.core.ui_components.PlaidPrimaryButton;
import com.plaid.internal.core.ui_components.PlaidSecondaryButton;
import com.plaid.internal.rc;
import com.plaid.link.R;
import id.l0;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/y0;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/a1;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class y0 extends fh<a1> {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f23635f = 0;

    /* renamed from: e  reason: collision with root package name */
    public mb f23636e;

    @f(c = "com.plaid.internal.workflow.panes.buttonwithtable.ButtonWithTableFragment$onViewCreated$1", f = "ButtonWithTableFragment.kt", l = {47}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23637a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ y0 f23638b;

        /* renamed from: com.plaid.internal.y0$a$a  reason: collision with other inner class name */
        public /* synthetic */ class C0341a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ y0 f23639a;

            public C0341a(y0 y0Var) {
                this.f23639a = y0Var;
            }

            public Object emit(Object obj, d dVar) {
                y0 y0Var = this.f23639a;
                int i10 = y0.f23635f;
                y0Var.a((ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering) obj);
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
                return new kotlin.jvm.internal.a(2, this.f23639a, y0.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ButtonWithTablePaneOuterClass$ButtonWithTablePane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(y0 y0Var, d<? super a> dVar) {
            super(2, dVar);
            this.f23638b = y0Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23638b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23638b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f23637a;
            if (i10 == 0) {
                u.b(obj);
                y0 y0Var = this.f23638b;
                int i11 = y0.f23635f;
                b0<ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering> a10 = h.a(((a1) y0Var.b()).f21452k);
                C0341a aVar = new C0341a(this.f23638b);
                this.f23637a = 1;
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

    public y0() {
        super(a1.class);
    }

    public static final void b(y0 y0Var, View view) {
        Common$ButtonContent common$ButtonContent;
        a1 a1Var = (a1) y0Var.b();
        a1Var.getClass();
        Common$SDKEvent common$SDKEvent = null;
        ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering rendering = (ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering) j.b((CoroutineContext) null, new b1(a1Var, (d<? super b1>) null), 1, (Object) null);
        if (rendering == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = rendering.getSecondaryButton();
        }
        if (a1Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.b bVar = (ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.b) a1Var.f21450i.getValue();
            ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.Events events = a1Var.f21454m;
            if (events != null) {
                common$SDKEvent = events.getOnSecondaryButtonTap();
            }
            a1Var.a(bVar, common$SDKEvent);
        }
    }

    public nh a(lh lhVar, xa xaVar) {
        return new a1(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_button_with_table_fragment, viewGroup, false);
        int i10 = R.id.header;
        TextView textView = (TextView) b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.header_asset;
            ImageView imageView = (ImageView) b.a(inflate, i10);
            if (imageView != null) {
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
                                PlaidSecondaryButton plaidSecondaryButton = (PlaidSecondaryButton) b.a(inflate, i10);
                                if (plaidSecondaryButton != null) {
                                    i10 = R.id.table;
                                    LinearLayout linearLayout2 = (LinearLayout) b.a(inflate, i10);
                                    if (linearLayout2 != null) {
                                        i10 = R.id.table_title;
                                        TextView textView2 = (TextView) b.a(inflate, i10);
                                        if (textView2 != null) {
                                            LinearLayout linearLayout3 = (LinearLayout) inflate;
                                            this.f23636e = new mb(linearLayout3, textView, imageView, plaidInstitutionHeaderItem, plaidNavigationBar, plaidPrimaryButton, linearLayout, plaidSecondaryButton, linearLayout2, textView2);
                                            return linearLayout3;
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

    public final void a(ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering rendering) {
        String str;
        Common$LocalizedString title;
        String str2;
        Common$LocalizedString title2;
        String str3;
        String str4;
        String str5;
        String str6;
        mb mbVar = null;
        if (rendering.hasInstitution()) {
            mb mbVar2 = this.f23636e;
            if (mbVar2 == null) {
                mbVar2 = null;
            }
            kc.a(mbVar2.f22851d, rendering.getInstitution());
        }
        if (rendering.hasHeaderAsset()) {
            mb mbVar3 = this.f23636e;
            if (mbVar3 == null) {
                mbVar3 = null;
            }
            p5.a(mbVar3.f22850c, rendering.getHeaderAsset());
        }
        if (rendering.hasHeader()) {
            mb mbVar4 = this.f23636e;
            if (mbVar4 == null) {
                mbVar4 = null;
            }
            TextView textView = mbVar4.f22849b;
            Common$LocalizedString header = rendering.getHeader();
            if (header == null) {
                str6 = null;
            } else {
                Resources resources = getResources();
                Context context = getContext();
                str6 = g9.a(header, resources, context == null ? null : context.getPackageName(), 0, 4);
            }
            rf.a(textView, str6);
        }
        if (rendering.hasTableTitle()) {
            mb mbVar5 = this.f23636e;
            if (mbVar5 == null) {
                mbVar5 = null;
            }
            TextView textView2 = mbVar5.f22855h;
            Common$LocalizedString tableTitle = rendering.getTableTitle();
            if (tableTitle == null) {
                str5 = null;
            } else {
                Resources resources2 = getResources();
                Context context2 = getContext();
                str5 = g9.a(tableTitle, resources2, context2 == null ? null : context2.getPackageName(), 0, 4);
            }
            rf.a(textView2, str5);
        }
        int i10 = 0;
        for (T next : rendering.getTableRowsList()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.TableRow tableRow = (ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.TableRow) next;
            mb mbVar6 = this.f23636e;
            if (mbVar6 == null) {
                mbVar6 = null;
            }
            LinearLayout linearLayout = mbVar6.f22854g;
            rc rcVar = new rc(requireContext(), (AttributeSet) null, 0);
            Common$LocalizedString label = tableRow.getLabel();
            if (label == null) {
                str3 = null;
            } else {
                Resources resources3 = rcVar.getResources();
                Context context3 = rcVar.getContext();
                str3 = g9.a(label, resources3, context3 == null ? null : context3.getPackageName(), 0, 4);
            }
            rcVar.setTitle(str3);
            Common$LocalizedString value = tableRow.getValue();
            if (value == null) {
                str4 = null;
            } else {
                Resources resources4 = rcVar.getResources();
                Context context4 = rcVar.getContext();
                str4 = g9.a(value, resources4, context4 == null ? null : context4.getPackageName(), 0, 4);
            }
            rcVar.setLabel(str4);
            if (tableRow.getStyle() == q2.TABLE_ROW_STYLE_LEADING_LABEL) {
                rcVar.setStyle(rc.a.LEADING_LABEL);
            } else {
                rcVar.setStyle(rc.a.TRAILING_LABEL);
            }
            rcVar.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
            linearLayout.addView(rcVar, i10);
            i10 = i11;
        }
        if (rendering.hasButton()) {
            mb mbVar7 = this.f23636e;
            if (mbVar7 == null) {
                mbVar7 = null;
            }
            PlaidPrimaryButton plaidPrimaryButton = mbVar7.f22852e;
            Common$ButtonContent button = rendering.getButton();
            if (button == null || (title2 = button.getTitle()) == null) {
                str2 = null;
            } else {
                Resources resources5 = getResources();
                Context context5 = getContext();
                str2 = g9.a(title2, resources5, context5 == null ? null : context5.getPackageName(), 0, 4);
            }
            rf.a(plaidPrimaryButton, str2);
            mb mbVar8 = this.f23636e;
            if (mbVar8 == null) {
                mbVar8 = null;
            }
            mbVar8.f22852e.setOnClickListener(new l0(this));
        }
        if (rendering.hasSecondaryButton()) {
            mb mbVar9 = this.f23636e;
            if (mbVar9 == null) {
                mbVar9 = null;
            }
            PlaidSecondaryButton plaidSecondaryButton = mbVar9.f22853f;
            Common$ButtonContent secondaryButton = rendering.getSecondaryButton();
            if (secondaryButton == null || (title = secondaryButton.getTitle()) == null) {
                str = null;
            } else {
                Resources resources6 = getResources();
                Context context6 = getContext();
                str = g9.a(title, resources6, context6 == null ? null : context6.getPackageName(), 0, 4);
            }
            rf.a(plaidSecondaryButton, str);
            mb mbVar10 = this.f23636e;
            if (mbVar10 != null) {
                mbVar = mbVar10;
            }
            mbVar.f22853f.setOnClickListener(new id.m0(this));
        }
    }

    public static final void a(y0 y0Var, View view) {
        Common$ButtonContent common$ButtonContent;
        a1 a1Var = (a1) y0Var.b();
        a1Var.getClass();
        Common$SDKEvent common$SDKEvent = null;
        ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering rendering = (ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering) j.b((CoroutineContext) null, new b1(a1Var, (d<? super b1>) null), 1, (Object) null);
        if (rendering == null) {
            common$ButtonContent = null;
        } else {
            common$ButtonContent = rendering.getButton();
        }
        if (a1Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
            ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.b bVar = (ButtonWithTablePaneOuterClass$ButtonWithTablePane.Actions.b) a1Var.f21449h.getValue();
            ButtonWithTablePaneOuterClass$ButtonWithTablePane.Rendering.Events events = a1Var.f21454m;
            if (events != null) {
                common$SDKEvent = events.getOnButtonTap();
            }
            a1Var.a(bVar, common$SDKEvent);
        }
    }
}
