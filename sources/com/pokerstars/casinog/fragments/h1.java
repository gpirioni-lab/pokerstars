package com.pokerstars.casinog.fragments;

import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

public final /* synthetic */ class h1 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ l1 f24091a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SwitchCompat[] f24092b;

    public /* synthetic */ h1(l1 l1Var, SwitchCompat[] switchCompatArr) {
        this.f24091a = l1Var;
        this.f24092b = switchCompatArr;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        l1.f1(this.f24091a, this.f24092b, compoundButton, z10);
    }
}
