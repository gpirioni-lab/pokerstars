package com.pokerstars.mppoker;

public enum PKRAutoRebuyWhen {
    PKRARW_Off((String) mppokerJNI.PKRARW_Off_get()),
    PKRARW_OutOfChips((String) mppokerJNI.PKRARW_OutOfChips_get()),
    PKRARW_FallUnderXBigBlinds((String) mppokerJNI.PKRARW_FallUnderXBigBlinds_get()),
    PKRARW_FallUnderXInitialBuyInPercentage((String) mppokerJNI.PKRARW_FallUnderXInitialBuyInPercentage_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRAutoRebuyWhen swigToEnum(int i10) {
        PKRAutoRebuyWhen[] pKRAutoRebuyWhenArr = (PKRAutoRebuyWhen[]) PKRAutoRebuyWhen.class.getEnumConstants();
        for (PKRAutoRebuyWhen pKRAutoRebuyWhen : pKRAutoRebuyWhenArr) {
            if (pKRAutoRebuyWhen.swigValue == i10) {
                return pKRAutoRebuyWhen;
            }
        }
        return pKRAutoRebuyWhenArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRAutoRebuyWhen(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRAutoRebuyWhen(PKRAutoRebuyWhen pKRAutoRebuyWhen) {
        int i10 = pKRAutoRebuyWhen.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
