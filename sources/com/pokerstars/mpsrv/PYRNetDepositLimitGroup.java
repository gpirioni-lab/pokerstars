package com.pokerstars.mpsrv;

public enum PYRNetDepositLimitGroup {
    PYRNDLG_Unknown((String) 0),
    PYRNDLG_YoungUser((String) 1),
    PYRNDLG_NewUser((String) 2),
    PYRNDLG_ExistingUser((String) 3);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRNetDepositLimitGroup swigToEnum(int i10) {
        PYRNetDepositLimitGroup[] pYRNetDepositLimitGroupArr = (PYRNetDepositLimitGroup[]) PYRNetDepositLimitGroup.class.getEnumConstants();
        for (PYRNetDepositLimitGroup pYRNetDepositLimitGroup : pYRNetDepositLimitGroupArr) {
            if (pYRNetDepositLimitGroup.swigValue == i10) {
                return pYRNetDepositLimitGroup;
            }
        }
        return pYRNetDepositLimitGroupArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRNetDepositLimitGroup(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRNetDepositLimitGroup(PYRNetDepositLimitGroup pYRNetDepositLimitGroup) {
        int i10 = pYRNetDepositLimitGroup.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
