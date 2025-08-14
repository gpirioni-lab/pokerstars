package com.sumsub.sns.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$dimen;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSThemeMetric$Size;
import com.sumsub.sns.core.theme.b;
import com.sumsub.sns.core.theme.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0014¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSProgressBarView;", "Landroid/widget/ProgressBar;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSProgressBarView extends ProgressBar {
    public SNSProgressBarView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSProgressBarView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R$attr.progressBarStyle : i10);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        b bVar;
        int i12;
        Map<String, b> c10;
        d customTheme = ThemeHelper.INSTANCE.getCustomTheme();
        b.f fVar = null;
        if (customTheme == null || (c10 = customTheme.c()) == null) {
            bVar = null;
        } else {
            bVar = c10.get(SNSMetricElement.ACTIVITY_INDICATOR_STYLE.getValue());
        }
        if (bVar instanceof b.f) {
            fVar = (b.f) bVar;
        }
        if (fVar != null) {
            String b10 = fVar.b();
            if (Intrinsics.a(b10, SNSThemeMetric$Size.LARGE.getValue())) {
                i12 = getResources().getDimensionPixelSize(R$dimen.sns_progress_bar_size_large);
            } else if (Intrinsics.a(b10, SNSThemeMetric$Size.SMALL.getValue())) {
                i12 = getResources().getDimensionPixelSize(R$dimen.sns_progress_bar_size_small);
            } else {
                i12 = getResources().getDimensionPixelSize(R$dimen.sns_progress_bar_size_medium);
            }
            setMeasuredDimension(getPaddingLeft() + i12 + getPaddingRight(), i12 + getPaddingBottom() + getPaddingTop());
            return;
        }
        super.onMeasure(i10, i11);
    }

    public SNSProgressBarView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
