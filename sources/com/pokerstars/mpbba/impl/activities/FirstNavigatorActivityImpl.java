package com.pokerstars.mpbba.impl.activities;

import android.os.Bundle;
import androidx.annotation.Nullable;

public class FirstNavigatorActivityImpl extends BaseActivityImpl {
    /* access modifiers changed from: protected */
    public void onResume() {
        this.reportFinishToNavigator = false;
        super.onResume();
    }

    /* access modifiers changed from: protected */
    public void performOnCreate(@Nullable Bundle bundle) {
    }
}
