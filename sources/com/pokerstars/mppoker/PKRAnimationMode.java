package com.pokerstars.mppoker;

public enum PKRAnimationMode {
    PKRAM_Off((String) mppokerJNI.PKRAM_Off_get()),
    PKRAM_Simple((String) mppokerJNI.PKRAM_Simple_get()),
    PKRAM_Full((String) mppokerJNI.PKRAM_Full_get()),
    PKRAM_FullKO((String) mppokerJNI.PKRAM_FullKO_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRAnimationMode swigToEnum(int i10) {
        PKRAnimationMode[] pKRAnimationModeArr = (PKRAnimationMode[]) PKRAnimationMode.class.getEnumConstants();
        for (PKRAnimationMode pKRAnimationMode : pKRAnimationModeArr) {
            if (pKRAnimationMode.swigValue == i10) {
                return pKRAnimationMode;
            }
        }
        return pKRAnimationModeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRAnimationMode(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRAnimationMode(PKRAnimationMode pKRAnimationMode) {
        int i10 = pKRAnimationMode.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
