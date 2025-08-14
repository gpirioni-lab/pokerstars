package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.k;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.SNSMetricElement;
import com.sumsub.sns.core.theme.b;
import com.sumsub.sns.core.theme.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0014¨\u0006\r"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSBottomSheetHandleView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class SNSBottomSheetHandleView extends AppCompatImageView {
    public SNSBottomSheetHandleView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSBottomSheetHandleView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? R$attr.sns_BottomSheetHandleStyle : i10);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        b.e eVar;
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        Float f10 = null;
        if (customTheme != null) {
            eVar = themeHelper.getMetricSize(customTheme, SNSMetricElement.BOTTOM_SHEET_HANDLE_SIZE);
        } else {
            eVar = null;
        }
        if (eVar != null) {
            f10 = eVar.d();
        }
        if (f10 == null || eVar.c() == null) {
            super.onMeasure(i10, i11);
            return;
        }
        setMeasuredDimension(View.resolveSizeAndState((int) (eVar.d().floatValue() * getResources().getDisplayMetrics().scaledDensity), i10, 0), View.resolveSizeAndState((int) (eVar.c().floatValue() * getResources().getDisplayMetrics().scaledDensity), i11, 0));
    }

    public SNSBottomSheetHandleView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Integer color;
        Float c10;
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        b.e themeMetricSize = themeHelper.getThemeMetricSize(SNSMetricElement.BOTTOM_SHEET_HANDLE_SIZE);
        if (!(themeMetricSize == null || (c10 = themeMetricSize.c()) == null)) {
            float floatValue = c10.floatValue();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(h.a(floatValue) / 2.0f);
            setImageDrawable(gradientDrawable);
        }
        SNSColorElement sNSColorElement = SNSColorElement.BOTTOM_SHEET_HANDLE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null && (color = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(this))) != null) {
            k.c(this, ColorStateList.valueOf(color.intValue()));
        }
    }
}
