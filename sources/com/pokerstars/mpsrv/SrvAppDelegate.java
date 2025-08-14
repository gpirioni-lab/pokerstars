package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class SrvAppDelegate {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected SrvAppDelegate(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(SrvAppDelegate srvAppDelegate) {
        if (srvAppDelegate == null) {
            return 0;
        }
        return srvAppDelegate.swigCPtr;
    }

    protected static long swigRelease(SrvAppDelegate srvAppDelegate) {
        if (srvAppDelegate == null) {
            return 0;
        }
        if (srvAppDelegate.swigCMemOwn) {
            long j10 = srvAppDelegate.swigCPtr;
            srvAppDelegate.swigCMemOwn = false;
            srvAppDelegate.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public boolean areVoiceCallsSupported() {
        return mpsrvJNI.SrvAppDelegate_areVoiceCallsSupported(this.swigCPtr, this);
    }

    public boolean createLogcatFile() {
        return mpsrvJNI.SrvAppDelegate_createLogcatFile(this.swigCPtr, this);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_SrvAppDelegate(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public String formatDateTimeWithSecTZ(@NonNull String str) {
        return mpsrvJNI.SrvAppDelegate_formatDateTimeWithSecTZ(this.swigCPtr, this, str);
    }

    public void geoLocationMissingPermissionDetected(@NonNull PYRLocationPermissionMissing pYRLocationPermissionMissing) {
        mpsrvJNI.SrvAppDelegate_geoLocationMissingPermissionDetected(this.swigCPtr, this, pYRLocationPermissionMissing.swigValue());
    }

    public long getAppInstallTime() {
        return mpsrvJNI.SrvAppDelegate_getAppInstallTime(this.swigCPtr, this);
    }

    @NonNull
    public String getAppName() {
        return mpsrvJNI.SrvAppDelegate_getAppName(this.swigCPtr, this);
    }

    @NonNull
    public String getAppVersion() {
        return mpsrvJNI.SrvAppDelegate_getAppVersion(this.swigCPtr, this);
    }

    public Object getAssetManager() {
        return mpsrvJNI.SrvAppDelegate_getAssetManager(this.swigCPtr, this);
    }

    public byte[] getBytesForFile(@NonNull String str) {
        return mpsrvJNI.SrvAppDelegate_getBytesForFile(this.swigCPtr, this, str);
    }

    @NonNull
    public String getCachePath() {
        return mpsrvJNI.SrvAppDelegate_getCachePath(this.swigCPtr, this);
    }

    public PYRConnectionStatus getConnectionStatus() {
        return PYRConnectionStatus.swigToEnum(mpsrvJNI.SrvAppDelegate_getConnectionStatus(this.swigCPtr, this));
    }

    @NonNull
    public String getCurrentNetworkConnectionType() {
        return mpsrvJNI.SrvAppDelegate_getCurrentNetworkConnectionType(this.swigCPtr, this);
    }

    @NonNull
    public String getCurrentNetworkConnectionTypeSubName() {
        return mpsrvJNI.SrvAppDelegate_getCurrentNetworkConnectionTypeSubName(this.swigCPtr, this);
    }

    @NonNull
    public String getDeviceBatch() {
        return mpsrvJNI.SrvAppDelegate_getDeviceBatch(this.swigCPtr, this);
    }

    @NonNull
    public String getDeviceModel() {
        return mpsrvJNI.SrvAppDelegate_getDeviceModel(this.swigCPtr, this);
    }

    @NonNull
    public String getDeviceModelName() {
        return mpsrvJNI.SrvAppDelegate_getDeviceModelName(this.swigCPtr, this);
    }

    public VectorDisplay getDisplays() {
        return new VectorDisplay(mpsrvJNI.SrvAppDelegate_getDisplays(this.swigCPtr, this), true);
    }

    @NonNull
    public String getHttpsProxy() {
        return mpsrvJNI.SrvAppDelegate_getHttpsProxy(this.swigCPtr, this);
    }

    public int getInteger(@Nullable String str, int i10) {
        return mpsrvJNI.SrvAppDelegate_getInteger(this.swigCPtr, this, str, i10);
    }

    @NonNull
    public String getKbdLanguage() {
        return mpsrvJNI.SrvAppDelegate_getKbdLanguage(this.swigCPtr, this);
    }

    @NonNull
    public String getLogcatFileName() {
        return mpsrvJNI.SrvAppDelegate_getLogcatFileName(this.swigCPtr, this);
    }

    @NonNull
    public String getMachineId() {
        return mpsrvJNI.SrvAppDelegate_getMachineId(this.swigCPtr, this);
    }

    @NonNull
    public String getMake() {
        return mpsrvJNI.SrvAppDelegate_getMake(this.swigCPtr, this);
    }

    @NonNull
    public String getModel() {
        return mpsrvJNI.SrvAppDelegate_getModel(this.swigCPtr, this);
    }

    @NonNull
    public String getNetworkCarrierName() {
        return mpsrvJNI.SrvAppDelegate_getNetworkCarrierName(this.swigCPtr, this);
    }

    public long getOSInstallTime() {
        return mpsrvJNI.SrvAppDelegate_getOSInstallTime(this.swigCPtr, this);
    }

    @NonNull
    public String getOSLanguage() {
        return mpsrvJNI.SrvAppDelegate_getOSLanguage(this.swigCPtr, this);
    }

    @NonNull
    public String getOSVersion() {
        return mpsrvJNI.SrvAppDelegate_getOSVersion(this.swigCPtr, this);
    }

    @NonNull
    public String getOsBrand() {
        return mpsrvJNI.SrvAppDelegate_getOsBrand(this.swigCPtr, this);
    }

    public long getPhysicalMemory() {
        return mpsrvJNI.SrvAppDelegate_getPhysicalMemory(this.swigCPtr, this);
    }

    public double getScreenSize() {
        return mpsrvJNI.SrvAppDelegate_getScreenSize(this.swigCPtr, this);
    }

    @NonNull
    public String getString(@Nullable String str) {
        return mpsrvJNI.SrvAppDelegate_getString(this.swigCPtr, this, str);
    }

    @NonNull
    public String getSystemLocale() {
        return mpsrvJNI.SrvAppDelegate_getSystemLocale(this.swigCPtr, this);
    }

    public int getTimeOffsetMinutes() {
        return mpsrvJNI.SrvAppDelegate_getTimeOffsetMinutes(this.swigCPtr, this);
    }

    @NonNull
    public PYRTimeZone getTimeZoneFromSystem() {
        return PYRTimeZone.swigToEnum(mpsrvJNI.SrvAppDelegate_getTimeZoneFromSystem(this.swigCPtr, this));
    }

    @NonNull
    public String getTimeZoneFullName() {
        return mpsrvJNI.SrvAppDelegate_getTimeZoneFullName(this.swigCPtr, this);
    }

    @NonNull
    public String getTimeZoneString() {
        return mpsrvJNI.SrvAppDelegate_getTimeZoneString(this.swigCPtr, this);
    }

    public void invoke() {
        mpsrvJNI.SrvAppDelegate_invoke(this.swigCPtr, this);
    }

    public boolean isEmulator() {
        return mpsrvJNI.SrvAppDelegate_isEmulator(this.swigCPtr, this);
    }

    public boolean isLimitedAdvertisingTracking() {
        return mpsrvJNI.SrvAppDelegate_isLimitedAdvertisingTracking(this.swigCPtr, this);
    }

    public boolean isTabletDevice() {
        return mpsrvJNI.SrvAppDelegate_isTabletDevice(this.swigCPtr, this);
    }

    @NonNull
    public String loadProfile() {
        return mpsrvJNI.SrvAppDelegate_loadProfile(this.swigCPtr, this);
    }

    public void logEvent(@NonNull String str, @NonNull String str2) {
        mpsrvJNI.SrvAppDelegate_logEvent(this.swigCPtr, this, str, str2);
    }

    public void logFormattedInfo(@NonNull String str, @NonNull String str2) {
        mpsrvJNI.SrvAppDelegate_logFormattedInfo(this.swigCPtr, this, str, str2);
    }

    public void notifyApplicationPause() {
        mpsrvJNI.SrvAppDelegate_notifyApplicationPause(this.swigCPtr, this);
    }

    public void notifyApplicationResume() {
        mpsrvJNI.SrvAppDelegate_notifyApplicationResume(this.swigCPtr, this);
    }

    public void performDeviceModdedCheck() {
        mpsrvJNI.SrvAppDelegate_performDeviceModdedCheck(this.swigCPtr, this);
    }

    public void postInvoke() {
        mpsrvJNI.SrvAppDelegate_postInvoke(this.swigCPtr, this);
    }

    public void remove(@Nullable String str) {
        mpsrvJNI.SrvAppDelegate_remove(this.swigCPtr, this, str);
    }

    public void reportError(@NonNull String str) {
        mpsrvJNI.SrvAppDelegate_reportError(this.swigCPtr, this, str);
    }

    public void reportLocationData(@NonNull String str) {
        mpsrvJNI.SrvAppDelegate_reportLocationData__SWIG_0(this.swigCPtr, this, str);
    }

    public void saveProfile(@NonNull String str) {
        mpsrvJNI.SrvAppDelegate_saveProfile(this.swigCPtr, this, str);
    }

    public void setDeviceProbablyRooted(boolean z10) {
        mpsrvJNI.SrvAppDelegate_setDeviceProbablyRooted(this.swigCPtr, this, z10);
    }

    public void setInteger(@Nullable String str, int i10) {
        mpsrvJNI.SrvAppDelegate_setInteger(this.swigCPtr, this, str, i10);
    }

    public void setString(@Nullable String str, @Nullable String str2) {
        mpsrvJNI.SrvAppDelegate_setString(this.swigCPtr, this, str, str2);
    }

    /* access modifiers changed from: protected */
    public void swigDirectorDisconnect() {
        this.swigCMemOwn = false;
        delete();
    }

    public void swigReleaseOwnership() {
        this.swigCMemOwn = false;
        mpsrvJNI.SrvAppDelegate_change_ownership(this, this.swigCPtr, false);
    }

    public void swigTakeOwnership() {
        this.swigCMemOwn = true;
        mpsrvJNI.SrvAppDelegate_change_ownership(this, this.swigCPtr, true);
    }

    public void reportLocationData(@NonNull String str, int i10) {
        mpsrvJNI.SrvAppDelegate_reportLocationData__SWIG_1(this.swigCPtr, this, str, i10);
    }

    public SrvAppDelegate() {
        this(mpsrvJNI.new_SrvAppDelegate(), true);
        mpsrvJNI.SrvAppDelegate_director_connect(this, this.swigCPtr, true, true);
    }
}
