package com.sumsub.sns.core.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.k;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.ImageElementName;
import com.sumsub.sns.core.theme.SNSColorElement;
import com.sumsub.sns.core.theme.b;
import com.sumsub.sns.core.theme.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0016\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010\u001b\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013J\u000e\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001eR\u0016\u0010\n\u001a\u0004\u0018\u00010\u000b8BX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8BX\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/sumsub/sns/core/widget/SNSToolbarView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "closeButton", "Landroid/widget/ImageButton;", "getCloseButton", "()Landroid/widget/ImageButton;", "optionButton", "getOptionButton", "setCloseButtonDrawable", "", "icon", "Landroid/graphics/drawable/Drawable;", "setIconTintList", "colorStateList", "Landroid/content/res/ColorStateList;", "setOnCloseButtonClickListener", "listener", "Landroid/view/View$OnClickListener;", "setOnOptionButtonClickListener", "setOptionButtonDrawable", "setOptionButtonVisible", "visible", "", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class SNSToolbarView extends ConstraintLayout {
    public SNSToolbarView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSToolbarView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_ToolbarViewStyle : i10, (i12 & 8) != 0 ? R$style.Widget_SNSToolbarView : i11);
    }

    private final ImageButton getCloseButton() {
        return (ImageButton) findViewById(R$id.sns_button_close);
    }

    private final ImageButton getOptionButton() {
        return (ImageButton) findViewById(R$id.sns_button_option);
    }

    public final void setCloseButtonDrawable(Drawable drawable) {
        ImageButton closeButton = getCloseButton();
        if (closeButton != null) {
            closeButton.setImageDrawable(drawable);
        }
    }

    public final void setIconTintList(@NotNull ColorStateList colorStateList) {
        ImageButton closeButton = getCloseButton();
        if (closeButton != null) {
            k.c(closeButton, colorStateList);
        }
        ImageButton optionButton = getOptionButton();
        if (optionButton != null) {
            k.c(optionButton, colorStateList);
        }
    }

    public final void setOnCloseButtonClickListener(@NotNull View.OnClickListener onClickListener) {
        ImageButton closeButton = getCloseButton();
        if (closeButton != null) {
            closeButton.setOnClickListener(onClickListener);
        }
    }

    public final void setOnOptionButtonClickListener(@NotNull View.OnClickListener onClickListener) {
        ImageButton optionButton = getOptionButton();
        if (optionButton != null) {
            optionButton.setOnClickListener(onClickListener);
        }
    }

    public final void setOptionButtonDrawable(Drawable drawable) {
        ImageButton optionButton = getOptionButton();
        if (optionButton != null) {
            optionButton.setImageDrawable(drawable);
        }
    }

    public final void setOptionButtonVisible(boolean z10) {
        int i10;
        ImageButton optionButton = getOptionButton();
        if (optionButton != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            optionButton.setVisibility(i10);
        }
    }

    public SNSToolbarView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10);
        Integer color;
        Bitmap e10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSToolbarView, i10, i11);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSToolbarView_sns_toolbarViewLayout, 0), this, true);
        int i12 = R$styleable.SNSToolbarView_sns_toolbarIconTint;
        if (obtainStyledAttributes.hasValue(i12)) {
            setIconTintList(h.a(obtainStyledAttributes, context, i12));
        }
        int i13 = R$styleable.SNSToolbarView_sns_iconClose;
        if (obtainStyledAttributes.hasValue(i13)) {
            setCloseButtonDrawable(obtainStyledAttributes.getDrawable(i13));
        }
        Unit unit = Unit.f39065a;
        obtainStyledAttributes.recycle();
        ThemeHelper themeHelper = ThemeHelper.INSTANCE;
        d customTheme = themeHelper.getCustomTheme();
        if (customTheme != null) {
            Map<String, b> b10 = customTheme.b();
            b.c cVar = null;
            b bVar = b10 != null ? b10.get(ImageElementName.ICON_CLOSE.getValue()) : null;
            cVar = bVar instanceof b.c ? (b.c) bVar : cVar;
            if (!(cVar == null || (e10 = cVar.e()) == null)) {
                setCloseButtonDrawable(new BitmapDrawable(e10));
            }
            SNSColorElement sNSColorElement = SNSColorElement.NAVIGATION_BAR_ITEM;
            d customTheme2 = themeHelper.getCustomTheme();
            if (customTheme2 != null && (color = themeHelper.getColor(customTheme2, sNSColorElement, themeHelper.isDarkTheme(this))) != null) {
                setIconTintList(ColorStateList.valueOf(color.intValue()));
            }
        }
    }
}
