package com.pokerstars.mppoker;

public enum PKRGraphicsQuality {
    PKRGQ_High((String) mppokerJNI.PKRGQ_High_get()),
    PKRGQ_Medium((String) mppokerJNI.PKRGQ_Medium_get()),
    PKRGQ_Low((String) mppokerJNI.PKRGQ_Low_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRGraphicsQuality swigToEnum(int i10) {
        PKRGraphicsQuality[] pKRGraphicsQualityArr = (PKRGraphicsQuality[]) PKRGraphicsQuality.class.getEnumConstants();
        for (PKRGraphicsQuality pKRGraphicsQuality : pKRGraphicsQualityArr) {
            if (pKRGraphicsQuality.swigValue == i10) {
                return pKRGraphicsQuality;
            }
        }
        return pKRGraphicsQualityArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRGraphicsQuality(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRGraphicsQuality(PKRGraphicsQuality pKRGraphicsQuality) {
        int i10 = pKRGraphicsQuality.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
