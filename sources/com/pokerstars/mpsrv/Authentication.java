package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Authentication {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Authentication(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static long activateRsa(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return mpsrvJNI.Authentication_activateRsa(str, str2, str3);
    }

    public static long canCreateNewAccount() {
        return mpsrvJNI.Authentication_canCreateNewAccount();
    }

    public static void cancelLogin() {
        mpsrvJNI.Authentication_cancelLogin();
    }

    public static long changeCustomPin(@NonNull String str, @NonNull String str2) {
        return mpsrvJNI.Authentication_changeCustomPin(str, str2);
    }

    public static long changePassword(@NonNull String str) {
        return mpsrvJNI.Authentication_changePassword(str);
    }

    public static long changePinState(@NonNull String str, PYRPinAction pYRPinAction, @NonNull String str2) {
        return mpsrvJNI.Authentication_changePinState(str, pYRPinAction.swigValue(), str2);
    }

    public static long changeRsaState(@NonNull String str, @NonNull String str2, PYRPinAction pYRPinAction, @NonNull String str3) {
        return mpsrvJNI.Authentication_changeRsaState(str, str2, pYRPinAction.swigValue(), str3);
    }

    public static long checkEmail(@NonNull String str) {
        return mpsrvJNI.Authentication_checkEmail(str);
    }

    public static AcceptanceStatus checkNationalDocument(@NonNull String str, @NonNull MapUserDataUpdateToString mapUserDataUpdateToString, long j10) {
        return new AcceptanceStatus(mpsrvJNI.Authentication_checkNationalDocument(str, MapUserDataUpdateToString.getCPtr(mapUserDataUpdateToString), mapUserDataUpdateToString, j10), true);
    }

    public static AcceptanceStatus checkPasswordStrength(@NonNull String str, @NonNull String str2, long j10) {
        return new AcceptanceStatus(mpsrvJNI.Authentication_checkPasswordStrength(str, str2, j10), true);
    }

    public static AcceptanceStatus checkPinStrength(@NonNull String str, long j10) {
        return new AcceptanceStatus(mpsrvJNI.Authentication_checkPinStrength(str, j10), true);
    }

    public static AcceptanceStatus checkStarsIdStrength(@NonNull String str, long j10) {
        return new AcceptanceStatus(mpsrvJNI.Authentication_checkStarsIdStrength(str, j10), true);
    }

    public static long checkUserName(@NonNull String str) {
        return mpsrvJNI.Authentication_checkUserName(str);
    }

    public static void clearIceNumChanges() {
        mpsrvJNI.Authentication_clearIceNumChanges();
    }

    public static long clearStrongAuth(VectorString vectorString, @NonNull String str) {
        return mpsrvJNI.Authentication_clearStrongAuth(VectorString.getCPtr(vectorString), vectorString, str);
    }

    public static long connectTwitch(@NonNull String str) {
        return mpsrvJNI.Authentication_connectTwitch(str);
    }

    public static long createCustomPin(@NonNull String str) {
        return mpsrvJNI.Authentication_createCustomPin(str);
    }

    public static long createNewAccount(@NonNull SignUpInfo signUpInfo, boolean z10) {
        return mpsrvJNI.Authentication_createNewAccount(SignUpInfo.getCPtr(signUpInfo), signUpInfo, z10);
    }

    public static String getAvcReminderInfo() {
        return mpsrvJNI.Authentication_getAvcReminderInfo();
    }

    protected static long getCPtr(Authentication authentication) {
        if (authentication == null) {
            return 0;
        }
        return authentication.swigCPtr;
    }

    public static String getChestInfo() {
        return mpsrvJNI.Authentication_getChestInfo();
    }

    @NonNull
    public static PYRLicense getDownloadSiteId() {
        return PYRLicense.swigToEnum(mpsrvJNI.Authentication_getDownloadSiteId());
    }

    public static long getIceNumChanges() {
        return mpsrvJNI.Authentication_getIceNumChanges();
    }

    @NonNull
    public static PYRLimitedLoginMode getLimitedLoginMode() {
        return PYRLimitedLoginMode.swigToEnum(mpsrvJNI.Authentication_getLimitedLoginMode());
    }

    @NonNull
    public static PYRLicense getMigrationTargetSiteId() {
        return PYRLicense.swigToEnum(mpsrvJNI.Authentication_getMigrationTargetSiteId());
    }

    public static String getMitIdToken() {
        return mpsrvJNI.Authentication_getMitIdToken();
    }

    public static long getRevalidationOptions() {
        return mpsrvJNI.Authentication_getRevalidationOptions();
    }

    public static PYRPinStatus getRsaStatus() {
        return PYRPinStatus.swigToEnum(mpsrvJNI.Authentication_getRsaStatus());
    }

    public static long getSessionStartTime() {
        return mpsrvJNI.Authentication_getSessionStartTime();
    }

    public static PYRPinStatus getStarsPinStatus() {
        return PYRPinStatus.swigToEnum(mpsrvJNI.Authentication_getStarsPinStatus());
    }

    public static StarsRewardInfo getStarsRewardInfo() {
        return new StarsRewardInfo(mpsrvJNI.Authentication_getStarsRewardInfo(), true);
    }

    public static long getStrongAuthSecurityQuestions() {
        return mpsrvJNI.Authentication_getStrongAuthSecurityQuestions();
    }

    public static String getWebNotificationPayload() {
        return mpsrvJNI.Authentication_getWebNotificationPayload();
    }

    public static boolean isLoggedIn() {
        return mpsrvJNI.Authentication_isLoggedIn();
    }

    public static boolean isReconnecting() {
        return mpsrvJNI.Authentication_isReconnecting();
    }

    public static long login(@NonNull String str, @NonNull String str2) {
        return mpsrvJNI.Authentication_login(str, str2);
    }

    public static long loginAuthExtra(@NonNull String str, @NonNull String str2, @NonNull String str3, int i10, int i11, int i12) {
        return mpsrvJNI.Authentication_loginAuthExtra(str, str2, str3, i10, i11, i12);
    }

    public static long loginIDP(@NonNull String str, @NonNull String str2) {
        return mpsrvJNI.Authentication_loginIDP(str, str2);
    }

    public static long loginOneTimePassword(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        return mpsrvJNI.Authentication_loginOneTimePassword(str, str2, str3, str4);
    }

    public static long loginPin(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return mpsrvJNI.Authentication_loginPin(str, str2, str3);
    }

    public static long loginRSA(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        return mpsrvJNI.Authentication_loginRSA(str, str2, str3, str4);
    }

    public static long loginSilent() {
        return mpsrvJNI.Authentication_loginSilent();
    }

    public static long marketingOptIn(boolean z10) {
        return mpsrvJNI.Authentication_marketingOptIn(z10);
    }

    public static long maxNumCharsForUpdateType(@NonNull PYRUserDataUpdateType pYRUserDataUpdateType) {
        return mpsrvJNI.Authentication_maxNumCharsForUpdateType(pYRUserDataUpdateType.swigValue());
    }

    public static long participateInUpcomingLeaderBoards(boolean z10) {
        return mpsrvJNI.Authentication_participateInUpcomingLeaderBoards(z10);
    }

    public static long reactivateDormantAccount() {
        return mpsrvJNI.Authentication_reactivateDormantAccount();
    }

    public static long reconnectRSA(@NonNull String str, @NonNull String str2) {
        return mpsrvJNI.Authentication_reconnectRSA(str, str2);
    }

    public static long recoverPin() {
        return mpsrvJNI.Authentication_recoverPin();
    }

    public static long relogin() {
        return mpsrvJNI.Authentication_relogin();
    }

    public static long reloginWithExtra(int i10, int i11, int i12) {
        return mpsrvJNI.Authentication_reloginWithExtra(i10, i11, i12);
    }

    public static long reportPlayerInactivityTimeout() {
        return mpsrvJNI.Authentication_reportPlayerInactivityTimeout();
    }

    public static long requestBdua(boolean z10) {
        return mpsrvJNI.Authentication_requestBdua__SWIG_0(z10);
    }

    public static long requestGameLimits(VectorLimitType vectorLimitType) {
        return mpsrvJNI.Authentication_requestGameLimits(VectorLimitType.getCPtr(vectorLimitType), vectorLimitType);
    }

    public static long requestLastLoginInfo() {
        return mpsrvJNI.Authentication_requestLastLoginInfo();
    }

    public static long requestLogout(boolean z10) {
        return mpsrvJNI.Authentication_requestLogout(z10);
    }

    public static void requestSendRevalidationSms() {
        mpsrvJNI.Authentication_requestSendRevalidationSms();
    }

    public static long requestSessionStatus() {
        return mpsrvJNI.Authentication_requestSessionStatus();
    }

    public static long requestSessionTransfer() {
        return mpsrvJNI.Authentication_requestSessionTransfer();
    }

    public static long requestUserInfo(boolean z10) {
        return mpsrvJNI.Authentication_requestUserInfo__SWIG_0(z10);
    }

    public static long requestWebAuthParams(@NonNull PYRWebTokenType pYRWebTokenType, boolean z10) {
        return mpsrvJNI.Authentication_requestWebAuthParams(pYRWebTokenType.swigValue(), z10);
    }

    public static long requestWebToken(@NonNull PYRWebTokenType pYRWebTokenType, boolean z10) {
        return mpsrvJNI.Authentication_requestWebToken__SWIG_0(pYRWebTokenType.swigValue(), z10);
    }

    public static long resendMobileValidationCode(boolean z10) {
        return mpsrvJNI.Authentication_resendMobileValidationCode(z10);
    }

    public static long resumeLogout() {
        return mpsrvJNI.Authentication_resumeLogout();
    }

    public static long revalidateUserChallengeQuestions(VectorString vectorString) {
        return mpsrvJNI.Authentication_revalidateUserChallengeQuestions(VectorString.getCPtr(vectorString), vectorString);
    }

    public static long revalidateUserSMS(@NonNull String str) {
        return mpsrvJNI.Authentication_revalidateUserSMS(str);
    }

    public static void sendAdminInfoReply() {
        mpsrvJNI.Authentication_sendAdminInfoReply();
    }

    public static long setAutoAcceptPriceChangesFlag(boolean z10) {
        return mpsrvJNI.Authentication_setAutoAcceptPriceChangesFlag(z10);
    }

    public static long setGameLimits(VectorLimitInfo vectorLimitInfo) {
        return mpsrvJNI.Authentication_setGameLimits(VectorLimitInfo.getCPtr(vectorLimitInfo), vectorLimitInfo);
    }

    public static long setOddsFormat(@NonNull PYROddsFormat pYROddsFormat) {
        return mpsrvJNI.Authentication_setOddsFormat(pYROddsFormat.swigValue());
    }

    public static long setPlayerAvatarImage(long j10) {
        return mpsrvJNI.Authentication_setPlayerAvatarImage(j10);
    }

    public static long showInActiveLeaderBoards(boolean z10) {
        return mpsrvJNI.Authentication_showInActiveLeaderBoards(z10);
    }

    public static long starsRewardsOptIn(boolean z10) {
        return mpsrvJNI.Authentication_starsRewardsOptIn(z10);
    }

    protected static long swigRelease(Authentication authentication) {
        if (authentication == null) {
            return 0;
        }
        if (authentication.swigCMemOwn) {
            long j10 = authentication.swigCPtr;
            authentication.swigCMemOwn = false;
            authentication.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public static void updateIDPToken(Error error, @NonNull String str, boolean z10) {
        mpsrvJNI.Authentication_updateIDPToken(Error.getCPtr(error), error, str, z10);
    }

    public static void updateMitIdToken(@NonNull String str) {
        mpsrvJNI.Authentication_updateMitIdToken(str);
    }

    public static void updatePassword(@NonNull String str) {
        mpsrvJNI.Authentication_updatePassword(str);
    }

    public static void updatePin(@NonNull String str) {
        mpsrvJNI.Authentication_updatePin(str);
    }

    public static long updateUserData(@NonNull MapUserDataUpdateToString mapUserDataUpdateToString, VectorUserDataUpdateErrorType vectorUserDataUpdateErrorType) {
        return mpsrvJNI.Authentication_updateUserData__SWIG_0(MapUserDataUpdateToString.getCPtr(mapUserDataUpdateToString), mapUserDataUpdateToString, VectorUserDataUpdateErrorType.getCPtr(vectorUserDataUpdateErrorType), vectorUserDataUpdateErrorType);
    }

    public static void updateWebTokens() {
        mpsrvJNI.Authentication_updateWebTokens();
    }

    public static boolean useWebMigration() {
        return mpsrvJNI.Authentication_useWebMigration();
    }

    public static boolean validateCurrentPin(@NonNull String str) {
        return mpsrvJNI.Authentication_validateCurrentPin(str);
    }

    public static AcceptanceStatus validateDocumentInfoDates(@NonNull MapUserDataUpdateToString mapUserDataUpdateToString, long j10) {
        return new AcceptanceStatus(mpsrvJNI.Authentication_validateDocumentInfoDates(MapUserDataUpdateToString.getCPtr(mapUserDataUpdateToString), mapUserDataUpdateToString, j10), true);
    }

    public static long validateMobilePhone(long j10) {
        return mpsrvJNI.Authentication_validateMobilePhone(j10);
    }

    public static long validateRsaSerialNumber(@NonNull String str) {
        return mpsrvJNI.Authentication_validateRsaSerialNumber(str);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Authentication(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static long requestBdua() {
        return mpsrvJNI.Authentication_requestBdua__SWIG_1();
    }

    public static long requestUserInfo() {
        return mpsrvJNI.Authentication_requestUserInfo__SWIG_1();
    }

    public static long requestWebToken(@NonNull PYRWebTokenType pYRWebTokenType) {
        return mpsrvJNI.Authentication_requestWebToken__SWIG_1(pYRWebTokenType.swigValue());
    }

    public static long updateUserData(@NonNull MapUserDataUpdateToString mapUserDataUpdateToString) {
        return mpsrvJNI.Authentication_updateUserData__SWIG_1(MapUserDataUpdateToString.getCPtr(mapUserDataUpdateToString), mapUserDataUpdateToString);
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
                    mpsrvJNI.delete_Authentication_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onAccountValidationReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onAccountValidationReminder(this.swigCPtr, this, str, str2, str3, z10);
            } else {
                mpsrvJNI.Authentication_Listener_onAccountValidationReminderSwigExplicitListener(this.swigCPtr, this, str, str2, str3, z10);
            }
        }

        public void onActionRequested(@NonNull ActionRequest actionRequest) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onActionRequested(this.swigCPtr, this, ActionRequest.getCPtr(actionRequest), actionRequest);
                return;
            }
            mpsrvJNI.Authentication_Listener_onActionRequestedSwigExplicitListener(this.swigCPtr, this, ActionRequest.getCPtr(actionRequest), actionRequest);
        }

        public void onActivateRsa(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onActivateRsa(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onActivateRsaSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onActivateRsaError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onActivateRsaError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onActivateRsaErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onAvcReminder(long j10, boolean z10, @NonNull String str, PYRAccountValidationEventType pYRAccountValidationEventType) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onAvcReminder(this.swigCPtr, this, j10, z10, str, pYRAccountValidationEventType.swigValue());
                return;
            }
            mpsrvJNI.Authentication_Listener_onAvcReminderSwigExplicitListener(this.swigCPtr, this, j10, z10, str, pYRAccountValidationEventType.swigValue());
        }

        public void onBduaError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onBduaError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onBduaErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onBduaUpdated(long j10, @NonNull Bdua bdua) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onBduaUpdated(this.swigCPtr, this, j10, Bdua.getCPtr(bdua), bdua);
                return;
            }
            mpsrvJNI.Authentication_Listener_onBduaUpdatedSwigExplicitListener(this.swigCPtr, this, j10, Bdua.getCPtr(bdua), bdua);
        }

        public void onCanCreateNewAccount(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCanCreateNewAccount(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onCanCreateNewAccountSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onCanCreateNewAccountError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCanCreateNewAccountError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onCanCreateNewAccountErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onChangeCustomPin(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangeCustomPin(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onChangeCustomPinSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onChangeCustomPinError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangeCustomPinError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onChangeCustomPinErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onChangePassword(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangePassword(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onChangePasswordSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onChangePasswordError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangePasswordError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onChangePasswordErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onChangePinState(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangePinState(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onChangePinStateSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onChangePinStateError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangePinStateError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onChangePinStateErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onChangeRsaState(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangeRsaState(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onChangeRsaStateSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onChangeRsaStateError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onChangeRsaStateError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onChangeRsaStateErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onCheckEmail(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCheckEmail(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onCheckEmailSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onCheckEmailError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCheckEmailError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onCheckEmailErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onCheckUserName(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCheckUserName(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onCheckUserNameSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onCheckUserNameError(@NonNull Error error, VectorString vectorString) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCheckUserNameError(this.swigCPtr, this, Error.getCPtr(error), error, VectorString.getCPtr(vectorString), vectorString);
                return;
            }
            mpsrvJNI.Authentication_Listener_onCheckUserNameErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error, VectorString.getCPtr(vectorString), vectorString);
        }

        public void onClearStrongAuth(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onClearStrongAuth(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onClearStrongAuthSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onClearStrongAuthError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onClearStrongAuthError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onClearStrongAuthErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onConnectTwitch(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onConnectTwitch(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onConnectTwitchSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onConnectTwitchError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onConnectTwitchError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onConnectTwitchErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onCreateCustomPin(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCreateCustomPin(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onCreateCustomPinSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onCreateCustomPinError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCreateCustomPinError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onCreateCustomPinErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onCreateNewAccount(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCreateNewAccount(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onCreateNewAccountSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onCreateNewAccountError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onCreateNewAccountError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onCreateNewAccountErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onIceDataUpdated(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onIceDataUpdated(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onIceDataUpdatedSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onLastLoginInfoError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLastLoginInfoError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onLastLoginInfoErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onLastLoginInfoUpdated(long j10, @NonNull LastLoginInfo lastLoginInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLastLoginInfoUpdated(this.swigCPtr, this, j10, LastLoginInfo.getCPtr(lastLoginInfo), lastLoginInfo);
                return;
            }
            mpsrvJNI.Authentication_Listener_onLastLoginInfoUpdatedSwigExplicitListener(this.swigCPtr, this, j10, LastLoginInfo.getCPtr(lastLoginInfo), lastLoginInfo);
        }

        public void onLicenseMismatch(LicenseMismatchInfo licenseMismatchInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLicenseMismatch(this.swigCPtr, this, LicenseMismatchInfo.getCPtr(licenseMismatchInfo), licenseMismatchInfo);
                return;
            }
            mpsrvJNI.Authentication_Listener_onLicenseMismatchSwigExplicitListener(this.swigCPtr, this, LicenseMismatchInfo.getCPtr(licenseMismatchInfo), licenseMismatchInfo);
        }

        public void onLimitedModeChanged() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLimitedModeChanged(this.swigCPtr, this);
            } else {
                mpsrvJNI.Authentication_Listener_onLimitedModeChangedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onLogin(long j10, @NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLogin(this.swigCPtr, this, j10, str);
            } else {
                mpsrvJNI.Authentication_Listener_onLoginSwigExplicitListener(this.swigCPtr, this, j10, str);
            }
        }

        public void onLoginError(@NonNull Error error, @NonNull PYRLoginAction pYRLoginAction, @NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLoginError(this.swigCPtr, this, Error.getCPtr(error), error, pYRLoginAction.swigValue(), str);
                return;
            }
            mpsrvJNI.Authentication_Listener_onLoginErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error, pYRLoginAction.swigValue(), str);
        }

        public void onLogout(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLogout(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onLogoutSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onLogoutMessage(long j10, @NonNull String str, @NonNull String str2) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLogoutMessage(this.swigCPtr, this, j10, str, str2);
            } else {
                mpsrvJNI.Authentication_Listener_onLogoutMessageSwigExplicitListener(this.swigCPtr, this, j10, str, str2);
            }
        }

        public void onLogoutValidationReminder(long j10, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onLogoutValidationReminder(this.swigCPtr, this, j10, str, str2, str3);
            } else {
                mpsrvJNI.Authentication_Listener_onLogoutValidationReminderSwigExplicitListener(this.swigCPtr, this, j10, str, str2, str3);
            }
        }

        public void onMarketingOptIn(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onMarketingOptIn(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onMarketingOptInSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onMarketingOptInError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onMarketingOptInError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onMarketingOptInErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onMitIdUpdated(@NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onMitIdUpdated(this.swigCPtr, this, str);
            } else {
                mpsrvJNI.Authentication_Listener_onMitIdUpdatedSwigExplicitListener(this.swigCPtr, this, str);
            }
        }

        public void onMultiPurposeChestIssued() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onMultiPurposeChestIssued(this.swigCPtr, this);
            } else {
                mpsrvJNI.Authentication_Listener_onMultiPurposeChestIssuedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onParticipateInUpcomingLeaderBoardsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onParticipateInUpcomingLeaderBoardsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onParticipateInUpcomingLeaderBoardsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onParticipateInUpcomingLeaderBoardsUpdated(long j10, boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onParticipateInUpcomingLeaderBoardsUpdated(this.swigCPtr, this, j10, z10);
            } else {
                mpsrvJNI.Authentication_Listener_onParticipateInUpcomingLeaderBoardsUpdatedSwigExplicitListener(this.swigCPtr, this, j10, z10);
            }
        }

        public void onPlayerAvatarImageError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onPlayerAvatarImageError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onPlayerAvatarImageErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onPlayerAvatarImageUpdated(long j10, long j11) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onPlayerAvatarImageUpdated(this.swigCPtr, this, j10, j11);
            } else {
                mpsrvJNI.Authentication_Listener_onPlayerAvatarImageUpdatedSwigExplicitListener(this.swigCPtr, this, j10, j11);
            }
        }

        public void onPlayerBlacklistedNotify(@NonNull Error error, @NonNull String str, @NonNull String str2, boolean z10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onPlayerBlacklistedNotify(this.swigCPtr, this, Error.getCPtr(error), error, str, str2, z10);
                return;
            }
            mpsrvJNI.Authentication_Listener_onPlayerBlacklistedNotifySwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error, str, str2, z10);
        }

        public void onReactivateDormantAccount(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onReactivateDormantAccount(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onReactivateDormantAccountSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onReactivateDormantAccountError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onReactivateDormantAccountError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onReactivateDormantAccountErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onRecoverPin(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onRecoverPin(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onRecoverPinSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onRecoverPinError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onRecoverPinError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onRecoverPinErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onReportPlayerInactivityTimeout(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onReportPlayerInactivityTimeout(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onReportPlayerInactivityTimeoutSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onReportPlayerInactivityTimeoutError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onReportPlayerInactivityTimeoutError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onReportPlayerInactivityTimeoutErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onRequestGameLimits(long j10, RequestGameLimitsReply requestGameLimitsReply) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onRequestGameLimits(this.swigCPtr, this, j10, RequestGameLimitsReply.getCPtr(requestGameLimitsReply), requestGameLimitsReply);
                return;
            }
            mpsrvJNI.Authentication_Listener_onRequestGameLimitsSwigExplicitListener(this.swigCPtr, this, j10, RequestGameLimitsReply.getCPtr(requestGameLimitsReply), requestGameLimitsReply);
        }

        public void onResendMobileValidationCode(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onResendMobileValidationCode(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onResendMobileValidationCodeSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onResendMobileValidationCodeError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onResendMobileValidationCodeError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onResendMobileValidationCodeErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onRevalidation(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onRevalidation(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onRevalidationSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onRevalidationError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onRevalidationError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onRevalidationErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onRevalidationOptions(long j10, @NonNull RevalidationOptions revalidationOptions) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onRevalidationOptions(this.swigCPtr, this, j10, RevalidationOptions.getCPtr(revalidationOptions), revalidationOptions);
                return;
            }
            mpsrvJNI.Authentication_Listener_onRevalidationOptionsSwigExplicitListener(this.swigCPtr, this, j10, RevalidationOptions.getCPtr(revalidationOptions), revalidationOptions);
        }

        public void onRevalidationOptionsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onRevalidationOptionsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onRevalidationOptionsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSessionStartTimeError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSessionStartTimeError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onSessionStartTimeErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSessionStartTimeUpdated(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSessionStartTimeUpdated(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onSessionStartTimeUpdatedSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onSessionStatus(long j10, PYRRequestTrigger pYRRequestTrigger, @NonNull SessionStatus sessionStatus) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSessionStatus(this.swigCPtr, this, j10, pYRRequestTrigger.swigValue(), SessionStatus.getCPtr(sessionStatus), sessionStatus);
                return;
            }
            mpsrvJNI.Authentication_Listener_onSessionStatusSwigExplicitListener(this.swigCPtr, this, j10, pYRRequestTrigger.swigValue(), SessionStatus.getCPtr(sessionStatus), sessionStatus);
        }

        public void onSetAutoAcceptPriceChangesFlag(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSetAutoAcceptPriceChangesFlag(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onSetAutoAcceptPriceChangesFlagSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onSetAutoAcceptPriceChangesFlagError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSetAutoAcceptPriceChangesFlagError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onSetAutoAcceptPriceChangesFlagErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSetGameLimits(long j10, GameLimitsUpdateReply gameLimitsUpdateReply) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSetGameLimits(this.swigCPtr, this, j10, GameLimitsUpdateReply.getCPtr(gameLimitsUpdateReply), gameLimitsUpdateReply);
                return;
            }
            mpsrvJNI.Authentication_Listener_onSetGameLimitsSwigExplicitListener(this.swigCPtr, this, j10, GameLimitsUpdateReply.getCPtr(gameLimitsUpdateReply), gameLimitsUpdateReply);
        }

        public void onSetOddsFormat(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSetOddsFormat(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onSetOddsFormatSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onSetOddsFormatError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onSetOddsFormatError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onSetOddsFormatErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onShowInActiveLeaderBoardsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onShowInActiveLeaderBoardsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onShowInActiveLeaderBoardsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onShowInActiveLeaderBoardsUpdated(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onShowInActiveLeaderBoardsUpdated(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onShowInActiveLeaderBoardsUpdatedSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onShowOfflineEvents(@NonNull OfflineEvents offlineEvents) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onShowOfflineEvents(this.swigCPtr, this, OfflineEvents.getCPtr(offlineEvents), offlineEvents);
                return;
            }
            mpsrvJNI.Authentication_Listener_onShowOfflineEventsSwigExplicitListener(this.swigCPtr, this, OfflineEvents.getCPtr(offlineEvents), offlineEvents);
        }

        public void onStarsRewardInfoUpdated(@NonNull StarsRewardInfo starsRewardInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onStarsRewardInfoUpdated(this.swigCPtr, this, StarsRewardInfo.getCPtr(starsRewardInfo), starsRewardInfo);
                return;
            }
            mpsrvJNI.Authentication_Listener_onStarsRewardInfoUpdatedSwigExplicitListener(this.swigCPtr, this, StarsRewardInfo.getCPtr(starsRewardInfo), starsRewardInfo);
        }

        public void onStarsRewardOptIn(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onStarsRewardOptIn(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onStarsRewardOptInSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onStarsRewardOptInError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onStarsRewardOptInError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onStarsRewardOptInErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onStrongAuthSecurityQuestions(long j10, VectorString vectorString) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onStrongAuthSecurityQuestions(this.swigCPtr, this, j10, VectorString.getCPtr(vectorString), vectorString);
                return;
            }
            mpsrvJNI.Authentication_Listener_onStrongAuthSecurityQuestionsSwigExplicitListener(this.swigCPtr, this, j10, VectorString.getCPtr(vectorString), vectorString);
        }

        public void onStrongAuthSecurityQuestionsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onStrongAuthSecurityQuestionsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onStrongAuthSecurityQuestionsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onUnsolicitedNotification() {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onUnsolicitedNotification(this.swigCPtr, this);
            } else {
                mpsrvJNI.Authentication_Listener_onUnsolicitedNotificationSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onUpdateUserData(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onUpdateUserData(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onUpdateUserDataSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onUpdateUserDataError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onUpdateUserDataError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onUpdateUserDataErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onUserInfoError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onUserInfoError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onUserInfoErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onUserInfoUpdated(long j10, @NonNull UserInfo userInfo) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onUserInfoUpdated(this.swigCPtr, this, j10, UserInfo.getCPtr(userInfo), userInfo);
                return;
            }
            mpsrvJNI.Authentication_Listener_onUserInfoUpdatedSwigExplicitListener(this.swigCPtr, this, j10, UserInfo.getCPtr(userInfo), userInfo);
        }

        public void onValidateMobilePhone(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onValidateMobilePhone(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onValidateMobilePhoneSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onValidateMobilePhoneError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onValidateMobilePhoneError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onValidateMobilePhoneErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onValidateRsaSerialNumber(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onValidateRsaSerialNumber(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Authentication_Listener_onValidateRsaSerialNumberSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onValidateRsaSerialNumberError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onValidateRsaSerialNumberError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Authentication_Listener_onValidateRsaSerialNumberErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onWebAuthParamsError(@NonNull Error error, @NonNull PYRWebTokenType pYRWebTokenType) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onWebAuthParamsError(this.swigCPtr, this, Error.getCPtr(error), error, pYRWebTokenType.swigValue());
                return;
            }
            mpsrvJNI.Authentication_Listener_onWebAuthParamsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error, pYRWebTokenType.swigValue());
        }

        public void onWebAuthParamsUpdated(long j10, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onWebAuthParamsUpdated(this.swigCPtr, this, j10, pYRWebTokenType.swigValue(), str);
                return;
            }
            mpsrvJNI.Authentication_Listener_onWebAuthParamsUpdatedSwigExplicitListener(this.swigCPtr, this, j10, pYRWebTokenType.swigValue(), str);
        }

        public void onWebTokenError(@NonNull Error error, @NonNull PYRWebTokenType pYRWebTokenType) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onWebTokenError(this.swigCPtr, this, Error.getCPtr(error), error, pYRWebTokenType.swigValue());
                return;
            }
            mpsrvJNI.Authentication_Listener_onWebTokenErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error, pYRWebTokenType.swigValue());
        }

        public void onWebTokenUpdated(long j10, @NonNull PYRWebTokenType pYRWebTokenType, @NonNull String str, @NonNull String str2, @NonNull String str3) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Authentication_Listener_onWebTokenUpdated(this.swigCPtr, this, j10, pYRWebTokenType.swigValue(), str, str2, str3);
                return;
            }
            mpsrvJNI.Authentication_Listener_onWebTokenUpdatedSwigExplicitListener(this.swigCPtr, this, j10, pYRWebTokenType.swigValue(), str, str2, str3);
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.Authentication_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.Authentication_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mpsrvJNI.new_Authentication_Listener(), true);
            mpsrvJNI.Authentication_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public Authentication() {
        this(mpsrvJNI.new_Authentication(), true);
    }
}
