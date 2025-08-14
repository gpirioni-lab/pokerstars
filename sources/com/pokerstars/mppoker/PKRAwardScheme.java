package com.pokerstars.mppoker;

public enum PKRAwardScheme {
    PKRAS_Unknown((String) mppokerJNI.PKRAS_Unknown_get()),
    PKRAS_AnotherTourn((String) mppokerJNI.PKRAS_AnotherTourn_get()),
    PKRAS_Money((String) mppokerJNI.PKRAS_Money_get()),
    PKRAS_MoneyAndAnotherTourn((String) mppokerJNI.PKRAS_MoneyAndAnotherTourn_get()),
    PKRAS_AnotherTournFpp((String) mppokerJNI.PKRAS_AnotherTournFpp_get()),
    PKRAS_TournTickets((String) mppokerJNI.PKRAS_TournTickets_get()),
    PKRAS_ChipsProportional((String) mppokerJNI.PKRAS_ChipsProportional_get()),
    PKRAS_NextFlightTourn((String) mppokerJNI.PKRAS_NextFlightTourn_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRAwardScheme swigToEnum(int i10) {
        PKRAwardScheme[] pKRAwardSchemeArr = (PKRAwardScheme[]) PKRAwardScheme.class.getEnumConstants();
        for (PKRAwardScheme pKRAwardScheme : pKRAwardSchemeArr) {
            if (pKRAwardScheme.swigValue == i10) {
                return pKRAwardScheme;
            }
        }
        return pKRAwardSchemeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRAwardScheme(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRAwardScheme(PKRAwardScheme pKRAwardScheme) {
        int i10 = pKRAwardScheme.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
