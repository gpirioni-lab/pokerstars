package com.pokerstars.mppoker;

public enum NGCurrencyTypes {
    NGCurrency_None((String) mppokerJNI.NGCurrency_None_get()),
    NGCurrency_USD((String) mppokerJNI.NGCurrency_USD_get()),
    NGCurrency_EUR((String) mppokerJNI.NGCurrency_EUR_get()),
    NGCurrency_GBP((String) mppokerJNI.NGCurrency_GBP_get()),
    NGCurrency_CAD((String) mppokerJNI.NGCurrency_CAD_get()),
    NGCurrency_INR((String) mppokerJNI.NGCurrency_INR_get()),
    NGCurrency_Last((String) mppokerJNI.NGCurrency_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGCurrencyTypes swigToEnum(int i10) {
        NGCurrencyTypes[] nGCurrencyTypesArr = (NGCurrencyTypes[]) NGCurrencyTypes.class.getEnumConstants();
        for (NGCurrencyTypes nGCurrencyTypes : nGCurrencyTypesArr) {
            if (nGCurrencyTypes.swigValue == i10) {
                return nGCurrencyTypes;
            }
        }
        return nGCurrencyTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGCurrencyTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGCurrencyTypes(NGCurrencyTypes nGCurrencyTypes) {
        int i10 = nGCurrencyTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
