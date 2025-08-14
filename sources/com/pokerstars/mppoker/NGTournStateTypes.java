package com.pokerstars.mppoker;

public enum NGTournStateTypes {
    NGTournState_Completed((String) mppokerJNI.NGTournState_Completed_get()),
    NGTournState_Running((String) mppokerJNI.NGTournState_Running_get()),
    NGTournState_LateReg((String) mppokerJNI.NGTournState_LateReg_get()),
    NGTournState_AllReg((String) mppokerJNI.NGTournState_AllReg_get()),
    NGTournState_Announced((String) mppokerJNI.NGTournState_Announced_get()),
    NGTournState_Last((String) mppokerJNI.NGTournState_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTournStateTypes swigToEnum(int i10) {
        NGTournStateTypes[] nGTournStateTypesArr = (NGTournStateTypes[]) NGTournStateTypes.class.getEnumConstants();
        for (NGTournStateTypes nGTournStateTypes : nGTournStateTypesArr) {
            if (nGTournStateTypes.swigValue == i10) {
                return nGTournStateTypes;
            }
        }
        return nGTournStateTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTournStateTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTournStateTypes(NGTournStateTypes nGTournStateTypes) {
        int i10 = nGTournStateTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
