package com.geocomply.client;

final class put {
    private Error BuildConfig;
    private String CancelReason;
    private fromCode valueOf;

    public put(Error error, String str, fromCode fromcode) {
        this.BuildConfig = error;
        this.CancelReason = str;
        this.valueOf = fromcode;
    }

    public final String BuildConfig() {
        return this.CancelReason;
    }

    public final fromCode CancelReason() {
        return this.valueOf;
    }

    public final Error getCode() {
        return this.BuildConfig;
    }
}
