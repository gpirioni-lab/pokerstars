package com.geocomply.internal;

public enum DisabledBluetoothException {
    NO_ERROR(0, "No error"),
    COULD_NOT_CREATE_NONCE(802, "Could not create nonce"),
    SSL_ERROR(803, "SSL error"),
    COULD_NOT_CREATE_PVS_REQUEST(804, "Could not create PVS request"),
    NO_NETWORK_CONNECTION(805, "No Internet or network connection error"),
    HTTP_ERROR(806, "PVS service error with HTTP status is not 200"),
    PVS_HOST_IS_UNREACHABLE(807, "PVS host is unreachable"),
    PVS_SERVICE_IS_TIMEOUT(810, "PVS service is timed out"),
    COULD_NOT_REQUEST_INTEGRITY_TOKEN(811, "Could not request integrity token"),
    REQUEST_INTEGRITY_TOKEN_ON_FAILURE(813, "Request integrity token on failure"),
    PVS_RESPONSE_ERROR(812, "PVS response error"),
    UNKNOWN_ERROR(820, "Unknown error");
    
    private String get;
    private final int keySet;

    private DisabledBluetoothException(int i10, String str) {
        this.keySet = i10;
        this.get = str;
    }

    public final String CancelReason() {
        return this.get;
    }

    public final int getCode() {
        return this.keySet;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{\"code\":");
        sb2.append(this.keySet);
        sb2.append(",\"message\":\"");
        sb2.append(this.get);
        sb2.append("\"}");
        return sb2.toString();
    }

    public static DisabledBluetoothException getCode(int i10) {
        DisabledBluetoothException disabledBluetoothException = UNKNOWN_ERROR;
        for (DisabledBluetoothException disabledBluetoothException2 : values()) {
            if (disabledBluetoothException2.keySet == i10) {
                return disabledBluetoothException2;
            }
        }
        return disabledBluetoothException;
    }
}
