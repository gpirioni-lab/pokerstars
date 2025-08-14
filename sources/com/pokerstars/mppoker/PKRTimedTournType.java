package com.pokerstars.mppoker;

public enum PKRTimedTournType {
    PKRTT_None((String) mppokerJNI.PKRTT_None_get()),
    PKRTT_StopBasedOnLevel((String) mppokerJNI.PKRTT_StopBasedOnLevel_get()),
    PKRTT_StopBasedOnMinutes((String) mppokerJNI.PKRTT_StopBasedOnMinutes_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTimedTournType swigToEnum(int i10) {
        PKRTimedTournType[] pKRTimedTournTypeArr = (PKRTimedTournType[]) PKRTimedTournType.class.getEnumConstants();
        for (PKRTimedTournType pKRTimedTournType : pKRTimedTournTypeArr) {
            if (pKRTimedTournType.swigValue == i10) {
                return pKRTimedTournType;
            }
        }
        return pKRTimedTournTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTimedTournType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTimedTournType(PKRTimedTournType pKRTimedTournType) {
        int i10 = pKRTimedTournType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
