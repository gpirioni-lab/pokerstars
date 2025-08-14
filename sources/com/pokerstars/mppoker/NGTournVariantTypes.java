package com.pokerstars.mppoker;

public enum NGTournVariantTypes {
    NGTournVariant_None((String) mppokerJNI.NGTournVariant_None_get()),
    NGTournVariant_Regular((String) mppokerJNI.NGTournVariant_Regular_get()),
    NGTournVariant_Rebuy((String) mppokerJNI.NGTournVariant_Rebuy_get()),
    NGTournVariant_Knockout((String) mppokerJNI.NGTournVariant_Knockout_get()),
    NGTournVariant_Shootout((String) mppokerJNI.NGTournVariant_Shootout_get()),
    NGTournVariant_Phase((String) mppokerJNI.NGTournVariant_Phase_get()),
    NGTournVariant_Time((String) mppokerJNI.NGTournVariant_Time_get()),
    NGTournVariant_Zoom((String) mppokerJNI.NGTournVariant_Zoom_get()),
    NGTournVariant_Satellite((String) mppokerJNI.NGTournVariant_Satellite_get()),
    NGTournVariant_WinTheButton((String) mppokerJNI.NGTournVariant_WinTheButton_get()),
    NGTournVariant_ReEntry((String) mppokerJNI.NGTournVariant_ReEntry_get()),
    NGTournVariant_NStack((String) mppokerJNI.NGTournVariant_NStack_get()),
    NGTournVariant_SAGMax((String) mppokerJNI.NGTournVariant_SAGMax_get()),
    NGTournVariant_LiveSatellite((String) mppokerJNI.NGTournVariant_LiveSatellite_get()),
    NGTournVariant_Fifty50((String) mppokerJNI.NGTournVariant_Fifty50_get()),
    NGTournVariant_SAGFlash((String) mppokerJNI.NGTournVariant_SAGFlash_get()),
    NGTournVariant_HighRoller((String) mppokerJNI.NGTournVariant_HighRoller_get()),
    NGTournVariant_Last((String) mppokerJNI.NGTournVariant_Last_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static NGTournVariantTypes swigToEnum(int i10) {
        NGTournVariantTypes[] nGTournVariantTypesArr = (NGTournVariantTypes[]) NGTournVariantTypes.class.getEnumConstants();
        for (NGTournVariantTypes nGTournVariantTypes : nGTournVariantTypesArr) {
            if (nGTournVariantTypes.swigValue == i10) {
                return nGTournVariantTypes;
            }
        }
        return nGTournVariantTypesArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private NGTournVariantTypes(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private NGTournVariantTypes(NGTournVariantTypes nGTournVariantTypes) {
        int i10 = nGTournVariantTypes.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
