package com.pokerstars.mpbba.impl;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpsrv.Authorization;
import com.pokerstars.mpsrv.mpsrvConstants;

public final /* synthetic */ class p implements PlatformApplicationImpl.URLProcessingMethod {
    public final boolean process(Uri uri, String str, String str2, Fragment fragment) {
        return Authorization.setMigrationDownloadPageVisibility(!mpsrvConstants.PYRC2LTrue.equals(str));
    }
}
