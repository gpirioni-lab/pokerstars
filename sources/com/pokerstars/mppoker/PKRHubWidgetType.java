package com.pokerstars.mppoker;

public enum PKRHubWidgetType {
    PKRHWT_Feed((String) mppokerJNI.PKRHWT_Feed_get()),
    PKRHWT_Twitch((String) mppokerJNI.PKRHWT_Twitch_get());
    
    private final int swigValue;

    private static class SwigNext {
        /* access modifiers changed from: private */
        public static int next;

        private SwigNext() {
        }
    }

    public static PKRHubWidgetType swigToEnum(int i10) {
        PKRHubWidgetType[] pKRHubWidgetTypeArr = (PKRHubWidgetType[]) PKRHubWidgetType.class.getEnumConstants();
        for (PKRHubWidgetType pKRHubWidgetType : pKRHubWidgetTypeArr) {
            if (pKRHubWidgetType.swigValue == i10) {
                return pKRHubWidgetType;
            }
        }
        return pKRHubWidgetTypeArr[0];
    }

    public final int swigValue() {
        return this.swigValue;
    }

    private PKRHubWidgetType(int i10) {
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }

    private PKRHubWidgetType(PKRHubWidgetType pKRHubWidgetType) {
        int i10 = pKRHubWidgetType.swigValue;
        this.swigValue = i10;
        SwigNext.next = i10 + 1;
    }
}
