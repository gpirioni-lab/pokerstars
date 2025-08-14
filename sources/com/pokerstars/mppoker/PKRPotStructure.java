package com.pokerstars.mppoker;

public enum PKRPotStructure {
    PKRPS_Unknown((String) mppokerJNI.PKRPS_Unknown_get()),
    PKRPS_Limit((String) mppokerJNI.PKRPS_Limit_get()),
    PKRPS_PotLimit((String) mppokerJNI.PKRPS_PotLimit_get()),
    PKRPS_NoLimit((String) mppokerJNI.PKRPS_NoLimit_get()),
    PKRPS_PotNoLimit((String) mppokerJNI.PKRPS_PotNoLimit_get()),
    PKRPS_MultiGameMixed((String) mppokerJNI.PKRPS_MultiGameMixed_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRPotStructure swigToEnum(int i10) {
        PKRPotStructure[] pKRPotStructureArr = (PKRPotStructure[]) PKRPotStructure.class.getEnumConstants();
        for (PKRPotStructure pKRPotStructure : pKRPotStructureArr) {
            if (pKRPotStructure.swigValue == i10) {
                return pKRPotStructure;
            }
        }
        return pKRPotStructureArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRPotStructure(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRPotStructure(PKRPotStructure pKRPotStructure) {
        int i10 = pKRPotStructure.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
