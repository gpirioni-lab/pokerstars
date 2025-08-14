package com.pokerstars.mpbba.impl.utils;

import androidx.annotation.NonNull;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.utils.NavigatorUtils;

public class ScreenAnimHelper {
    public static final int INVALID_ANIM = -1;
    public static final int NO_ANIM = 0;
    public int enterAnim = -1;
    public int exitAnim = -1;

    /* renamed from: com.pokerstars.mpbba.impl.utils.ScreenAnimHelper$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.pokerstars.mpbba.api.Navigator$AnimationType[] r0 = com.pokerstars.mpbba.api.Navigator.AnimationType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType = r0
                com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.NONE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType     // Catch:{ NoSuchFieldError -> 0x001d }
                com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.DELAY     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.FADE_IN_OUT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = $SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.pokerstars.mpbba.api.Navigator$AnimationType r1 = com.pokerstars.mpbba.api.Navigator.AnimationType.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mpbba.impl.utils.ScreenAnimHelper.AnonymousClass1.<clinit>():void");
        }
    }

    @NonNull
    public static ScreenAnimHelper buildAnimDataForActivity(String str, NavigatorUtils.ScreenData screenData) {
        ScreenAnimHelper screenAnimHelper = new ScreenAnimHelper();
        int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType[getDismissAnimationType(str, screenData).ordinal()];
        if (i10 == 1) {
            screenAnimHelper.enterAnim = 0;
            screenAnimHelper.exitAnim = 0;
        } else if (i10 == 2) {
            screenAnimHelper.enterAnim = 0;
            screenAnimHelper.exitAnim = R.anim.delay_fade_out;
        } else if (i10 == 3) {
            screenAnimHelper.enterAnim = R.anim.fade_in;
            screenAnimHelper.exitAnim = R.anim.fade_out;
        }
        return screenAnimHelper;
    }

    @NonNull
    public static ScreenAnimHelper buildAnimDataForFragmentDismiss(Navigator.AnimationType animationType) {
        ScreenAnimHelper screenAnimHelper = new ScreenAnimHelper();
        int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType[animationType.ordinal()];
        if (i10 == 1) {
            screenAnimHelper.enterAnim = 0;
            screenAnimHelper.exitAnim = 0;
        } else if (i10 == 2) {
            screenAnimHelper.enterAnim = 0;
            screenAnimHelper.exitAnim = R.anim.delay_fade_out;
        } else if (i10 == 3) {
            screenAnimHelper.enterAnim = R.animator.fade_in;
            screenAnimHelper.exitAnim = R.animator.fade_out;
        } else if (i10 == 4) {
            screenAnimHelper.enterAnim = 0;
            screenAnimHelper.exitAnim = R.animator.slide_out_right;
        }
        return screenAnimHelper;
    }

    @NonNull
    public static ScreenAnimHelper buildAnimDataForFragmentEnter(NavigatorUtils.ScreenData screenData) {
        ScreenAnimHelper screenAnimHelper = new ScreenAnimHelper();
        int i10 = AnonymousClass1.$SwitchMap$com$pokerstars$mpbba$api$Navigator$AnimationType[screenData.getAnimationType().ordinal()];
        if (i10 == 1) {
            screenAnimHelper.enterAnim = 0;
            screenAnimHelper.exitAnim = 0;
        } else if (i10 == 2) {
            screenAnimHelper.enterAnim = 0;
            screenAnimHelper.exitAnim = R.anim.delay_fade_out;
        } else if (i10 == 3) {
            screenAnimHelper.enterAnim = R.animator.fade_in;
            screenAnimHelper.exitAnim = R.animator.fade_out;
        } else if (i10 == 4) {
            screenAnimHelper.enterAnim = R.animator.slide_in_left;
            screenAnimHelper.exitAnim = 0;
        }
        return screenAnimHelper;
    }

    public static Navigator.AnimationType getDismissAnimationType(String str, NavigatorUtils.ScreenData screenData) {
        NavigatorUtils.ScreenData screenData2;
        Navigator.AnimationType animationType = screenData.getAnimationType();
        Navigator.AnimationType animationType2 = Navigator.AnimationType.SYMMETRIC;
        if (animationType != animationType2) {
            return animationType;
        }
        NavigatorScreenNode screenNodeWithTag = PlatformApplicationImpl.navigator().getScreenNodeWithTag(str);
        if (!(screenNodeWithTag == null || (screenData2 = screenNodeWithTag.getScreenData()) == null)) {
            animationType = screenData2.getAnimationType();
        }
        if (animationType == animationType2) {
            return Navigator.AnimationType.DEFAULT;
        }
        return animationType;
    }

    public boolean isNoAnimation() {
        return this.enterAnim == 0 && this.exitAnim == 0;
    }

    public boolean isValid() {
        return (this.enterAnim == -1 || this.exitAnim == -1) ? false : true;
    }
}
