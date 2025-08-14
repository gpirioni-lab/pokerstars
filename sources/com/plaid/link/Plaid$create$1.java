package com.plaid.link;

import com.plaid.internal.l4;
import com.plaid.internal.rb;
import com.plaid.internal.sb;
import com.plaid.internal.vb;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.c1;
import ln.i;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 6, 0})
@f(c = "com.plaid.link.Plaid$create$1", f = "Plaid.kt", l = {136, 137}, m = "invokeSuspend")
public final class Plaid$create$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    public final /* synthetic */ boolean $flagSecureOn;
    public final /* synthetic */ String $statusBarColor;
    public int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Plaid$create$1(String str, boolean z10, d<? super Plaid$create$1> dVar) {
        super(2, dVar);
        this.$statusBarColor = str;
        this.$flagSecureOn = z10;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new Plaid$create$1(this.$statusBarColor, this.$flagSecureOn, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((Plaid$create$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.label;
        if (i10 == 0) {
            u.b(obj);
            sb a10 = ((l4) Plaid.getComponent$link_sdk_release()).a();
            String str = this.$statusBarColor;
            this.label = 1;
            if (a10.a(str, this) == f10) {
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
        sb a11 = ((l4) Plaid.getComponent$link_sdk_release()).a();
        boolean z10 = this.$flagSecureOn;
        this.label = 2;
        rb rbVar = a11.f23270b;
        if (rbVar != null) {
            a11.f23270b = rb.a(rbVar, false, (String) null, z10, 3);
        }
        Object g10 = i.g(c1.b(), new vb(a11, z10, (d<? super vb>) null), this);
        if (g10 != d.f()) {
            g10 = Unit.f39065a;
        }
        if (g10 == f10) {
            return f10;
        }
        return Unit.f39065a;
    }
}
