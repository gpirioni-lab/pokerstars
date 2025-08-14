package com.pokerstars.mppoker;

import androidx.annotation.NonNull;

public class Settings {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Settings(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static PKRAnimationMode getAnimationMode() {
        return PKRAnimationMode.swigToEnum(mppokerJNI.Settings_getAnimationMode());
    }

    @NonNull
    public static AutoRebuyCashGames getAutoRebuyCashGames() {
        return new AutoRebuyCashGames(mppokerJNI.Settings_getAutoRebuyCashGames(), true);
    }

    public static PKRAutoRebuyTypeInTourn getAutoRebuyTypeInTourn() {
        return PKRAutoRebuyTypeInTourn.swigToEnum(mppokerJNI.Settings_getAutoRebuyTypeInTourn());
    }

    @NonNull
    public static BettingButton getBettingButton(PKRBettingButtonPosition pKRBettingButtonPosition) {
        return new BettingButton(mppokerJNI.Settings_getBettingButton(pKRBettingButtonPosition.swigValue()), true);
    }

    public static boolean getBoolean(@NonNull PKRBooleanPropertyType pKRBooleanPropertyType) {
        return mppokerJNI.Settings_getBoolean(pKRBooleanPropertyType.swigValue());
    }

    protected static long getCPtr(Settings settings) {
        if (settings == null) {
            return 0;
        }
        return settings.swigCPtr;
    }

    public static PKRGraphicsQuality getGraphicsQuality() {
        return PKRGraphicsQuality.swigToEnum(mppokerJNI.Settings_getGraphicsQuality());
    }

    public static long getInt64(@NonNull PKRInt64PropertyType pKRInt64PropertyType) {
        return mppokerJNI.Settings_getInt64(pKRInt64PropertyType.swigValue());
    }

    @NonNull
    public static PKRRunItTwice getRunItTwice() {
        return PKRRunItTwice.swigToEnum(mppokerJNI.Settings_getRunItTwice());
    }

    public static PKRTimeBankTriggerOption getTimeBankTriggerOption() {
        return PKRTimeBankTriggerOption.swigToEnum(mppokerJNI.Settings_getTimeBankTriggerOption());
    }

    public static boolean isConvertBuyIn() {
        return mppokerJNI.Settings_isConvertBuyIn();
    }

    public static boolean isConvertWinnings() {
        return mppokerJNI.Settings_isConvertWinnings();
    }

    public static boolean isEnabled(@NonNull PKRBooleanPropertyType pKRBooleanPropertyType) {
        return mppokerJNI.Settings_isEnabled(pKRBooleanPropertyType.swigValue());
    }

    public static boolean isProgressivePlusVisible() {
        return mppokerJNI.Settings_isProgressivePlusVisible();
    }

    public static boolean isShowResponsibleGamingLink(boolean z10) {
        return mppokerJNI.Settings_isShowResponsibleGamingLink(z10);
    }

    public static boolean isShowTimeOnTable() {
        return mppokerJNI.Settings_isShowTimeOnTable();
    }

    public static boolean isVisible(PKRFeatureVisibilityType pKRFeatureVisibilityType) {
        return mppokerJNI.Settings_isVisible(pKRFeatureVisibilityType.swigValue());
    }

    public static void resetBettingButtons() {
        mppokerJNI.Settings_resetBettingButtons();
    }

    public static void setAnimationMode(PKRAnimationMode pKRAnimationMode) {
        mppokerJNI.Settings_setAnimationMode(pKRAnimationMode.swigValue());
    }

    public static void setAutoRebuyCashGames(@NonNull AutoRebuyCashGames autoRebuyCashGames) {
        mppokerJNI.Settings_setAutoRebuyCashGames(AutoRebuyCashGames.getCPtr(autoRebuyCashGames), autoRebuyCashGames);
    }

    public static void setAutoRebuyTypeInTourn(PKRAutoRebuyTypeInTourn pKRAutoRebuyTypeInTourn) {
        mppokerJNI.Settings_setAutoRebuyTypeInTourn(pKRAutoRebuyTypeInTourn.swigValue());
    }

    public static void setBettingButton(@NonNull BettingButton bettingButton, PKRBettingButtonPosition pKRBettingButtonPosition) {
        mppokerJNI.Settings_setBettingButton(BettingButton.getCPtr(bettingButton), bettingButton, pKRBettingButtonPosition.swigValue());
    }

    public static void setBoolean(@NonNull PKRBooleanPropertyType pKRBooleanPropertyType, boolean z10) {
        mppokerJNI.Settings_setBoolean(pKRBooleanPropertyType.swigValue(), z10);
    }

    public static void setCameraPermission(boolean z10) {
        mppokerJNI.Settings_setCameraPermission(z10);
    }

    public static void setGraphicsQuality(PKRGraphicsQuality pKRGraphicsQuality) {
        mppokerJNI.Settings_setGraphicsQuality(pKRGraphicsQuality.swigValue());
    }

    public static void setInt64(@NonNull PKRInt64PropertyType pKRInt64PropertyType, long j10) {
        mppokerJNI.Settings_setInt64(pKRInt64PropertyType.swigValue(), j10);
    }

    public static void setMicrophonePermission(boolean z10) {
        mppokerJNI.Settings_setMicrophonePermission(z10);
    }

    public static long setMultiCurrencyConvertOptions(boolean z10, boolean z11) {
        return mppokerJNI.Settings_setMultiCurrencyConvertOptions(z10, z11);
    }

    public static void setRunItTwice(@NonNull PKRRunItTwice pKRRunItTwice) {
        mppokerJNI.Settings_setRunItTwice(pKRRunItTwice.swigValue());
    }

    public static void setTimeBankTriggerOption(PKRTimeBankTriggerOption pKRTimeBankTriggerOption) {
        mppokerJNI.Settings_setTimeBankTriggerOption(pKRTimeBankTriggerOption.swigValue());
    }

    protected static long swigRelease(Settings settings) {
        if (settings == null) {
            return 0;
        }
        if (settings.swigCMemOwn) {
            long j10 = settings.swigCPtr;
            settings.swigCMemOwn = false;
            settings.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mppokerJNI.delete_Settings(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static class AutoRebuyCashGames {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected AutoRebuyCashGames(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(AutoRebuyCashGames autoRebuyCashGames) {
            if (autoRebuyCashGames == null) {
                return 0;
            }
            return autoRebuyCashGames.swigCPtr;
        }

        protected static long swigRelease(AutoRebuyCashGames autoRebuyCashGames) {
            if (autoRebuyCashGames == null) {
                return 0;
            }
            if (autoRebuyCashGames.swigCMemOwn) {
                long j10 = autoRebuyCashGames.swigCPtr;
                autoRebuyCashGames.swigCMemOwn = false;
                autoRebuyCashGames.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Settings_AutoRebuyCashGames(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        @NonNull
        public PKRAutoRebuyTo getAutoRebuyFLTo() {
            return PKRAutoRebuyTo.swigToEnum(mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLTo_get(this.swigCPtr, this));
        }

        public long getAutoRebuyFLToValue() {
            return mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLToValue_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRAutoRebuyWhen getAutoRebuyFLWhen() {
            return PKRAutoRebuyWhen.swigToEnum(mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLWhen_get(this.swigCPtr, this));
        }

        public long getAutoRebuyFLWhenValue() {
            return mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLWhenValue_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRAutoRebuyTo getAutoRebuyNLTo() {
            return PKRAutoRebuyTo.swigToEnum(mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLTo_get(this.swigCPtr, this));
        }

        public long getAutoRebuyNLToValue() {
            return mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLToValue_get(this.swigCPtr, this);
        }

        @NonNull
        public PKRAutoRebuyWhen getAutoRebuyNLWhen() {
            return PKRAutoRebuyWhen.swigToEnum(mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLWhen_get(this.swigCPtr, this));
        }

        public long getAutoRebuyNLWhenValue() {
            return mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLWhenValue_get(this.swigCPtr, this);
        }

        public void setAutoRebuyFLTo(@NonNull PKRAutoRebuyTo pKRAutoRebuyTo) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLTo_set(this.swigCPtr, this, pKRAutoRebuyTo.swigValue());
        }

        public void setAutoRebuyFLToValue(long j10) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLToValue_set(this.swigCPtr, this, j10);
        }

        public void setAutoRebuyFLWhen(@NonNull PKRAutoRebuyWhen pKRAutoRebuyWhen) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLWhen_set(this.swigCPtr, this, pKRAutoRebuyWhen.swigValue());
        }

        public void setAutoRebuyFLWhenValue(long j10) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyFLWhenValue_set(this.swigCPtr, this, j10);
        }

        public void setAutoRebuyNLTo(@NonNull PKRAutoRebuyTo pKRAutoRebuyTo) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLTo_set(this.swigCPtr, this, pKRAutoRebuyTo.swigValue());
        }

        public void setAutoRebuyNLToValue(long j10) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLToValue_set(this.swigCPtr, this, j10);
        }

        public void setAutoRebuyNLWhen(@NonNull PKRAutoRebuyWhen pKRAutoRebuyWhen) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLWhen_set(this.swigCPtr, this, pKRAutoRebuyWhen.swigValue());
        }

        public void setAutoRebuyNLWhenValue(long j10) {
            mppokerJNI.Settings_AutoRebuyCashGames_autoRebuyNLWhenValue_set(this.swigCPtr, this, j10);
        }

        public AutoRebuyCashGames() {
            this(mppokerJNI.new_Settings_AutoRebuyCashGames(), true);
        }
    }

    public static class BettingButton {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected BettingButton(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(BettingButton bettingButton) {
            if (bettingButton == null) {
                return 0;
            }
            return bettingButton.swigCPtr;
        }

        protected static long swigRelease(BettingButton bettingButton) {
            if (bettingButton == null) {
                return 0;
            }
            if (bettingButton.swigCMemOwn) {
                long j10 = bettingButton.swigCPtr;
                bettingButton.swigCMemOwn = false;
                bettingButton.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Settings_BettingButton(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public PKRBettingButtonType getType() {
            return PKRBettingButtonType.swigToEnum(mppokerJNI.Settings_BettingButton_type_get(this.swigCPtr, this));
        }

        public float getValue() {
            return mppokerJNI.Settings_BettingButton_value_get(this.swigCPtr, this);
        }

        public void setType(PKRBettingButtonType pKRBettingButtonType) {
            mppokerJNI.Settings_BettingButton_type_set(this.swigCPtr, this, pKRBettingButtonType.swigValue());
        }

        public void setValue(float f10) {
            mppokerJNI.Settings_BettingButton_value_set(this.swigCPtr, this, f10);
        }

        public BettingButton() {
            this(mppokerJNI.new_Settings_BettingButton(), true);
        }
    }

    public static class Listener {
        protected transient boolean swigCMemOwn;
        private transient long swigCPtr;

        protected Listener(long j10, boolean z10) {
            this.swigCMemOwn = z10;
            this.swigCPtr = j10;
        }

        protected static long getCPtr(Listener listener) {
            if (listener == null) {
                return 0;
            }
            return listener.swigCPtr;
        }

        protected static long swigRelease(Listener listener) {
            if (listener == null) {
                return 0;
            }
            if (listener.swigCMemOwn) {
                long j10 = listener.swigCPtr;
                listener.swigCMemOwn = false;
                listener.delete();
                return j10;
            }
            throw new RuntimeException("Cannot release ownership as memory is not owned");
        }

        public synchronized void delete() {
            long j10 = this.swigCPtr;
            if (j10 != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    mppokerJNI.delete_Settings_Listener(j10);
                }
                this.swigCPtr = 0;
            }
        }

        /* access modifiers changed from: protected */
        public void finalize() {
            delete();
        }

        public void onAnimationUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onAnimationUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Settings_Listener_onAnimationUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onAutoRebuyCashGamesUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onAutoRebuyCashGamesUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Settings_Listener_onAutoRebuyCashGamesUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onAutoRebuyInTournUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onAutoRebuyInTournUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Settings_Listener_onAutoRebuyInTournUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onBettingButtonUpdated(PKRBettingButtonPosition pKRBettingButtonPosition) {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onBettingButtonUpdated(this.swigCPtr, this, pKRBettingButtonPosition.swigValue());
            } else {
                mppokerJNI.Settings_Listener_onBettingButtonUpdatedSwigExplicitListener(this.swigCPtr, this, pKRBettingButtonPosition.swigValue());
            }
        }

        public void onBooleanUpdated(@NonNull PKRBooleanPropertyType pKRBooleanPropertyType) {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onBooleanUpdated(this.swigCPtr, this, pKRBooleanPropertyType.swigValue());
            } else {
                mppokerJNI.Settings_Listener_onBooleanUpdatedSwigExplicitListener(this.swigCPtr, this, pKRBooleanPropertyType.swigValue());
            }
        }

        public void onGraphicsQualityUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onGraphicsQualityUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Settings_Listener_onGraphicsQualityUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onInt64Updated(@NonNull PKRInt64PropertyType pKRInt64PropertyType) {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onInt64Updated(this.swigCPtr, this, pKRInt64PropertyType.swigValue());
            } else {
                mppokerJNI.Settings_Listener_onInt64UpdatedSwigExplicitListener(this.swigCPtr, this, pKRInt64PropertyType.swigValue());
            }
        }

        public void onRunItTwiceUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onRunItTwiceUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Settings_Listener_onRunItTwiceUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onSetMultiCurrencyConvertOptions(long j10) {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onSetMultiCurrencyConvertOptions(this.swigCPtr, this, j10);
            } else {
                mppokerJNI.Settings_Listener_onSetMultiCurrencyConvertOptionsSwigExplicitListener(this.swigCPtr, this, j10);
            }
        }

        public void onSetMultiCurrencyConvertOptionsError(@NonNull Error error) {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onSetMultiCurrencyConvertOptionsError(this.swigCPtr, this, Error.getCPtr(error), error);
                return;
            }
            mppokerJNI.Settings_Listener_onSetMultiCurrencyConvertOptionsErrorSwigExplicitListener(this.swigCPtr, this, Error.getCPtr(error), error);
        }

        public void onSettingValueReported(@NonNull String str, @NonNull String str2, @NonNull String str3, long j10) {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onSettingValueReported(this.swigCPtr, this, str, str2, str3, j10);
            } else {
                mppokerJNI.Settings_Listener_onSettingValueReportedSwigExplicitListener(this.swigCPtr, this, str, str2, str3, j10);
            }
        }

        public void onTimeBankTriggerOptionUpdated() {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onTimeBankTriggerOptionUpdated(this.swigCPtr, this);
            } else {
                mppokerJNI.Settings_Listener_onTimeBankTriggerOptionUpdatedSwigExplicitListener(this.swigCPtr, this);
            }
        }

        public void onVisibilityUpdated(PKRFeatureVisibilityType pKRFeatureVisibilityType) {
            if (getClass() == Listener.class) {
                mppokerJNI.Settings_Listener_onVisibilityUpdated(this.swigCPtr, this, pKRFeatureVisibilityType.swigValue());
            } else {
                mppokerJNI.Settings_Listener_onVisibilityUpdatedSwigExplicitListener(this.swigCPtr, this, pKRFeatureVisibilityType.swigValue());
            }
        }

        /* access modifiers changed from: protected */
        public void swigDirectorDisconnect() {
            this.swigCMemOwn = false;
            delete();
        }

        public void swigReleaseOwnership() {
            this.swigCMemOwn = false;
            mppokerJNI.Settings_Listener_change_ownership(this, this.swigCPtr, false);
        }

        public void swigTakeOwnership() {
            this.swigCMemOwn = true;
            mppokerJNI.Settings_Listener_change_ownership(this, this.swigCPtr, true);
        }

        public Listener() {
            this(mppokerJNI.new_Settings_Listener(), true);
            mppokerJNI.Settings_Listener_director_connect(this, this.swigCPtr, true, true);
        }
    }

    public Settings() {
        this(mppokerJNI.new_Settings(), true);
    }
}
