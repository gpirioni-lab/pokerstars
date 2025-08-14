package com.pokerstars.mppoker;

public enum NGTournSortTypes {
    NGTournSort_BuyInAsc((String) mppokerJNI.NGTournSort_BuyInAsc_get()),
    NGTournSort_StartTimeAsc((String) mppokerJNI.NGTournSort_StartTimeAsc_get()),
    NGTournSort_Last((String) mppokerJNI.NGTournSort_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTournSortTypes swigToEnum(int i10) {
        NGTournSortTypes[] nGTournSortTypesArr = (NGTournSortTypes[]) NGTournSortTypes.class.getEnumConstants();
        for (NGTournSortTypes nGTournSortTypes : nGTournSortTypesArr) {
            if (nGTournSortTypes.swigValue == i10) {
                return nGTournSortTypes;
            }
        }
        return nGTournSortTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTournSortTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTournSortTypes(NGTournSortTypes nGTournSortTypes) {
        int i10 = nGTournSortTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
