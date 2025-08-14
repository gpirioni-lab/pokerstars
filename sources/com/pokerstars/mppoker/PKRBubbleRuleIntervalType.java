package com.pokerstars.mppoker;

public enum PKRBubbleRuleIntervalType {
    PKRBRI_Unknown((String) mppokerJNI.PKRBRI_Unknown_get()),
    PKRBRI_Hand((String) mppokerJNI.PKRBRI_Hand_get()),
    PKRBRI_Minute((String) mppokerJNI.PKRBRI_Minute_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBubbleRuleIntervalType swigToEnum(int i10) {
        PKRBubbleRuleIntervalType[] pKRBubbleRuleIntervalTypeArr = (PKRBubbleRuleIntervalType[]) PKRBubbleRuleIntervalType.class.getEnumConstants();
        for (PKRBubbleRuleIntervalType pKRBubbleRuleIntervalType : pKRBubbleRuleIntervalTypeArr) {
            if (pKRBubbleRuleIntervalType.swigValue == i10) {
                return pKRBubbleRuleIntervalType;
            }
        }
        return pKRBubbleRuleIntervalTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBubbleRuleIntervalType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBubbleRuleIntervalType(PKRBubbleRuleIntervalType pKRBubbleRuleIntervalType) {
        int i10 = pKRBubbleRuleIntervalType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
