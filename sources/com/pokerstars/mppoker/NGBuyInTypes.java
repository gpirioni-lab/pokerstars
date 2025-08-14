package com.pokerstars.mppoker;

public enum NGBuyInTypes {
    NGBuyIn_None((String) mppokerJNI.NGBuyIn_None_get()),
    NGBuyIn_Cash((String) mppokerJNI.NGBuyIn_Cash_get()),
    NGBuyIn_FPP((String) mppokerJNI.NGBuyIn_FPP_get()),
    NGBuyIn_FreeRoll((String) mppokerJNI.NGBuyIn_FreeRoll_get()),
    NGBuyIn_Last((String) mppokerJNI.NGBuyIn_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGBuyInTypes swigToEnum(int i10) {
        NGBuyInTypes[] nGBuyInTypesArr = (NGBuyInTypes[]) NGBuyInTypes.class.getEnumConstants();
        for (NGBuyInTypes nGBuyInTypes : nGBuyInTypesArr) {
            if (nGBuyInTypes.swigValue == i10) {
                return nGBuyInTypes;
            }
        }
        return nGBuyInTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGBuyInTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGBuyInTypes(NGBuyInTypes nGBuyInTypes) {
        int i10 = nGBuyInTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
