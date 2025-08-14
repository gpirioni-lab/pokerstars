package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.n0;
import androidx.core.widget.k;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\b\u0010\r\u001a\u00020\fH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\fH\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "Lcom/sumsub/sns/core/widget/SNSStepStateProvider;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "stepState", "Lcom/sumsub/sns/core/widget/SNSStepState;", "getSNSStepState", "onCreateDrawableState", "", "extraSpace", "setSNSStepState", "", "state", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSImageView extends AppCompatImageView implements SNSStepStateProvider {
    private SNSStepState stepState;

    public SNSImageView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSImageView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_ImageViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSImageView : i11);
    }

    @NotNull
    public SNSStepState getSNSStepState() {
        SNSStepState sNSStepState = this.stepState;
        return sNSStepState == null ? SNSStepState.INIT : sNSStepState;
    }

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

    public SNSImageView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        this.stepState = SNSStepState.INIT;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSImageView, i10, i11);
        int i12 = R$styleable.SNSImageView_android_tint;
        if (obtainStyledAttributes.hasValue(i12)) {
            k.c(this, h.a(obtainStyledAttributes, context, i12));
        }
        int i13 = R$styleable.SNSImageView_android_backgroundTint;
        if (obtainStyledAttributes.hasValue(i13)) {
            n0.A0(this, h.a(obtainStyledAttributes, context, i13));
        }
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        if (themeHelper.getCustomTheme() != null) {
            int[][] iArr = {new int[]{R$attr.sns_stateInit}, new int[]{R$attr.sns_statePending}, new int[]{R$attr.sns_stateApproved}, new int[]{R$attr.sns_stateRejected}, new int[]{R$attr.sns_stateProcessing}, new int[0]};
            SNSColorElement sNSColorElement = SNSColorElement.BACKGROUND_NEUTRAL;
            Integer themeColor = themeHelper.getThemeColor(this, sNSColorElement);
            int intValue = themeColor != null ? themeColor.intValue() : 0;
            SNSColorElement sNSColorElement2 = SNSColorElement.BACKGROUND_WARNING;
            Integer themeColor2 = themeHelper.getThemeColor(this, sNSColorElement2);
            int intValue2 = themeColor2 != null ? themeColor2.intValue() : 0;
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_SUCCESS);
            int intValue3 = themeColor3 != null ? themeColor3.intValue() : 0;
            Integer themeColor4 = themeHelper.getThemeColor(this, SNSColorElement.BACKGROUND_CRITICAL);
            int intValue4 = themeColor4 != null ? themeColor4.intValue() : 0;
            Integer themeColor5 = themeHelper.getThemeColor(this, sNSColorElement2);
            int intValue5 = themeColor5 != null ? themeColor5.intValue() : 0;
            Integer themeColor6 = themeHelper.getThemeColor(this, sNSColorElement);
            n0.A0(this, new ColorStateList(iArr, new int[]{intValue, intValue2, intValue3, intValue4, intValue5, themeColor6 != null ? themeColor6.intValue() : 0}));
        }
    }
}
