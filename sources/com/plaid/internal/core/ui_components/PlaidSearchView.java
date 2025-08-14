package com.plaid.internal.core.ui_components;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.k;
import androidx.core.content.res.h;
import com.plaid.link.R;
import jd.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/plaid/internal/core/ui_components/PlaidSearchView;", "Landroidx/appcompat/widget/k;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-components_release"}, k = 1, mv = {1, 6, 0})
public final class PlaidSearchView extends k {
    public PlaidSearchView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public PlaidSearchView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaidSearchView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public static final void a(PlaidSearchView plaidSearchView, View view, boolean z10) {
        if (z10) {
            plaidSearchView.setBackgroundResource(R.drawable.plaid_search_focused_background);
        } else {
            plaidSearchView.setBackgroundResource(R.drawable.plaid_search_background);
        }
    }

    public PlaidSearchView(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setHint(getResources().getString(17039372));
        setMinimumHeight((int) getResources().getDimension(R.dimen.plaid_navigation_height));
        setMinWidth((int) getResources().getDimension(R.dimen.plaid_space_6x));
        setCompoundDrawablesRelativeWithIntrinsicBounds(h.f(getResources(), R.drawable.plaid_search_black_800, (Resources.Theme) null), (Drawable) null, (Drawable) null, (Drawable) null);
        setOnFocusChangeListener(new e(this));
    }
}
