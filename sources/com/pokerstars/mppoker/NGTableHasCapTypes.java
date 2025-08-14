package com.pokerstars.mppoker;

public enum NGTableHasCapTypes {
    NGTableHasCap_None((String) mppokerJNI.NGTableHasCap_None_get()),
    NGTableHasCap_Yes((String) mppokerJNI.NGTableHasCap_Yes_get()),
    NGTableHasCap_No((String) mppokerJNI.NGTableHasCap_No_get()),
    NGTableHasCap_Last((String) mppokerJNI.NGTableHasCap_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTableHasCapTypes swigToEnum(int i10) {
        NGTableHasCapTypes[] nGTableHasCapTypesArr = (NGTableHasCapTypes[]) NGTableHasCapTypes.class.getEnumConstants();
        for (NGTableHasCapTypes nGTableHasCapTypes : nGTableHasCapTypesArr) {
            if (nGTableHasCapTypes.swigValue == i10) {
                return nGTableHasCapTypes;
            }
        }
        return nGTableHasCapTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTableHasCapTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTableHasCapTypes(NGTableHasCapTypes nGTableHasCapTypes) {
        int i10 = nGTableHasCapTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
