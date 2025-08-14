package com.plaid.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.lifecycle.b1;
import androidx.lifecycle.v0;
import androidx.lifecycle.w;
import androidx.lifecycle.x0;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$ButtonContent;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalAction;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$Modal;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Transition;
import com.plaid.internal.core.ui_components.PlaidLoadingView;
import com.plaid.internal.nh;
import com.plaid.internal.xd;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.o0;
import ln.w0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import sk.u;
import sk.y;

public abstract class fh<VM extends nh> extends Fragment {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f22167d = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final Class<VM> f22168a;

    /* renamed from: b  reason: collision with root package name */
    public VM f22169b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final m f22170c = o.a(new c(this));

    public static final class a {
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f22171a;

        static {
            int[] iArr = new int[Common$LocalAction.a.values().length];
            iArr[Common$LocalAction.a.SHOW_MODAL.ordinal()] = 1;
            iArr[Common$LocalAction.a.HIDE_MODAL.ordinal()] = 2;
            iArr[Common$LocalAction.a.GO_BACK.ordinal()] = 3;
            iArr[Common$LocalAction.a.FOCUS_INPUT.ordinal()] = 4;
            f22171a = iArr;
        }
    }

    public static final class c extends t implements Function0<lh> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fh<VM> f22172a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(fh<VM> fhVar) {
            super(0);
            this.f22172a = fhVar;
        }

        public Object invoke() {
            Bundle arguments = this.f22172a.getArguments();
            lh lhVar = arguments == null ? null : (lh) arguments.getParcelable("workflow_pane_id");
            if (lhVar != null) {
                return lhVar;
            }
            throw new RuntimeException("Needs pane id");
        }
    }

    public static final class d extends t implements Function1<Common$LocalAction, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fh<VM> f22173a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Function1<String, Unit> f22174b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f22175c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(fh<VM> fhVar, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            super(1);
            this.f22173a = fhVar;
            this.f22174b = function1;
            this.f22175c = function0;
        }

        public Object invoke(Object obj) {
            return Boolean.valueOf(fh.a(this.f22173a, (Common$LocalAction) obj, this.f22174b, this.f22175c));
        }
    }

    public static final class e extends t implements Function1<Pane$Transition, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fh<VM> f22176a;

        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f22177a;

            static {
                int[] iArr = new int[Pane$Transition.b.values().length];
                iArr[Pane$Transition.b.RISING_TIDE.ordinal()] = 1;
                f22177a = iArr;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(fh<VM> fhVar) {
            super(1);
            this.f22176a = fhVar;
        }

        public Object invoke(Object obj) {
            int i10;
            Pane$Transition pane$Transition = (Pane$Transition) obj;
            if (pane$Transition == null) {
                this.f22176a.a(1500);
            } else {
                Pane$Transition.b styleCase = pane$Transition.getStyleCase();
                if (styleCase == null) {
                    i10 = -1;
                } else {
                    i10 = a.f22177a[styleCase.ordinal()];
                }
                if (i10 == 1) {
                    fh<VM> fhVar = this.f22176a;
                    Pane$Transition.RisingTide risingTide = pane$Transition.getRisingTide();
                    fhVar.getClass();
                    if (risingTide != null) {
                        y1 unused = k.d(v0.a(fhVar.b()), (CoroutineContext) null, (o0) null, new ih(risingTide, fhVar, (kotlin.coroutines.d<? super ih>) null), 3, (Object) null);
                    }
                } else {
                    this.f22176a.a(0);
                }
            }
            return Unit.f39065a;
        }
    }

    public static final class f extends t implements Function1<xa, nh> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fh<VM> f22178a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(fh<VM> fhVar) {
            super(1);
            this.f22178a = fhVar;
        }

        public Object invoke(Object obj) {
            fh<VM> fhVar = this.f22178a;
            return fhVar.a((lh) fhVar.f22170c.getValue(), (xa) obj);
        }
    }

    public static final class g extends t implements Function1<Common$LocalAction, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ fh<VM> f22179a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Function1<String, Unit> f22180b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f22181c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public g(fh<VM> fhVar, Function1<? super String, Unit> function1, Function0<Unit> function0) {
            super(1);
            this.f22179a = fhVar;
            this.f22180b = function1;
            this.f22181c = function0;
        }

        public Object invoke(Object obj) {
            return Boolean.valueOf(fh.a(this.f22179a, (Common$LocalAction) obj, this.f22180b, this.f22181c));
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowPaneFragment$onViewCreated$1", f = "WorkflowPaneFragment.kt", l = {103, 108, 112}, m = "invokeSuspend")
    public static final class h extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public Object f22182a;

        /* renamed from: b  reason: collision with root package name */
        public Object f22183b;

        /* renamed from: c  reason: collision with root package name */
        public Object f22184c;

        /* renamed from: d  reason: collision with root package name */
        public Object f22185d;

        /* renamed from: e  reason: collision with root package name */
        public int f22186e;

        /* renamed from: f  reason: collision with root package name */
        public final /* synthetic */ fh<VM> f22187f;

        public static final class a extends t implements Function1<View, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fh<VM> f22188a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(fh<VM> fhVar) {
                super(1);
                this.f22188a = fhVar;
            }

            public Object invoke(Object obj) {
                View view = (View) obj;
                s activity = this.f22188a.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f39065a;
            }
        }

        public static final class b extends t implements Function1<View, Unit> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fh<VM> f22189a;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(fh<VM> fhVar) {
                super(1);
                this.f22189a = fhVar;
            }

            public Object invoke(Object obj) {
                View view = (View) obj;
                this.f22189a.b().a();
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public h(fh<VM> fhVar, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f22187f = fhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f22187f, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new h(this.f22187f, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:29:0x00b8  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00be  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00d6 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00d7  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00f1  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r8.f22186e
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L_0x0050
                if (r1 == r4) goto L_0x003c
                if (r1 == r3) goto L_0x0027
                if (r1 != r2) goto L_0x001f
                java.lang.Object r0 = r8.f22183b
                com.plaid.internal.core.ui_components.PlaidNavigationBar r0 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r0
                java.lang.Object r1 = r8.f22182a
                com.plaid.internal.core.ui_components.PlaidNavigationBar r1 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r1
                sk.u.b(r9)
                goto L_0x00d8
            L_0x001f:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L_0x0027:
                java.lang.Object r1 = r8.f22185d
                com.plaid.internal.core.ui_components.PlaidNavigationBar r1 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r1
                java.lang.Object r3 = r8.f22184c
                com.plaid.internal.core.ui_components.PlaidNavigationBar r3 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r3
                java.lang.Object r4 = r8.f22183b
                com.plaid.internal.fh r4 = (com.plaid.internal.fh) r4
                java.lang.Object r6 = r8.f22182a
                com.plaid.internal.core.ui_components.PlaidNavigationBar r6 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r6
                sk.u.b(r9)
                goto L_0x00b0
            L_0x003c:
                java.lang.Object r1 = r8.f22185d
                com.plaid.internal.core.ui_components.PlaidNavigationBar r1 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r1
                java.lang.Object r4 = r8.f22184c
                com.plaid.internal.core.ui_components.PlaidNavigationBar r4 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r4
                java.lang.Object r6 = r8.f22183b
                com.plaid.internal.fh r6 = (com.plaid.internal.fh) r6
                java.lang.Object r7 = r8.f22182a
                com.plaid.internal.core.ui_components.PlaidNavigationBar r7 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r7
                sk.u.b(r9)
                goto L_0x0085
            L_0x0050:
                sk.u.b(r9)
                com.plaid.internal.fh<VM> r9 = r8.f22187f
                android.view.View r9 = r9.getView()
                if (r9 != 0) goto L_0x005d
                r1 = r5
                goto L_0x0066
            L_0x005d:
                int r1 = com.plaid.link.R.id.plaid_navigation
                android.view.View r9 = r9.findViewById(r1)
                com.plaid.internal.core.ui_components.PlaidNavigationBar r9 = (com.plaid.internal.core.ui_components.PlaidNavigationBar) r9
                r1 = r9
            L_0x0066:
                if (r1 != 0) goto L_0x006a
                goto L_0x00fa
            L_0x006a:
                com.plaid.internal.fh<VM> r9 = r8.f22187f
                com.plaid.internal.nh r6 = r9.b()
                r8.f22182a = r1
                r8.f22183b = r9
                r8.f22184c = r1
                r8.f22185d = r1
                r8.f22186e = r4
                java.lang.Object r4 = r6.c(r8)
                if (r4 != r0) goto L_0x0081
                return r0
            L_0x0081:
                r6 = r9
                r7 = r1
                r9 = r4
                r4 = r7
            L_0x0085:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L_0x0093
                com.plaid.internal.fh$h$a r9 = new com.plaid.internal.fh$h$a
                r9.<init>(r6)
                goto L_0x0094
            L_0x0093:
                r9 = r5
            L_0x0094:
                r1.setOnBackClickListener((kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit>) r9)
                com.plaid.internal.nh r9 = r6.b()
                r8.f22182a = r7
                r8.f22183b = r6
                r8.f22184c = r4
                r8.f22185d = r4
                r8.f22186e = r3
                java.lang.Object r9 = r9.d(r8)
                if (r9 != r0) goto L_0x00ac
                return r0
            L_0x00ac:
                r1 = r4
                r3 = r1
                r4 = r6
                r6 = r7
            L_0x00b0:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto L_0x00be
                com.plaid.internal.fh$h$b r9 = new com.plaid.internal.fh$h$b
                r9.<init>(r4)
                goto L_0x00bf
            L_0x00be:
                r9 = r5
            L_0x00bf:
                r1.setOnExitClickListener((kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit>) r9)
                com.plaid.internal.nh r9 = r4.b()
                r8.f22182a = r6
                r8.f22183b = r3
                r8.f22184c = r5
                r8.f22185d = r5
                r8.f22186e = r2
                java.lang.Object r9 = r9.b(r8)
                if (r9 != r0) goto L_0x00d7
                return r0
            L_0x00d7:
                r0 = r3
            L_0x00d8:
                com.plaid.internal.f r9 = (com.plaid.internal.f) r9
                int r9 = com.plaid.internal.p5.a(r9)
                java.lang.Integer r9 = kotlin.coroutines.jvm.internal.b.c(r9)
                android.widget.TextView r1 = r0.f21989c
                r2 = 8
                r1.setVisibility(r2)
                android.widget.ImageView r1 = r0.f21988b
                r2 = 0
                r1.setVisibility(r2)
                if (r9 == 0) goto L_0x00fa
                android.widget.ImageView r0 = r0.f21988b
                int r9 = r9.intValue()
                r0.setImageResource(r9)
            L_0x00fa:
                kotlin.Unit r9 = kotlin.Unit.f39065a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.plaid.internal.fh.h.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.f(c = "com.plaid.internal.workflow.panes.WorkflowPaneFragment$showDefaultTransition$1", f = "WorkflowPaneFragment.kt", l = {243}, m = "invokeSuspend")
    public static final class i extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22190a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ long f22191b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ fh<VM> f22192c;

        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ fh<VM> f22193a;

            public a(fh<VM> fhVar) {
                this.f22193a = fhVar;
            }

            public void onAnimationEnd(@NotNull Animator animator) {
                View view = this.f22193a.getView();
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public i(long j10, fh<VM> fhVar, kotlin.coroutines.d<? super i> dVar) {
            super(2, dVar);
            this.f22191b = j10;
            this.f22192c = fhVar;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new i(this.f22191b, this.f22192c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new i(this.f22191b, this.f22192c, (kotlin.coroutines.d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            ViewPropertyAnimator animate;
            ViewPropertyAnimator alpha;
            ViewPropertyAnimator duration;
            Object f10 = d.f();
            int i10 = this.f22190a;
            if (i10 == 0) {
                u.b(obj);
                long j10 = this.f22191b;
                this.f22190a = 1;
                if (w0.a(j10, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            View view = this.f22192c.getView();
            if (!(view == null || (animate = view.animate()) == null || (alpha = animate.alpha(0.0f)) == null || (duration = alpha.setDuration(1500)) == null)) {
                duration.setListener(new a(this.f22192c));
            }
            fh<VM> fhVar = this.f22192c;
            a aVar = fh.f22167d;
            PlaidLoadingView b10 = ((kh) fhVar.requireActivity()).b();
            if (b10 != null) {
                List j11 = r.j();
                int i11 = PlaidLoadingView.f21979e;
                b10.a(0, 100, 0, 32000, j11, b10.f21981b);
            }
            return Unit.f39065a;
        }
    }

    public fh(@NotNull Class<VM> cls) {
        this.f22168a = cls;
    }

    @NotNull
    public final fh<VM> a(@NotNull lh lhVar) {
        setArguments(androidx.core.os.d.a(y.a("workflow_pane_id", lhVar)));
        return this;
    }

    @NotNull
    public abstract VM a(@NotNull lh lhVar, @NotNull xa xaVar);

    @NotNull
    public final VM b() {
        VM vm2 = this.f22169b;
        if (vm2 != null) {
            return vm2;
        }
        return null;
    }

    public void onCreate(Bundle bundle) {
        ObjectAnimator objectAnimator;
        super.onCreate(bundle);
        PlaidLoadingView b10 = ((kh) requireActivity()).b();
        if (!(b10 == null || (objectAnimator = b10.f21983d) == null)) {
            objectAnimator.end();
        }
        s activity = getActivity();
        if (activity != null) {
            this.f22169b = (nh) new x0((b1) this, ((qh) activity).a(new f(this))).a(this.f22168a);
            nh b11 = b();
            e eVar = new e(this);
            b11.getClass();
            b11.f22956f = eVar;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.plaid.internal.workflow.panes.WorkflowViewModelFactoryProvider");
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        InputMethodManager inputMethodManager;
        super.onViewCreated(view, bundle);
        Object systemService = view.getContext().getSystemService("input_method");
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        } else {
            inputMethodManager = null;
        }
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new h(this, (kotlin.coroutines.d<? super h>) null), 3, (Object) null);
    }

    public static final boolean a(fh fhVar, Common$LocalAction common$LocalAction, Function1 function1, Function0 function0) {
        fhVar.getClass();
        Common$LocalAction.a actionCase = common$LocalAction.getActionCase();
        int i10 = actionCase == null ? -1 : b.f22171a[actionCase.ordinal()];
        if (i10 == 1) {
            gh ghVar = new gh(function0);
            if (common$LocalAction.hasShowModal()) {
                Common$Modal showModal = common$LocalAction.getShowModal();
                if (showModal == null) {
                    xd.a.b(xd.f23627a, Intrinsics.i("Did not have modal model for ", common$LocalAction), false, 2);
                } else {
                    y1 unused = k.d(v0.a(fhVar.b()), (CoroutineContext) null, (o0) null, new hh(fhVar, showModal, ghVar, (kotlin.coroutines.d<? super hh>) null), 3, (Object) null);
                }
            }
        } else if (i10 == 2) {
            Fragment n02 = fhVar.getChildFragmentManager().n0("PlaidModal");
            if (n02 != null) {
                fhVar.getChildFragmentManager().q().p(n02).j();
            }
        } else if (i10 == 3) {
            s activity = fhVar.getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        } else if (i10 != 4) {
            xd.a.b(xd.f23627a, Intrinsics.i("Unknown localAction: ", common$LocalAction), false, 2);
            return true;
        } else {
            if (function1 != null) {
                function1.invoke(common$LocalAction.getFocusInput());
            }
            if (function1 == null) {
                return true;
            }
        }
        return common$LocalAction.getAlsoSubmitAction();
    }

    public final void a(@NotNull Common$ButtonContent common$ButtonContent, @NotNull Function0<Unit> function0, Function1<? super String, Unit> function1) {
        if (b().a(common$ButtonContent, (Function1<? super Common$LocalAction, Boolean>) new d(this, function1, function0))) {
            function0.invoke();
        }
    }

    public final void a(@NotNull Common$LocalAction common$LocalAction, Function1<? super String, Unit> function1, @NotNull Function0<Unit> function0) {
        if (b().a(common$LocalAction, (Function1<? super Common$LocalAction, Boolean>) new g(this, function1, function0))) {
            function0.invoke();
        }
    }

    public final void a(long j10) {
        y1 unused = k.d(v0.a(b()), (CoroutineContext) null, (o0) null, new i(j10, this, (kotlin.coroutines.d<? super i>) null), 3, (Object) null);
    }
}
