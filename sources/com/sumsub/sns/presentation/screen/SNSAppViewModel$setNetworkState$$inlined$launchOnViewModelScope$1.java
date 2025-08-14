package com.sumsub.sns.presentation.screen;

import com.sumsub.log.c;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;
import wg.a;

@Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "T", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1", f = "SNSAppViewModel.kt", l = {}, m = "invokeSuspend")
public final class SNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1 extends l implements Function2<m0, d<? super Unit>, Object> {
    final /* synthetic */ String $networkType$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SNSAppViewModel this$0;
    final /* synthetic */ SNSViewModel this$0$inline_fun;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1(SNSViewModel sNSViewModel, d dVar, SNSAppViewModel sNSAppViewModel, String str) {
        super(2, dVar);
        this.this$0$inline_fun = sNSViewModel;
        this.this$0 = sNSAppViewModel;
        this.$networkType$inlined = str;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1 sNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1 = new SNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1(this.this$0$inline_fun, dVar, this.this$0, this.$networkType$inlined);
        sNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1.L$0 = obj;
        return sNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1;
    }

    public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
        return ((SNSAppViewModel$setNetworkState$$inlined$launchOnViewModelScope$1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            m0 m0Var = (m0) this.L$0;
            try {
                this.this$0.settingsRepository.a(this.$networkType$inlined);
            } catch (CancellationException unused2) {
                a.a(com.sumsub.log.a.f32454a, c.a(m0Var), "CancellationException happened", (Throwable) null, 4, (Object) null);
            } catch (Exception e10) {
                SNSViewModel.throwError$default(this.this$0$inline_fun, e10, (Object) null, 2, (Object) null);
            }
            return Unit.f39065a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
