package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007R\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F@FX\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSProgressView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "value", "", "text", "getText", "()Ljava/lang/CharSequence;", "setText", "(Ljava/lang/CharSequence;)V", "setProgressBackgroundColor", "", "color", "setProgressBarColor", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSProgressView extends ConstraintLayout {
    public SNSProgressView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSProgressView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_ProgressViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSProgressView : i11);
    }

    private final ProgressBar getProgressBar() {
        return (ProgressBar) findViewById(R$id.sns_progress_bar);
    }

    public final CharSequence getText() {
        TextView textView = (TextView) findViewById(R$id.sns_progress_text);
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    public final void setProgressBackgroundColor(int i10) {
        View findViewById = findViewById(R$id.sns_progress_bg);
        MaterialShapeDrawable materialShapeDrawable = null;
        Object background = findViewById != null ? findViewById.getBackground() : null;
        if (background instanceof MaterialShapeDrawable) {
            materialShapeDrawable = (MaterialShapeDrawable) background;
        }
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setTint(i10);
        }
    }

    public final void setProgressBarColor(int i10) {
        ProgressBar progressBar = getProgressBar();
        if (progressBar != null) {
            progressBar.setIndeterminateTintList(ColorStateList.valueOf(i10));
        }
    }

    public final void setText(CharSequence charSequence) {
        TextView textView = (TextView) findViewById(R$id.sns_progress_text);
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public SNSProgressView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        Integer color;
        Integer color2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSProgressView, i10, i11);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSProgressView_sns_progressViewLayout, 0), this, true);
        int i12 = R$styleable.SNSProgressView_sns_dimColor;
        if (obtainStyledAttributes.hasValue(i12)) {
            setBackgroundColor(h.a(obtainStyledAttributes, context, i12).getDefaultColor());
        }
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, attributeSet, i10, i11);
        int i13 = R$styleable.SNSProgressView_sns_progressBackgroundColor;
        if (obtainStyledAttributes.hasValue(i13)) {
            materialShapeDrawable.setTint(h.a(obtainStyledAttributes, context, i13).getDefaultColor());
        }
        View findViewById = findViewById(R$id.sns_progress_bg);
        if (findViewById != null) {
            findViewById.setBackground(materialShapeDrawable);
        }
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        SNSColorElement sNSColorElement = SNSColorElement.BACKGROUND_COMMON;
        d customTheme = themeHelper.getCustomTheme();
        if (!(customTheme == null || (color2 = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) == null)) {
            int intValue = color2.intValue();
            setBackground(new ColorDrawable(intValue));
            setProgressBackgroundColor(intValue);
        }
        SNSColorElement sNSColorElement2 = SNSColorElement.CONTENT_NEUTRAL;
        d customTheme2 = themeHelper.getCustomTheme();
        if (customTheme2 != null && (color = themeHelper.getColor(customTheme2, sNSColorElement2, themeHelper.isDarkTheme(this))) != null) {
            setProgressBarColor(color.intValue());
        }
    }
}
