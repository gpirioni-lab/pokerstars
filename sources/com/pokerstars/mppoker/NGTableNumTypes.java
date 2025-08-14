package com.pokerstars.mppoker;

public enum NGTableNumTypes {
    NGTableNum_HeadToHead((String) mppokerJNI.NGTableNum_HeadToHead_get()),
    NGTableNum_Single((String) mppokerJNI.NGTableNum_Single_get()),
    NGTableNum_Multi((String) mppokerJNI.NGTableNum_Multi_get()),
    NGTableNum_Last((String) mppokerJNI.NGTableNum_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTableNumTypes swigToEnum(int i10) {
        NGTableNumTypes[] nGTableNumTypesArr = (NGTableNumTypes[]) NGTableNumTypes.class.getEnumConstants();
        for (NGTableNumTypes nGTableNumTypes : nGTableNumTypesArr) {
            if (nGTableNumTypes.swigValue == i10) {
                return nGTableNumTypes;
            }
        }
        return nGTableNumTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTableNumTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTableNumTypes(NGTableNumTypes nGTableNumTypes) {
        int i10 = nGTableNumTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
