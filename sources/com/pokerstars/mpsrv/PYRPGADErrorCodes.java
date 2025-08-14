package com.pokerstars.mpsrv;

import com.google.android.exoplayer2.analytics.AnalyticsListener;

public enum PYRPGADErrorCodes {
    PYRPGAD_None((String) 0),
    PYRPGAD_ReplyOperationBlocked((String) 1025),
    PYRPGAD_ReplyRequestStillProcessed((String) AnalyticsListener.EVENT_DRM_KEYS_REMOVED),
    PYRPGAD_ReplyUserHasAccount((String) 1200),
    PYRPGAD_ReplyExistingAccount((String) 1201),
    PYRPGAD_ReplyInvalidProvince((String) 1232),
    PYRPGAD_ReplyNotAuthorized((String) 1233),
    PYRPGAD_ReplyUnknownPerson((String) 1300),
    PYRPGAD_ReplyUnderagePerson((String) 1302),
    PYRPGAD_ReplyInvalidPersonalData((String) 1303),
    PYRPGAD_ReplyInvalidPersonalTaxID((String) 1304);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRPGADErrorCodes swigToEnum(int i10) {
        PYRPGADErrorCodes[] pYRPGADErrorCodesArr = (PYRPGADErrorCodes[]) PYRPGADErrorCodes.class.getEnumConstants();
        for (PYRPGADErrorCodes pYRPGADErrorCodes : pYRPGADErrorCodesArr) {
            if (pYRPGADErrorCodes.swigValue == i10) {
                return pYRPGADErrorCodes;
            }
        }
        return pYRPGADErrorCodesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRPGADErrorCodes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRPGADErrorCodes(PYRPGADErrorCodes pYRPGADErrorCodes) {
        int i10 = pYRPGADErrorCodes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
