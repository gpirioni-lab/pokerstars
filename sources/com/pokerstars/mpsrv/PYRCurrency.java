package com.pokerstars.mpsrv;

public enum PYRCurrency {
    PYRCUR_Unknown((String) -1),
    PYRCUR_AUD((String) 0),
    PYRCUR_CAD((String) 1),
    PYRCUR_DKK((String) 2),
    PYRCUR_EUR((String) 3),
    PYRCUR_GBP((String) 4),
    PYRCUR_NOK((String) 5),
    PYRCUR_SEK((String) 6),
    PYRCUR_USD((String) 7),
    PYRCUR_RUB((String) 8),
    PYRCUR_NZD((String) 9),
    PYRCUR_CHF((String) 10),
    PYRCUR_CZK((String) 11),
    PYRCUR_BRL((String) 12),
    PYRCUR_BGN((String) 13),
    PYRCUR_CLP((String) 14),
    PYRCUR_COP((String) 15),
    PYRCUR_HRK((String) 16),
    PYRCUR_HUF((String) 17),
    PYRCUR_MXN((String) 18),
    PYRCUR_KZT((String) 19),
    PYRCUR_LTL((String) 20),
    PYRCUR_PYG((String) 21),
    PYRCUR_PEN((String) 22),
    PYRCUR_PLN((String) 23),
    PYRCUR_RON((String) 24),
    PYRCUR_RSD((String) 25),
    PYRCUR_UAH((String) 26),
    PYRCUR_MDL((String) 27),
    PYRCUR_PHP((String) 28),
    PYRCUR_ARS((String) 29),
    PYRCUR_CNY((String) 30),
    PYRCUR_EEK((String) 31),
    PYRCUR_HKD((String) 32),
    PYRCUR_INR((String) 33),
    PYRCUR_IDR((String) 34),
    PYRCUR_KRW((String) 35),
    PYRCUR_LVL((String) 36),
    PYRCUR_MYR((String) 37),
    PYRCUR_SGD((String) 38),
    PYRCUR_ZAR((String) 39),
    PYRCUR_TWD((String) 40),
    PYRCUR_THB((String) 41),
    PYRCUR_VND((String) 42),
    PYRCUR_ISK((String) 43),
    PYRCUR_JPY((String) 44),
    PYRCUR_BYR((String) 45);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRCurrency swigToEnum(int i10) {
        PYRCurrency[] pYRCurrencyArr = (PYRCurrency[]) PYRCurrency.class.getEnumConstants();
        for (PYRCurrency pYRCurrency : pYRCurrencyArr) {
            if (pYRCurrency.swigValue == i10) {
                return pYRCurrency;
            }
        }
        return pYRCurrencyArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRCurrency(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRCurrency(PYRCurrency pYRCurrency) {
        int i10 = pYRCurrency.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
