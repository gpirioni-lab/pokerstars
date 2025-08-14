package com.urbanairship.modules;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.AirshipConfigOptions;
import com.urbanairship.AirshipVersionInfo;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.analytics.Analytics;
import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.audience.DeviceInfoProvider;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.experiment.ExperimentManager;
import com.urbanairship.modules.aaid.AdIdModuleFactory;
import com.urbanairship.modules.accengage.AccengageModule;
import com.urbanairship.modules.accengage.AccengageModuleFactory;
import com.urbanairship.modules.automation.AutomationModuleFactory;
import com.urbanairship.modules.chat.ChatModuleFactory;
import com.urbanairship.modules.debug.DebugModuleFactory;
import com.urbanairship.modules.featureflag.FeatureFlagsModuleFactory;
import com.urbanairship.modules.liveupdate.LiveUpdateModuleFactory;
import com.urbanairship.modules.location.LocationModule;
import com.urbanairship.modules.location.LocationModuleFactory;
import com.urbanairship.modules.messagecenter.MessageCenterModuleFactory;
import com.urbanairship.modules.preferencecenter.PreferenceCenterModuleFactory;
import com.urbanairship.permission.PermissionsManager;
import com.urbanairship.push.PushManager;
import com.urbanairship.remotedata.RemoteData;

public class Modules {
    @Nullable
    private static <T extends AirshipVersionInfo> T a(@NonNull String str, @NonNull Class<T> cls) {
        try {
            T t10 = (AirshipVersionInfo) Class.forName(str).asSubclass(cls).newInstance();
            if (UAirship.getVersion().equals(t10.getAirshipVersion())) {
                return t10;
            }
            UALog.e("Unable to load module with factory %s, versions do not match. Core Version: %s, Module Version: %s.", cls, UAirship.getVersion(), t10.getAirshipVersion());
            return null;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Unable to create module factory %s", cls);
            return null;
        }
    }

    @Nullable
    public static AccengageModule accengage(@NonNull Context context, @NonNull AirshipConfigOptions airshipConfigOptions, @NonNull PreferenceDataStore preferenceDataStore, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull PushManager pushManager) {
        try {
            AccengageModuleFactory accengageModuleFactory = (AccengageModuleFactory) a("com.urbanairship.accengage.AccengageModuleFactoryImpl", AccengageModuleFactory.class);
            if (accengageModuleFactory != null) {
                return accengageModuleFactory.build(context, airshipConfigOptions, preferenceDataStore, privacyManager, airshipChannel, pushManager);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Accengage module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module adId(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull Analytics analytics) {
        try {
            AdIdModuleFactory adIdModuleFactory = (AdIdModuleFactory) a("com.urbanairship.aaid.AdIdModuleFactoryImpl", AdIdModuleFactory.class);
            if (adIdModuleFactory != null) {
                return adIdModuleFactory.build(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, analytics);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Ad Id module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module automation(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull PushManager pushManager, @NonNull Analytics analytics, @NonNull RemoteData remoteData, @NonNull AudienceOverridesProvider audienceOverridesProvider, @NonNull ExperimentManager experimentManager, @NonNull DeviceInfoProvider deviceInfoProvider) {
        try {
            AutomationModuleFactory automationModuleFactory = (AutomationModuleFactory) a("com.urbanairship.automation.AutomationModuleFactoryImpl", AutomationModuleFactory.class);
            if (automationModuleFactory != null) {
                return automationModuleFactory.build(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, airshipChannel, pushManager, analytics, remoteData, audienceOverridesProvider, experimentManager, deviceInfoProvider);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Automation module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module chat(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull PushManager pushManager) {
        try {
            ChatModuleFactory chatModuleFactory = (ChatModuleFactory) a("com.urbanairship.chat.ChatModuleFactoryImpl", ChatModuleFactory.class);
            if (chatModuleFactory != null) {
                return chatModuleFactory.build(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, airshipChannel, pushManager);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Chat module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module debug(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore) {
        try {
            DebugModuleFactory debugModuleFactory = (DebugModuleFactory) a("com.urbanairship.debug.DebugModuleFactoryImpl", DebugModuleFactory.class);
            if (debugModuleFactory != null) {
                return debugModuleFactory.build(context, preferenceDataStore);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Debug module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module featureFlags(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull RemoteData remoteData, @NonNull DeviceInfoProvider deviceInfoProvider) {
        try {
            FeatureFlagsModuleFactory featureFlagsModuleFactory = (FeatureFlagsModuleFactory) a("com.urbanairship.featureflag.FeatureFlagsModuleFactoryImpl", FeatureFlagsModuleFactory.class);
            if (featureFlagsModuleFactory != null) {
                return featureFlagsModuleFactory.build(context, preferenceDataStore, remoteData, deviceInfoProvider);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Feature Flags module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module liveUpdateManager(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull PushManager pushManager) {
        try {
            LiveUpdateModuleFactory liveUpdateModuleFactory = (LiveUpdateModuleFactory) a("com.urbanairship.liveupdate.LiveUpdateModuleFactoryImpl", LiveUpdateModuleFactory.class);
            if (liveUpdateModuleFactory != null) {
                return liveUpdateModuleFactory.build(context, preferenceDataStore, airshipRuntimeConfig, privacyManager, airshipChannel, pushManager);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Live Update module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static LocationModule location(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull PermissionsManager permissionsManager) {
        try {
            LocationModuleFactory locationModuleFactory = (LocationModuleFactory) a("com.urbanairship.location.LocationModuleFactoryImpl", LocationModuleFactory.class);
            if (locationModuleFactory != null) {
                return locationModuleFactory.build(context, preferenceDataStore, privacyManager, airshipChannel, permissionsManager);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Location module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module messageCenter(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull PrivacyManager privacyManager, @NonNull AirshipChannel airshipChannel, @NonNull PushManager pushManager, @NonNull AirshipConfigOptions airshipConfigOptions) {
        try {
            MessageCenterModuleFactory messageCenterModuleFactory = (MessageCenterModuleFactory) a("com.urbanairship.messagecenter.MessageCenterModuleFactoryImpl", MessageCenterModuleFactory.class);
            if (messageCenterModuleFactory != null) {
                return messageCenterModuleFactory.build(context, preferenceDataStore, privacyManager, airshipChannel, pushManager, airshipConfigOptions);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Message Center module", new Object[0]);
            return null;
        }
    }

    @Nullable
    public static Module preferenceCenter(@NonNull Context context, @NonNull PreferenceDataStore preferenceDataStore, @NonNull PrivacyManager privacyManager, @NonNull RemoteData remoteData) {
        try {
            PreferenceCenterModuleFactory preferenceCenterModuleFactory = (PreferenceCenterModuleFactory) a("com.urbanairship.preferencecenter.PreferenceCenterModuleFactoryImpl", PreferenceCenterModuleFactory.class);
            if (preferenceCenterModuleFactory != null) {
                return preferenceCenterModuleFactory.build(context, preferenceDataStore, privacyManager, remoteData);
            }
            return null;
        } catch (Exception e10) {
            UALog.e(e10, "Failed to build Preference Center module", new Object[0]);
            return null;
        }
    }
}
