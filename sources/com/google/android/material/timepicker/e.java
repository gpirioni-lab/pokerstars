package com.google.android.material.timepicker;

import com.google.android.material.button.MaterialButtonToggleGroup;

public final /* synthetic */ class e implements MaterialButtonToggleGroup.OnButtonCheckedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TimePickerTextInputPresenter f17541a;

    public /* synthetic */ e(TimePickerTextInputPresenter timePickerTextInputPresenter) {
        this.f17541a = timePickerTextInputPresenter;
    }

    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10) {
        this.f17541a.lambda$setupPeriodToggle$0(materialButtonToggleGroup, i10, z10);
    }
}
