package com.pokerstars.mpbba.api.utils;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.IError;

public class MessageBoxUtils {
    public static void showErrorMessage(@NonNull IError iError, boolean z10, @Nullable Fragment fragment) {
        String errTitle = iError.getErrTitle();
        if (TextUtils.isEmpty(errTitle)) {
            errTitle = PlatformApplication.getInstance().getAppName();
        }
        showErrorMessage(errTitle, iError.getErrStr(), z10, fragment);
    }

    public static void showErrorMessage(@Nullable String str, @NonNull String str2, boolean z10, @Nullable Fragment fragment) {
        Notifications.notifyShowGenericMessage(str, str2, mpbbaConstants.PYRScreenId_ErrorMessage, z10, fragment);
    }
}
