package com.pokerstars.mpsrv;

public enum PYRBrand {
    PYRB_None((String) 0),
    PYRB_PokerStars((String) 1),
    PYRB_StarsCasino((String) 2),
    PYRB_BetStars((String) 4),
    PYRB_StarsDraft((String) 8),
    PYRB_JackPotPoker((String) 32),
    PYRB_FullTilt((String) 64),
    PYRB_Unknown((String) 128),
    PYRB_PokerStarsVegas((String) 256),
    PYRB_SkyPoker((String) 1024),
    PYRB_SkyCasino((String) 2048),
    PYRB_SkyVegas((String) 4096),
    PYRB_FoxBet((String) 8192);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRBrand swigToEnum(int i10) {
        PYRBrand[] pYRBrandArr = (PYRBrand[]) PYRBrand.class.getEnumConstants();
        for (PYRBrand pYRBrand : pYRBrandArr) {
            if (pYRBrand.swigValue == i10) {
                return pYRBrand;
            }
        }
        return pYRBrandArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRBrand(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRBrand(PYRBrand pYRBrand) {
        int i10 = pYRBrand.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
