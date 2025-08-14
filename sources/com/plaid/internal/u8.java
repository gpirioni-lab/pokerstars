package com.plaid.internal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.lifecycle.b1;
import androidx.lifecycle.v0;
import androidx.lifecycle.x0;
import com.plaid.link.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.o0;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/plaid/internal/u8;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class u8 extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    public w8 f23377a;

    @f(c = "com.plaid.internal.workflow.panes.loading.LoadingFragment$onCreateView$1", f = "LoadingFragment.kt", l = {35}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f23378a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ u8 f23379b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ sc f23380c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(u8 u8Var, sc scVar, d<? super a> dVar) {
            super(2, dVar);
            this.f23379b = u8Var;
            this.f23380c = scVar;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f23379b, this.f23380c, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f23379b, this.f23380c, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            int i10;
            Object f10 = d.f();
            int i11 = this.f23378a;
            if (i11 == 0) {
                u.b(obj);
                w8 w8Var = this.f23379b.f23377a;
                sb sbVar = null;
                if (w8Var == null) {
                    w8Var = null;
                }
                this.f23378a = 1;
                sb sbVar2 = w8Var.f23532a;
                if (sbVar2 != null) {
                    sbVar = sbVar2;
                }
                obj = sbVar.a(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i11 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rb rbVar = (rb) obj;
            if (rbVar != null) {
                FrameLayout frameLayout = this.f23380c.f23281a;
                if (rbVar.f23225a) {
                    i10 = 4;
                } else {
                    i10 = 0;
                }
                frameLayout.setVisibility(i10);
            }
            return Unit.f39065a;
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s activity = getActivity();
        if (activity != null) {
            this.f23377a = (w8) new x0((b1) this, ((qh) activity).c()).a(w8.class);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.plaid.internal.workflow.panes.WorkflowViewModelFactoryProvider");
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.plaid_loading_fragment, viewGroup, false);
        if (inflate != null) {
            FrameLayout frameLayout = (FrameLayout) inflate;
            sc scVar = new sc(frameLayout);
            w8 w8Var = this.f23377a;
            if (w8Var == null) {
                w8Var = null;
            }
            y1 unused = k.d(v0.a(w8Var), (CoroutineContext) null, (o0) null, new a(this, scVar, (d<? super a>) null), 3, (Object) null);
            return frameLayout;
        }
        throw new NullPointerException("rootView");
    }
}
