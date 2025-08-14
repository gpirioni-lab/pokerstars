package com.pokerstars.mppoker;

public enum NGMaxTableSizeTypes {
    NGMaxTableSize_TwoMax((String) mppokerJNI.NGMaxTableSize_TwoMax_get()),
    NGMaxTableSize_ThreeMax((String) mppokerJNI.NGMaxTableSize_ThreeMax_get()),
    NGMaxTableSize_FourMax((String) mppokerJNI.NGMaxTableSize_FourMax_get()),
    NGMaxTableSize_FiveMax((String) mppokerJNI.NGMaxTableSize_FiveMax_get()),
    NGMaxTableSize_SixMax((String) mppokerJNI.NGMaxTableSize_SixMax_get()),
    NGMaxTableSize_SevenMax((String) mppokerJNI.NGMaxTableSize_SevenMax_get()),
    NGMaxTableSize_EightMax((String) mppokerJNI.NGMaxTableSize_EightMax_get()),
    NGMaxTableSize_NineMax((String) mppokerJNI.NGMaxTableSize_NineMax_get()),
    NGMaxTableSize_TenMax((String) mppokerJNI.NGMaxTableSize_TenMax_get()),
    NGMaxTableSize_Last((String) mppokerJNI.NGMaxTableSize_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGMaxTableSizeTypes swigToEnum(int i10) {
        NGMaxTableSizeTypes[] nGMaxTableSizeTypesArr = (NGMaxTableSizeTypes[]) NGMaxTableSizeTypes.class.getEnumConstants();
        for (NGMaxTableSizeTypes nGMaxTableSizeTypes : nGMaxTableSizeTypesArr) {
            if (nGMaxTableSizeTypes.swigValue == i10) {
                return nGMaxTableSizeTypes;
            }
        }
        return nGMaxTableSizeTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGMaxTableSizeTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGMaxTableSizeTypes(NGMaxTableSizeTypes nGMaxTableSizeTypes) {
        int i10 = nGMaxTableSizeTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
