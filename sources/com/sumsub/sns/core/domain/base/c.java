package com.sumsub.sns.core.domain.base;

import com.sumsub.sns.core.domain.model.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u001aw\u0010\t\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00032\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"L", "R", "Lcom/sumsub/sns/core/domain/model/a;", "Lkotlin/Function2;", "Lkotlin/coroutines/d;", "", "", "onError", "onSuccess", "a", "(Lcom/sumsub/sns/core/domain/model/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/d;)Ljava/lang/Object;", "idensic-mobile-sdk-internal-core_release"}, k = 2, mv = {1, 7, 1})
public final class c {
    public static final <L, R> Object a(@NotNull a<? extends L, ? extends R> aVar, @NotNull Function2<? super L, ? super d<? super Unit>, ? extends Object> function2, @NotNull Function2<? super R, ? super d<? super Unit>, ? extends Object> function22, @NotNull d<? super Unit> dVar) {
        if (aVar.b()) {
            Object invoke = function22.invoke(((a.b) aVar).d(), dVar);
            if (invoke == d.f()) {
                return invoke;
            }
            return Unit.f39065a;
        } else if (!aVar.a()) {
            return Unit.f39065a;
        } else {
            Object invoke2 = function2.invoke(((a.C0581a) aVar).d(), dVar);
            if (invoke2 == d.f()) {
                return invoke2;
            }
            return Unit.f39065a;
        }
    }
}
