package com.pokerstars.mpsrv;

import androidx.annotation.NonNull;

public class SignUpInfo {
    protected transient boolean swigCMemOwn;
    private transient long swigCPtr;

    protected SignUpInfo(long j10, boolean z10) {
        this.swigCMemOwn = z10;
        this.swigCPtr = j10;
    }

    protected static long getCPtr(SignUpInfo signUpInfo) {
        if (signUpInfo == null) {
            return 0;
        }
        return signUpInfo.swigCPtr;
    }

    protected static long swigRelease(SignUpInfo signUpInfo) {
        if (signUpInfo == null) {
            return 0;
        }
        if (signUpInfo.swigCMemOwn) {
            long j10 = signUpInfo.swigCPtr;
            signUpInfo.swigCMemOwn = false;
            signUpInfo.delete();
            return j10;
        }
        throw new RuntimeException("Cannot release ownership as memory is not owned");
    }

    public synchronized void delete() {
        long j10 = this.swigCPtr;
        if (j10 != 0) {
            if (this.swigCMemOwn) {
                this.swigCMemOwn = false;
                mpsrvJNI.delete_SignUpInfo(j10);
            }
            this.swigCPtr = 0;
        }
    }

    /* access modifiers changed from: protected */
    public void finalize() {
        delete();
    }

    @NonNull
    public String getCountryCode() {
        return mpsrvJNI.SignUpInfo_countryCode_get(this.swigCPtr, this);
    }

    public long getDateOfBirthDay() {
        return mpsrvJNI.SignUpInfo_dateOfBirthDay_get(this.swigCPtr, this);
    }

    public long getDateOfBirthMonth() {
        return mpsrvJNI.SignUpInfo_dateOfBirthMonth_get(this.swigCPtr, this);
    }

    public long getDateOfBirthYear() {
        return mpsrvJNI.SignUpInfo_dateOfBirthYear_get(this.swigCPtr, this);
    }

    @NonNull
    public String getEmail() {
        return mpsrvJNI.SignUpInfo_email_get(this.swigCPtr, this);
    }

    @NonNull
    public String getNationalDocument() {
        return mpsrvJNI.SignUpInfo_nationalDocument_get(this.swigCPtr, this);
    }

    public long getNationalDocumentType() {
        return mpsrvJNI.SignUpInfo_nationalDocumentType_get(this.swigCPtr, this);
    }

    @NonNull
    public String getPassword() {
        return mpsrvJNI.SignUpInfo_password_get(this.swigCPtr, this);
    }

    @NonNull
    public String getPromoCode() {
        return mpsrvJNI.SignUpInfo_promoCode_get(this.swigCPtr, this);
    }

    @NonNull
    public String getStateCode() {
        return mpsrvJNI.SignUpInfo_stateCode_get(this.swigCPtr, this);
    }

    public boolean getSubcribeToOffers() {
        return mpsrvJNI.SignUpInfo_subcribeToOffers_get(this.swigCPtr, this);
    }

    @NonNull
    public String getUserId() {
        return mpsrvJNI.SignUpInfo_userId_get(this.swigCPtr, this);
    }

    public void setCountryCode(@NonNull String str) {
        mpsrvJNI.SignUpInfo_countryCode_set(this.swigCPtr, this, str);
    }

    public void setDateOfBirthDay(long j10) {
        mpsrvJNI.SignUpInfo_dateOfBirthDay_set(this.swigCPtr, this, j10);
    }

    public void setDateOfBirthMonth(long j10) {
        mpsrvJNI.SignUpInfo_dateOfBirthMonth_set(this.swigCPtr, this, j10);
    }

    public void setDateOfBirthYear(long j10) {
        mpsrvJNI.SignUpInfo_dateOfBirthYear_set(this.swigCPtr, this, j10);
    }

    public void setEmail(@NonNull String str) {
        mpsrvJNI.SignUpInfo_email_set(this.swigCPtr, this, str);
    }

    public void setNationalDocument(@NonNull String str) {
        mpsrvJNI.SignUpInfo_nationalDocument_set(this.swigCPtr, this, str);
    }

    public void setNationalDocumentType(long j10) {
        mpsrvJNI.SignUpInfo_nationalDocumentType_set(this.swigCPtr, this, j10);
    }

    public void setPassword(@NonNull String str) {
        mpsrvJNI.SignUpInfo_password_set(this.swigCPtr, this, str);
    }

    public void setPromoCode(@NonNull String str) {
        mpsrvJNI.SignUpInfo_promoCode_set(this.swigCPtr, this, str);
    }

    public void setStateCode(@NonNull String str) {
        mpsrvJNI.SignUpInfo_stateCode_set(this.swigCPtr, this, str);
    }

    public void setSubcribeToOffers(boolean z10) {
        mpsrvJNI.SignUpInfo_subcribeToOffers_set(this.swigCPtr, this, z10);
    }

    public void setUserId(@NonNull String str) {
        mpsrvJNI.SignUpInfo_userId_set(this.swigCPtr, this, str);
    }

    public SignUpInfo() {
        this(mpsrvJNI.new_SignUpInfo(), true);
    }
}
