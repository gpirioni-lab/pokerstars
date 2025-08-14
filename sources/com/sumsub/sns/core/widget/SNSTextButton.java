package com.sumsub.sns.core.widget;

import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import androidx.core.content.a;
import androidx.core.widget.t;
import com.google.android.material.button.MaterialButton;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.theme.b;
import com.sumsub.sns.core.theme.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSTextButton;", "Lcom/google/android/material/button/MaterialButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSTextButton extends MaterialButton {
    public SNSTextButton(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSTextButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_TextButtonStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSTextView_TextButton : i11);
    }

    public SNSTextButton(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        b.g gVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSTextButton, i10, i11);
        int i12 = R$styleable.SNSTextButton_android_textAppearance;
        int i13 = 0;
        if (obtainStyledAttributes.hasValue(i12)) {
            t.p(this, obtainStyledAttributes.getResourceId(i12, 0));
        }
        int i14 = R$styleable.SNSTextButton_android_gravity;
        if (obtainStyledAttributes.hasValue(i14)) {
            setGravity(obtainStyledAttributes.getInteger(i14, 17));
        }
        int i15 = R$styleable.SNSTextButton_android_minHeight;
        if (obtainStyledAttributes.hasValue(i15)) {
            setMinHeight(obtainStyledAttributes.getDimensionPixelSize(i15, 0));
        }
        int i16 = R$styleable.SNSTextButton_backgroundTint;
        if (obtainStyledAttributes.hasValue(i16)) {
            setBackgroundTintList(h.a(obtainStyledAttributes, context, i16));
        }
        int i17 = R$styleable.SNSTextButton_rippleColor;
        if (obtainStyledAttributes.hasValue(i17)) {
            setRippleColor(h.a(obtainStyledAttributes, context, i17));
        }
        int i18 = R$styleable.SNSTextButton_android_paddingLeft;
        if (obtainStyledAttributes.hasValue(i18)) {
            setPadding(obtainStyledAttributes.getDimensionPixelSize(i18, getPaddingLeft()), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        int i19 = R$styleable.SNSTextButton_android_paddingRight;
        if (obtainStyledAttributes.hasValue(i19)) {
            setPadding(getPaddingLeft(), getPaddingTop(), obtainStyledAttributes.getDimensionPixelSize(i19, getPaddingRight()), getPaddingBottom());
        }
        int i20 = R$styleable.SNSTextButton_android_textColor;
        if (obtainStyledAttributes.hasValue(i20)) {
            setTextColor(obtainStyledAttributes.getColor(i20, a.getColor(context, 17170443)));
        }
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            Map<String, b.g> d10 = customTheme.d();
            if (!(d10 == null || (gVar = d10.get(SNSTypographyElement.SUBTITLE2.getValue())) == null)) {
                Typeface h10 = gVar.h();
                if (h10 != null) {
                    setTypeface(h10);
                }
                setTextSize((float) gVar.g());
            }
            int[][] iArr = {new int[]{-16842910}, new int[]{16842919}, new int[0]};
            Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT);
            Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT_DISABLED);
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT_HIGHLIGHTED);
            if (!(themeColor == null && themeColor2 == null && themeColor3 == null)) {
                int[] iArr2 = new int[3];
                iArr2[0] = themeColor2 != null ? themeColor2.intValue() : 0;
                iArr2[1] = themeColor3 != null ? themeColor3.intValue() : 0;
                iArr2[2] = themeColor != null ? themeColor.intValue() : 0;
                setTextColor(new ColorStateList(iArr, iArr2));
            }
            setElevation(0.0f);
            setStateListAnimator((StateListAnimator) null);
            Integer themeColor4 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_BACKGROUND);
            Integer themeColor5 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_BACKGROUND_DISABLED);
            Integer themeColor6 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_BACKGROUND_HIGHLIGHTED);
            if (!(themeColor4 == null && themeColor5 == null && themeColor6 == null)) {
                int[] iArr3 = new int[3];
                iArr3[0] = themeColor5 != null ? themeColor5.intValue() : 0;
                iArr3[1] = themeColor6 != null ? themeColor6.intValue() : 0;
                iArr3[2] = themeColor4 != null ? themeColor4.intValue() : i13;
                setBackgroundTintList(new ColorStateList(iArr, iArr3));
            }
            Float metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.BUTTON_HEIGHT);
            if (metricDimension != null) {
                setMinHeight((int) metricDimension.floatValue());
            }
            Float metricDimension2 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.BUTTON_CORNER_RADIUS);
            if (metricDimension2 != null) {
                setCornerRadius((int) metricDimension2.floatValue());
            }
        }
    }
}
