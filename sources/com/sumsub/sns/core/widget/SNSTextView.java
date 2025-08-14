package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.content.a;
import androidx.core.widget.t;
import com.google.android.material.textview.MaterialTextView;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSTypographyElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002BC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0016R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSTextView;", "Lcom/google/android/material/textview/MaterialTextView;", "Lcom/sumsub/sns/core/widget/SNSStepStateProvider;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "typographyElementName", "Lcom/sumsub/sns/core/theme/SNSTypographyElement;", "colorElementName", "Lcom/sumsub/sns/core/theme/SNSColorElement;", "(Landroid/content/Context;Landroid/util/AttributeSet;IILcom/sumsub/sns/core/theme/SNSTypographyElement;Lcom/sumsub/sns/core/theme/SNSColorElement;)V", "stepState", "Lcom/sumsub/sns/core/widget/SNSStepState;", "getSNSStepState", "onCreateDrawableState", "", "extraSpace", "setSNSStepState", "", "state", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSTextView extends MaterialTextView implements SNSStepStateProvider {
    private SNSStepState stepState;

    public SNSTextView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, (SNSTypographyElement) null, (SNSColorElement) null, 60, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSTextView(Context context, AttributeSet attributeSet, int i10, int i11, SNSTypographyElement sNSTypographyElement, SNSColorElement sNSColorElement, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_BodyTextViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSTextView_Body : i11, (i12 & 16) != 0 ? SNSTypographyElement.BODY : sNSTypographyElement, (i12 & 32) != 0 ? SNSColorElement.CONTENT_NEUTRAL : sNSColorElement);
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
            refreshDrawableState();
        }
    }

    public SNSTextView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11, @NotNull SNSTypographyElement sNSTypographyElement, @NotNull SNSColorElement sNSColorElement) {
        super(context, attributeSet, i10, i11);
        this.stepState = SNSStepState.INIT;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSTextView, i10, i11);
        int i12 = R$styleable.SNSTextView_android_textAppearance;
        if (obtainStyledAttributes.hasValue(i12)) {
            t.p(this, obtainStyledAttributes.getResourceId(i12, 0));
        }
        int i13 = R$styleable.SNSTextView_android_gravity;
        if (obtainStyledAttributes.hasValue(i13)) {
            setGravity(obtainStyledAttributes.getInteger(i13, 8388611));
        }
        int i14 = R$styleable.SNSTextView_android_background;
        if (obtainStyledAttributes.hasValue(i14)) {
            setBackground(obtainStyledAttributes.getDrawable(i14));
        }
        int i15 = R$styleable.SNSTextView_sns_textColor;
        if (obtainStyledAttributes.hasValue(i15)) {
            setTextColor(obtainStyledAttributes.getColor(i15, a.getColor(context, 17170443)));
        }
        int i16 = R$styleable.SNSTextView_android_drawableStart;
        if (obtainStyledAttributes.hasValue(i16)) {
            Drawable[] compoundDrawables = getCompoundDrawables();
            Drawable drawable = obtainStyledAttributes.getDrawable(i16);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                Unit unit = Unit.f39065a;
            } else {
                drawable = null;
            }
            compoundDrawables[0] = drawable;
            setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
        }
        int i17 = R$styleable.SNSTextView_android_drawablePadding;
        if (obtainStyledAttributes.hasValue(i17)) {
            setCompoundDrawablePadding(obtainStyledAttributes.getDimensionPixelSize(i17, 0));
        }
        Unit unit2 = Unit.f39065a;
        obtainStyledAttributes.recycle();
        ThemeHelper.INSTANCE.applyTheme(this, sNSTypographyElement, sNSColorElement);
    }
}
