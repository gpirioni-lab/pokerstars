package com.sumsub.sns.core.analytics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0010\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/analytics/h;", "", "Lcom/sumsub/sns/core/analytics/SdkEvent;", "event", "Lcom/sumsub/sns/core/analytics/j;", "a", "Lcom/sumsub/sns/core/analytics/Screen;", "screen", "Lcom/sumsub/sns/core/analytics/n;", "Lcom/sumsub/sns/core/analytics/Action;", "action", "Lcom/sumsub/sns/core/analytics/a;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public interface h {
    @NotNull
    a a(@NotNull Action action);

    @NotNull
    j a(@NotNull SdkEvent sdkEvent);

    @NotNull
    n a(@NotNull Screen screen);
}
