package com.pokerstars.mppoker;

public enum PKRScreen {
    PKRS_Unknown((String) mppokerJNI.PKRS_Unknown_get()),
    PKRS_Home((String) mppokerJNI.PKRS_Home_get()),
    PKRS_CashGames((String) mppokerJNI.PKRS_CashGames_get()),
    PKRS_SitAndGo((String) mppokerJNI.PKRS_SitAndGo_get()),
    PKRS_Tournaments((String) mppokerJNI.PKRS_Tournaments_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRScreen swigToEnum(int i10) {
        PKRScreen[] pKRScreenArr = (PKRScreen[]) PKRScreen.class.getEnumConstants();
        for (PKRScreen pKRScreen : pKRScreenArr) {
            if (pKRScreen.swigValue == i10) {
                return pKRScreen;
            }
        }
        return pKRScreenArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRScreen(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRScreen(PKRScreen pKRScreen) {
        int i10 = pKRScreen.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
