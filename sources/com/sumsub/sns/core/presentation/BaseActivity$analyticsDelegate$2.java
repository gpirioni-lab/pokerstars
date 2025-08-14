package com.sumsub.sns.core.presentation;

import com.sumsub.sns.core.analytics.c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelState;", "S", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel;", "VM", "Lcom/sumsub/sns/core/analytics/c;", "invoke", "()Lcom/sumsub/sns/core/analytics/c;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class BaseActivity$analyticsDelegate$2 extends t implements Function0<c> {
    final /* synthetic */ BaseActivity<S, VM> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseActivity$analyticsDelegate$2(BaseActivity<S, VM> baseActivity) {
        super(0);
        this.this$0 = baseActivity;
    }

    @NotNull
    public final c invoke() {
        return new c(this.this$0.getScreen(), this.this$0.getOpenPayload(), this.this$0.getAppearPayload(), this.this$0.getClosePayload(), this.this$0.getCancelPayload());
    }
}
