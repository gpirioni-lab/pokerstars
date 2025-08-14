package com.pokerstars.mppoker;

public enum NGTournTypeTypes {
    NGTournType_None((String) mppokerJNI.NGTournType_None_get()),
    NGTournType_MTT((String) mppokerJNI.NGTournType_MTT_get()),
    NGTournType_SNG((String) mppokerJNI.NGTournType_SNG_get()),
    NGTournType_Last((String) mppokerJNI.NGTournType_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTournTypeTypes swigToEnum(int i10) {
        NGTournTypeTypes[] nGTournTypeTypesArr = (NGTournTypeTypes[]) NGTournTypeTypes.class.getEnumConstants();
        for (NGTournTypeTypes nGTournTypeTypes : nGTournTypeTypesArr) {
            if (nGTournTypeTypes.swigValue == i10) {
                return nGTournTypeTypes;
            }
        }
        return nGTournTypeTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTournTypeTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTournTypeTypes(NGTournTypeTypes nGTournTypeTypes) {
        int i10 = nGTournTypeTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
