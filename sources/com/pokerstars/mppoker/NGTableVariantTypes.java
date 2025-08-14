package com.pokerstars.mppoker;

public enum NGTableVariantTypes {
    NGTableVariant_None((String) mppokerJNI.NGTableVariant_None_get()),
    NGTableVariant_Regular((String) mppokerJNI.NGTableVariant_Regular_get()),
    NGTableVariant_Stealth((String) mppokerJNI.NGTableVariant_Stealth_get()),
    NGTableVariant_Last((String) mppokerJNI.NGTableVariant_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTableVariantTypes swigToEnum(int i10) {
        NGTableVariantTypes[] nGTableVariantTypesArr = (NGTableVariantTypes[]) NGTableVariantTypes.class.getEnumConstants();
        for (NGTableVariantTypes nGTableVariantTypes : nGTableVariantTypesArr) {
            if (nGTableVariantTypes.swigValue == i10) {
                return nGTableVariantTypes;
            }
        }
        return nGTableVariantTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTableVariantTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTableVariantTypes(NGTableVariantTypes nGTableVariantTypes) {
        int i10 = nGTableVariantTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
