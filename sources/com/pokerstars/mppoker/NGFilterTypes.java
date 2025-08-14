package com.pokerstars.mppoker;

public enum NGFilterTypes {
    NGFilter_GameType((String) mppokerJNI.NGFilter_GameType_get()),
    NGFilter_TableSize((String) mppokerJNI.NGFilter_TableSize_get()),
    NGFilter_Speed((String) mppokerJNI.NGFilter_Speed_get()),
    NGFilter_TableNum((String) mppokerJNI.NGFilter_TableNum_get()),
    NGFilter_Last((String) mppokerJNI.NGFilter_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGFilterTypes swigToEnum(int i10) {
        NGFilterTypes[] nGFilterTypesArr = (NGFilterTypes[]) NGFilterTypes.class.getEnumConstants();
        for (NGFilterTypes nGFilterTypes : nGFilterTypesArr) {
            if (nGFilterTypes.swigValue == i10) {
                return nGFilterTypes;
            }
        }
        return nGFilterTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGFilterTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGFilterTypes(NGFilterTypes nGFilterTypes) {
        int i10 = nGFilterTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
