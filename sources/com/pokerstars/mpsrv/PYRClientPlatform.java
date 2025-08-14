package com.pokerstars.mpsrv;

public enum PYRClientPlatform {
    PYRCP_UnknownPlatform((String) 0),
    PYRCP_Win((String) 1),
    PYRCP_Mac((String) 2),
    PYRCP_iOS((String) 3),
    PYRCP_Android((String) 4),
    PYRCP_Web((String) 5),
    PYRCP_CORE((String) 8);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRClientPlatform swigToEnum(int i10) {
        PYRClientPlatform[] pYRClientPlatformArr = (PYRClientPlatform[]) PYRClientPlatform.class.getEnumConstants();
        for (PYRClientPlatform pYRClientPlatform : pYRClientPlatformArr) {
            if (pYRClientPlatform.swigValue == i10) {
                return pYRClientPlatform;
            }
        }
        return pYRClientPlatformArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRClientPlatform(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRClientPlatform(PYRClientPlatform pYRClientPlatform) {
        int i10 = pYRClientPlatform.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
