package com.geocomply.client;

import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewConfiguration;
import com.geocomply.core.ErrorMessages;
import com.google.logging.type.LogSeverity;

public enum Error {
    NONE(0, ""),
    UNEXPECTED(LogSeverity.CRITICAL_VALUE, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(LogSeverity.CRITICAL_VALUE)[0]),
    NETWORK_CONNECTION(602, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(602)[0]),
    SERVER_COMMUNICATION(603, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(603)[0]),
    CLIENT_SUSPENDED(604, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(604)[0]),
    DISABLED_SOLUTION(605, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(605)[0]),
    INVALID_LICENSE_FORMAT(606, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(606)[0]),
    CLIENT_LICENSE_UNAUTHORIZED(607, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(607)[0]),
    LICENSE_EXPIRED(608, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(608)[0]),
    INVALID_CUSTOM_FIELDS(609, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(609)[0]),
    REQUEST_CANCELLED_BY_APP(610, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(610)[0]),
    REQUEST_CANCELED(611, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(611)[0]),
    GEOLOCATION_IN_PROGRESS(614, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(614)[0]),
    PERMISSIONS_NOT_GRANTED(615, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(615)[0]),
    GOOGLE_PLAY_SERVICE_NOT_FOUND(616, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(616)[0]),
    DEVICE_CALLBACK_NOT_FOUND(617, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(617)[0]),
    PLAY_INTEGRITY_API_NOT_FOUND(618, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(618)[0]),
    IS_UPDATING_LOCATION(630, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(630)[0]),
    DISABLED_INDOOR_GEOLOCATION(631, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(631)[0]),
    DISABLED_BLUETOOTH(632, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(632)[0]),
    UNSUPPORTED_BLUETOOTH(633, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(633)[0]),
    INVALID_USER_INPUT(635, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(635)[0]),
    PRECISE_LOCATION_PERMISSION_NOT_GRANTED(637, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(637)[0]),
    BLUETOOTH_PERMISSIONS_NOT_GRANTED(638, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(638)[0]),
    REASON_CODE_MISSING(639, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(639)[0]),
    INVALID_HMAC(640, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(640)[0]),
    CARBON_STATUS_SERVICE_UNAVAILABLE(643, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(643)[0]),
    CARBON_INCONSISTENT_STATUS(644, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(644)[0]),
    CARBON_INVALID_APIKEY(645, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(645)[0]),
    CARBON_INVALID_URL(646, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(646)[0]),
    XML_OMITTED(650, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(650)[0]),
    INVALID_PACKAGE(651, ErrorMessages.DEFAULT_ERROR_MESSAGES.get(651)[0]);
    
    private String BuildConfig;
    private boolean CancelReason;
    private final int values;

    private Error(int i10, String str) {
        this.values = i10;
        this.BuildConfig = str;
        this.CancelReason = false;
    }

    public static Error fromCode(int i10) {
        for (Error error : values()) {
            if (error.getCode() == i10) {
                return error;
            }
        }
        return NONE;
    }

    public final int getCode() {
        return this.values;
    }

    public final String getMessage() {
        return this.BuildConfig;
    }

    public final boolean isNeedRetry() {
        return this.CancelReason;
    }

    public final Error setData(SparseArray<String[]> sparseArray) {
        int indexOfKey;
        String[] valueAt;
        boolean z10;
        if (sparseArray != null && (indexOfKey = sparseArray.indexOfKey(this.values)) >= 0 && (valueAt = sparseArray.valueAt(indexOfKey)) != null && valueAt.length > 1) {
            try {
                String trim = valueAt[0].trim();
                String trim2 = valueAt[1].trim();
                if (!TextUtils.isEmpty(trim)) {
                    if (!TextUtils.isEmpty(trim2)) {
                        if (Integer.parseInt(trim2) > 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.CancelReason = z10;
                        this.BuildConfig = trim;
                    }
                }
                return this;
            } catch (Exception e10) {
                StringBuilder sb2 = new StringBuilder("Can not parse system error code ");
                sb2.append(this.values);
                sb2.append(". Details: ");
                sb2.append(e10.getMessage());
                ((Class) getCode.CancelReason(42 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 10024 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (12278 - (ViewConfiguration.getScrollDefaultDelay() >> 16)))).getMethod("CancelReason", new Class[]{String.class}).invoke((Object) null, new Object[]{sb2.toString()});
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{\"code\":");
        sb2.append(this.values);
        sb2.append(",\"needRetry\":");
        sb2.append(this.CancelReason);
        sb2.append(",\"message\":\"");
        sb2.append(this.BuildConfig);
        sb2.append("\"}");
        return sb2.toString();
    }
}
