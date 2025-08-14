package com.pokerstars.mpsrv;

public enum PYRDownloadSource {
    PYRD_AppStore((String) 0),
    PYRD_PokerStars((String) 1),
    PYRD_GooglePlay((String) 2),
    PYRD_Amazon((String) 4),
    PYRD_Samsung((String) 8),
    PYRD_Yandex((String) 16);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRDownloadSource swigToEnum(int i10) {
        PYRDownloadSource[] pYRDownloadSourceArr = (PYRDownloadSource[]) PYRDownloadSource.class.getEnumConstants();
        for (PYRDownloadSource pYRDownloadSource : pYRDownloadSourceArr) {
            if (pYRDownloadSource.swigValue == i10) {
                return pYRDownloadSource;
            }
        }
        return pYRDownloadSourceArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRDownloadSource(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRDownloadSource(PYRDownloadSource pYRDownloadSource) {
        int i10 = pYRDownloadSource.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
