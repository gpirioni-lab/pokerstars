package com.pokerstars.mpbba.impl.utils;

import android.app.Activity;
import android.os.Bundle;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.core.app.b;
import androidx.fragment.app.Fragment;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.utils.Notifications;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

public class PermissionHelper {
    public static final int CAMERA_PERMISSION_REQUEST_CODE = 100;
    public static final int RECORD_AUDIO_PERMISSION_REQUEST_CODE = 101;
    /* access modifiers changed from: private */
    public static final Map<Integer, Pair<WeakReference<PermissionResult>, String>> permissionRequests = new HashMap();

    public interface PermissionResult {
        void onPermissionResult(boolean z10);
    }

    static {
        Notifications.addListener(Notifications.NotificationType.PERMISSION_RESPONSE, new u());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Bundle bundle, Fragment fragment) {
        if (bundle != null) {
            int i10 = bundle.getInt(Notifications.PERMISSIONS_REQUEST_CODE_KEY);
            Map<Integer, Pair<WeakReference<PermissionResult>, String>> map = permissionRequests;
            if (map.containsKey(Integer.valueOf(i10))) {
                Pair pair = map.get(Integer.valueOf(i10));
                PermissionResult permissionResult = (PermissionResult) ((WeakReference) pair.first).get();
                if (permissionResult != null) {
                    String str = (String) pair.second;
                    map.remove(Integer.valueOf(i10));
                    String[] stringArray = bundle.getStringArray(Notifications.PERMISSIONS_KEY);
                    int[] intArray = bundle.getIntArray(Notifications.GRANT_RESULTS_KEY);
                    boolean z10 = false;
                    if (stringArray != null && intArray != null) {
                        int length = stringArray.length;
                        int i11 = 0;
                        int i12 = 0;
                        while (true) {
                            if (i11 >= length) {
                                break;
                            } else if (!str.equals(stringArray[i11])) {
                                i12++;
                                i11++;
                            } else if (intArray[i12] == 0) {
                                z10 = true;
                            }
                        }
                    }
                    permissionResult.onPermissionResult(z10);
                }
            }
        }
    }

    public static void requestPermission(@NonNull final String str, final int i10, final PermissionResult permissionResult) {
        if (PlatformApplication.getInstance().isStarted()) {
            PlatformApplicationImpl.navigator().scheduleTask(new Navigator.TaskActivityRunnable() {
                public void run() {
                    Activity activity = getActivity();
                    if (activity != null) {
                        PermissionHelper.permissionRequests.put(Integer.valueOf(i10), new Pair(new WeakReference(permissionResult), str));
                        b.g(activity, new String[]{str}, i10);
                    }
                }
            }, (Navigator.OnCompletedListener) null);
        }
    }
}
