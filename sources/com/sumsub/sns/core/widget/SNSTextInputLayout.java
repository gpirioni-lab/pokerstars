package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bH\u0014J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0014J\u0012\u0010\"\u001a\u00020\u00152\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u0013H\u0016R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\r\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u000e\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSTextInputLayout;", "Lcom/google/android/material/textfield/TextInputLayout;", "Lcom/sumsub/sns/core/widget/SNSStepStateProvider;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "backgroundColorError", "Ljava/lang/Integer;", "backgroundColorNormal", "editorBackgroundColor", "Landroid/content/res/ColorStateList;", "errorColor", "hintColor", "stepState", "Lcom/sumsub/sns/core/widget/SNSStepState;", "addView", "", "child", "Landroid/view/View;", "index", "params", "Landroid/view/ViewGroup$LayoutParams;", "getSNSStepState", "onCreateDrawableState", "", "extraSpace", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "setError", "errorText", "", "setSNSStepState", "state", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSTextInputLayout extends TextInputLayout implements SNSStepStateProvider {
    private Integer backgroundColorError;
    private Integer backgroundColorNormal;
    @NotNull
    private final ColorStateList editorBackgroundColor;
    @NotNull
    private final ColorStateList errorColor;
    private Integer hintColor;
    private SNSStepState stepState;

    public SNSTextInputLayout(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSTextInputLayout(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_TextInputLayoutStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSTextInputLayout : i11);
    }

    public void addView(@NotNull View view, int i10, @NotNull ViewGroup.LayoutParams layoutParams) {
        Integer color;
        EditText editText;
        Drawable a10;
        super.addView(view, i10, layoutParams);
        if (view instanceof EditText) {
            EditText editText2 = getEditText();
            if (editText2 != null) {
                ThemeHelper.INSTANCE.applyTheme(editText2, SNSTypographyElement.SUBTITLE2, SNSColorElement.FIELD_CONTENT);
            }
            ThemeHelper themeHelper = ThemeHelper.INSTANCE;
            SNSColorElement sNSColorElement = SNSColorElement.FIELD_TINT;
            d customTheme = themeHelper.getCustomTheme();
            if (customTheme != null && (color = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) != null) {
                int intValue = color.intValue();
                if (!(Build.VERSION.SDK_INT < 29 || (editText = getEditText()) == null || (a10 = editText.getTextCursorDrawable()) == null)) {
                    a10.setTint(intValue);
                }
                EditText editText3 = getEditText();
                if (editText3 != null) {
                    editText3.setHighlightColor(intValue);
                }
            }
        }
    }

    @NotNull
    public SNSStepState getSNSStepState() {
        SNSStepState sNSStepState = this.stepState;
        return sNSStepState == null ? SNSStepState.INIT : sNSStepState;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public int[] onCreateDrawableState(int i10) {
        return View.mergeDrawableStates(super.onCreateDrawableState(i10 + 1), this.stepState != null ? SNSStepStateKt.getSnsStepStateDrawable(this) : new int[]{R$attr.sns_stateInit});
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        Float f10;
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            f10 = themeHelper.getMetricDimension(customTheme, SNSMetricElement.FIELD_HEIGHT);
        } else {
            f10 = null;
        }
        if (f10 != null) {
            EditText editText = getEditText();
            if (editText != null) {
                editText.setHeight((int) f10.floatValue());
            }
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec((int) f10.floatValue(), 0));
            return;
        }
        super.onMeasure(i10, i11);
    }

    public void setError(CharSequence charSequence) {
        boolean z10;
        SNSStepState sNSStepState;
        Integer num;
        boolean z11;
        super.setError(charSequence);
        boolean z12 = false;
        if (charSequence == null || r.E(charSequence)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            sNSStepState = SNSStepState.INIT;
        } else {
            sNSStepState = SNSStepState.REJECTED;
        }
        setSNSStepState(sNSStepState);
        if (charSequence != null) {
            if (charSequence.length() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                z12 = true;
            }
        }
        if (z12) {
            num = this.backgroundColorError;
        } else {
            num = this.backgroundColorNormal;
        }
        if (num != null) {
            setBoxBackgroundColor(num.intValue());
        }
        setErrorTextColor(this.errorColor);
        Integer num2 = this.hintColor;
        if (num2 != null) {
            int intValue = num2.intValue();
            EditText editText = getEditText();
            if (editText != null) {
                editText.setHintTextColor(intValue);
            }
        }
    }

    public void setSNSStepState(@NotNull SNSStepState sNSStepState) {
        if (sNSStepState != this.stepState) {
            this.stepState = sNSStepState;
            setBoxBackgroundColor(this.editorBackgroundColor.getColorForState(SNSStepStateKt.getSnsStepStateDrawable(this), getBoxBackgroundColor()));
            refreshDrawableState();
        }
    }

    public SNSTextInputLayout(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        ColorStateList colorStateList;
        Float metricDimension;
        Integer color;
        Integer color2;
        Integer color3;
        this.stepState = SNSStepState.INIT;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSTextInputLayout, i10, i11);
        int i12 = R$styleable.SNSTextInputLayout_sns_editorBackgroundColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            colorStateList = h.a(obtainStyledAttributes, context, i12);
        } else {
            colorStateList = ColorStateList.valueOf(getBoxBackgroundColor());
        }
        this.editorBackgroundColor = colorStateList;
        obtainStyledAttributes.recycle();
        this.errorColor = ColorStateList.valueOf(h.a(context, R$attr.colorOnError));
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        SNSColorElement sNSColorElement = SNSColorElement.CONTENT_WEAK;
        d customTheme = themeHelper.getCustomTheme();
        if (!(customTheme == null || (color3 = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) == null)) {
            int intValue = color3.intValue();
            setEndIconTintList(ColorStateList.valueOf(intValue));
            setStartIconTintList(ColorStateList.valueOf(intValue));
        }
        SNSColorElement sNSColorElement2 = SNSColorElement.FIELD_BACKGROUND;
        d customTheme2 = themeHelper.getCustomTheme();
        if (!(customTheme2 == null || (color2 = themeHelper.getColor(customTheme2, sNSColorElement2, themeHelper.isDarkTheme(this))) == null)) {
            int intValue2 = color2.intValue();
            this.backgroundColorNormal = Integer.valueOf(intValue2);
            setBoxBackgroundColor(intValue2);
        }
        Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.FIELD_BACKGROUND_INVALID);
        themeColor = themeColor == null ? themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_CRITICAL) : themeColor;
        if (themeColor != null) {
            this.backgroundColorError = Integer.valueOf(themeColor.intValue());
        }
        Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.FIELD_BORDER);
        Float themeMetricDimension = themeHelper.getThemeMetricDimension(SNSMetricElement.FIELD_BORDER_WIDTH);
        int floatValue = themeMetricDimension != null ? (int) themeMetricDimension.floatValue() : 0;
        if (themeColor2 != null && floatValue > 0) {
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.FIELD_BORDER_FOCUSED);
            int intValue3 = themeColor3 != null ? themeColor3.intValue() : themeColor2.intValue();
            Integer themeColor4 = themeHelper.getThemeColor(this, SNSColorElement.FIELD_BORDER_DISABLED);
            setBoxStrokeColorStateList(new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{16842908}, new int[0]}, new int[]{themeColor4 != null ? themeColor4.intValue() : themeColor2.intValue(), intValue3, themeColor2.intValue()}));
            setBoxStrokeWidth(floatValue);
            setBoxStrokeWidthFocused(floatValue);
        }
        SNSColorElement sNSColorElement3 = SNSColorElement.FIELD_PLACEHOLDER;
        d customTheme3 = themeHelper.getCustomTheme();
        if (!(customTheme3 == null || (color = themeHelper.getColor(customTheme3, sNSColorElement3, themeHelper.isDarkTheme(this))) == null)) {
            this.hintColor = Integer.valueOf(color.intValue());
        }
        SNSMetricElement sNSMetricElement = SNSMetricElement.FIELD_CORNER_RADIUS;
        d customTheme4 = themeHelper.getCustomTheme();
        if (customTheme4 != null && (metricDimension = themeHelper.getMetricDimension(customTheme4, sNSMetricElement)) != null) {
            float floatValue2 = metricDimension.floatValue();
            setBoxCornerRadii(floatValue2, floatValue2, floatValue2, floatValue2);
        }
    }
}
