package com.sumsub.sns.core.theme;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&J\u0014\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0002H&J\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0002H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lcom/sumsub/sns/core/theme/SNSTheme;", "", "", "Lcom/sumsub/sns/core/theme/SNSMetricElement;", "Ljava/lang/Object;", "getMetrics", "Lcom/sumsub/sns/core/theme/SNSTypographyElement;", "getFonts", "Lcom/sumsub/sns/core/theme/SNSColorElement;", "getColors", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
@Keep
public interface SNSTheme {
    @NotNull
    Map<SNSColorElement, Object> getColors();

    @NotNull
    Map<SNSTypographyElement, Object> getFonts();

    @NotNull
    Map<SNSMetricElement, Object> getMetrics();
}
