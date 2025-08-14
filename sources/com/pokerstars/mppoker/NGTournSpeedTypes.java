package com.pokerstars.mppoker;

public enum NGTournSpeedTypes {
    NGTournSpeed_Regular((String) mppokerJNI.NGTournSpeed_Regular_get()),
    NGTournSpeed_Turbo((String) mppokerJNI.NGTournSpeed_Turbo_get()),
    NGTournSpeed_Hyper((String) mppokerJNI.NGTournSpeed_Hyper_get()),
    NGTournSpeed_Slow((String) mppokerJNI.NGTournSpeed_Slow_get()),
    NGTournSpeed_Last((String) mppokerJNI.NGTournSpeed_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTournSpeedTypes swigToEnum(int i10) {
        NGTournSpeedTypes[] nGTournSpeedTypesArr = (NGTournSpeedTypes[]) NGTournSpeedTypes.class.getEnumConstants();
        for (NGTournSpeedTypes nGTournSpeedTypes : nGTournSpeedTypesArr) {
            if (nGTournSpeedTypes.swigValue == i10) {
                return nGTournSpeedTypes;
            }
        }
        return nGTournSpeedTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTournSpeedTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTournSpeedTypes(NGTournSpeedTypes nGTournSpeedTypes) {
        int i10 = nGTournSpeedTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
