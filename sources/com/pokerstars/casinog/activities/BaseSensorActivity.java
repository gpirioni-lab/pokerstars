package com.pokerstars.casinog.activities;

import android.content.res.Configuration;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mpbba.api.activities.BaseActivity;
import org.jetbrains.annotations.NotNull;

public final class BaseSensorActivity extends BaseActivity {
    public void onConfigurationChanged(@NotNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        MfRAMService.R1().K5();
    }
}
