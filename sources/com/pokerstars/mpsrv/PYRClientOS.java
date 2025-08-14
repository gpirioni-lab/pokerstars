package com.pokerstars.mpsrv;

public enum PYRClientOS {
    PYROS_Unknown((String) 0),
    PYROS_Windows((String) 1),
    PYROS_Mac((String) 2),
    PYROS_iOS((String) 4),
    PYROS_AndroId((String) 8),
    PYROS_Linux((String) 16),
    PYROS_WindowsPhone((String) 32),
    PYROS_ChromeOS((String) 64),
    PYROS_FireOS((String) 128),
    PYROS_Tizen((String) 256),
    PYROS_Other((String) 512);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRClientOS swigToEnum(int i10) {
        PYRClientOS[] pYRClientOSArr = (PYRClientOS[]) PYRClientOS.class.getEnumConstants();
        for (PYRClientOS pYRClientOS : pYRClientOSArr) {
            if (pYRClientOS.swigValue == i10) {
                return pYRClientOS;
            }
        }
        return pYRClientOSArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRClientOS(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRClientOS(PYRClientOS pYRClientOS) {
        int i10 = pYRClientOS.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
