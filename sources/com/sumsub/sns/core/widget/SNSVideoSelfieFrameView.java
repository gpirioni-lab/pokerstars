package com.sumsub.sns.core.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$color;
import com.sumsub.sns.core.R$dimen;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSVideoSelfieFrameView;", "Lcom/sumsub/sns/core/widget/SNSFrameView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSVideoSelfieFrameView extends SNSFrameView {
    public SNSVideoSelfieFrameView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSVideoSelfieFrameView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_FrameViewStyle : i10, (i12 & 8) != 0 ? R$style.SNSVideoSelfieFrameViewStyle : i11);
    }

    public SNSVideoSelfieFrameView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        int i12;
        int i13;
        Integer color;
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_INFO);
        if (themeColor != null) {
            i12 = themeColor.intValue();
        } else if (Build.VERSION.SDK_INT >= 23) {
            i12 = context.getResources().getColor(R$color.sns_color_primary_50, context.getTheme());
        } else {
            i12 = context.getResources().getColor(R$color.sns_color_primary_50);
        }
        Float themeMetricDimension = themeHelper.getThemeMetricDimension(SNSMetricElement.VIEWPORT_BORDER_WIDTH);
        if (themeMetricDimension != null) {
            i13 = (int) themeMetricDimension.floatValue();
        } else {
            i13 = context.getResources().getDimensionPixelSize(R$dimen.sns_viewport_border_width);
        }
        setStroke(i13, i12);
        SNSColorElement sNSColorElement = SNSColorElement.BACKGROUND_COMMON;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null && (color = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) != null) {
            setFillColor(color.intValue());
        }
    }
}
