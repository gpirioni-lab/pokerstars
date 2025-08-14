package com.plaid.internal.core.ui_components;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.plaid.link.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b¨\u0006\u0013"}, d2 = {"Lcom/plaid/internal/core/ui_components/PlaidSellingPoint;", "Landroid/widget/LinearLayout;", "", "title", "", "setTitle", "subtitle", "setSubtitle", "Landroid/graphics/drawable/Drawable;", "drawable", "setIcon", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ui-components_release"}, k = 1, mv = {1, 6, 0})
public final class PlaidSellingPoint extends LinearLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final TextView f21991a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f21992b;

    public PlaidSellingPoint(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    public PlaidSellingPoint(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlaidSellingPoint(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void setIcon(@NotNull Drawable drawable) {
        this.f21991a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public final void setSubtitle(@NotNull CharSequence charSequence) {
        this.f21992b.setText(charSequence);
    }

    public final void setTitle(@NotNull CharSequence charSequence) {
        this.f21991a.setText(charSequence);
    }

    public PlaidSellingPoint(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        View.inflate(context, R.layout.plaid_selling_point, this);
        this.f21991a = (TextView) findViewById(R.id.plaid_title);
        this.f21992b = (TextView) findViewById(R.id.plaid_subtitle);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaidSellingPoint, 0, 0);
            setTitle(obtainStyledAttributes.getText(R.styleable.PlaidSellingPoint_plaid_title));
            setSubtitle(obtainStyledAttributes.getText(R.styleable.PlaidSellingPoint_plaid_subtitle));
            obtainStyledAttributes.recycle();
        }
    }
}
