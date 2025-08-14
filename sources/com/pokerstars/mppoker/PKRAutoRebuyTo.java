package com.pokerstars.mppoker;

public enum PKRAutoRebuyTo {
    PKRART_TableMinimum((String) mppokerJNI.PKRART_TableMinimum_get()),
    PKRART_InitialBuyin((String) mppokerJNI.PKRART_InitialBuyin_get()),
    PKRART_TableMaximum((String) mppokerJNI.PKRART_TableMaximum_get()),
    PKRART_XBigBetsOrBlinds((String) mppokerJNI.PKRART_XBigBetsOrBlinds_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRAutoRebuyTo swigToEnum(int i10) {
        PKRAutoRebuyTo[] pKRAutoRebuyToArr = (PKRAutoRebuyTo[]) PKRAutoRebuyTo.class.getEnumConstants();
        for (PKRAutoRebuyTo pKRAutoRebuyTo : pKRAutoRebuyToArr) {
            if (pKRAutoRebuyTo.swigValue == i10) {
                return pKRAutoRebuyTo;
            }
        }
        return pKRAutoRebuyToArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRAutoRebuyTo(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRAutoRebuyTo(PKRAutoRebuyTo pKRAutoRebuyTo) {
        int i10 = pKRAutoRebuyTo.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
