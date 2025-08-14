package com.sumsub.sns.presentation.screen;

import com.sumsub.sns.core.data.model.g;
import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H@"}, d2 = {"Lcom/sumsub/sns/core/data/source/dynamic/b$a;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@f(c = "com.sumsub.sns.presentation.screen.SNSAppViewModel$setDefaultSDKState$1$data$1", f = "SNSAppViewModel.kt", l = {}, m = "invokeSuspend")
final class SNSAppViewModel$setDefaultSDKState$1$data$1 extends l implements Function2<b.a, d<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    SNSAppViewModel$setDefaultSDKState$1$data$1(d<? super SNSAppViewModel$setDefaultSDKState$1$data$1> dVar) {
        super(2, dVar);
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        SNSAppViewModel$setDefaultSDKState$1$data$1 sNSAppViewModel$setDefaultSDKState$1$data$1 = new SNSAppViewModel$setDefaultSDKState$1$data$1(dVar);
        sNSAppViewModel$setDefaultSDKState$1$data$1.L$0 = obj;
        return sNSAppViewModel$setDefaultSDKState$1$data$1;
    }

    public final Object invoke(b.a aVar, d<? super Boolean> dVar) {
        return ((SNSAppViewModel$setDefaultSDKState$1$data$1) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        g gVar;
        boolean z10;
        com.sumsub.sns.core.data.source.dynamic.d<g> f10;
        Object unused = d.f();
        if (this.label == 0) {
            u.b(obj);
            b.a aVar = (b.a) this.L$0;
            if (aVar == null || (f10 = aVar.f()) == null) {
                gVar = null;
            } else {
                gVar = f10.d();
            }
            if (gVar == null || aVar.h().d() == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            return kotlin.coroutines.jvm.internal.b.a(z10);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
