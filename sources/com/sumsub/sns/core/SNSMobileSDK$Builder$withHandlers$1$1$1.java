package com.sumsub.sns.core;

import com.sumsub.sns.core.data.listener.SNSErrorHandler;
import com.sumsub.sns.core.data.model.SNSException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/core/SNSMobileSDK$Builder$withHandlers$1$1$1", "Lcom/sumsub/sns/core/data/listener/SNSErrorHandler;", "onError", "", "exception", "Lcom/sumsub/sns/core/data/model/SNSException;", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSMobileSDK$Builder$withHandlers$1$1$1 implements SNSErrorHandler {
    final /* synthetic */ Function1<SNSException, Unit> $it;

    SNSMobileSDK$Builder$withHandlers$1$1$1(Function1<? super SNSException, Unit> function1) {
        this.$it = function1;
    }

    public void onError(@NotNull SNSException sNSException) {
        this.$it.invoke(sNSException);
    }
}
