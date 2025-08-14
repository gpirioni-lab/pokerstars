package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Authorization {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Authorization(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static boolean allowEmailLogin() {
        return mpsrvJNI.Authorization_allowEmailLogin();
    }

    public static boolean canChangeTimeZone() {
        return mpsrvJNI.Authorization_canChangeTimeZone();
    }

    public static void geoLocationMissingPermissionDetected(@NonNull PYRLocationPermissionMissing pYRLocationPermissionMissing) {
        mpsrvJNI.Authorization_geoLocationMissingPermissionDetected(pYRLocationPermissionMissing.swigValue());
    }

    protected static long getCPtr(Authorization authorization) {
        if (authorization == null) {
            return 0;
        }
        return authorization.swigCPtr;
    }

    @NonNull
    public static PYRRewardType getRewardType() {
        return PYRRewardType.swigToEnum(mpsrvJNI.Authorization_getRewardType());
    }

    public static boolean hasLoginDateOfBirthExtra() {
        return mpsrvJNI.Authorization_hasLoginDateOfBirthExtra();
    }

    public static boolean hasSWClientFlag(PYRSWClientSWFlags pYRSWClientSWFlags, long j10) {
        return mpsrvJNI.Authorization_hasSWClientFlag(pYRSWClientSWFlags.swigValue(), j10);
    }

    public static boolean isAccountCreationRMFVisible() {
        return mpsrvJNI.Authorization_isAccountCreationRMFVisible();
    }

    public static boolean isAccountHistoryStatementVisible() {
        return mpsrvJNI.Authorization_isAccountHistoryStatementVisible();
    }

    public static boolean isBankIdSignupVisible() {
        return mpsrvJNI.Authorization_isBankIdSignupVisible();
    }

    public static boolean isBuyinLimitEx() {
        return mpsrvJNI.Authorization_isBuyinLimitEx();
    }

    public static boolean isCasinoLimitsVisible() {
        return mpsrvJNI.Authorization_isCasinoLimitsVisible();
    }

    public static boolean isCasinoLiveGamesVisible() {
        return mpsrvJNI.Authorization_isCasinoLiveGamesVisible();
    }

    public static boolean isCasinoSessionReminderVisible() {
        return mpsrvJNI.Authorization_isCasinoSessionReminderVisible();
    }

    public static boolean isCasinoVisible() {
        return mpsrvJNI.Authorization_isCasinoVisible();
    }

    public static boolean isChestOpening2Enabled() {
        return mpsrvJNI.Authorization_isChestOpening2Enabled();
    }

    public static boolean isChestPageEnabled() {
        return mpsrvJNI.Authorization_isChestPageEnabled();
    }

    public static boolean isConnectedAccountsVisible() {
        return mpsrvJNI.Authorization_isConnectedAccountsVisible();
    }

    public static boolean isCreateAccountCongratsPromoVisible() {
        return mpsrvJNI.Authorization_isCreateAccountCongratsPromoVisible();
    }

    public static boolean isCreateAccountMarketingOptInPreSelected() {
        return mpsrvJNI.Authorization_isCreateAccountMarketingOptInPreSelected();
    }

    public static boolean isCreateAccountMarketingOptInVisible() {
        return mpsrvJNI.Authorization_isCreateAccountMarketingOptInVisible();
    }

    public static boolean isDFSVisible() {
        return mpsrvJNI.Authorization_isDFSVisible();
    }

    public static boolean isDepositLimitEx() {
        return mpsrvJNI.Authorization_isDepositLimitEx();
    }

    public static boolean isDisableBuenosAiresFeatures() {
        return mpsrvJNI.Authorization_isDisableBuenosAiresFeatures();
    }

    public static boolean isFastDepositVisible() {
        return mpsrvJNI.Authorization_isFastDepositVisible();
    }

    public static boolean isFeatureVisible(@NonNull String str, boolean z10) {
        return mpsrvJNI.Authorization_isFeatureVisible__SWIG_0(str, z10);
    }

    public static boolean isFreeSpinsBonusesVisible() {
        return mpsrvJNI.Authorization_isFreeSpinsBonusesVisible();
    }

    public static boolean isFreemiumVisible() {
        return mpsrvJNI.Authorization_isFreemiumVisible();
    }

    public static boolean isGDPRConfirmStateNotRestrictedVisible() {
        return mpsrvJNI.Authorization_isGDPRConfirmStateNotRestrictedVisible();
    }

    public static boolean isGermanyWhiteListingEnabled() {
        return mpsrvJNI.Authorization_isGermanyWhiteListingEnabled();
    }

    public static boolean isICE2Enabled() {
        return mpsrvJNI.Authorization_isICE2Enabled();
    }

    public static boolean isIceLeaderBoardVisible() {
        return mpsrvJNI.Authorization_isIceLeaderBoardVisible();
    }

    public static boolean isIceVisible() {
        return mpsrvJNI.Authorization_isIceVisible();
    }

    public static boolean isInstantBonusesVisible() {
        return mpsrvJNI.Authorization_isInstantBonusesVisible();
    }

    public static boolean isMarketingPromoCodeFieldVisible() {
        return mpsrvJNI.Authorization_isMarketingPromoCodeFieldVisible();
    }

    public static boolean isMiniGameTicketsVisible() {
        return mpsrvJNI.Authorization_isMiniGameTicketsVisible();
    }

    public static boolean isMyStarsRewardsStoreVisible() {
        return mpsrvJNI.Authorization_isMyStarsRewardsStoreVisible();
    }

    public static boolean isMyStarsTMoneyVisible() {
        return mpsrvJNI.Authorization_isMyStarsTMoneyVisible();
    }

    public static boolean isMyStarsTournamnentTicketsVisible() {
        return mpsrvJNI.Authorization_isMyStarsTournamnentTicketsVisible();
    }

    public static boolean isMyStarsVisible() {
        return mpsrvJNI.Authorization_isMyStarsVisible();
    }

    public static boolean isNewUkAgeVerificationFlowDisabled() {
        return mpsrvJNI.Authorization_isNewUkAgeVerificationFlowDisabled();
    }

    public static boolean isOneTimePinVisible() {
        return mpsrvJNI.Authorization_isOneTimePinVisible();
    }

    public static boolean isPlayMoneyOnly() {
        return mpsrvJNI.Authorization_isPlayMoneyOnly();
    }

    public static boolean isRSAManagementVisible() {
        return mpsrvJNI.Authorization_isRSAManagementVisible();
    }

    public static boolean isShowLastLoginInfoVisible() {
        return mpsrvJNI.Authorization_isShowLastLoginInfoVisible();
    }

    public static boolean isSocialCasinoVisible() {
        return mpsrvJNI.Authorization_isSocialCasinoVisible();
    }

    public static boolean isSpendLimitVisible() {
        return mpsrvJNI.Authorization_isSpendLimitVisible();
    }

    public static boolean isSportsLimitsVisible() {
        return mpsrvJNI.Authorization_isSportsLimitsVisible();
    }

    public static boolean isSportsOptionsVisible() {
        return mpsrvJNI.Authorization_isSportsOptionsVisible();
    }

    public static boolean isSportsVisible() {
        return mpsrvJNI.Authorization_isSportsVisible();
    }

    public static boolean isStarsWebDepositEnabled() {
        return mpsrvJNI.Authorization_isStarsWebDepositEnabled();
    }

    public static boolean isWebTargetedNewsVisible() {
        return mpsrvJNI.Authorization_isWebTargetedNewsVisible();
    }

    public static void missingLocationPermissionResolved() {
        mpsrvJNI.Authorization_missingLocationPermissionResolved();
    }

    public static void reportLocationData(@NonNull String str, int i10) {
        mpsrvJNI.Authorization_reportLocationData(str, i10);
    }

    public static void resetLastShownTime(@NonNull String str) {
        mpsrvJNI.Authorization_resetLastShownTime(str);
    }

    public static void setMigrationDownloadPageVisibility(boolean z10) {
        mpsrvJNI.Authorization_setMigrationDownloadPageVisibility(z10);
    }

    protected static long swigRelease(Authorization authorization) {
        if (authorization == null) {
            return 0;
        }
        if (authorization.swigCMemOwn) {
            long j10 = authorization.swigCPtr;
            authorization.swigCMemOwn = false;
            authorization.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Authorization(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static boolean isFeatureVisible(@NonNull String str) {
        return mpsrvJNI.Authorization_isFeatureVisible__SWIG_1(str);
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
                    mpsrvJNI.delete_Authorization_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onFeatureListChanged() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authorization_Listener_onFeatureListChanged(this.swigCPtr, this);
            } else {
                mpsrvJNI.Authorization_Listener_onFeatureListChangedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onGeoLocationError(@NonNull PYRGeoLocationError pYRGeoLocationError, @NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authorization_Listener_onGeoLocationError(this.swigCPtr, this, pYRGeoLocationError.swigValue(), str);
            } else {
                mpsrvJNI.Authorization_Listener_onGeoLocationErrorSwigExplicitListener(this.swigCPtr, this, pYRGeoLocationError.swigValue(), str);
            }
        }

        public void onGeoLocationPending(@NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authorization_Listener_onGeoLocationPending(this.swigCPtr, this, str);
            } else {
                mpsrvJNI.Authorization_Listener_onGeoLocationPendingSwigExplicitListener(this.swigCPtr, this, str);
            }
        }

        public void onGeoLocationSuccess() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authorization_Listener_onGeoLocationSuccess(this.swigCPtr, this);
            } else {
                mpsrvJNI.Authorization_Listener_onGeoLocationSuccessSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onLocationPermissionMissing(@NonNull PYRLocationPermissionMissing pYRLocationPermissionMissing) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authorization_Listener_onLocationPermissionMissing(this.swigCPtr, this, pYRLocationPermissionMissing.swigValue());
            } else {
                mpsrvJNI.Authorization_Listener_onLocationPermissionMissingSwigExplicitListener(this.swigCPtr, this, pYRLocationPermissionMissing.swigValue());
            }
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.Authorization_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.Authorization_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mpsrvJNI.new_Authorization_Listener(), true);
            mpsrvJNI.Authorization_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public Authorization() {
        this(mpsrvJNI.new_Authorization(), true);
    }
}
