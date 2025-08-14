package com.pokerstars.mppoker;

public enum NGSAGFlagTypes {
    NGSAGFlag_Regular((String) mppokerJNI.NGSAGFlag_Regular_get()),
    NGSAGFlag_SAGFlash((String) mppokerJNI.NGSAGFlag_SAGFlash_get()),
    NGSAGFlag_Last((String) mppokerJNI.NGSAGFlag_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGSAGFlagTypes swigToEnum(int i10) {
        NGSAGFlagTypes[] nGSAGFlagTypesArr = (NGSAGFlagTypes[]) NGSAGFlagTypes.class.getEnumConstants();
        for (NGSAGFlagTypes nGSAGFlagTypes : nGSAGFlagTypesArr) {
            if (nGSAGFlagTypes.swigValue == i10) {
                return nGSAGFlagTypes;
            }
        }
        return nGSAGFlagTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGSAGFlagTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGSAGFlagTypes(NGSAGFlagTypes nGSAGFlagTypes) {
        int i10 = nGSAGFlagTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
