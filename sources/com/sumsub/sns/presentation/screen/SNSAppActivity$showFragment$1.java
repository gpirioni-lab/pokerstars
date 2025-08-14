package com.sumsub.sns.presentation.screen;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s0;
import com.sumsub.log.a;
import com.sumsub.log.c;
import com.sumsub.sns.R$id;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppActivity$showFragment$1", f = "SNSAppActivity.kt", l = {}, m = "invokeSuspend")
final class SNSAppActivity$showFragment$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ String $tag;
    int label;
    final /* synthetic */ SNSAppActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SNSAppActivity$showFragment$1(SNSAppActivity sNSAppActivity, String str, Fragment fragment, d<? super SNSAppActivity$showFragment$1> dVar) {
        super(2, dVar);
        this.this$0 = sNSAppActivity;
        this.$tag = str;
        this.$fragment = fragment;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new SNSAppActivity$showFragment$1(this.this$0, this.$tag, this.$fragment, dVar);
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppActivity$showFragment$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            this.this$0.getSupportFragmentManager().i0();
            Fragment n02 = this.this$0.getSupportFragmentManager().n0(this.$tag);
            boolean z10 = true;
            if (n02 == null || !n02.isAdded()) {
                z10 = false;
            }
            if (z10) {
                a aVar = a.f32454a;
                String a10 = c.a(this.this$0);
                wg.a.c(aVar, a10, "Fragment with tag = " + this.$tag + " is already added", (Throwable) null, 4, (Object) null);
                return Unit.f39065a;
            }
            FragmentManager supportFragmentManager = this.this$0.getSupportFragmentManager();
            Fragment fragment = this.$fragment;
            String str = this.$tag;
            s0 q10 = supportFragmentManager.q();
            q10.c(R$id.sns_container, fragment, str);
            q10.h(str);
            q10.i();
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
