package com.pokerstars.mpbba.impl.activities;

import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.impl.utils.NavigatorBundleUtils;

public class OverlayActivityImpl extends DialogActivityImpl {
    /* access modifiers changed from: protected */
    public boolean forceFullScreenPresentation() {
        if (!NavigatorBundleUtils.getUseFormPresentation(getIntent().getExtras()) || !getResources().getBoolean(R.bool.platform_is_tablet)) {
            return true;
        }
        return false;
    }
}
