package com.pokerstars.mppoker;

public enum PKRMultidayTournProps {
    PKRMTP_None((String) mppokerJNI.PKRMTP_None_get()),
    PKRMTP_Plrs((String) mppokerJNI.PKRMTP_Plrs_get()),
    PKRMTP_Lvls((String) mppokerJNI.PKRMTP_Lvls_get()),
    PKRMTP_Time((String) mppokerJNI.PKRMTP_Time_get()),
    PKRMTP_Money((String) mppokerJNI.PKRMTP_Money_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRMultidayTournProps swigToEnum(int i10) {
        PKRMultidayTournProps[] pKRMultidayTournPropsArr = (PKRMultidayTournProps[]) PKRMultidayTournProps.class.getEnumConstants();
        for (PKRMultidayTournProps pKRMultidayTournProps : pKRMultidayTournPropsArr) {
            if (pKRMultidayTournProps.swigValue == i10) {
                return pKRMultidayTournProps;
            }
        }
        return pKRMultidayTournPropsArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRMultidayTournProps(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRMultidayTournProps(PKRMultidayTournProps pKRMultidayTournProps) {
        int i10 = pKRMultidayTournProps.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
