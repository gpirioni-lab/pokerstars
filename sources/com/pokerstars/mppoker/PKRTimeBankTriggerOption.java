package com.pokerstars.mppoker;

public enum PKRTimeBankTriggerOption {
    PKRTBT_WhenInvested((String) mppokerJNI.PKRTBT_WhenInvested_get()),
    PKRTBT_Always((String) mppokerJNI.PKRTBT_Always_get()),
    PKRTBT_Never((String) mppokerJNI.PKRTBT_Never_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTimeBankTriggerOption swigToEnum(int i10) {
        PKRTimeBankTriggerOption[] pKRTimeBankTriggerOptionArr = (PKRTimeBankTriggerOption[]) PKRTimeBankTriggerOption.class.getEnumConstants();
        for (PKRTimeBankTriggerOption pKRTimeBankTriggerOption : pKRTimeBankTriggerOptionArr) {
            if (pKRTimeBankTriggerOption.swigValue == i10) {
                return pKRTimeBankTriggerOption;
            }
        }
        return pKRTimeBankTriggerOptionArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTimeBankTriggerOption(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTimeBankTriggerOption(PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
        int i10 = pKRTimeBankTriggerOption.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
