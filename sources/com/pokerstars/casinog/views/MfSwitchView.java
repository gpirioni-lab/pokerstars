package com.pokerstars.casinog.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.content.a;
import ld.f0;
import ld.j1;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import ze.y;

public final class MfSwitchView extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    private TextView f30597a;

    /* renamed from: b  reason: collision with root package name */
    private SwitchCompat f30598b;

    /* renamed from: c  reason: collision with root package name */
    private View f30599c;

    public MfSwitchView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(context);
    }

    private final void b(Context context) {
        LayoutInflater.from(context).inflate(o1.gdpr_switch_item, this, true);
        this.f30597a = (TextView) findViewById(m1.tvLabel);
        this.f30598b = (SwitchCompat) findViewById(m1.scSwitch);
        this.f30599c = findViewById(m1.vDivider);
        TextView textView = this.f30597a;
        if (textView != null) {
            textView.setOnClickListener(new y(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void c(MfSwitchView mfSwitchView, View view) {
        SwitchCompat switchCompat = mfSwitchView.f30598b;
        if (switchCompat != null) {
            switchCompat.setChecked(!switchCompat.isChecked());
        }
    }

    public final View getDivider() {
        return this.f30599c;
    }

    public final SwitchCompat getSwitch() {
        return this.f30598b;
    }

    public final TextView getTextView() {
        return this.f30597a;
    }

    public final void setValid(boolean z10) {
        int i10;
        Context y02 = f0.y0();
        if (z10) {
            i10 = j1.terms_text_field_color;
        } else {
            i10 = j1.starsRed;
        }
        int color = a.getColor(y02, i10);
        TextView textView = this.f30597a;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }
}
