package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class Regulator {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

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
                    mpsrvJNI.delete_Regulator_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onGetAvailableChallengeQuestions(long j10, VectorChallengeQuestion vectorChallengeQuestion) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onGetAvailableChallengeQuestions(this.swigCPtr, this, j10, VectorChallengeQuestion.getCPtr(vectorChallengeQuestion), vectorChallengeQuestion);
                return;
            }
            mpsrvJNI.Regulator_Listener_onGetAvailableChallengeQuestionsSwigExplicitListener(this.swigCPtr, this, j10, VectorChallengeQuestion.getCPtr(vectorChallengeQuestion), vectorChallengeQuestion);
        }

        public void onGetAvailableChallengeQuestionsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onGetAvailableChallengeQuestionsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Regulator_Listener_onGetAvailableChallengeQuestionsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onPanicSelfExcludeError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onPanicSelfExcludeError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Regulator_Listener_onPanicSelfExcludeErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onPanicSelfExcluded(long j10, PYRPanicSelfExcludeStatus pYRPanicSelfExcludeStatus) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onPanicSelfExcluded(this.swigCPtr, this, j10, pYRPanicSelfExcludeStatus.swigValue());
                return;
            }
            mpsrvJNI.Regulator_Listener_onPanicSelfExcludedSwigExplicitListener(this.swigCPtr, this, j10, pYRPanicSelfExcludeStatus.swigValue());
        }

        public void onPeriodicSessionReminder(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onPeriodicSessionReminder__SWIG_0(this.swigCPtr, this, str, str2, str3, str4);
            } else {
                mpsrvJNI.Regulator_Listener_onPeriodicSessionReminderSwigExplicitListener__SWIG_0(this.swigCPtr, this, str, str2, str3, str4);
            }
        }

        public void onRequestReinstateAccount(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onRequestReinstateAccount(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Regulator_Listener_onRequestReinstateAccountSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onRequestReinstateAccountError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onRequestReinstateAccountError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Regulator_Listener_onRequestReinstateAccountErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSetChangePasswordReminder(long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onSetChangePasswordReminder(this.swigCPtr, this, j10);
            } else {
                mpsrvJNI.Regulator_Listener_onSetChangePasswordReminderSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onSetChangePasswordReminderError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onSetChangePasswordReminderError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Regulator_Listener_onSetChangePasswordReminderErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSrvActionRequest(PYRSrvActionRequestType pYRSrvActionRequestType, long j10) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onSrvActionRequest(this.swigCPtr, this, pYRSrvActionRequestType.swigValue(), j10);
                return;
            }
            mpsrvJNI.Regulator_Listener_onSrvActionRequestSwigExplicitListener(this.swigCPtr, this, pYRSrvActionRequestType.swigValue(), j10);
        }

        public void onSrvActionRequestError(PYRSrvActionRequestType pYRSrvActionRequestType, @NonNull Error error) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onSrvActionRequestError(this.swigCPtr, this, pYRSrvActionRequestType.swigValue(), Error.getCPtr(error), error);
                return;
            }
            mpsrvJNI.Regulator_Listener_onSrvActionRequestErrorSwigExplicitListener(this.swigCPtr, this, pYRSrvActionRequestType.swigValue(), Error.getCPtr(error), error);
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mpsrvJNI.Regulator_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mpsrvJNI.Regulator_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public void onPeriodicSessionReminder(@NonNull String str) {
            if (getClass() == Listener.class) {
                mpsrvJNI.Regulator_Listener_onPeriodicSessionReminder__SWIG_1(this.swigCPtr, this, str);
            } else {
                mpsrvJNI.Regulator_Listener_onPeriodicSessionReminderSwigExplicitListener__SWIG_1(this.swigCPtr, this, str);
            }
        }

        public Listener() {
            this(mpsrvJNI.new_Regulator_Listener(), true);
            mpsrvJNI.Regulator_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    protected Regulator(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static boolean checkAccountValidationMessageOnOpenGame() {
        return mpsrvJNI.Regulator_checkAccountValidationMessageOnOpenGame();
    }

    public static void forceShowAccountValidationReminder() {
        mpsrvJNI.Regulator_forceShowAccountValidationReminder();
    }

    public static PYRAMLNudgeStatus getAMLNudgeStatus() {
        return PYRAMLNudgeStatus.swigToEnum(mpsrvJNI.Regulator_getAMLNudgeStatus());
    }

    public static PYRAMLUserStatus getAMLStatus() {
        return PYRAMLUserStatus.swigToEnum(mpsrvJNI.Regulator_getAMLStatus());
    }

    public static long getAvailableChallengeQuestions() {
        return mpsrvJNI.Regulator_getAvailableChallengeQuestions();
    }

    protected static long getCPtr(Regulator regulator) {
        if (regulator == null) {
            return 0;
        }
        return regulator.swigCPtr;
    }

    public static int getLegalAge() {
        return mpsrvJNI.Regulator_getLegalAge();
    }

    public static long getLoginLimitTime() {
        return mpsrvJNI.Regulator_getLoginLimitTime();
    }

    public static boolean isAMLVerifyAccountCTAVisible() {
        return mpsrvJNI.Regulator_isAMLVerifyAccountCTAVisible();
    }

    public static boolean isAMLVerifyAccountVisible() {
        return mpsrvJNI.Regulator_isAMLVerifyAccountVisible();
    }

    public static boolean isAutomaticWithdrawalLimitVisible() {
        return mpsrvJNI.Regulator_isAutomaticWithdrawalLimitVisible();
    }

    public static boolean isDepositLimitsVisible() {
        return mpsrvJNI.Regulator_isDepositLimitsVisible();
    }

    public static boolean isDutchRestricted() {
        return mpsrvJNI.Regulator_isDutchRestricted();
    }

    public static boolean isEmailVerified() {
        return mpsrvJNI.Regulator_isEmailVerified();
    }

    public static boolean isLimitedConnection() {
        return mpsrvJNI.Regulator_isLimitedConnection();
    }

    public static boolean isLoginLimitTimerVisible() {
        return mpsrvJNI.Regulator_isLoginLimitTimerVisible();
    }

    public static boolean isMigrationModeActive() {
        return mpsrvJNI.Regulator_isMigrationModeActive();
    }

    public static boolean isNetDepositLimitVisible() {
        return mpsrvJNI.Regulator_isNetDepositLimitVisible();
    }

    public static boolean isPanicButtonVisible() {
        return mpsrvJNI.Regulator_isPanicButtonVisible();
    }

    public static boolean isPeriodicSessionReminderVisible() {
        return mpsrvJNI.Regulator_isPeriodicSessionReminderVisible();
    }

    public static boolean isPokerLimitVisible() {
        return mpsrvJNI.Regulator_isPokerLimitVisible();
    }

    public static boolean isReloginRequested() {
        return mpsrvJNI.Regulator_isReloginRequested();
    }

    public static boolean isRestrictDailyLoginTimeVisible() {
        return mpsrvJNI.Regulator_isRestrictDailyLoginTimeVisible();
    }

    public static boolean isRestrictLossLimitVisible() {
        return mpsrvJNI.Regulator_isRestrictLossLimitVisible();
    }

    public static boolean isRestrictNumberOfLoginsVisible() {
        return mpsrvJNI.Regulator_isRestrictNumberOfLoginsVisible();
    }

    public static boolean isRestrictPlayingTimeExtendedVisible() {
        return mpsrvJNI.Regulator_isRestrictPlayingTimeExtendedVisible();
    }

    public static boolean isRestrictTimeBetweenLoginsVisible() {
        return mpsrvJNI.Regulator_isRestrictTimeBetweenLoginsVisible();
    }

    public static boolean isRestrictVolumeOfBetVisible() {
        return mpsrvJNI.Regulator_isRestrictVolumeOfBetVisible();
    }

    public static boolean isServerTimeVisible() {
        return mpsrvJNI.Regulator_isServerTimeVisible();
    }

    public static boolean isSessionSummaryOnLogoutVisible() {
        return mpsrvJNI.Regulator_isSessionSummaryOnLogoutVisible();
    }

    public static boolean isSessionTimerVisible() {
        return mpsrvJNI.Regulator_isSessionTimerVisible();
    }

    public static boolean isTaxEventsVisible() {
        return mpsrvJNI.Regulator_isTaxEventsVisible();
    }

    public static boolean isUserAMLSuspended() {
        return mpsrvJNI.Regulator_isUserAMLSuspended();
    }

    public static boolean isValidateAVCVisible() {
        return mpsrvJNI.Regulator_isValidateAVCVisible();
    }

    public static boolean isVerifyAccountCTAVisible() {
        return mpsrvJNI.Regulator_isVerifyAccountCTAVisible();
    }

    public static boolean isWebRMFReloginRequired(@NonNull String str) {
        return mpsrvJNI.Regulator_isWebRMFReloginRequired(str);
    }

    public static long requestPanicSelfExclusion() {
        return mpsrvJNI.Regulator_requestPanicSelfExclusion();
    }

    public static long requestReinstateAccount(PYRAccountReinstateType pYRAccountReinstateType) {
        return mpsrvJNI.Regulator_requestReinstateAccount(pYRAccountReinstateType.swigValue());
    }

    public static long requestSrvAction(PYRSrvActionRequestType pYRSrvActionRequestType) {
        return mpsrvJNI.Regulator_requestSrvAction(pYRSrvActionRequestType.swigValue());
    }

    public static long setChangePasswordReminder(boolean z10) {
        return mpsrvJNI.Regulator_setChangePasswordReminder(z10);
    }

    public static boolean showEmailVerificationBeforeCashier() {
        return mpsrvJNI.Regulator_showEmailVerificationBeforeCashier();
    }

    public static boolean showStateListForRegistration(@NonNull String str) {
        return mpsrvJNI.Regulator_showStateListForRegistration(str);
    }

    protected static long swigRelease(Regulator regulator) {
        if (regulator == null) {
            return 0;
        }
        if (regulator.swigCMemOwn) {
            long j10 = regulator.swigCPtr;
            regulator.swigCMemOwn = false;
            regulator.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Regulator(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public Regulator() {
        this(mpsrvJNI.new_Regulator(), true);
    }
}
