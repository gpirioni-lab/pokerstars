package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.OauthPane$OAuthPane;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.panes.oauth.OAuthViewModel$initiateOAuth$1", f = "OAuthViewModel.kt", l = {109}, m = "invokeSuspend")
public final class u9 extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23381a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t9 f23382b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OauthPane$OAuthPane.Rendering f23383c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public u9(t9 t9Var, OauthPane$OAuthPane.Rendering rendering, d<? super u9> dVar) {
        super(2, dVar);
        this.f23382b = t9Var;
        this.f23383c = rendering;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new u9(this.f23382b, this.f23383c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new u9(this.f23382b, this.f23383c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f23381a;
        if (i10 == 0) {
            u.b(obj);
            d9 c10 = this.f23382b.c();
            String str = this.f23382b.f22951a.f22775b;
            String loginUri = this.f23383c.getLoginUri();
            this.f23381a = 1;
            if (c10.a(str, "login_url", loginUri, this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f23382b.b().a(this.f23383c.getLoginUri());
        return Unit.f39065a;
    }
}
