package com.pokerstars.mpsrv;

public enum PYRTimeZone {
    PYRTZ_Default((String) -1),
    PYRTZ_UTC((String) 0),
    PYRTZ_ET((String) 1),
    PYRTZ_CET((String) 2),
    PYRTZ_CST((String) 3),
    PYRTZ_PT((String) 4),
    PYRTZ_MT((String) 5),
    PYRTZ_CT((String) 6),
    PYRTZ_AT((String) 7),
    PYRTZ_BRT((String) 8),
    PYRTZ_EET((String) 9),
    PYRTZ_WET((String) 10),
    PYRTZ_MSK((String) 11),
    PYRTZ_WST((String) 12),
    PYRTZ_EST((String) 13),
    PYRTZ_NZT((String) 14),
    PYRTZ_CCT((String) 15),
    PYRTZ_JST((String) 16),
    PYRTZ_ACST((String) 17),
    PYRTZ_ART((String) 18),
    PYRTZ_AKT((String) 19),
    PYRTZ_HST((String) 20),
    PYRTZ_NT((String) 21),
    PYRTZ_IST((String) 22),
    PYRTZ_CustM1200((String) 23),
    PYRTZ_CustM1145((String) 24),
    PYRTZ_CustM1130((String) 25),
    PYRTZ_CustM1115((String) 26),
    PYRTZ_CustM1100((String) 27),
    PYRTZ_CustM1045((String) 28),
    PYRTZ_CustM1030((String) 29),
    PYRTZ_CustM1015((String) 30),
    PYRTZ_CustM1000((String) 31),
    PYRTZ_CustM0945((String) 32),
    PYRTZ_CustM0930((String) 33),
    PYRTZ_CustM0915((String) 34),
    PYRTZ_CustM0900((String) 35),
    PYRTZ_CustM0845((String) 36),
    PYRTZ_CustM0830((String) 37),
    PYRTZ_CustM0815((String) 38),
    PYRTZ_CustM0800((String) 39),
    PYRTZ_CustM0745((String) 40),
    PYRTZ_CustM0730((String) 41),
    PYRTZ_CustM0715((String) 42),
    PYRTZ_CustM0700((String) 43),
    PYRTZ_CustM0645((String) 44),
    PYRTZ_CustM0630((String) 45),
    PYRTZ_CustM0615((String) 46),
    PYRTZ_CustM0600((String) 47),
    PYRTZ_CustM0545((String) 48),
    PYRTZ_CustM0530((String) 49),
    PYRTZ_CustM0515((String) 50),
    PYRTZ_CustM0500((String) 51),
    PYRTZ_CustM0445((String) 52),
    PYRTZ_CustM0430((String) 53),
    PYRTZ_CustM0415((String) 54),
    PYRTZ_CustM0400((String) 55),
    PYRTZ_CustM0345((String) 56),
    PYRTZ_CustM0330((String) 57),
    PYRTZ_CustM0315((String) 58),
    PYRTZ_CustM0300((String) 59),
    PYRTZ_CustM0245((String) 60),
    PYRTZ_CustM0230((String) 61),
    PYRTZ_CustM0215((String) 62),
    PYRTZ_CustM0200((String) 63),
    PYRTZ_CustM0145((String) 64),
    PYRTZ_CustM0130((String) 65),
    PYRTZ_CustM0115((String) 66),
    PYRTZ_CustM0100((String) 67),
    PYRTZ_CustM0045((String) 68),
    PYRTZ_CustM0030((String) 69),
    PYRTZ_CustM0015((String) 70),
    PYRTZ_CustP0000((String) 71),
    PYRTZ_CustP0015((String) 72),
    PYRTZ_CustP0030((String) 73),
    PYRTZ_CustP0045((String) 74),
    PYRTZ_CustP0100((String) 75),
    PYRTZ_CustP0115((String) 76),
    PYRTZ_CustP0130((String) 77),
    PYRTZ_CustP0145((String) 78),
    PYRTZ_CustP0200((String) 79),
    PYRTZ_CustP0215((String) 80),
    PYRTZ_CustP0230((String) 81),
    PYRTZ_CustP0245((String) 82),
    PYRTZ_CustP0300((String) 83),
    PYRTZ_CustP0315((String) 84),
    PYRTZ_CustP0330((String) 85),
    PYRTZ_CustP0345((String) 86),
    PYRTZ_CustP0400((String) 87),
    PYRTZ_CustP0415((String) 88),
    PYRTZ_CustP0430((String) 89),
    PYRTZ_CustP0445((String) 90),
    PYRTZ_CustP0500((String) 91),
    PYRTZ_CustP0515((String) 92),
    PYRTZ_CustP0530((String) 93),
    PYRTZ_CustP0545((String) 94),
    PYRTZ_CustP0600((String) 95),
    PYRTZ_CustP0615((String) 96),
    PYRTZ_CustP0630((String) 97),
    PYRTZ_CustP0645((String) 98),
    PYRTZ_CustP0700((String) 99),
    PYRTZ_CustP0715((String) 100),
    PYRTZ_CustP0730((String) 101),
    PYRTZ_CustP0745((String) 102),
    PYRTZ_CustP0800((String) 103),
    PYRTZ_CustP0815((String) 104),
    PYRTZ_CustP0830((String) 105),
    PYRTZ_CustP0845((String) 106),
    PYRTZ_CustP0900((String) 107),
    PYRTZ_CustP0915((String) 108),
    PYRTZ_CustP0930((String) 109),
    PYRTZ_CustP0945((String) 110),
    PYRTZ_CustP1000((String) 111),
    PYRTZ_CustP1015((String) 112),
    PYRTZ_CustP1030((String) 113),
    PYRTZ_CustP1045((String) 114),
    PYRTZ_CustP1100((String) 115),
    PYRTZ_CustP1115((String) 116),
    PYRTZ_CustP1130((String) 117),
    PYRTZ_CustP1145((String) 118),
    PYRTZ_CustP1200((String) 119),
    PYRTZ_CustP1215((String) 120),
    PYRTZ_CustP1230((String) 121),
    PYRTZ_CustP1245((String) 122),
    PYRTZ_CustP1300((String) 123),
    PYRTZ_CustP1315((String) 124),
    PYRTZ_CustP1330((String) 125),
    PYRTZ_CustP1345((String) 126),
    PYRTZ_CustP1400((String) 127);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRTimeZone swigToEnum(int i10) {
        PYRTimeZone[] pYRTimeZoneArr = (PYRTimeZone[]) PYRTimeZone.class.getEnumConstants();
        for (PYRTimeZone pYRTimeZone : pYRTimeZoneArr) {
            if (pYRTimeZone.swigValue == i10) {
                return pYRTimeZone;
            }
        }
        return pYRTimeZoneArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRTimeZone(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRTimeZone(PYRTimeZone pYRTimeZone) {
        int i10 = pYRTimeZone.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
