package com.geocomply.internal;

import com.geocomply.workmanager.datatypes.DataCloneable;

public final class isGeolocationInProgress implements DataCloneable {
    private String getCode;
    private String valueOf;

    public static class getCode {
        /* access modifiers changed from: private */
        public String CancelReason = "";
        /* access modifiers changed from: private */
        public String getCode = "";

        public final isGeolocationInProgress CancelReason() {
            return new isGeolocationInProgress(this, (byte) 0);
        }

        public final getCode BuildConfig(String str) {
            this.getCode = str;
            return this;
        }

        public final getCode valueOf(String str) {
            this.CancelReason = str;
            return this;
        }
    }

    /* synthetic */ isGeolocationInProgress(getCode getcode, byte b10) {
        this(getcode);
    }

    public final String CancelReason() {
        return this.valueOf;
    }

    public final Object clone() {
        return new isGeolocationInProgress(new getCode().BuildConfig(this.getCode).valueOf(this.valueOf), (byte) 0);
    }

    public final String valueOf() {
        return this.getCode;
    }

    private isGeolocationInProgress(getCode getcode) {
        this.getCode = "";
        this.valueOf = "";
        this.getCode = getcode.getCode;
        this.valueOf = getcode.CancelReason;
    }
}
