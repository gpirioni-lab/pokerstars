package com.pokerstars.casinog.activities;

import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.activities.DialogActivity;

public final class AdaptiveDialogActivity extends DialogActivity {
    public boolean forceFullScreenPresentation() {
        return !getResources().getBoolean(R.bool.platform_is_tablet);
    }
}
