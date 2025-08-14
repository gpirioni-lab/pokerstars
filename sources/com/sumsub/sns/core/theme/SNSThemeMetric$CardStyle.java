package com.sumsub.sns.core.theme;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"com/sumsub/sns/core/theme/SNSThemeMetric$CardStyle", "", "Lcom/sumsub/sns/core/theme/SNSThemeMetric$CardStyle;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "BORDERED", "PLAIN", "DEFAULT", "idensic-mobile-sdk-publicapi_release"}, k = 1, mv = {1, 7, 1})
public enum SNSThemeMetric$CardStyle {
    BORDERED("bordered"),
    PLAIN("plain"),
    DEFAULT(StyleConstants.SystemFontNames.DEFAULT);
    
    @NotNull
    private final String value;

    private SNSThemeMetric$CardStyle(String str) {
        this.value = str;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
