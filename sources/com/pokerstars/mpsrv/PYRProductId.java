package com.pokerstars.mpsrv;

public enum PYRProductId {
    PYRP_Poker((String) 1),
    PYRP_SportsBet((String) 2),
    PYRP_Casino((String) 4),
    PYRP_DFS((String) 16),
    PYRP_JackpotPoker((String) 32),
    PYRP_Vegas((String) 64),
    PYRP_PoolBetting((String) 128),
    PYRP_SocialCasino((String) 256);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRProductId swigToEnum(int i10) {
        PYRProductId[] pYRProductIdArr = (PYRProductId[]) PYRProductId.class.getEnumConstants();
        for (PYRProductId pYRProductId : pYRProductIdArr) {
            if (pYRProductId.swigValue == i10) {
                return pYRProductId;
            }
        }
        return pYRProductIdArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRProductId(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRProductId(PYRProductId pYRProductId) {
        int i10 = pYRProductId.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
