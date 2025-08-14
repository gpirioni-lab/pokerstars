package com.pokerstars.mppoker;

public enum NGTournDisplayTypes {
    NGTournDisplay_None((String) mppokerJNI.NGTournDisplay_None_get()),
    NGTournDisplay_Regular((String) mppokerJNI.NGTournDisplay_Regular_get()),
    NGTournDisplay_Featured((String) mppokerJNI.NGTournDisplay_Featured_get()),
    NGTournDisplay_Last((String) mppokerJNI.NGTournDisplay_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTournDisplayTypes swigToEnum(int i10) {
        NGTournDisplayTypes[] nGTournDisplayTypesArr = (NGTournDisplayTypes[]) NGTournDisplayTypes.class.getEnumConstants();
        for (NGTournDisplayTypes nGTournDisplayTypes : nGTournDisplayTypesArr) {
            if (nGTournDisplayTypes.swigValue == i10) {
                return nGTournDisplayTypes;
            }
        }
        return nGTournDisplayTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTournDisplayTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTournDisplayTypes(NGTournDisplayTypes nGTournDisplayTypes) {
        int i10 = nGTournDisplayTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
