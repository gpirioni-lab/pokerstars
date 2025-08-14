package io.agora.rtc.utils;

import android.content.Context;
import android.view.WindowManager;
import com.plaid.internal.f;
import io.agora.rtc.internal.RtcEngineImpl;

public class AgoraUtils {
    private static final String TAG = "AgoraUtils";

    public static boolean ensureNativeLibsInitialized() {
        return RtcEngineImpl.initializeNativeLibs();
    }

    public static int getDisplayRotation(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE;
        }
        if (rotation != 3) {
            return 0;
        }
        return 270;
    }

    public static int getFrameOrientation(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            return ((i11 - i10) + 360) % 360;
        }
        int i12 = (i11 + i10) % 360;
        if (z11) {
            return (360 - i12) % 360;
        }
        return i12;
    }
}
