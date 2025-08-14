package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Settings {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Settings(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(Settings settings) {
        if (settings == null) {
            return 0;
        }
        return settings.swigCPtr;
    }

    protected static long swigRelease(Settings settings) {
        if (settings == null) {
            return 0;
        }
        if (settings.swigCMemOwn) {
            long j10 = settings.swigCPtr;
            settings.swigCMemOwn = false;
            settings.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Settings(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getAppDomainName() {
        return mpsrvJNI.Settings_appDomainName_get(this.swigCPtr, this);
    }

    public long getAppFeatures() {
        return mpsrvJNI.Settings_appFeatures_get(this.swigCPtr, this);
    }

    @NonNull
    public String getBaseTranslationsPath() {
        return mpsrvJNI.Settings_baseTranslationsPath_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRBrand getBrand() {
        return PYRBrand.swigToEnum(mpsrvJNI.Settings_brand_get(this.swigCPtr, this));
    }

    @NonNull
    public PYRClientType getClientType() {
        return PYRClientType.swigToEnum(mpsrvJNI.Settings_clientType_get(this.swigCPtr, this));
    }

    public boolean getConnect() {
        return mpsrvJNI.Settings_connect_get(this.swigCPtr, this);
    }

    public boolean getDealJackpotsEnabled() {
        return mpsrvJNI.Settings_dealJackpotsEnabled_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRDownloadSource getDownloadSource() {
        return PYRDownloadSource.swigToEnum(mpsrvJNI.Settings_downloadSource_get(this.swigCPtr, this));
    }

    @NonNull
    public PYREnvironment getEnvironment() {
        return PYREnvironment.swigToEnum(mpsrvJNI.Settings_environment_get(this.swigCPtr, this));
    }

    public boolean getInternalBuild() {
        return mpsrvJNI.Settings_internalBuild_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRLicense getLicense() {
        return PYRLicense.swigToEnum(mpsrvJNI.Settings_license_get(this.swigCPtr, this));
    }

    @NonNull
    public PYRLocale getLocale() {
        return PYRLocale.swigToEnum(mpsrvJNI.Settings_locale_get(this.swigCPtr, this));
    }

    public long getPortP() {
        return mpsrvJNI.Settings_portP_get(this.swigCPtr, this);
    }

    public long getPortR() {
        return mpsrvJNI.Settings_portR_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRProductId getProductId() {
        return PYRProductId.swigToEnum(mpsrvJNI.Settings_productId_get(this.swigCPtr, this));
    }

    @NonNull
    public String getRamUrl() {
        return mpsrvJNI.Settings_ramUrl_get(this.swigCPtr, this);
    }

    @NonNull
    public String getReferenceDomainName() {
        return mpsrvJNI.Settings_referenceDomainName_get(this.swigCPtr, this);
    }

    @NonNull
    public String getStarsDomainName() {
        return mpsrvJNI.Settings_starsDomainName_get(this.swigCPtr, this);
    }

    @NonNull
    public PYRTimeZone getTimeZone() {
        return PYRTimeZone.swigToEnum(mpsrvJNI.Settings_timeZone_get(this.swigCPtr, this));
    }

    @NonNull
    public String getTranslationFileName() {
        return mpsrvJNI.Settings_translationFileName_get(this.swigCPtr, this);
    }

    public VectorString getUrlSchemeNames() {
        long Settings_urlSchemeNames_get = mpsrvJNI.Settings_urlSchemeNames_get(this.swigCPtr, this);
        if (Settings_urlSchemeNames_get == 0) {
            return null;
        }
        return new VectorString(Settings_urlSchemeNames_get, false);
    }

    public boolean getUseExternalReporting() {
        return mpsrvJNI.Settings_useExternalReporting_get(this.swigCPtr, this);
    }

    public MapStringString getWebUrlOverrides() {
        long Settings_webUrlOverrides_get = mpsrvJNI.Settings_webUrlOverrides_get(this.swigCPtr, this);
        if (Settings_webUrlOverrides_get == 0) {
            return null;
        }
        return new MapStringString(Settings_webUrlOverrides_get, false);
    }

    public boolean getWithPoker() {
        return mpsrvJNI.Settings_withPoker_get(this.swigCPtr, this);
    }

    public void setAppDomainName(@NonNull String str) {
        mpsrvJNI.Settings_appDomainName_set(this.swigCPtr, this, str);
    }

    public void setAppFeatures(long j10) {
        mpsrvJNI.Settings_appFeatures_set(this.swigCPtr, this, j10);
    }

    public void setBaseTranslationsPath(@NonNull String str) {
        mpsrvJNI.Settings_baseTranslationsPath_set(this.swigCPtr, this, str);
    }

    public void setBrand(@NonNull PYRBrand pYRBrand) {
        mpsrvJNI.Settings_brand_set(this.swigCPtr, this, pYRBrand.swigValue());
    }

    public void setClientType(@NonNull PYRClientType pYRClientType) {
        mpsrvJNI.Settings_clientType_set(this.swigCPtr, this, pYRClientType.swigValue());
    }

    public void setConnect(boolean z10) {
        mpsrvJNI.Settings_connect_set(this.swigCPtr, this, z10);
    }

    public void setDealJackpotsEnabled(boolean z10) {
        mpsrvJNI.Settings_dealJackpotsEnabled_set(this.swigCPtr, this, z10);
    }

    public void setDownloadSource(@NonNull PYRDownloadSource pYRDownloadSource) {
        mpsrvJNI.Settings_downloadSource_set(this.swigCPtr, this, pYRDownloadSource.swigValue());
    }

    public void setEnvironment(@NonNull PYREnvironment pYREnvironment) {
        mpsrvJNI.Settings_environment_set(this.swigCPtr, this, pYREnvironment.swigValue());
    }

    public void setInternalBuild(boolean z10) {
        mpsrvJNI.Settings_internalBuild_set(this.swigCPtr, this, z10);
    }

    public void setLicense(@NonNull PYRLicense pYRLicense) {
        mpsrvJNI.Settings_license_set(this.swigCPtr, this, pYRLicense.swigValue());
    }

    public void setLocale(@NonNull PYRLocale pYRLocale) {
        mpsrvJNI.Settings_locale_set(this.swigCPtr, this, pYRLocale.swigValue());
    }

    public void setPortP(long j10) {
        mpsrvJNI.Settings_portP_set(this.swigCPtr, this, j10);
    }

    public void setPortR(long j10) {
        mpsrvJNI.Settings_portR_set(this.swigCPtr, this, j10);
    }

    public void setProductId(@NonNull PYRProductId pYRProductId) {
        mpsrvJNI.Settings_productId_set(this.swigCPtr, this, pYRProductId.swigValue());
    }

    public void setRamUrl(@NonNull String str) {
        mpsrvJNI.Settings_ramUrl_set(this.swigCPtr, this, str);
    }

    public void setReferenceDomainName(@NonNull String str) {
        mpsrvJNI.Settings_referenceDomainName_set(this.swigCPtr, this, str);
    }

    public void setStarsDomainName(@NonNull String str) {
        mpsrvJNI.Settings_starsDomainName_set(this.swigCPtr, this, str);
    }

    public void setTimeZone(@NonNull PYRTimeZone pYRTimeZone) {
        mpsrvJNI.Settings_timeZone_set(this.swigCPtr, this, pYRTimeZone.swigValue());
    }

    public void setTranslationFileName(@NonNull String str) {
        mpsrvJNI.Settings_translationFileName_set(this.swigCPtr, this, str);
    }

    public void setUrlSchemeNames(VectorString vectorString) {
        mpsrvJNI.Settings_urlSchemeNames_set(this.swigCPtr, this, VectorString.getCPtr(vectorString), vectorString);
    }

    public void setUseExternalReporting(boolean z10) {
        mpsrvJNI.Settings_useExternalReporting_set(this.swigCPtr, this, z10);
    }

    public void setWebUrlOverrides(MapStringString mapStringString) {
        mpsrvJNI.Settings_webUrlOverrides_set(this.swigCPtr, this, MapStringString.getCPtr(mapStringString), mapStringString);
    }

    public void setWithPoker(boolean z10) {
        mpsrvJNI.Settings_withPoker_set(this.swigCPtr, this, z10);
    }

    public Settings() {
        this(mpsrvJNI.new_Settings(), true);
    }
}
