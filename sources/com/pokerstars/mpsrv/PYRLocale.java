package com.pokerstars.mpsrv;

public enum PYRLocale {
    PYRI_INVALID((String) -554844433),
    PYRI_EN((String) 0),
    PYRI_EN_GB((String) 1),
    PYRI_EN_US((String) 2),
    PYRI_FR((String) 3),
    PYRI_DE((String) 4),
    PYRI_ES((String) 5),
    PYRI_RU((String) 6),
    PYRI_PT((String) 7),
    PYRI_NL((String) 8),
    PYRI_IT((String) 9),
    PYRI_PL((String) 10),
    PYRI_HU((String) 11),
    PYRI_DA((String) 12),
    PYRI_SV((String) 13),
    PYRI_FI((String) 14),
    PYRI_NO_Deprecated((String) 15),
    PYRI_JA((String) 16),
    PYRI_ZH_CN_Deprecated((String) 17),
    PYRI_ZH_TW_Deprecated((String) 18),
    PYRI_BG((String) 19),
    PYRI_CS((String) 20),
    PYRI_RO((String) 21),
    PYRI_SL((String) 22),
    PYRI_UK((String) 23),
    PYRI_EL((String) 24),
    PYRI_ET((String) 25),
    PYRI_LT((String) 26),
    PYRI_LV_Deprecated((String) 27),
    PYRI_PT_BR((String) 28),
    PYRI_HR((String) 29),
    PYRI_KO_Deprecated((String) 30),
    PYRI_ES_419((String) 31),
    PYRI_SK((String) 32),
    PYRI_EN_IN((String) 33);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRLocale swigToEnum(int i10) {
        PYRLocale[] pYRLocaleArr = (PYRLocale[]) PYRLocale.class.getEnumConstants();
        for (PYRLocale pYRLocale : pYRLocaleArr) {
            if (pYRLocale.swigValue == i10) {
                return pYRLocale;
            }
        }
        return pYRLocaleArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRLocale(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRLocale(PYRLocale pYRLocale) {
        int i10 = pYRLocale.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
