package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class Translation {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected Translation(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    public static VectorCityDescription cities(@NonNull String str, @NonNull String str2) {
        return new VectorCityDescription(mpsrvJNI.Translation_cities(str, str2), true);
    }

    public static VectorCountryDescription countries() {
        return new VectorCountryDescription(mpsrvJNI.Translation_countries(), true);
    }

    public static String getAMLSuspendedError() {
        return mpsrvJNI.Translation_getAMLSuspendedError();
    }

    public static String getAccumulatedBuyInLimitsTitle() {
        return mpsrvJNI.Translation_getAccumulatedBuyInLimitsTitle();
    }

    public static String getBannedByRegulatorMessage() {
        return mpsrvJNI.Translation_getBannedByRegulatorMessage();
    }

    protected static long getCPtr(Translation translation) {
        if (translation == null) {
            return 0;
        }
        return translation.swigCPtr;
    }

    public static String getDateOfBirthLoginMessage() {
        return mpsrvJNI.Translation_getDateOfBirthLoginMessage();
    }

    public static String getEmailValidationWarning() {
        return mpsrvJNI.Translation_getEmailValidationWarning();
    }

    public static String getGamblingProblemWarningMessage() {
        return mpsrvJNI.Translation_getGamblingProblemWarningMessage();
    }

    public static String getMigrationWarning() {
        return mpsrvJNI.Translation_getMigrationWarning();
    }

    public static String getPeriodicReminderSettingItem() {
        return mpsrvJNI.Translation_getPeriodicReminderSettingItem();
    }

    public static String getPlayingGameWarningMessage() {
        return mpsrvJNI.Translation_getPlayingGameWarningMessage();
    }

    public static String getStrongAuthMessage() {
        return mpsrvJNI.Translation_getStrongAuthMessage();
    }

    public static String parseTags(@NonNull String str) {
        return mpsrvJNI.Translation_parseTags(str);
    }

    public static String rawTranslate(@Nullable String str) {
        return mpsrvJNI.Translation_rawTranslate(str);
    }

    public static VectorRegionDescription regions(@NonNull String str) {
        return new VectorRegionDescription(mpsrvJNI.Translation_regions(str), true);
    }

    protected static long swigRelease(Translation translation) {
        if (translation == null) {
            return 0;
        }
        if (translation.swigCMemOwn) {
            long j10 = translation.swigCPtr;
            translation.swigCMemOwn = false;
            translation.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public static String translate(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6) {
        return mpsrvJNI.Translation_translate__SWIG_0(str, str2, str3, str4, str5, str6);
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_Translation(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    public static String translate(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5) {
        return mpsrvJNI.Translation_translate__SWIG_1(str, str2, str3, str4, str5);
    }

    public static String translate(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4) {
        return mpsrvJNI.Translation_translate__SWIG_2(str, str2, str3, str4);
    }

    public Translation() {
        this(mpsrvJNI.new_Translation(), true);
    }

    public static String translate(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        return mpsrvJNI.Translation_translate__SWIG_3(str, str2, str3);
    }

    public static String translate(@NonNull String str, @NonNull String str2) {
        return mpsrvJNI.Translation_translate__SWIG_4(str, str2);
    }

    public static String translate(@NonNull String str) {
        return mpsrvJNI.Translation_translate__SWIG_5(str);
    }
}
