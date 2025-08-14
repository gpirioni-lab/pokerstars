package com.plaid.internal;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.plaid.link.R;
import id.u;
import org.jetbrains.annotations.NotNull;

public final class nc extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public boolean f22932a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f22933b = ((ImageView) findViewById(R.id.icon));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f22934c = ((TextView) findViewById(R.id.title));
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f22935d = ((ImageView) findViewById(R.id.chevron));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f22936e = ((TextView) findViewById(R.id.info));

    public nc(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setOrientation(1);
        setBackgroundResource(R.drawable.plaid_list_item_background);
        setClickable(true);
        setFocusable(true);
        setEnabled(true);
        setLayoutTransition(new LayoutTransition());
        View.inflate(context, R.layout.plaid_list_item_accordion, this);
        a();
        setOnClickListener(new u(this));
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaidListItemAccordion, 0, 0);
            setTitle(obtainStyledAttributes.getText(R.styleable.PlaidListItemAccordion_plaid_title));
            CharSequence text = obtainStyledAttributes.getText(R.styleable.PlaidListItemAccordion_plaid_info);
            if (text != null) {
                setInfo(text);
            }
            setIcon(obtainStyledAttributes.getDrawable(R.styleable.PlaidListItemAccordion_plaid_image));
            obtainStyledAttributes.recycle();
        }
    }

    public static final void a(nc ncVar, View view) {
        ncVar.f22932a = !ncVar.f22932a;
        ncVar.a();
    }

    public final void setIcon(Drawable drawable) {
        this.f22933b.setImageDrawable(drawable);
    }

    public final void setIconResId(int i10) {
        this.f22933b.setImageResource(i10);
    }

    public final void setInfo(@NotNull CharSequence charSequence) {
        this.f22936e.setText(charSequence);
    }

    public final void setIsEnabled(Boolean bool) {
        if (bool != null) {
            bool.booleanValue();
            this.f22934c.setEnabled(bool.booleanValue());
            this.f22936e.setEnabled(bool.booleanValue());
            this.f22933b.setEnabled(bool.booleanValue());
            this.f22935d.setEnabled(bool.booleanValue());
            setEnabled(bool.booleanValue());
        }
    }

    public final void setTitle(@NotNull CharSequence charSequence) {
        this.f22934c.setText(charSequence);
    }

    public final void a() {
        this.f22935d.setImageResource(this.f22932a ? R.drawable.pl_icon_chevron_s1_up : R.drawable.pl_icon_chevron_s1_down);
        this.f22936e.setVisibility(this.f22932a ? 0 : 8);
    }
}
