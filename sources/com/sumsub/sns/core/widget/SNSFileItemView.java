package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$dimen;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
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

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\bH\u0014J\u0010\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\"J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u0015H\u0016J\u0010\u0010%\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(R\u0014\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSFileItemView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/sumsub/sns/core/widget/SNSStepStateProvider;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "boxBackground", "Lcom/google/android/material/shape/MaterialShapeDrawable;", "getBoxBackground$idensic_mobile_sdk_ui_release", "()Lcom/google/android/material/shape/MaterialShapeDrawable;", "ivEndIcon", "Landroid/widget/ImageView;", "ivStartIcon", "shapeAppearanceModel", "Lcom/google/android/material/shape/ShapeAppearanceModel;", "stepState", "Lcom/sumsub/sns/core/widget/SNSStepState;", "tvText", "Landroid/widget/TextView;", "getSNSStepState", "onCreateDrawableState", "", "extraSpace", "setEndIcon", "", "icon", "Landroid/graphics/drawable/Drawable;", "setEndIconClickListener", "listener", "Landroid/view/View$OnClickListener;", "setSNSStepState", "state", "setStartIcon", "setText", "text", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSFileItemView extends ConstraintLayout implements SNSStepStateProvider {
    @NotNull
    private final MaterialShapeDrawable boxBackground;
    private final ImageView ivEndIcon;
    private final ImageView ivStartIcon;
    @NotNull
    private final ShapeAppearanceModel shapeAppearanceModel;
    private SNSStepState stepState;
    private final TextView tvText;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSFileItemView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_fileItemViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSFileItemView : i11);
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

    public final void setEndIcon(Drawable drawable) {
        int i10;
        ImageView imageView = this.ivEndIcon;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
            if (drawable != null) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    public final void setEndIconClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.ivEndIcon;
        if (imageView != null) {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setSNSStepState(@NotNull SNSStepState sNSStepState) {
        if (sNSStepState != this.stepState) {
            this.stepState = sNSStepState;
            getBackground().setState(SNSStepStateKt.getSnsStepStateDrawable(this));
            refreshDrawableState();
        }
    }

    public final void setStartIcon(Drawable drawable) {
        ImageView imageView = this.ivStartIcon;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public final void setText(CharSequence charSequence) {
        TextView textView = this.tvText;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SNSFileItemView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        Integer color;
        float f10;
        Context context2 = context;
        ShapeAppearanceModel build = ShapeAppearanceModel.builder(context, attributeSet, i10, i11).build();
        this.shapeAppearanceModel = build;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(build);
        this.boxBackground = materialShapeDrawable;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.SNSFileItemView, i10, i11);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSFileItemView_sns_fileItemViewLayout, R$layout.sns_layout_questionnaire_file), this, true);
        ImageView imageView = (ImageView) findViewById(R$id.sns_start_icon);
        this.ivStartIcon = imageView;
        int i12 = R$styleable.SNSFileItemView_sns_startIconTint;
        if (obtainStyledAttributes.hasValue(i12) && imageView != null) {
            imageView.setImageTintList(h.a(obtainStyledAttributes, context2, i12));
        }
        ImageView imageView2 = (ImageView) findViewById(R$id.sns_end_icon);
        this.ivEndIcon = imageView2;
        int i13 = R$styleable.SNSFileItemView_sns_endIconTint;
        if (obtainStyledAttributes.hasValue(i13) && imageView2 != null) {
            imageView2.setImageTintList(h.a(obtainStyledAttributes, context2, i13));
        }
        TextView textView = (TextView) findViewById(R$id.sns_text);
        this.tvText = textView;
        int i14 = R$styleable.SNSFileItemView_android_textColor;
        if (obtainStyledAttributes.hasValue(i14) && textView != null) {
            textView.setTextColor(h.a(obtainStyledAttributes, context2, i14));
        }
        int i15 = R$styleable.SNSFileItemView_boxBackgroundColor;
        if (obtainStyledAttributes.hasValue(i15)) {
            materialShapeDrawable.setFillColor(h.a(obtainStyledAttributes, context2, i15));
        }
        int i16 = R$styleable.SNSFileItemView_boxStrokeColor;
        if (obtainStyledAttributes.hasValue(i16)) {
            materialShapeDrawable.setStrokeColor(h.a(obtainStyledAttributes, context2, i16));
        }
        int i17 = R$styleable.SNSFileItemView_boxStrokeWidth;
        if (obtainStyledAttributes.hasValue(i17)) {
            materialShapeDrawable.setStrokeWidth(obtainStyledAttributes.getDimension(i17, 0.0f));
        }
        int i18 = R$styleable.SNSFileItemView_background;
        setBackground(obtainStyledAttributes.hasValue(i18) ? obtainStyledAttributes.getDrawable(i18) : materialShapeDrawable);
        obtainStyledAttributes.recycle();
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.FIELD_BACKGROUND);
            Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.FIELD_BACKGROUND_INVALID);
            themeColor2 = themeColor2 == null ? themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_CRITICAL) : themeColor2;
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.CONTENT_WEAK);
            Float metricDimension = themeHelper.getMetricDimension(customTheme, SNSMetricElement.FIELD_CORNER_RADIUS);
            if (!(themeColor == null && themeColor3 == null && metricDimension == null)) {
                int[][] iArr = {new int[]{R$attr.sns_stateInit}, new int[]{R$attr.sns_stateRejected}, new int[0]};
                int a10 = h.a(context2, 16842801);
                int a11 = h.a(context2, R$attr.sns_colorRejected);
                GradientDrawable gradientDrawable = new GradientDrawable();
                setBackground(gradientDrawable);
                int[] iArr2 = new int[3];
                iArr2[0] = themeColor != null ? themeColor.intValue() : a10;
                iArr2[1] = themeColor2 != null ? themeColor2.intValue() : a11;
                iArr2[2] = themeColor != null ? themeColor.intValue() : a10;
                gradientDrawable.setColor(new ColorStateList(iArr, iArr2));
                if (metricDimension != null) {
                    f10 = metricDimension.floatValue();
                } else {
                    f10 = (float) context.getResources().getDimensionPixelSize(R$dimen.sns_file_attachment_corner_radius);
                }
                gradientDrawable.setCornerRadius(f10);
                if (themeColor3 != null) {
                    int a12 = h.a(1);
                    float a13 = (float) h.a(4);
                    gradientDrawable.setStroke(a12, ColorStateList.valueOf(themeColor3.intValue()), a13, a13);
                }
            }
            if (themeColor3 != null) {
                int intValue = themeColor3.intValue();
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(intValue));
                }
            }
            SNSColorElement sNSColorElement = SNSColorElement.CONTENT_LINK;
            d customTheme2 = themeHelper.getCustomTheme();
            if (customTheme2 != null && (color = themeHelper.getColor(customTheme2, sNSColorElement, themeHelper.isDarkTheme(this))) != null) {
                int intValue2 = color.intValue();
                if (textView != null) {
                    textView.setTextColor(intValue2);
                }
            }
        }
    }
}
