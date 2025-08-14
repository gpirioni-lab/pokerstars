package com.sumsub.sns.core;

import com.sumsub.sns.core.data.listener.SNSCompleteHandler;
import com.sumsub.sns.core.data.model.SNSCompletionResult;
import com.sumsub.sns.core.data.model.SNSSDKState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/sumsub/sns/core/SNSMobileSDK$Builder$withHandlers$1$3$1", "Lcom/sumsub/sns/core/data/listener/SNSCompleteHandler;", "onComplete", "", "result", "Lcom/sumsub/sns/core/data/model/SNSCompletionResult;", "state", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "idensic-mobile-sdk_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSMobileSDK$Builder$withHandlers$1$3$1 implements SNSCompleteHandler {
    final /* synthetic */ Function2<SNSCompletionResult, SNSSDKState, Unit> $it;

    SNSMobileSDK$Builder$withHandlers$1$3$1(Function2<? super SNSCompletionResult, ? super SNSSDKState, Unit> function2) {
        this.$it = function2;
    }

    public void onComplete(@NotNull SNSCompletionResult sNSCompletionResult, @NotNull SNSSDKState sNSSDKState) {
        this.$it.invoke(sNSCompletionResult, sNSSDKState);
    }
}
