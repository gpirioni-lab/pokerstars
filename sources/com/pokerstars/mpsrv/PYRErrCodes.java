package com.pokerstars.mpsrv;

import com.plaid.internal.f;
import okhttp3.internal.http.StatusLine;

public enum PYRErrCodes {
    PYRERR_NoError((String) 0),
    PYRERR_NotVerified((String) f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_PERSON_VALUE),
    PYRERR_PlayerBlacklisted((String) 262),
    PYRERR_UserMobileAlreadyExists((String) 306),
    PYRERR_AlreadyValidated((String) StatusLine.HTTP_TEMP_REDIRECT),
    PYRERR_WrongValidationID((String) StatusLine.HTTP_PERM_REDIRECT),
    PYRERR_DuplicateNewUserMobile((String) 309),
    PYRERR_ResendValidationID((String) 310),
    PYRERR_PGADAccountOpen((String) 318),
    PYRERR_TooManyRequests((String) 403),
    PYRERR_IncorrectFiscalCode((String) 452),
    PYRERR_PGADAccountUpdate((String) 649),
    PYRERR_MitIdRequired((String) mpsrvConstants.PYRMitIdRequired),
    PYRERR_MitIdAuthFailed((String) mpsrvConstants.PYRMitIdAuthFailed),
    PYRERR_AccountCreationFailed((String) 856),
    PYRERR_UserLoginBlockedBannedByRegulator((String) mpsrvConstants.PYRBLockedByRegulator);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRErrCodes swigToEnum(int i10) {
        PYRErrCodes[] pYRErrCodesArr = (PYRErrCodes[]) PYRErrCodes.class.getEnumConstants();
        for (PYRErrCodes pYRErrCodes : pYRErrCodesArr) {
            if (pYRErrCodes.swigValue == i10) {
                return pYRErrCodes;
            }
        }
        return pYRErrCodesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRErrCodes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRErrCodes(PYRErrCodes pYRErrCodes) {
        int i10 = pYRErrCodes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
