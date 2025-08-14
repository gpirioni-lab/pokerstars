package com.pokerstars.mppoker;

public enum PKRMysteryBountyType {
    PKRMBT_None((String) mppokerJNI.PKRMBT_None_get()),
    PKRMBT_InTheMoney((String) mppokerJNI.PKRMBT_InTheMoney_get()),
    PKRMBT_LateRegClosed((String) mppokerJNI.PKRMBT_LateRegClosed_get()),
    PKRMBT_RemainingPlayersNumber((String) mppokerJNI.PKRMBT_RemainingPlayersNumber_get()),
    PKRMBT_RemainingPlayersPct((String) mppokerJNI.PKRMBT_RemainingPlayersPct_get()),
    PKRMBT_Phased((String) mppokerJNI.PKRMBT_Phased_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRMysteryBountyType swigToEnum(int i10) {
        PKRMysteryBountyType[] pKRMysteryBountyTypeArr = (PKRMysteryBountyType[]) PKRMysteryBountyType.class.getEnumConstants();
        for (PKRMysteryBountyType pKRMysteryBountyType : pKRMysteryBountyTypeArr) {
            if (pKRMysteryBountyType.swigValue == i10) {
                return pKRMysteryBountyType;
            }
        }
        return pKRMysteryBountyTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRMysteryBountyType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRMysteryBountyType(PKRMysteryBountyType pKRMysteryBountyType) {
        int i10 = pKRMysteryBountyType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
