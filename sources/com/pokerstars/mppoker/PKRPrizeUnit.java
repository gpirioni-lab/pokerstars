package com.pokerstars.mppoker;

public enum PKRPrizeUnit {
    PKRPU_Unknown((String) mppokerJNI.PKRPU_Unknown_get()),
    PKRPU_PM((String) mppokerJNI.PKRPU_PM_get()),
    PKRPU_RM((String) mppokerJNI.PKRPU_RM_get()),
    PKRPU_Fpp((String) mppokerJNI.PKRPU_Fpp_get()),
    PKRPU_Seat((String) mppokerJNI.PKRPU_Seat_get()),
    PKRPU_Ticket((String) mppokerJNI.PKRPU_Ticket_get()),
    PKRPU_Package((String) mppokerJNI.PKRPU_Package_get()),
    PKRPU_SeatPlus((String) mppokerJNI.PKRPU_SeatPlus_get()),
    PKRPU_TicketPlus((String) mppokerJNI.PKRPU_TicketPlus_get()),
    PKRPU_PackagePlus((String) mppokerJNI.PKRPU_PackagePlus_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRPrizeUnit swigToEnum(int i10) {
        PKRPrizeUnit[] pKRPrizeUnitArr = (PKRPrizeUnit[]) PKRPrizeUnit.class.getEnumConstants();
        for (PKRPrizeUnit pKRPrizeUnit : pKRPrizeUnitArr) {
            if (pKRPrizeUnit.swigValue == i10) {
                return pKRPrizeUnit;
            }
        }
        return pKRPrizeUnitArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRPrizeUnit(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRPrizeUnit(PKRPrizeUnit pKRPrizeUnit) {
        int i10 = pKRPrizeUnit.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
