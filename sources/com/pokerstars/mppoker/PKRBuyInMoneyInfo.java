package com.pokerstars.mppoker;

public enum PKRBuyInMoneyInfo {
    PKRBMI_NotEnoughMoney((String) mppokerJNI.PKRBMI_NotEnoughMoney_get()),
    PKRBMI_EnoughMoneyInOtherCurrencies((String) mppokerJNI.PKRBMI_EnoughMoneyInOtherCurrencies_get()),
    PKRBMI_EnoughMoney((String) mppokerJNI.PKRBMI_EnoughMoney_get()),
    PKRBMI_Unknown((String) mppokerJNI.PKRBMI_Unknown_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRBuyInMoneyInfo swigToEnum(int i10) {
        PKRBuyInMoneyInfo[] pKRBuyInMoneyInfoArr = (PKRBuyInMoneyInfo[]) PKRBuyInMoneyInfo.class.getEnumConstants();
        for (PKRBuyInMoneyInfo pKRBuyInMoneyInfo : pKRBuyInMoneyInfoArr) {
            if (pKRBuyInMoneyInfo.swigValue == i10) {
                return pKRBuyInMoneyInfo;
            }
        }
        return pKRBuyInMoneyInfoArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRBuyInMoneyInfo(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRBuyInMoneyInfo(PKRBuyInMoneyInfo pKRBuyInMoneyInfo) {
        int i10 = pKRBuyInMoneyInfo.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
