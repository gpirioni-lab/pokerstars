package com.pokerstars.mppoker;

public enum PKRPMFilter {
    PKRPMF_Default((String) mppokerJNI.PKRPMF_Default_get()),
    PKRPMF_PlayMoney((String) mppokerJNI.PKRPMF_PlayMoney_get()),
    PKRPMF_RealMoney((String) mppokerJNI.PKRPMF_RealMoney_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRPMFilter swigToEnum(int i10) {
        PKRPMFilter[] pKRPMFilterArr = (PKRPMFilter[]) PKRPMFilter.class.getEnumConstants();
        for (PKRPMFilter pKRPMFilter : pKRPMFilterArr) {
            if (pKRPMFilter.swigValue == i10) {
                return pKRPMFilter;
            }
        }
        return pKRPMFilterArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRPMFilter(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRPMFilter(PKRPMFilter pKRPMFilter) {
        int i10 = pKRPMFilter.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
