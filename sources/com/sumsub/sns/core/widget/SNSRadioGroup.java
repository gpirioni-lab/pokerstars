package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\bH\u0014J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0012H\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/widget/SNSRadioGroup;", "Landroid/widget/RadioGroup;", "Lcom/sumsub/sns/core/widget/SNSStepStateProvider;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "boxBackground", "Lcom/google/android/material/shape/MaterialShapeDrawable;", "getBoxBackground$idensic_mobile_sdk_ui_release", "()Lcom/google/android/material/shape/MaterialShapeDrawable;", "shapeAppearanceModel", "Lcom/google/android/material/shape/ShapeAppearanceModel;", "stepState", "Lcom/sumsub/sns/core/widget/SNSStepState;", "addView", "", "child", "Landroid/view/View;", "index", "params", "Landroid/view/ViewGroup$LayoutParams;", "getSNSStepState", "onCreateDrawableState", "", "extraSpace", "setSNSStepState", "state", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSRadioGroup extends RadioGroup implements SNSStepStateProvider {
    @NotNull
    private final MaterialShapeDrawable boxBackground;
    @NotNull
    private final ShapeAppearanceModel shapeAppearanceModel;
    private SNSStepState stepState;

    public SNSRadioGroup(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSRadioGroup(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_RadioGroupStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSRadioGroup : i11);
    }

    public void addView(@NotNull View view, int i10, @NotNull ViewGroup.LayoutParams layoutParams) {
        Integer color;
        super.addView(view, i10, layoutParams);
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if ((view instanceof RadioButton) && customTheme != null) {
            SNSColorElement sNSColorElement = SNSColorElement.CONTENT_WEAK;
            d customTheme2 = themeHelper.getCustomTheme();
            if (customTheme2 != null && (color = themeHelper.getColor(customTheme2, sNSColorElement, themeHelper.isDarkTheme(this))) != null) {
                int intValue = color.intValue();
                int[][] iArr = {new int[]{-16842912}, new int[]{16842912}};
                int[] iArr2 = new int[2];
                iArr2[0] = intValue;
                Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.FIELD_TINT);
                if (themeColor != null) {
                    intValue = themeColor.intValue();
                }
                iArr2[1] = intValue;
                ((RadioButton) view).setButtonTintList(new ColorStateList(iArr, iArr2));
            }
        }
    }

    @NotNull
    public final MaterialShapeDrawable getBoxBackground$idensic_mobile_sdk_ui_release() {
        return this.boxBackground;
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

    public void setSNSStepState(@NotNull SNSStepState sNSStepState) {
        if (sNSStepState != this.stepState) {
            this.stepState = sNSStepState;
            this.boxBackground.setState(SNSStepStateKt.getSnsStepStateDrawable(this));
            refreshDrawableState();
        }
    }

    public SNSRadioGroup(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet);
        Float metricDimension;
        Integer color;
        ShapeAppearanceModel build = ShapeAppearanceModel.builder(context, attributeSet, i10, i11).build();
        this.shapeAppearanceModel = build;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(build);
        this.boxBackground = materialShapeDrawable;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSRadioGroup, i10, i11);
        materialShapeDrawable.setFillColor(h.a(obtainStyledAttributes, context, R$styleable.SNSRadioGroup_sns_radioBackgroundColor));
        setBackground(materialShapeDrawable);
        setShowDividers(obtainStyledAttributes.getInt(R$styleable.SNSRadioGroup_android_showDividers, 0));
        setDividerDrawable(obtainStyledAttributes.getDrawable(R$styleable.SNSRadioGroup_android_divider));
        obtainStyledAttributes.recycle();
        int[][] iArr = {new int[]{R$attr.sns_stateInit}, new int[]{R$attr.sns_stateRejected}, new int[0]};
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.FIELD_BACKGROUND_INVALID);
        themeColor = themeColor == null ? themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_CRITICAL) : themeColor;
        if (themeColor != null) {
            materialShapeDrawable.setFillColor(new ColorStateList(iArr, new int[]{0, themeColor.intValue(), 0}));
        }
        SNSColorElement sNSColorElement = SNSColorElement.LIST_SEPARATOR;
        d customTheme = themeHelper.getCustomTheme();
        if (!(customTheme == null || (color = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) == null)) {
            getDividerDrawable().setColorFilter(new PorterDuffColorFilter(color.intValue(), PorterDuff.Mode.SRC));
        }
        SNSMetricElement sNSMetricElement = SNSMetricElement.FIELD_CORNER_RADIUS;
        d customTheme2 = themeHelper.getCustomTheme();
        if (customTheme2 != null && (metricDimension = themeHelper.getMetricDimension(customTheme2, sNSMetricElement)) != null) {
            materialShapeDrawable.setCornerSize(metricDimension.floatValue());
        }
    }
}
