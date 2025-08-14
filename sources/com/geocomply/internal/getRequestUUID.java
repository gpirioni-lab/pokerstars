package com.geocomply.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import org.w3c.dom.Document;

public final class getRequestUUID {
    private final String CancelReason;
    private final int getCode;
    private final String values;

    public static class values {
        /* access modifiers changed from: private */
        public Object BuildConfig$1db9d19d;
        /* access modifiers changed from: private */
        public Document CancelReason;
        /* access modifiers changed from: private */
        public Context values;

        public final values BuildConfig$28b8a94d(Object obj) {
            this.BuildConfig$1db9d19d = obj;
            return this;
        }

        public final values getCode(@NonNull Context context) {
            this.values = context;
            return this;
        }

        public final values valueOf(Document document) {
            this.CancelReason = document;
            return this;
        }
    }

    public getRequestUUID() {
    }

    public getRequestUUID(String str, String str2, int i10) {
        this.CancelReason = str;
        this.values = str2;
        this.getCode = i10;
    }

    @NonNull
    public static startMyIpService valueOf(@NonNull values values2) {
        ackMyIpSuccess code = ackMyIpSuccess.getCode(values2.values);
        code.getCode(values2.CancelReason);
        code.valueOf$33398682(values2.BuildConfig$1db9d19d);
        return code;
    }

    public final boolean CancelReason(int i10) {
        return this.getCode == i10;
    }

    public final String values() {
        return this.CancelReason;
    }

    public final boolean valueOf(String str) {
        return str != null && str.equals(this.values);
    }
}
