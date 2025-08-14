package com.pokerstars.mppoker;

public enum PKRBuyInRegErrorCode {
    PKRBIREC_Connectivity((String) mppokerJNI.PKRBIREC_Connectivity_get()),
    PKRBIREC_RMOKRequired((String) mppokerJNI.PKRBIREC_RMOKRequired_get()),
    PKRBIREC_InsufficientFunds((String) mppokerJNI.PKRBIREC_InsufficientFunds_get()),
    PKRBIREC_InsufficientPlaymoney((String) mppokerJNI.PKRBIREC_InsufficientPlaymoney_get()),
    PKRBIREC_InsufficientStarcoins((String) mppokerJNI.PKRBIREC_InsufficientStarcoins_get()),
    PKRBIREC_InsufficientTickets((String) mppokerJNI.PKRBIREC_InsufficientTickets_get()),
    PKRBIREC_Currency((String) mppokerJNI.PKRBIREC_Currency_get()),
    PKRBIREC_FundsConversion((String) mppokerJNI.PKRBIREC_FundsConversion_get()),
    PKRBIREC_CountryRestricted((String) mppokerJNI.PKRBIREC_CountryRestricted_get()),
    PKRBIREC_EmailIsNotValidated((String) mppokerJNI.PKRBIREC_EmailIsNotValidated_get()),
    PKRBIREC_ItemNotAvailable((String) mppokerJNI.PKRBIREC_ItemNotAvailable_get()),
    PKRBIREC_RGBuyInLimit((String) mppokerJNI.PKRBIREC_RGBuyInLimit_get()),
    PKRBIREC_RGTableLimit((String) mppokerJNI.PKRBIREC_RGTableLimit_get()),
    PKRBIREC_RGLossLimit((String) mppokerJNI.PKRBIREC_RGLossLimit_get()),
    PKRBIREC_RGSpendLimit((String) mppokerJNI.PKRBIREC_RGSpendLimit_get()),
    PKRBIREC_RGBuyInLimitNotSet((String) mppokerJNI.PKRBIREC_RGBuyInLimitNotSet_get()),
    PKRBIREC_RGDepositmitNotSet((String) mppokerJNI.PKRBIREC_RGDepositmitNotSet_get()),
    PKRBIREC_RGBuyInAndDepositLimitNotSet((String) mppokerJNI.PKRBIREC_RGBuyInAndDepositLimitNotSet_get()),
    PKRBIREC_RGWithdrawalLimitNotSet((String) mppokerJNI.PKRBIREC_RGWithdrawalLimitNotSet_get()),
    PKRBIREC_RGSelfExcluded((String) mppokerJNI.PKRBIREC_RGSelfExcluded_get()),
    PKRBIREC_GeoIpPending((String) mppokerJNI.PKRBIREC_GeoIpPending_get()),
    PKRBIREC_GeoIpUnknown((String) mppokerJNI.PKRBIREC_GeoIpUnknown_get()),
    PKRBIREC_TournLimitExceeded((String) mppokerJNI.PKRBIREC_TournLimitExceeded_get()),
    PKRBIREC_NoSeatAvailable((String) mppokerJNI.PKRBIREC_NoSeatAvailable_get()),
    PKRBIREC_AlreadyRegistered((String) mppokerJNI.PKRBIREC_AlreadyRegistered_get()),
    PKRBIREC_DailyLoginTimeLimitIsClose((String) mppokerJNI.PKRBIREC_DailyLoginTimeLimitIsClose_get()),
    PKRBIREC_WeeklyLoginTimeLimitIsClose((String) mppokerJNI.PKRBIREC_WeeklyLoginTimeLimitIsClose_get()),
    PKRBIREC_MonthlyLoginTimeLimitIsClose((String) mppokerJNI.PKRBIREC_MonthlyLoginTimeLimitIsClose_get()),
    PKRBIREC_NeedAmlVerification((String) mppokerJNI.PKRBIREC_NeedAmlVerification_get()),
    PKRBIREC_AMLSuspended((String) mppokerJNI.PKRBIREC_AMLSuspended_get()),
    PKRBIREC_AccountGenderNotSet((String) mppokerJNI.PKRBIREC_AccountGenderNotSet_get()),
    PKRBIREC_GenderMismatch((String) mppokerJNI.PKRBIREC_GenderMismatch_get()),
    PKRBIREC_PoolBlocked((String) mppokerJNI.PKRBIREC_PoolBlocked_get()),
    PKRBIREC_Action_Not_Allowed((String) mppokerJNI.PKRBIREC_Action_Not_Allowed_get()),
    PKRBIREC_DailyLoginLimitReached((String) mppokerJNI.PKRBIREC_DailyLoginLimitReached_get()),
    PKRBIREC_WeeklyLoginLimitReached((String) mppokerJNI.PKRBIREC_WeeklyLoginLimitReached_get()),
    PKRBIREC_MonthlyLoginLimitReached((String) mppokerJNI.PKRBIREC_MonthlyLoginLimitReached_get()),
    PKRBIREC_BannedByRegulator((String) mppokerJNI.PKRBIREC_BannedByRegulator_get()),
    PKRBIREC_AlreadyInWaitingList((String) mppokerJNI.PKRBIREC_AlreadyInWaitingList_get()),
    PKRBIREC_GeoIpUsingProxy((String) mppokerJNI.PKRBIREC_GeoIpUsingProxy_get()),
    PKRBIREC_GeoIpSoftwareBlocked((String) mppokerJNI.PKRBIREC_GeoIpSoftwareBlocked_get()),
    PKRBIREC_GeoIpRejected((String) mppokerJNI.PKRBIREC_GeoIpRejected_get()),
    PKRBIREC_GeoIpExclusionBoundary((String) mppokerJNI.PKRBIREC_GeoIpExclusionBoundary_get()),
    PKRBIREC_VerticalGuardDecline((String) mppokerJNI.PKRBIREC_VerticalGuardDecline_get()),
    PKRBIREC_MultiEntryFlight((String) mppokerJNI.PKRBIREC_MultiEntryFlight_get()),
    PKRBIREC_SittingInProcess((String) mppokerJNI.PKRBIREC_SittingInProcess_get()),
    PKRBIREC_FrNotAllowedSharedLiquidity((String) mppokerJNI.PKRBIREC_FrNotAllowedSharedLiquidity_get()),
    PKRBIREC_EsRGLimitsNotSetShowPrompt((String) mppokerJNI.PKRBIREC_EsRGLimitsNotSetShowPrompt_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBuyInRegErrorCode swigToEnum(int i10) {
        PKRBuyInRegErrorCode[] pKRBuyInRegErrorCodeArr = (PKRBuyInRegErrorCode[]) PKRBuyInRegErrorCode.class.getEnumConstants();
        for (PKRBuyInRegErrorCode pKRBuyInRegErrorCode : pKRBuyInRegErrorCodeArr) {
            if (pKRBuyInRegErrorCode.swigValue == i10) {
                return pKRBuyInRegErrorCode;
            }
        }
        return pKRBuyInRegErrorCodeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBuyInRegErrorCode(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBuyInRegErrorCode(PKRBuyInRegErrorCode pKRBuyInRegErrorCode) {
        int i10 = pKRBuyInRegErrorCode.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
