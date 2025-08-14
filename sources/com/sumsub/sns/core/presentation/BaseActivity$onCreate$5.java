package com.sumsub.sns.core.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.a;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class BaseActivity$onCreate$5 extends a implements Function2<S, d<? super Unit>, Object> {
    BaseActivity$onCreate$5(Object obj) {
        super(2, obj, BaseActivity.class, "handleState", "handleState(Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;)V", 4);
    }

    public final Object invoke(@NotNull S s10, @NotNull d<? super Unit> dVar) {
        return ((BaseActivity) this.receiver).handleState(s10);
    }
}
