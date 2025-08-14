package com.plaid.internal;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.google.android.exoplayer2.ExoPlayer;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$LocalizedString;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$Transition;
import com.plaid.internal.core.ui_components.PlaidLoadingView;
import com.plaid.internal.fh;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.j0;
import ln.k2;
import ln.m0;
import ln.w0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.panes.WorkflowPaneFragment$showRisingTide$1", f = "WorkflowPaneFragment.kt", l = {261, 264}, m = "invokeSuspend")
public final class ih extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22394a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pane$Transition.RisingTide f22395b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ fh<nh> f22396c;

    @f(c = "com.plaid.internal.workflow.panes.WorkflowPaneFragment$showRisingTide$1$1", f = "WorkflowPaneFragment.kt", l = {265}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22397a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ fh<nh> f22398b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ List<String> f22399c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(fh<nh> fhVar, List<String> list, d<? super a> dVar) {
            super(2, dVar);
            this.f22398b = fhVar;
            this.f22399c = list;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f22398b, this.f22399c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22398b, this.f22399c, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22397a;
            if (i10 == 0) {
                u.b(obj);
                this.f22397a = 1;
                if (w0.a(500, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            View view = this.f22398b.getView();
            if (view != null) {
                view.setVisibility(8);
            }
            fh<nh> fhVar = this.f22398b;
            fh.a aVar = fh.f22167d;
            PlaidLoadingView b10 = ((kh) fhVar.requireActivity()).b();
            if (b10 != null) {
                List<String> list = this.f22399c;
                int i11 = PlaidLoadingView.f21979e;
                b10.a(0, 100, 0, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, list, b10.f21980a);
            }
            return Unit.f39065a;
        }
    }

    @f(c = "com.plaid.internal.workflow.panes.WorkflowPaneFragment$showRisingTide$1$messagesList$1", f = "WorkflowPaneFragment.kt", l = {}, m = "invokeSuspend")
    public static final class b extends l implements Function2<m0, d<? super List<? extends String>>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Pane$Transition.RisingTide f22400a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ fh<nh> f22401b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(Pane$Transition.RisingTide risingTide, fh<nh> fhVar, d<? super b> dVar) {
            super(2, dVar);
            this.f22400a = risingTide;
            this.f22401b = fhVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f22400a, this.f22401b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new b(this.f22400a, this.f22401b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            Object unused = d.f();
            u.b(obj);
            List<Common$LocalizedString> messagesList = this.f22400a.getMessagesList();
            fh<nh> fhVar = this.f22401b;
            ArrayList arrayList = new ArrayList(s.u(messagesList, 10));
            for (Common$LocalizedString common$LocalizedString : messagesList) {
                Resources resources = fhVar.getResources();
                Context context = fhVar.getContext();
                if (context == null) {
                    str = null;
                } else {
                    str = context.getPackageName();
                }
                arrayList.add(g9.a(common$LocalizedString, resources, str, 0, 4));
            }
            return arrayList;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ih(Pane$Transition.RisingTide risingTide, fh<nh> fhVar, d<? super ih> dVar) {
        super(2, dVar);
        this.f22395b = risingTide;
        this.f22396c = fhVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new ih(this.f22395b, this.f22396c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new ih(this.f22395b, this.f22396c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f22394a;
        if (i10 == 0) {
            u.b(obj);
            j0 b10 = c1.b();
            b bVar = new b(this.f22395b, this.f22396c, (d<? super b>) null);
            this.f22394a = 1;
            obj = i.g(b10, bVar, this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else if (i10 == 2) {
            u.b(obj);
            return Unit.f39065a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        k2 c10 = c1.c();
        a aVar = new a(this.f22396c, (List) obj, (d<? super a>) null);
        this.f22394a = 2;
        if (i.g(c10, aVar, this) == f10) {
            return f10;
        }
        return Unit.f39065a;
    }
}
