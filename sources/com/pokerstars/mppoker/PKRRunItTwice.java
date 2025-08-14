package com.pokerstars.mppoker;

public enum PKRRunItTwice {
    PKRRIT_Never((String) mppokerJNI.PKRRIT_Never_get()),
    PKRRIT_Always((String) mppokerJNI.PKRRIT_Always_get()),
    PKRRIT_ByTableOn((String) mppokerJNI.PKRRIT_ByTableOn_get()),
    PKRRIT_ByTableOff((String) mppokerJNI.PKRRIT_ByTableOff_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRRunItTwice swigToEnum(int i10) {
        PKRRunItTwice[] pKRRunItTwiceArr = (PKRRunItTwice[]) PKRRunItTwice.class.getEnumConstants();
        for (PKRRunItTwice pKRRunItTwice : pKRRunItTwiceArr) {
            if (pKRRunItTwice.swigValue == i10) {
                return pKRRunItTwice;
            }
        }
        return pKRRunItTwiceArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRRunItTwice(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRRunItTwice(PKRRunItTwice pKRRunItTwice) {
        int i10 = pKRRunItTwice.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
