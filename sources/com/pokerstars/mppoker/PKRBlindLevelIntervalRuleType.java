package com.pokerstars.mppoker;

public enum PKRBlindLevelIntervalRuleType {
    PKRBLIR_Unknown((String) mppokerJNI.PKRBLIR_Unknown_get()),
    PKRBLIR_None((String) mppokerJNI.PKRBLIR_None_get()),
    PKRBLIR_PercentPlayers((String) mppokerJNI.PKRBLIR_PercentPlayers_get()),
    PKRBLIR_Bubble((String) mppokerJNI.PKRBLIR_Bubble_get()),
    PKRBLIR_NumPlayers((String) mppokerJNI.PKRBLIR_NumPlayers_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBlindLevelIntervalRuleType swigToEnum(int i10) {
        PKRBlindLevelIntervalRuleType[] pKRBlindLevelIntervalRuleTypeArr = (PKRBlindLevelIntervalRuleType[]) PKRBlindLevelIntervalRuleType.class.getEnumConstants();
        for (PKRBlindLevelIntervalRuleType pKRBlindLevelIntervalRuleType : pKRBlindLevelIntervalRuleTypeArr) {
            if (pKRBlindLevelIntervalRuleType.swigValue == i10) {
                return pKRBlindLevelIntervalRuleType;
            }
        }
        return pKRBlindLevelIntervalRuleTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBlindLevelIntervalRuleType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBlindLevelIntervalRuleType(PKRBlindLevelIntervalRuleType pKRBlindLevelIntervalRuleType) {
        int i10 = pKRBlindLevelIntervalRuleType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
