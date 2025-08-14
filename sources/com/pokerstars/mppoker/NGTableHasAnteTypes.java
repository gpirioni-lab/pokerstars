package com.pokerstars.mppoker;

public enum NGTableHasAnteTypes {
    NGTableHasAnte_None((String) mppokerJNI.NGTableHasAnte_None_get()),
    NGTableHasAnte_Yes((String) mppokerJNI.NGTableHasAnte_Yes_get()),
    NGTableHasAnte_No((String) mppokerJNI.NGTableHasAnte_No_get()),
    NGTableHasAnte_Last((String) mppokerJNI.NGTableHasAnte_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTableHasAnteTypes swigToEnum(int i10) {
        NGTableHasAnteTypes[] nGTableHasAnteTypesArr = (NGTableHasAnteTypes[]) NGTableHasAnteTypes.class.getEnumConstants();
        for (NGTableHasAnteTypes nGTableHasAnteTypes : nGTableHasAnteTypesArr) {
            if (nGTableHasAnteTypes.swigValue == i10) {
                return nGTableHasAnteTypes;
            }
        }
        return nGTableHasAnteTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTableHasAnteTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTableHasAnteTypes(NGTableHasAnteTypes nGTableHasAnteTypes) {
        int i10 = nGTableHasAnteTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
