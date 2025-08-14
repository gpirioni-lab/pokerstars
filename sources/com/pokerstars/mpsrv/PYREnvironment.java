package com.pokerstars.mpsrv;

public enum PYREnvironment {
    PYRE_PR((String) 1),
    PYRE_QA((String) 2),
    PYRE_UAT((String) 3),
    PYRE_GLI((String) 4),
    PYRE_QA_RELEASE((String) 5),
    PYRE_QA_RELEASE_EXT((String) 6),
    PYRE_QA_CORE((String) 7),
    PYRE_QA_LOAD((String) 8),
    PYRE_QA_116((String) 9),
    PYRE_QA_116_EXT((String) 10),
    PYRE_QACOREUS((String) 11),
    PYRE_DEV((String) 12),
    PYRE_MINI_10((String) 13),
    PYRE_MINI_11((String) 14),
    PYRE_MINI_13((String) 15),
    PYRE_MINI_14((String) 16),
    PYRE_MINI_50((String) 17),
    PYRE_MINI_51((String) 18),
    PYRE_MINI_52((String) 19),
    PYRE_MINI_53((String) 20),
    PYRE_MINI_54((String) 21),
    PYRE_MINI_55((String) 22),
    PYRE_MINI_56((String) 23),
    PYRE_MINI_57((String) 24),
    PYRE_MINI_58((String) 25),
    PYRE_MINI_59((String) 26),
    PYRE_MINI_60((String) 27),
    PYRE_MINI_61((String) 28),
    PYRE_MINI_64((String) 29),
    PYRE_MINI_65((String) 30),
    PYRE_QA_LINUX((String) 31);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYREnvironment swigToEnum(int i10) {
        PYREnvironment[] pYREnvironmentArr = (PYREnvironment[]) PYREnvironment.class.getEnumConstants();
        for (PYREnvironment pYREnvironment : pYREnvironmentArr) {
            if (pYREnvironment.swigValue == i10) {
                return pYREnvironment;
            }
        }
        return pYREnvironmentArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYREnvironment(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYREnvironment(PYREnvironment pYREnvironment) {
        int i10 = pYREnvironment.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
