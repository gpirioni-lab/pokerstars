package com.pokerstars.mpsrv;

public enum PYRPlatformErrors {
    PYRPE_HideDepositLimits((String) -2),
    PYRPE_ChangePasswordNotSupported((String) -1),
    PYRPE_GeoLocateError((String) -100),
    PYRPE_StarsCanNotChangeLoginMethod((String) -200),
    PYRPE_StarsPinAlreadyDisabled((String) -201),
    PYRPE_StarsPinAlreadyEnabled((String) -202),
    PYRPE_StarsPinDoesNotExist((String) -203),
    PYRPE_StarsPinAlreadyExists((String) -204),
    PYRPE_StarsInvalidPinParam((String) -205),
    PYRPE_RSAAlreadyActivated((String) -206),
    PYRPE_RSAAlreadyDisabled((String) -207),
    PYRPE_RSAAlreadyEnabled((String) -208),
    PYRPE_RSADoesNotExist((String) -209),
    PYRPE_InvalidRSAPasscode((String) -210),
    PYRPE_RepetitiveRSAPasscode((String) -211),
    PYRPE_InvalidLimitCurrency((String) -300),
    PYRPE_LimitNotExistForCurrentLicense((String) -301),
    PYRPE_LimitNotSupported((String) -302),
    PYRPE_WrongNationalDocumentType((String) -303),
    PYRPE_UpdateUserInfoError((String) -1000),
    PYRPE_ServerResponseTimeout((String) -1001);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRPlatformErrors swigToEnum(int i10) {
        PYRPlatformErrors[] pYRPlatformErrorsArr = (PYRPlatformErrors[]) PYRPlatformErrors.class.getEnumConstants();
        for (PYRPlatformErrors pYRPlatformErrors : pYRPlatformErrorsArr) {
            if (pYRPlatformErrors.swigValue == i10) {
                return pYRPlatformErrors;
            }
        }
        return pYRPlatformErrorsArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRPlatformErrors(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRPlatformErrors(PYRPlatformErrors pYRPlatformErrors) {
        int i10 = pYRPlatformErrors.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
