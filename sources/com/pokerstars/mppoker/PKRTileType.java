package com.pokerstars.mppoker;

public enum PKRTileType {
    PKRT_Unknown((String) mppokerJNI.PKRT_Unknown_get()),
    PKRT_Game((String) mppokerJNI.PKRT_Game_get()),
    PKRT_Shortcut((String) mppokerJNI.PKRT_Shortcut_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTileType swigToEnum(int i10) {
        PKRTileType[] pKRTileTypeArr = (PKRTileType[]) PKRTileType.class.getEnumConstants();
        for (PKRTileType pKRTileType : pKRTileTypeArr) {
            if (pKRTileType.swigValue == i10) {
                return pKRTileType;
            }
        }
        return pKRTileTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTileType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTileType(PKRTileType pKRTileType) {
        int i10 = pKRTileType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
