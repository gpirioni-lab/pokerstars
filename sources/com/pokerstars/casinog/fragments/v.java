package com.pokerstars.casinog.fragments;

import ae.k0;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.pokerstars.casinog.views.MfSwitchView;

public final /* synthetic */ class v implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k0 f24611a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MfSwitchView f24612b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SwitchCompat f24613c;

    public /* synthetic */ v(k0 k0Var, MfSwitchView mfSwitchView, SwitchCompat switchCompat) {
        this.f24611a = k0Var;
        this.f24612b = mfSwitchView;
        this.f24613c = switchCompat;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        w.h1(this.f24611a, this.f24612b, this.f24613c, compoundButton, z10);
    }
}
