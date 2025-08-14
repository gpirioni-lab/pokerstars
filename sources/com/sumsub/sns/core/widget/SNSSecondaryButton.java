package com.sumsub.sns.core.widget;

import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.google.android.material.button.MaterialButton;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.theme.b;
import com.sumsub.sns.core.theme.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSSecondaryButton;", "Lcom/google/android/material/button/MaterialButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSSecondaryButton extends MaterialButton {
    public SNSSecondaryButton(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSSecondaryButton(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R$attr.materialButtonOutlinedStyle : i10);
    }

    public SNSSecondaryButton(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        b.g gVar;
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            Map<String, b.g> d10 = customTheme.d();
            if (!(d10 == null || (gVar = d10.get(SNSTypographyElement.SUBTITLE1.getValue())) == null)) {
                Typeface h10 = gVar.h();
                if (h10 != null) {
                    setTypeface(h10);
                }
                setTextSize((float) gVar.g());
            }
            int i11 = 0;
            int[][] iArr = {new int[]{-16842910}, new int[]{16842919}, new int[0]};
            Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT);
            Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT_DISABLED);
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT_HIGHLIGHTED);
            if (!(themeColor == null && themeColor2 == null && themeColor3 == null)) {
                int[] iArr2 = new int[3];
                iArr2[0] = themeColor2 != null ? themeColor2.intValue() : 0;
                iArr2[1] = themeColor3 != null ? themeColor3.intValue() : 0;
                iArr2[2] = themeColor != null ? themeColor.intValue() : 0;
                ColorStateList colorStateList = new ColorStateList(iArr, iArr2);
                setTextColor(colorStateList);
                setStrokeColor(colorStateList);
            }
            Integer themeColor4 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_BACKGROUND);
            Integer themeColor5 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_BACKGROUND_DISABLED);
            Integer themeColor6 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_BACKGROUND_HIGHLIGHTED);
            if (!(themeColor4 == null && themeColor5 == null && themeColor6 == null)) {
                setElevation(0.0f);
                setStateListAnimator((StateListAnimator) null);
                int[] iArr3 = new int[3];
                iArr3[0] = themeColor5 != null ? themeColor5.intValue() : 0;
                iArr3[1] = themeColor6 != null ? themeColor6.intValue() : 0;
                iArr3[2] = themeColor4 != null ? themeColor4.intValue() : i11;
                setBackgroundTintList(new ColorStateList(iArr, iArr3));
            }
            Float metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.BUTTON_CORNER_RADIUS);
            if (metricDimension != null) {
                setCornerRadius((int) metricDimension.floatValue());
            }
            Float metricDimension2 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.BUTTON_BORDER_WIDTH);
            if (metricDimension2 != null) {
                setStrokeWidth((int) metricDimension2.floatValue());
            }
            Float metricDimension3 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.BUTTON_HEIGHT);
            if (metricDimension3 != null) {
                setMinHeight((int) metricDimension3.floatValue());
            }
        }
    }
}
