package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Configuration {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Configuration(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static boolean canShowCasino() {
        return mpsrvJNI.Configuration_canShowCasino();
    }

    public static boolean canShowSports() {
        return mpsrvJNI.Configuration_canShowSports();
    }

    public static long generateNewRequestId() {
        return mpsrvJNI.Configuration_generateNewRequestId();
    }

    @NonNull
    public static PYRBrand getBrand() {
        return PYRBrand.swigToEnum(mpsrvJNI.Configuration_getBrand());
    }

    public static String getBrandName() {
        return mpsrvJNI.Configuration_getBrandName();
    }

    protected static long getCPtr(Configuration configuration) {
        if (configuration == null) {
            return 0;
        }
        return configuration.swigCPtr;
    }

    public static PYRClientDevice getClientDevice() {
        return PYRClientDevice.swigToEnum(mpsrvJNI.Configuration_getClientDevice());
    }

    public static PYRClientOS getClientOS() {
        return PYRClientOS.swigToEnum(mpsrvJNI.Configuration_getClientOS());
    }

    public static PYRClientPlatform getClientPlatform() {
        return PYRClientPlatform.swigToEnum(mpsrvJNI.Configuration_getClientPlatform());
    }

    public static String getClientPlatformStr() {
        return mpsrvJNI.Configuration_getClientPlatformStr();
    }

    public static String getCountryCode() {
        return mpsrvJNI.Configuration_getCountryCode();
    }

    public static String getCurrentNetworkConnectionType() {
        return mpsrvJNI.Configuration_getCurrentNetworkConnectionType();
    }

    public static String getDiscVolumeLabel() {
        return mpsrvJNI.Configuration_getDiscVolumeLabel();
    }

    @NonNull
    public static PYRDownloadSource getDownloadSource() {
        return PYRDownloadSource.swigToEnum(mpsrvJNI.Configuration_getDownloadSource());
    }

    @NonNull
    public static PYREnvironment getEnvironment() {
        return PYREnvironment.swigToEnum(mpsrvJNI.Configuration_getEnvironment());
    }

    public static String getIceContext() {
        return mpsrvJNI.Configuration_getIceContext();
    }

    public static String getInstallId() {
        return mpsrvJNI.Configuration_getInstallId();
    }

    public static String getIpCountryCode() {
        return mpsrvJNI.Configuration_getIpCountryCode();
    }

    public static String getIpRegion() {
        return mpsrvJNI.Configuration_getIpRegion();
    }

    public static long getLicenceId() {
        return mpsrvJNI.Configuration_getLicenceId();
    }

    public static String getLocaleCode() {
        return mpsrvJNI.Configuration_getLocaleCode__SWIG_0();
    }

    @NonNull
    public static PYRLocale getLocaleFromSystemLocale(@NonNull String str) {
        return PYRLocale.swigToEnum(mpsrvJNI.Configuration_getLocaleFromSystemLocale(str));
    }

    public static String getLogPath() {
        return mpsrvJNI.Configuration_getLogPath();
    }

    public static String getMacAddress() {
        return mpsrvJNI.Configuration_getMacAddress();
    }

    public static PYRModdedDeviceStatus getModdedDeviceStatus() {
        return PYRModdedDeviceStatus.swigToEnum(mpsrvJNI.Configuration_getModdedDeviceStatus());
    }

    public static String getPassword() {
        return mpsrvJNI.Configuration_getPassword();
    }

    @NonNull
    public static PYRProductId getProductId() {
        return PYRProductId.swigToEnum(mpsrvJNI.Configuration_getProductId());
    }

    public static String getRegion() {
        return mpsrvJNI.Configuration_getRegion();
    }

    public static long getServerTime() {
        return mpsrvJNI.Configuration_getServerTime();
    }

    public static String getServerVersion() {
        return mpsrvJNI.Configuration_getServerVersion();
    }

    @NonNull
    public static PYRLicense getSiteId() {
        return PYRLicense.swigToEnum(mpsrvJNI.Configuration_getSiteId());
    }

    public static String getSiteIdName() {
        return mpsrvJNI.Configuration_getSiteIdName();
    }

    @NonNull
    public static PYRTimeZone getTimeZone() {
        return PYRTimeZone.swigToEnum(mpsrvJNI.Configuration_getTimeZone());
    }

    @NonNull
    public static PYRTimeZone getTimeZoneFromSystemTimeZone(long j10, long j11, boolean z10, @NonNull String str) {
        return PYRTimeZone.swigToEnum(mpsrvJNI.Configuration_getTimeZoneFromSystemTimeZone(j10, j11, z10, str));
    }

    public static String getUrlSchemeName() {
        return mpsrvJNI.Configuration_getUrlSchemeName();
    }

    public static boolean hasLicenseConfigFeature(PYRLicenseConfigFeature pYRLicenseConfigFeature) {
        return mpsrvJNI.Configuration_hasLicenseConfigFeature(pYRLicenseConfigFeature.swigValue());
    }

    public static boolean isAppFeatureEnabled(PYRAppFeatures pYRAppFeatures) {
        return mpsrvJNI.Configuration_isAppFeatureEnabled(pYRAppFeatures.swigValue());
    }

    public static boolean isApplicationScheme(@NonNull String str) {
        return mpsrvJNI.Configuration_isApplicationScheme(str);
    }

    public static boolean isConnected() {
        return mpsrvJNI.Configuration_isConnected();
    }

    public static boolean isInternalBuild() {
        return mpsrvJNI.Configuration_isInternalBuild();
    }

    public static boolean isSoundOn() {
        return mpsrvJNI.Configuration_isSoundOn();
    }

    public static void kkndx() {
        mpsrvJNI.Configuration_kkndx();
    }

    public static long reconnect() {
        return mpsrvJNI.Configuration_reconnect();
    }

    public static long requestAvatarGallery() {
        return mpsrvJNI.Configuration_requestAvatarGallery();
    }

    public static void setLocale(@NonNull PYRLocale pYRLocale) {
        mpsrvJNI.Configuration_setLocale(pYRLocale.swigValue());
    }

    public static void setShowCasino(boolean z10) {
        mpsrvJNI.Configuration_setShowCasino(z10);
    }

    public static void setShowSports(boolean z10) {
        mpsrvJNI.Configuration_setShowSports(z10);
    }

    public static void setSound(boolean z10) {
        mpsrvJNI.Configuration_setSound(z10);
    }

    public static void setTimeZone(@NonNull PYRTimeZone pYRTimeZone) {
        mpsrvJNI.Configuration_setTimeZone(pYRTimeZone.swigValue());
    }

    protected static long swigRelease(Configuration configuration) {
        if (configuration == null) {
            return 0;
        }
        if (configuration.swigCMemOwn) {
            long j10 = configuration.swigCPtr;
            configuration.swigCMemOwn = false;
            configuration.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public static boolean updateConfiguration(@NonNull String str) {
        return mpsrvJNI.Configuration_updateConfiguration(str);
    }

    public static boolean withMitId() {
        return mpsrvJNI.Configuration_withMitId();
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Configuration(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static String getLocaleCode(@NonNull PYRLocale pYRLocale) {
        return mpsrvJNI.Configuration_getLocaleCode__SWIG_1(pYRLocale.swigValue());
    }

    public static class Listener {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Listener(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Listener listener) {
            if (listener == null) {
                return 0;
            }
            return listener.swigCPtr;
        }

        protected static long swigRelease(Listener listener) {
            if (listener == null) {
                return 0;
            }
            if (listener.swigCMemOwn) {
                long j10 = listener.swigCPtr;
                listener.swigCMemOwn = false;
                listener.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mpsrvJNI.delete_Configuration_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onApplicationPause() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onApplicationPause(this.swigCPtr, this);
            } else {
                mpsrvJNI.Configuration_Listener_onApplicationPauseSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onApplicationResume() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onApplicationResume(this.swigCPtr, this);
            } else {
                mpsrvJNI.Configuration_Listener_onApplicationResumeSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onAvatarGalleryError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onAvatarGalleryError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Configuration_Listener_onAvatarGalleryErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onAvatarGalleryUpdated(long j10, VectorAvatarGalleryImage vectorAvatarGalleryImage, @NonNull AvatarGalleryCategory avatarGalleryCategory) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onAvatarGalleryUpdated(this.swigCPtr, this, j10, VectorAvatarGalleryImage.getCPtr(vectorAvatarGalleryImage), vectorAvatarGalleryImage, AvatarGalleryCategory.getCPtr(avatarGalleryCategory), avatarGalleryCategory);
                return;
            }
            mpsrvJNI.Configuration_Listener_onAvatarGalleryUpdatedSwigExplicitListener(this.swigCPtr, this, j10, VectorAvatarGalleryImage.getCPtr(vectorAvatarGalleryImage), vectorAvatarGalleryImage, AvatarGalleryCategory.getCPtr(avatarGalleryCategory), avatarGalleryCategory);
        }

        public void onConnectionLost() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onConnectionLost(this.swigCPtr, this);
            } else {
                mpsrvJNI.Configuration_Listener_onConnectionLostSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onConnectionPause() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onConnectionPause(this.swigCPtr, this);
            } else {
                mpsrvJNI.Configuration_Listener_onConnectionPauseSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onConnectionResume() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onConnectionResume(this.swigCPtr, this);
            } else {
                mpsrvJNI.Configuration_Listener_onConnectionResumeSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onCountryCodeUpdated(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onCountryCodeUpdated(this.swigCPtr, this, str, str2, str3, str4);
            } else {
                mpsrvJNI.Configuration_Listener_onCountryCodeUpdatedSwigExplicitListener(this.swigCPtr, this, str, str2, str3, str4);
            }
        }

        public void onLobbyProtocolMismatch() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onLobbyProtocolMismatch(this.swigCPtr, this);
            } else {
                mpsrvJNI.Configuration_Listener_onLobbyProtocolMismatchSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onModdedDeviceStatusUpdated() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onModdedDeviceStatusUpdated(this.swigCPtr, this);
            } else {
                mpsrvJNI.Configuration_Listener_onModdedDeviceStatusUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onShowCasinoUpdated(boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onShowCasinoUpdated(this.swigCPtr, this, z10);
            } else {
                mpsrvJNI.Configuration_Listener_onShowCasinoUpdatedSwigExplicitListener(this.swigCPtr, this, z10);
            }
        }

        public void onShowSportsUpdated(boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onShowSportsUpdated(this.swigCPtr, this, z10);
            } else {
                mpsrvJNI.Configuration_Listener_onShowSportsUpdatedSwigExplicitListener(this.swigCPtr, this, z10);
            }
        }

        public void onSoundSettingUpdated(boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onSoundSettingUpdated(this.swigCPtr, this, z10);
            } else {
                mpsrvJNI.Configuration_Listener_onSoundSettingUpdatedSwigExplicitListener(this.swigCPtr, this, z10);
            }
        }

        public void onSystemMaintenance(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Configuration_Listener_onSystemMaintenance(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Configuration_Listener_onSystemMaintenanceSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.Configuration_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.Configuration_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mpsrvJNI.new_Configuration_Listener(), true);
            mpsrvJNI.Configuration_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public Configuration() {
        this(mpsrvJNI.new_Configuration(), true);
    }
}
