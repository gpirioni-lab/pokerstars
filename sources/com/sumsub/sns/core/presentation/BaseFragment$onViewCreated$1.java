package com.sumsub.sns.core.presentation;

import com.sumsub.sns.core.presentation.base.SNSViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.a;
import org.jetbrains.annotations.NotNull;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class BaseFragment$onViewCreated$1 extends a implements Function2<SNSViewModel.SNSViewModelEvent, d<? super Unit>, Object> {
    BaseFragment$onViewCreated$1(Object obj) {
        super(2, obj, BaseFragment.class, "handleEvent", "handleEvent(Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;)V", 4);
    }

    public final Object invoke(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent, @NotNull d<? super Unit> dVar) {
        return ((BaseFragment) this.receiver).handleEvent(sNSViewModelEvent);
    }
}
