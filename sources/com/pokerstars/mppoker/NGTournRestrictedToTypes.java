package com.pokerstars.mppoker;

public enum NGTournRestrictedToTypes {
    RestrictedTo_None((String) mppokerJNI.RestrictedTo_None_get()),
    RestrictedTo_Male((String) mppokerJNI.RestrictedTo_Male_get()),
    RestrictedTo_Female((String) mppokerJNI.RestrictedTo_Female_get()),
    RestrictedTo_Last((String) mppokerJNI.RestrictedTo_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTournRestrictedToTypes swigToEnum(int i10) {
        NGTournRestrictedToTypes[] nGTournRestrictedToTypesArr = (NGTournRestrictedToTypes[]) NGTournRestrictedToTypes.class.getEnumConstants();
        for (NGTournRestrictedToTypes nGTournRestrictedToTypes : nGTournRestrictedToTypesArr) {
            if (nGTournRestrictedToTypes.swigValue == i10) {
                return nGTournRestrictedToTypes;
            }
        }
        return nGTournRestrictedToTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTournRestrictedToTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTournRestrictedToTypes(NGTournRestrictedToTypes nGTournRestrictedToTypes) {
        int i10 = nGTournRestrictedToTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
