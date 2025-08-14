package com.pokerstars.mpsrv;

public enum PYRAcceptanceCriterionType {
    PYRAC_AcceptanceCriterionTypeAccepted((String) 0),
    PYRAC_AcceptanceCriterionTypeError((String) 1),
    PYRAC_AcceptanceCriterionTypeInfo((String) 2);
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PYRAcceptanceCriterionType swigToEnum(int i10) {
        PYRAcceptanceCriterionType[] pYRAcceptanceCriterionTypeArr = (PYRAcceptanceCriterionType[]) PYRAcceptanceCriterionType.class.getEnumConstants();
        for (PYRAcceptanceCriterionType pYRAcceptanceCriterionType : pYRAcceptanceCriterionTypeArr) {
            if (pYRAcceptanceCriterionType.swigValue == i10) {
                return pYRAcceptanceCriterionType;
            }
        }
        return pYRAcceptanceCriterionTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PYRAcceptanceCriterionType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PYRAcceptanceCriterionType(PYRAcceptanceCriterionType pYRAcceptanceCriterionType) {
        int i10 = pYRAcceptanceCriterionType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
