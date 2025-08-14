package com.sumsub.sns.core.presentation.base;

import com.sumsub.log.c;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;
import ln.k0;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\t"}, d2 = {"com/sumsub/sns/core/presentation/base/SNSViewModel$prepare$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lln/k0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "kotlinx-coroutines-core"}, k = 1, mv = {1, 7, 1})
public final class SNSViewModel$prepare$$inlined$CoroutineExceptionHandler$1 extends a implements k0 {
    final /* synthetic */ SNSViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSViewModel$prepare$$inlined$CoroutineExceptionHandler$1(k0.a aVar, SNSViewModel sNSViewModel) {
        super(aVar);
        this.this$0 = sNSViewModel;
    }

    public void handleException(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = c.a(this.this$0);
        wg.a.d(aVar, a10, "prepare error: " + th2, (Throwable) null, 4, (Object) null);
        SNSViewModel.throwError$default(this.this$0, th2, (Object) null, 2, (Object) null);
    }
}
