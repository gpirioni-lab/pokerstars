package com.pokerstars.mpsrv;

public enum PYRSWClientSWFlags {
    PYRSWC_Unknown((String) 0),
    PYRSWC_Logout((String) 1),
    PYRSWC_LogoutPlayerIfNotLoaded((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRSWClientSWFlags swigToEnum(int i10) {
        PYRSWClientSWFlags[] pYRSWClientSWFlagsArr = (PYRSWClientSWFlags[]) PYRSWClientSWFlags.class.getEnumConstants();
        for (PYRSWClientSWFlags pYRSWClientSWFlags : pYRSWClientSWFlagsArr) {
            if (pYRSWClientSWFlags.swigValue == i10) {
                return pYRSWClientSWFlags;
            }
        }
        return pYRSWClientSWFlagsArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRSWClientSWFlags(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRSWClientSWFlags(PYRSWClientSWFlags pYRSWClientSWFlags) {
        int i10 = pYRSWClientSWFlags.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
