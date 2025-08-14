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
import androidx.recyclerview.widget.RecyclerView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonListPaneOuterClass$ButtonListPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.plaid.internal.core.ui_components.PlaidInstitutionHeaderItem;
import com.plaid.internal.core.ui_components.PlaidNavigationBar;
import com.plaid.internal.i0;
import com.plaid.internal.ib;
import com.plaid.link.R;
import java.util.ArrayList;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/g0;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/i0;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class g0 extends fh<i0> {

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ int f22195g = 0;

    /* renamed from: e  reason: collision with root package name */
    public jb f22196e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final ib f22197f = new ib(new a(this));

    public static final class a implements ib.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g0 f22198a;

        public a(g0 g0Var) {
            this.f22198a = g0Var;
        }

        public void a(int i10) {
            Common$ButtonContent common$ButtonContent;
            ButtonListPaneOuterClass$ButtonListPane.Actions.b bVar;
            ButtonListPaneOuterClass$ButtonListPane.Rendering.Events events;
            g0 g0Var = this.f22198a;
            int i11 = g0.f22195g;
            i0 i0Var = (i0) g0Var.b();
            i0Var.getClass();
            Common$SDKEvent common$SDKEvent = null;
            if (i10 == 0) {
                Pane$PaneRendering pane$PaneRendering = i0Var.f22330i;
                if (pane$PaneRendering == null) {
                    pane$PaneRendering = null;
                }
                common$ButtonContent = pane$PaneRendering.getButtonList().getButtonOne();
            } else if (i10 == 1) {
                Pane$PaneRendering pane$PaneRendering2 = i0Var.f22330i;
                if (pane$PaneRendering2 == null) {
                    pane$PaneRendering2 = null;
                }
                common$ButtonContent = pane$PaneRendering2.getButtonList().getButtonTwo();
            } else if (i10 == 2) {
                Pane$PaneRendering pane$PaneRendering3 = i0Var.f22330i;
                if (pane$PaneRendering3 == null) {
                    pane$PaneRendering3 = null;
                }
                common$ButtonContent = pane$PaneRendering3.getButtonList().getButtonThree();
            } else if (i10 == 3) {
                Pane$PaneRendering pane$PaneRendering4 = i0Var.f22330i;
                if (pane$PaneRendering4 == null) {
                    pane$PaneRendering4 = null;
                }
                common$ButtonContent = pane$PaneRendering4.getButtonList().getButtonFour();
            } else if (i10 == 4) {
                Pane$PaneRendering pane$PaneRendering5 = i0Var.f22330i;
                if (pane$PaneRendering5 == null) {
                    pane$PaneRendering5 = null;
                }
                common$ButtonContent = pane$PaneRendering5.getButtonList().getButtonFive();
            } else {
                throw new u7("Unknown button number was tapped");
            }
            if (i0Var.a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) null)) {
                if (i10 == 0) {
                    bVar = i0.b.f22337b;
                } else if (i10 == 1) {
                    bVar = i0.b.f22338c;
                } else if (i10 == 2) {
                    bVar = i0.b.f22339d;
                } else if (i10 == 3) {
                    bVar = i0.b.f22340e;
                } else if (i10 == 4) {
                    bVar = i0.b.f22341f;
                } else {
                    throw new u7("Unknown button number was tapped");
                }
                if (i10 == 0) {
                    ButtonListPaneOuterClass$ButtonListPane.Rendering.Events events2 = i0Var.f22331j;
                    if (events2 != null) {
                        common$SDKEvent = events2.getOnButtonOneTap();
                    }
                } else if (i10 == 1) {
                    ButtonListPaneOuterClass$ButtonListPane.Rendering.Events events3 = i0Var.f22331j;
                    if (events3 != null) {
                        common$SDKEvent = events3.getOnButtonTwoTap();
                    }
                } else if (i10 == 2) {
                    ButtonListPaneOuterClass$ButtonListPane.Rendering.Events events4 = i0Var.f22331j;
                    if (events4 != null) {
                        common$SDKEvent = events4.getOnButtonThreeTap();
                    }
                } else if (i10 == 3) {
                    ButtonListPaneOuterClass$ButtonListPane.Rendering.Events events5 = i0Var.f22331j;
                    if (events5 != null) {
                        common$SDKEvent = events5.getOnButtonFourTap();
                    }
                } else if (i10 == 4 && (events = i0Var.f22331j) != null) {
                    common$SDKEvent = events.getOnButtonFiveTap();
                }
                i0Var.a(bVar, common$SDKEvent);
            }
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.buttonwithlist.ButtonListFragment$onViewCreated$1", f = "ButtonListFragment.kt", l = {51}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22199a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ g0 f22200b;

        public /* synthetic */ class a implements g, m {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ g0 f22201a;

            public a(g0 g0Var) {
                this.f22201a = g0Var;
            }

            public Object emit(Object obj, d dVar) {
                String str;
                String str2;
                String str3;
                String str4;
                ButtonListPaneOuterClass$ButtonListPane.Rendering rendering = (ButtonListPaneOuterClass$ButtonListPane.Rendering) obj;
                g0 g0Var = this.f22201a;
                int i10 = g0.f22195g;
                g0Var.getClass();
                String str5 = null;
                if (rendering.hasInstitution()) {
                    jb jbVar = g0Var.f22196e;
                    if (jbVar == null) {
                        jbVar = null;
                    }
                    kc.a(jbVar.f22591f, rendering.getInstitution());
                }
                if (rendering.hasMessage()) {
                    jb jbVar2 = g0Var.f22196e;
                    if (jbVar2 == null) {
                        jbVar2 = null;
                    }
                    TextView textView = jbVar2.f22589d;
                    Common$LocalizedString message = rendering.getMessage();
                    if (message == null) {
                        str3 = null;
                    } else {
                        Resources resources = g0Var.getResources();
                        Context context = g0Var.getContext();
                        if (context == null) {
                            str4 = null;
                        } else {
                            str4 = context.getPackageName();
                        }
                        str3 = g9.a(message, resources, str4, 0, 4);
                    }
                    rf.a(textView, str3);
                }
                if (rendering.hasMessageDetail()) {
                    jb jbVar3 = g0Var.f22196e;
                    if (jbVar3 == null) {
                        jbVar3 = null;
                    }
                    TextView textView2 = jbVar3.f22590e;
                    Common$LocalizedString messageDetail = rendering.getMessageDetail();
                    if (messageDetail == null) {
                        str = null;
                    } else {
                        Resources resources2 = g0Var.getResources();
                        Context context2 = g0Var.getContext();
                        if (context2 == null) {
                            str2 = null;
                        } else {
                            str2 = context2.getPackageName();
                        }
                        str = g9.a(messageDetail, resources2, str2, 0, 4);
                    }
                    rf.a(textView2, str);
                }
                if (rendering.hasDisclaimer()) {
                    jb jbVar4 = g0Var.f22196e;
                    if (jbVar4 == null) {
                        jbVar4 = null;
                    }
                    TextView textView3 = jbVar4.f22587b;
                    Common$LocalizedString disclaimer = rendering.getDisclaimer();
                    if (disclaimer != null) {
                        Resources resources3 = g0Var.getResources();
                        Context context3 = g0Var.getContext();
                        if (context3 != null) {
                            str5 = context3.getPackageName();
                        }
                        str5 = g9.a(disclaimer, resources3, str5, 0, 4);
                    }
                    rf.a(textView3, str5);
                }
                ArrayList arrayList = new ArrayList();
                if (rendering.hasButtonOne()) {
                    arrayList.add(rendering.getButtonOne());
                }
                if (rendering.hasButtonTwo()) {
                    arrayList.add(rendering.getButtonTwo());
                }
                if (rendering.hasButtonThree()) {
                    arrayList.add(rendering.getButtonThree());
                }
                if (rendering.hasButtonFour()) {
                    arrayList.add(rendering.getButtonFour());
                }
                if (rendering.hasButtonFive()) {
                    arrayList.add(rendering.getButtonFive());
                }
                ib ibVar = g0Var.f22197f;
                ibVar.getClass();
                ibVar.f22377b.clear();
                ibVar.f22377b.addAll(arrayList);
                ibVar.notifyDataSetChanged();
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
                return new kotlin.jvm.internal.a(2, this.f22201a, g0.class, "bindView", "bindView(Lcom/plaid/internal/core/protos/link/workflow/nodes/panes/ButtonListPaneOuterClass$ButtonListPane$Rendering;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(g0 g0Var, d<? super b> dVar) {
            super(2, dVar);
            this.f22200b = g0Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f22200b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f22200b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22199a;
            if (i10 == 0) {
                u.b(obj);
                g0 g0Var = this.f22200b;
                int i11 = g0.f22195g;
                b0<ButtonListPaneOuterClass$ButtonListPane.Rendering> a10 = h.a(((i0) g0Var.b()).f22329h);
                a aVar = new a(this.f22200b);
                this.f22199a = 1;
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

    public g0() {
        super(i0.class);
    }

    public nh a(lh lhVar, xa xaVar) {
        return new i0(lhVar, xaVar);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_button_list_fragment, viewGroup, false);
        int i10 = R.id.plaid_button_disclaimer;
        TextView textView = (TextView) j3.b.a(inflate, i10);
        if (textView != null) {
            i10 = R.id.plaid_button_list_content;
            RecyclerView recyclerView = (RecyclerView) j3.b.a(inflate, i10);
            if (recyclerView != null) {
                i10 = R.id.plaid_button_message;
                TextView textView2 = (TextView) j3.b.a(inflate, i10);
                if (textView2 != null) {
                    i10 = R.id.plaid_button_message_detail;
                    TextView textView3 = (TextView) j3.b.a(inflate, i10);
                    if (textView3 != null) {
                        i10 = R.id.plaid_institution;
                        PlaidInstitutionHeaderItem plaidInstitutionHeaderItem = (PlaidInstitutionHeaderItem) j3.b.a(inflate, i10);
                        if (plaidInstitutionHeaderItem != null) {
                            i10 = R.id.plaid_navigation;
                            PlaidNavigationBar plaidNavigationBar = (PlaidNavigationBar) j3.b.a(inflate, i10);
                            if (plaidNavigationBar != null) {
                                LinearLayout linearLayout = (LinearLayout) inflate;
                                this.f22196e = new jb(linearLayout, textView, recyclerView, textView2, textView3, plaidInstitutionHeaderItem, plaidNavigationBar);
                                return linearLayout;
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
        jb jbVar = this.f22196e;
        if (jbVar == null) {
            jbVar = null;
        }
        jbVar.f22588c.addItemDecoration(new rd(getResources().getDimensionPixelSize(R.dimen.plaid_space_1x)));
        jb jbVar2 = this.f22196e;
        if (jbVar2 == null) {
            jbVar2 = null;
        }
        jbVar2.f22588c.setAdapter(this.f22197f);
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new b(this, (d<? super b>) null), 3, (Object) null);
    }
}
