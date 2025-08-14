package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.o;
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

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSImageButton;", "Landroidx/appcompat/widget/o;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSImageButton extends o {
    public SNSImageButton(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSImageButton(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_ImageButtonStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSImageButton : i11);
    }

    public SNSImageButton(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSImageButton, i10, i11);
        int i12 = R$styleable.SNSImageButton_android_tint;
        if (obtainStyledAttributes.hasValue(i12)) {
            k.c(this, h.a(obtainStyledAttributes, context, i12));
        }
        int i13 = R$styleable.SNSImageButton_android_backgroundTint;
        if (obtainStyledAttributes.hasValue(i13)) {
            n0.A0(this, h.a(obtainStyledAttributes, context, i13));
        }
        int i14 = R$styleable.SNSImageButton_android_background;
        if (obtainStyledAttributes.hasValue(i14)) {
            setBackground(obtainStyledAttributes.getDrawable(i14));
        }
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        if (themeHelper.getCustomTheme() != null) {
            Integer themeColor = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT);
            int intValue = themeColor != null ? themeColor.intValue() : 0;
            Integer themeColor2 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT_DISABLED);
            int intValue2 = themeColor2 != null ? themeColor2.intValue() : 0;
            Integer themeColor3 = themeHelper.getThemeColor(this, SNSColorElement.SECONDARY_BUTTON_CONTENT_HIGHLIGHTED);
            k.c(this, new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{16842919}, new int[0]}, new int[]{intValue2, themeColor3 != null ? themeColor3.intValue() : 0, intValue}));
        }
    }
}
