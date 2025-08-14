package com.pokerstars.mppoker;

public enum PKRTimedTournPayoutStructure {
    PKRTP_None((String) mppokerJNI.PKRTP_None_get()),
    PKRTP_PayoutClassic((String) mppokerJNI.PKRTP_PayoutClassic_get()),
    PKRTP_PayoutRefund((String) mppokerJNI.PKRTP_PayoutRefund_get()),
    PKRTP_PayoutProportional((String) mppokerJNI.PKRTP_PayoutProportional_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTimedTournPayoutStructure swigToEnum(int i10) {
        PKRTimedTournPayoutStructure[] pKRTimedTournPayoutStructureArr = (PKRTimedTournPayoutStructure[]) PKRTimedTournPayoutStructure.class.getEnumConstants();
        for (PKRTimedTournPayoutStructure pKRTimedTournPayoutStructure : pKRTimedTournPayoutStructureArr) {
            if (pKRTimedTournPayoutStructure.swigValue == i10) {
                return pKRTimedTournPayoutStructure;
            }
        }
        return pKRTimedTournPayoutStructureArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTimedTournPayoutStructure(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTimedTournPayoutStructure(PKRTimedTournPayoutStructure pKRTimedTournPayoutStructure) {
        int i10 = pKRTimedTournPayoutStructure.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
