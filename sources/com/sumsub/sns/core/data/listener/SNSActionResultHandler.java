package com.sumsub.sns.core.data.listener;

import com.sumsub.sns.core.SNSActionResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/data/listener/SNSActionResultHandler;", "", "onActionResult", "Lcom/sumsub/sns/core/SNSActionResult;", "actionId", "", "actionType", "answer", "allowContinuing", "", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface SNSActionResultHandler {
    @NotNull
    SNSActionResult onActionResult(@NotNull String str, @NotNull String str2, String str3, boolean z10);
}
