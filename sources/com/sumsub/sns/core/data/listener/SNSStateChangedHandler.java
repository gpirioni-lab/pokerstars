package com.sumsub.sns.core.data.listener;

import com.sumsub.sns.core.data.model.SNSSDKState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/data/listener/SNSStateChangedHandler;", "", "onStateChanged", "", "previousState", "Lcom/sumsub/sns/core/data/model/SNSSDKState;", "currentState", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SNSStateChangedHandler {
    void onStateChanged(@NotNull SNSSDKState sNSSDKState, @NotNull SNSSDKState sNSSDKState2);
}
