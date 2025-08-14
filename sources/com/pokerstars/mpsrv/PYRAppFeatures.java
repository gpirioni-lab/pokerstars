package com.pokerstars.mpsrv;

public enum PYRAppFeatures {
    PYRAF_None((String) 0),
    PYRAF_Deal2((String) 1),
    PYRAF_Hermes((String) 2),
    PYRAF_SW_Cashier((String) 4),
    PYRAF_BrowserStackProxy((String) 8),
    PYRAF_EnableWebForceClose((String) 16),
    PYRAF_LivePerson((String) 32),
    PYRAF_GeoComplyDisabled((String) 64),
    PYRAF_GeoComplyEmulator((String) 128);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRAppFeatures swigToEnum(int i10) {
        PYRAppFeatures[] pYRAppFeaturesArr = (PYRAppFeatures[]) PYRAppFeatures.class.getEnumConstants();
        for (PYRAppFeatures pYRAppFeatures : pYRAppFeaturesArr) {
            if (pYRAppFeatures.swigValue == i10) {
                return pYRAppFeatures;
            }
        }
        return pYRAppFeaturesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRAppFeatures(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRAppFeatures(PYRAppFeatures pYRAppFeatures) {
        int i10 = pYRAppFeatures.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
