package com.plaid.link;

import android.webkit.WebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@f(c = "com.plaid.link.Plaid$maybeSetWebviewDebugging$2", f = "Plaid.kt", l = {}, m = "invokeSuspend")
public final class Plaid$maybeSetWebviewDebugging$2 extends l implements Function2<m0, d<? super Unit>, Object> {
    public int label;

    public Plaid$maybeSetWebviewDebugging$2(d<? super Plaid$maybeSetWebviewDebugging$2> dVar) {
        super(2, dVar);
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new Plaid$maybeSetWebviewDebugging$2(dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((Plaid$maybeSetWebviewDebugging$2) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            WebView.setWebContentsDebuggingEnabled(true);
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
