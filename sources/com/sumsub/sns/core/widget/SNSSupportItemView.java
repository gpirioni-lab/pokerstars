package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSThemeMetric$CardStyle;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSSupportItemView;", "Lcom/sumsub/sns/core/widget/SNSStepView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSSupportItemView extends SNSStepView {
    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSSupportItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_SupportItemViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSSupportItemView : i11);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSSupportItemView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11, (SNSMetricElement) null);
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            int i18 = R$attr.sns_stateInit;
            int i19 = R$attr.sns_statePending;
            int i20 = R$attr.sns_stateApproved;
            int i21 = R$attr.sns_stateRejected;
            int i22 = R$attr.sns_stateProcessing;
            int[][] iArr = {new int[]{i18}, new int[]{i19}, new int[]{i20}, new int[]{i21}, new int[]{i22}, new int[0]};
            ColorStateList cardBackgroundColor = getCardBackgroundColor();
            SNSColorElement sNSColorElement = SNSColorElement.BACKGROUND_NEUTRAL;
            Integer themeColor = themeHelper.getThemeColor(this, sNSColorElement);
            if (themeColor != null) {
                i12 = themeColor.intValue();
            } else {
                i12 = cardBackgroundColor.getColorForState(new int[]{i18}, -65281);
            }
            SNSColorElement sNSColorElement2 = SNSColorElement.BACKGROUND_WARNING;
            Integer themeColor2 = themeHelper.getThemeColor(this, sNSColorElement2);
            if (themeColor2 != null) {
                i13 = themeColor2.intValue();
            } else {
                i13 = cardBackgroundColor.getColorForState(new int[]{i19}, -65281);
            }
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_SUCCESS);
            if (themeColor3 != null) {
                i14 = themeColor3.intValue();
            } else {
                i14 = cardBackgroundColor.getColorForState(new int[]{i20}, -65281);
            }
            Integer themeColor4 = themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_CRITICAL);
            if (themeColor4 != null) {
                i15 = themeColor4.intValue();
            } else {
                i15 = cardBackgroundColor.getColorForState(new int[]{i21}, -65281);
            }
            Integer themeColor5 = themeHelper.getThemeColor(this, sNSColorElement2);
            if (themeColor5 != null) {
                i16 = themeColor5.intValue();
            } else {
                i16 = cardBackgroundColor.getColorForState(new int[]{i22}, -65281);
            }
            Integer themeColor6 = themeHelper.getThemeColor(this, sNSColorElement);
            if (themeColor6 != null) {
                i17 = themeColor6.intValue();
            } else {
                i17 = cardBackgroundColor.getDefaultColor();
            }
            int[] iArr2 = {i12, i13, i14, i15, i16, i17};
            Float metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.CARD_CORNER_RADIUS);
            if (metricDimension != null) {
                setRadius(metricDimension.floatValue());
            }
            String metricStyle = themeHelper.getMetricStyle(customTheme, SNSMetricElement.SUPPORT_ITEM_CARD_STYLE);
            Unit unit = null;
            if (Intrinsics.a(metricStyle, SNSThemeMetric$CardStyle.BORDERED.getValue())) {
                Float metricDimension2 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.CARD_BORDER_WIDTH);
                setStrokeWidth(metricDimension2 != null ? (int) metricDimension2.floatValue() : 0);
                setStrokeColor(new ColorStateList(iArr, iArr2));
                Integer themeColor7 = themeHelper.getThemeColor(this, SNSColorElement.CARD_BORDERED_BACKGROUND);
                if (themeColor7 != null) {
                    int intValue = themeColor7.intValue();
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(getRadius());
                    gradientDrawable.setColor(intValue);
                    setBackground(gradientDrawable);
                    unit = Unit.f39065a;
                }
                if (unit == null) {
                    setBackgroundColor(0);
                }
            } else if (Intrinsics.a(metricStyle, SNSThemeMetric$CardStyle.PLAIN.getValue())) {
                setStrokeWidth(0);
                Integer themeColor8 = themeHelper.getThemeColor(this, SNSColorElement.CARD_PLAIN_BACKGROUND);
                if (themeColor8 != null) {
                    int intValue2 = themeColor8.intValue();
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setCornerRadius(getRadius());
                    gradientDrawable2.setColor(intValue2);
                    setBackground(gradientDrawable2);
                    unit = Unit.f39065a;
                }
                if (unit == null) {
                    setBackgroundColor(0);
                }
            } else {
                setStrokeWidth(0);
                setCardBackgroundColor(new ColorStateList(iArr, iArr2));
            }
        }
    }
}
