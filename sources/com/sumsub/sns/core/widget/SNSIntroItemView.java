package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSIntroItemView;", "Lcom/sumsub/sns/core/widget/SNSStepView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSIntroItemView extends SNSStepView {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSIntroItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_IntroItemViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSIntroItemView : i11);
    }

    public SNSIntroItemView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11, (SNSMetricElement) null);
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_SUCCESS);
            Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_CRITICAL);
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_NEUTRAL);
            int[][] iArr = {new int[]{R$attr.sns_stateApproved}, new int[]{R$attr.sns_stateRejected}, new int[0]};
            if (!(themeColor == null || themeColor2 == null || themeColor3 == null)) {
                setTitleTextColor(new ColorStateList(iArr, new int[]{themeColor.intValue(), themeColor2.intValue(), themeColor3.intValue()}));
                setSubtitleTextColor(ColorStateList.valueOf(themeColor3.intValue()));
            }
            Integer themeColor4 = themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_NEUTRAL);
            if (themeColor4 != null) {
                setCardBackgroundColor(ColorStateList.valueOf(themeColor4.intValue()));
            }
            Float metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.CARD_CORNER_RADIUS);
            if (metricDimension != null) {
                setRadius(metricDimension.floatValue());
            }
        }
    }
}
