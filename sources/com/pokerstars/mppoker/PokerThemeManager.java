package com.pokerstars.mppoker;

import android.content.res.AssetManager;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.impl.ApplicationDelegate;
import com.pokerstars.mpsrv.impl.SrvApplicationImpl;

public class PokerThemeManager {
    private static boolean _isAssetExists(String str, boolean z10, boolean z11) {
        ApplicationDelegate applicationDelegate = SrvApplicationImpl.getInstance().applicationDelegate;
        if (applicationDelegate == null) {
            Logger.log(true, "SrvApplicationImpl.getInstance().applicationDelegate returned null.");
            return false;
        }
        AssetManager assets = applicationDelegate.getApplicationInstance().getAssets();
        if (assets == null) {
            Logger.log(true, "SrvApplicationImpl.getAssets() returned null. from _isAssetExists");
        } else {
            if (z11) {
                try {
                    String[] list = assets.list(str);
                    if (list != null && list.length > 0) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            if (z10) {
                try {
                    assets.open(str);
                    return true;
                } catch (Exception unused2) {
                }
            }
        }
        return false;
    }
}
