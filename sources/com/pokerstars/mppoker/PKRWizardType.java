package com.pokerstars.mppoker;

public enum PKRWizardType {
    PKRWIZ_Unknown((String) mppokerJNI.PKRWIZ_Unknown_get()),
    PKRWIZ_Table((String) mppokerJNI.PKRWIZ_Table_get()),
    PKRWIZ_Tournament((String) mppokerJNI.PKRWIZ_Tournament_get()),
    PKRWIZ_Sng((String) mppokerJNI.PKRWIZ_Sng_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRWizardType swigToEnum(int i10) {
        PKRWizardType[] pKRWizardTypeArr = (PKRWizardType[]) PKRWizardType.class.getEnumConstants();
        for (PKRWizardType pKRWizardType : pKRWizardTypeArr) {
            if (pKRWizardType.swigValue == i10) {
                return pKRWizardType;
            }
        }
        return pKRWizardTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRWizardType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRWizardType(PKRWizardType pKRWizardType) {
        int i10 = pKRWizardType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
