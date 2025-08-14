package com.pokerstars.mpsrv;

public enum PYRAMLUserStatus {
    PYRAML_Unknown((String) 0),
    PYRAML_NoThresholdReached((String) 1),
    PYRAML_ThresholdReached((String) 2),
    PYRAML_Suspended((String) 3),
    PYRAML_DocumentsUploaded((String) 4),
    PYRAML_DocumentsUploadedWithThresholdReached((String) 5),
    PYRAML_DocumentsUploadedWithSuspention((String) 6),
    PYRAML_SuspendedByAgent((String) 7),
    PYRAML_Verified((String) 8);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRAMLUserStatus swigToEnum(int i10) {
        PYRAMLUserStatus[] pYRAMLUserStatusArr = (PYRAMLUserStatus[]) PYRAMLUserStatus.class.getEnumConstants();
        for (PYRAMLUserStatus pYRAMLUserStatus : pYRAMLUserStatusArr) {
            if (pYRAMLUserStatus.swigValue == i10) {
                return pYRAMLUserStatus;
            }
        }
        return pYRAMLUserStatusArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRAMLUserStatus(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRAMLUserStatus(PYRAMLUserStatus pYRAMLUserStatus) {
        int i10 = pYRAMLUserStatus.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
