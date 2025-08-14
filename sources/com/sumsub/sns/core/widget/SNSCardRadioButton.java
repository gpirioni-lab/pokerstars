package com.sumsub.sns.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.RadioButton;
import androidx.core.content.a;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$color;
import com.sumsub.sns.core.R$dimen;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSThemeMetric$CardStyle;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u001d\u0010\r\u001a\u0004\u0018\u00010\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSCardRadioButton;", "Landroid/widget/RadioButton;", "", "cardStyle", "", "setBackground", "Landroid/graphics/drawable/Drawable;", "drawable", "setStartDrawable", "radioDrawable$delegate", "Lsk/m;", "getRadioDrawable", "()Landroid/graphics/drawable/Drawable;", "radioDrawable", "Landroid/graphics/drawable/GradientDrawable;", "backgroundDrawable", "Landroid/graphics/drawable/GradientDrawable;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
@SuppressLint({"AppCompatCustomView"})
public final class SNSCardRadioButton extends RadioButton {
    @NotNull
    private final GradientDrawable backgroundDrawable;
    @NotNull
    private final m radioDrawable$delegate;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSCardRadioButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_cardRadioButtonViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSCardRadioButton : i11);
    }

    private final Drawable getRadioDrawable() {
        return (Drawable) this.radioDrawable$delegate.getValue();
    }

    private final void setBackground(String str) {
        float f10;
        Float metricDimension;
        float f11;
        int i10;
        float f12;
        Float metricDimension2;
        Float metricDimension3;
        int i11 = 0;
        if (Intrinsics.a(str, SNSThemeMetric$CardStyle.BORDERED.getValue())) {
            GradientDrawable gradientDrawable = this.backgroundDrawable;
            ThemeHelper themeHelper = ThemeHelper.INSTANCE;
            Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.CARD_BORDERED_BACKGROUND);
            if (themeColor != null) {
                i11 = themeColor.intValue();
            }
            gradientDrawable.setColor(i11);
            d customTheme = themeHelper.getCustomTheme();
            if (customTheme == null || (metricDimension3 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.CARD_BORDER_WIDTH)) == null) {
                f11 = getResources().getDimension(R$dimen.sns_agreement_card_stroke_width);
            } else {
                f11 = metricDimension3.floatValue();
            }
            int i12 = (int) f11;
            Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_WEAK);
            if (themeColor2 != null) {
                i10 = themeColor2.intValue();
            } else {
                i10 = getResources().getColor(R$color.sns_color_neutral_20);
            }
            gradientDrawable.setStroke(i12, i10);
            d customTheme2 = themeHelper.getCustomTheme();
            if (customTheme2 == null || (metricDimension2 = themeHelper.getMetricDimension(customTheme2, SNSMetricElement.CARD_CORNER_RADIUS)) == null) {
                f12 = getResources().getDimension(R$dimen.sns_agreement_card_corner_radius);
            } else {
                f12 = metricDimension2.floatValue();
            }
            gradientDrawable.setCornerRadius(f12);
            setBackground(this.backgroundDrawable);
        } else if (Intrinsics.a(str, SNSThemeMetric$CardStyle.PLAIN.getValue())) {
            GradientDrawable gradientDrawable2 = this.backgroundDrawable;
            ThemeHelper themeHelper2 = ThemeHelper.INSTANCE;
            Integer themeColor3 = themeHelper2.getThemeColor(this, SNSColorElement.CARD_PLAIN_BACKGROUND);
            if (themeColor3 != null) {
                i11 = themeColor3.intValue();
            }
            gradientDrawable2.setColor(i11);
            d customTheme3 = themeHelper2.getCustomTheme();
            if (customTheme3 == null || (metricDimension = themeHelper2.getMetricDimension(customTheme3, SNSMetricElement.CARD_CORNER_RADIUS)) == null) {
                f10 = getResources().getDimension(R$dimen.sns_agreement_card_corner_radius);
            } else {
                f10 = metricDimension.floatValue();
            }
            gradientDrawable2.setCornerRadius(f10);
            setBackground(this.backgroundDrawable);
        } else {
            setBackground((Drawable) null);
        }
    }

    public final void setStartDrawable(Drawable drawable) {
        setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, getRadioDrawable(), (Drawable) null);
    }

    public SNSCardRadioButton(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i10, i11), attributeSet, i10, i11);
        Integer color;
        this.radioDrawable$delegate = o.a(new SNSCardRadioButton$radioDrawable$2(this, context));
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.backgroundDrawable = gradientDrawable;
        Integer num = null;
        setButtonDrawable((Drawable) null);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.sns_margin_medium);
        setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        setStartDrawable((Drawable) null);
        setCompoundDrawablePadding(getResources().getDimensionPixelSize(R$dimen.sns_margin_small));
        setBackground(gradientDrawable);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSCardRadioButton, i10, i11);
        int i12 = R$styleable.SNSCardRadioButton_sns_cardRadioButtonBackgroundColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            gradientDrawable.setColor(obtainStyledAttributes.getColor(i12, a.getColor(context, 17170445)));
        }
        int i13 = R$styleable.SNSCardRadioButton_sns_cardRadioButtonStrokeColor;
        Integer valueOf = obtainStyledAttributes.hasValue(i13) ? Integer.valueOf(obtainStyledAttributes.getColor(i13, a.getColor(context, 17170445))) : null;
        int i14 = R$styleable.SNSCardRadioButton_sns_cardRadioButtonStrokeWidth;
        num = obtainStyledAttributes.hasValue(i14) ? Integer.valueOf(obtainStyledAttributes.getDimensionPixelSize(i14, 0)) : num;
        if (!(valueOf == null || num == null)) {
            gradientDrawable.setStroke(num.intValue(), valueOf.intValue());
        }
        int i15 = R$styleable.SNSCardRadioButton_sns_cardRadioButtonCornerRadius;
        if (obtainStyledAttributes.hasValue(i15)) {
            gradientDrawable.setCornerRadius((float) obtainStyledAttributes.getDimensionPixelSize(i15, 0));
        }
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            themeHelper.applyTheme(this, SNSTypographyElement.SUBTITLE2, SNSColorElement.CONTENT_STRONG);
            String metricStyle = themeHelper.getMetricStyle(customTheme, SNSMetricElement.AGREEMENT_CARD_STYLE);
            if (metricStyle != null) {
                setBackground(metricStyle);
            }
            SNSColorElement sNSColorElement = SNSColorElement.CONTENT_WEAK;
            d customTheme2 = themeHelper.getCustomTheme();
            if (customTheme2 != null && (color = themeHelper.getColor(customTheme2, sNSColorElement, themeHelper.isDarkTheme(this))) != null) {
                int intValue = color.intValue();
                int[][] iArr = {new int[]{-16842912}, new int[]{16842912}};
                int[] iArr2 = new int[2];
                iArr2[0] = intValue;
                Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.FIELD_TINT);
                iArr2[1] = themeColor != null ? themeColor.intValue() : intValue;
                Drawable radioDrawable = getRadioDrawable();
                if (radioDrawable != null) {
                    radioDrawable.setTintList(new ColorStateList(iArr, iArr2));
                }
            }
        }
    }
}
