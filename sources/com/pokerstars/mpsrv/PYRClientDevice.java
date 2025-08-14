package com.pokerstars.mpsrv;

public enum PYRClientDevice {
    PYRCD_Unknown((String) 0),
    PYRCD_Desktop((String) 1),
    PYRCD_Tablet((String) 2),
    PYRCD_Phone((String) 4),
    PYRCD_GameConsole((String) 8),
    PYRCD_SmartTV((String) 16),
    PYRCD_Wearable((String) 32),
    PYRCD_PDA((String) 64),
    PYRCD_Other((String) 128);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRClientDevice swigToEnum(int i10) {
        PYRClientDevice[] pYRClientDeviceArr = (PYRClientDevice[]) PYRClientDevice.class.getEnumConstants();
        for (PYRClientDevice pYRClientDevice : pYRClientDeviceArr) {
            if (pYRClientDevice.swigValue == i10) {
                return pYRClientDevice;
            }
        }
        return pYRClientDeviceArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRClientDevice(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRClientDevice(PYRClientDevice pYRClientDevice) {
        int i10 = pYRClientDevice.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
