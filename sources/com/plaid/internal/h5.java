package com.plaid.internal;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.m;
import androidx.lifecycle.w;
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

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/plaid/internal/h5;", "Lcom/plaid/internal/fh;", "Lcom/plaid/internal/j5;", "<init>", "()V", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
public final class h5 extends fh<j5> {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f22238e = 0;

    @f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthFragment$onCreate$1", f = "HeadlessOAuthFragment.kt", l = {25}, m = "invokeSuspend")
    public static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        public int f22239a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ h5 f22240b;

        @f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthFragment$onCreate$1$1", f = "HeadlessOAuthFragment.kt", l = {26}, m = "invokeSuspend")
        /* renamed from: com.plaid.internal.h5$a$a  reason: collision with other inner class name */
        public static final class C0327a extends l implements Function2<m0, d<? super Unit>, Object> {

            /* renamed from: a  reason: collision with root package name */
            public int f22241a;

            /* renamed from: b  reason: collision with root package name */
            public final /* synthetic */ h5 f22242b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public C0327a(h5 h5Var, d<? super C0327a> dVar) {
                super(2, dVar);
                this.f22242b = h5Var;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0327a(this.f22242b, dVar);
            }

            public Object invoke(Object obj, Object obj2) {
                m0 m0Var = (m0) obj;
                return new C0327a(this.f22242b, (d) obj2).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f22241a;
                if (i10 == 0) {
                    u.b(obj);
                    h5 h5Var = this.f22242b;
                    int i11 = h5.f22238e;
                    this.f22241a = 1;
                    if (((j5) h5Var.b()).e(this) == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(h5 h5Var, d<? super a> dVar) {
            super(2, dVar);
            this.f22240b = h5Var;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f22240b, dVar);
        }

        public Object invoke(Object obj, Object obj2) {
            m0 m0Var = (m0) obj;
            return new a(this.f22240b, (d) obj2).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f22239a;
            if (i10 == 0) {
                u.b(obj);
                h5 h5Var = this.f22240b;
                m.b bVar = m.b.STARTED;
                C0327a aVar = new C0327a(h5Var, (d<? super C0327a>) null);
                this.f22239a = 1;
                if (RepeatOnLifecycleKt.b(h5Var, bVar, aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    public h5() {
        super(j5.class);
    }

    public nh a(lh lhVar, xa xaVar) {
        return new j5(lhVar, xaVar);
    }

    public void onCreate(Bundle bundle) {
        y1 unused = k.d(w.a(this), (CoroutineContext) null, (o0) null, new a(this, (d<? super a>) null), 3, (Object) null);
        super.onCreate(bundle);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return null;
    }
}
