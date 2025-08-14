package com.pokerstars.mppoker;

public enum NGTableSortTypes {
    NGTableSort_StakesAsc((String) mppokerJNI.NGTableSort_StakesAsc_get()),
    NGTableSort_Last((String) mppokerJNI.NGTableSort_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTableSortTypes swigToEnum(int i10) {
        NGTableSortTypes[] nGTableSortTypesArr = (NGTableSortTypes[]) NGTableSortTypes.class.getEnumConstants();
        for (NGTableSortTypes nGTableSortTypes : nGTableSortTypesArr) {
            if (nGTableSortTypes.swigValue == i10) {
                return nGTableSortTypes;
            }
        }
        return nGTableSortTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTableSortTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTableSortTypes(NGTableSortTypes nGTableSortTypes) {
        int i10 = nGTableSortTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
