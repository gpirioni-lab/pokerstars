package com.pokerstars.casinog.fragments;

import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

public final /* synthetic */ class i1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SwitchCompat[] f24113a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ l1 f24114b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CompoundButton.OnCheckedChangeListener f24115c;

    public /* synthetic */ i1(SwitchCompat[] switchCompatArr, l1 l1Var, CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f24113a = switchCompatArr;
        this.f24114b = l1Var;
        this.f24115c = onCheckedChangeListener;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        l1.g1(this.f24113a, this.f24114b, this.f24115c, compoundButton, z10);
    }
}
