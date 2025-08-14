package com.pokerstars.mppoker;

public enum PKRTileElementType {
    PKRI_Unknown((String) mppokerJNI.PKRI_Unknown_get()),
    PKRI_Text((String) mppokerJNI.PKRI_Text_get()),
    PKRI_TextBold((String) mppokerJNI.PKRI_TextBold_get()),
    PKRI_TextLarge((String) mppokerJNI.PKRI_TextLarge_get()),
    PKRI_TextLargeBold((String) mppokerJNI.PKRI_TextLargeBold_get()),
    PKRI_LabelOne((String) mppokerJNI.PKRI_LabelOne_get()),
    PKRI_LabelTwo((String) mppokerJNI.PKRI_LabelTwo_get()),
    PKRI_Image((String) mppokerJNI.PKRI_Image_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRTileElementType swigToEnum(int i10) {
        PKRTileElementType[] pKRTileElementTypeArr = (PKRTileElementType[]) PKRTileElementType.class.getEnumConstants();
        for (PKRTileElementType pKRTileElementType : pKRTileElementTypeArr) {
            if (pKRTileElementType.swigValue == i10) {
                return pKRTileElementType;
            }
        }
        return pKRTileElementTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRTileElementType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRTileElementType(PKRTileElementType pKRTileElementType) {
        int i10 = pKRTileElementType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
