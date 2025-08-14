package com.urbanairship.modules.featureflag;

import android.content.Context;
import androidx.annotation.NonNull;
import com.urbanairship.AirshipVersionInfo;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.audience.DeviceInfoProvider;
import com.urbanairship.modules.Module;
import com.urbanairship.remotedata.RemoteData;

public interface FeatureFlagsModuleFactory extends AirshipVersionInfo {
    @NonNull
    Module build(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull RemoteData remoteData, @NonNull DeviceInfoProvider deviceInfoProvider);
}
