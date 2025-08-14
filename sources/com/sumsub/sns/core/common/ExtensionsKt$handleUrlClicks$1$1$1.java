package com.sumsub.sns.core.common;

import android.text.style.URLSpan;
import android.view.View;
import com.sumsub.sns.core.presentation.base.text.span.URLSpanNoUnderline;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/sumsub/sns/core/common/ExtensionsKt$handleUrlClicks$1$1$1", "Lcom/sumsub/sns/core/presentation/base/text/span/URLSpanNoUnderline;", "onClick", "", "widget", "Landroid/view/View;", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ExtensionsKt$handleUrlClicks$1$1$1 extends URLSpanNoUnderline {
    final /* synthetic */ URLSpan $it;
    final /* synthetic */ Function1<String, Unit> $onClicked;

    ExtensionsKt$handleUrlClicks$1$1$1(Function1<? super String, Unit> function1, URLSpan uRLSpan) {
        this.$onClicked = function1;
        this.$it = uRLSpan;
    }

    public void onClick(@NotNull View view) {
        Function1<String, Unit> function1 = this.$onClicked;
        if (function1 != null) {
            function1.invoke(this.$it.getURL());
        }
    }
}
