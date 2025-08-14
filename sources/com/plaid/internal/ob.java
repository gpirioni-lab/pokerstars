package com.plaid.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.plaid.link.R;
import org.jetbrains.annotations.NotNull;

public final class ob extends CardView {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final TextView f22998a = ((TextView) findViewById(R.id.plaid_card_label));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f22999b = ((TextView) findViewById(R.id.plaid_card_title));
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f23000c = ((TextView) findViewById(R.id.plaid_card_detail));

    public ob(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setRadius((float) getResources().getDimensionPixelSize(R.dimen.plaid_space_1x));
        addView(LayoutInflater.from(context).inflate(R.layout.plaid_card_content, this, false));
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PlaidCard, 0, 0);
            setLabel(obtainStyledAttributes.getText(R.styleable.PlaidCard_plaid_label));
            CharSequence text = obtainStyledAttributes.getText(R.styleable.PlaidCard_plaid_title);
            if (text != null) {
                setTitle(text);
            }
            setDetail(obtainStyledAttributes.getText(R.styleable.PlaidCard_plaid_detail));
            obtainStyledAttributes.recycle();
        }
    }

    public final void setDetail(CharSequence charSequence) {
        boolean z10;
        TextView textView = this.f23000c;
        int i10 = 0;
        if (charSequence == null || charSequence.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.f23000c.setText(charSequence);
    }

    public final void setLabel(CharSequence charSequence) {
        boolean z10;
        TextView textView = this.f22998a;
        int i10 = 0;
        if (charSequence == null || charSequence.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
        this.f22998a.setText(charSequence);
    }

    public final void setTitle(@NotNull CharSequence charSequence) {
        this.f22999b.setText(charSequence);
    }
}
