package com.plaid.link;

import android.content.Context;
import com.plaid.internal.j8;
import com.plaid.internal.l4;
import com.plaid.internal.m8;
import com.plaid.link.configuration.LinkPublicKeyConfiguration;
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
@f(c = "com.plaid.link.Plaid$setLinkConfiguration$1", f = "Plaid.kt", l = {227, 229}, m = "invokeSuspend")
public final class Plaid$setLinkConfiguration$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ LinkPublicKeyConfiguration $linkConfiguration;
    public final /* synthetic */ String $linkOpenId;
    public int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Plaid$setLinkConfiguration$1(String str, LinkPublicKeyConfiguration linkPublicKeyConfiguration, Context context, d<? super Plaid$setLinkConfiguration$1> dVar) {
        super(2, dVar);
        this.$linkOpenId = str;
        this.$linkConfiguration = linkPublicKeyConfiguration;
        this.$context = context;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new Plaid$setLinkConfiguration$1(this.$linkOpenId, this.$linkConfiguration, this.$context, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((Plaid$setLinkConfiguration$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            m8 g10 = ((l4) Plaid.getComponent$link_sdk_release()).g();
            j8.a aVar = new j8.a(this.$linkOpenId, this.$linkConfiguration);
            this.label = 1;
            if (g10.a(aVar, this) == f10) {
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
        Plaid plaid = Plaid.INSTANCE;
        Context context = this.$context;
        this.label = 2;
        if (plaid.maybeSetWebviewDebugging(context, this) == f10) {
            return f10;
        }
        return Unit.f39065a;
    }
}
