package com.geocomply.client;

public enum fromCode {
    NONE(0, "", ""),
    NO_INTERNET(1, "NO_INTERNET", "No internet connection when start geolocating"),
    CONNECTION_TIMEOUT(2, "CONNECTION_TIMEOUT", "No internet connection when submit data to engine"),
    INVALID_URL(3, "INVALID_URL", "Invalid url"),
    INVALID_CERT(4, "INVALID_CERT", "Invalid certificate"),
    CANNOT_UPDATE_CONFIG(5, "CANNOT_UPDATE_CONFIG", "Can not update the configuration changes"),
    SERVER_NOT_RESPONDING(6, "SERVER_NOT_RESPONDING", "Server is not responding or timeout"),
    INVALID_USER_ID(7, "INVALID_USER_ID", "Input user ID is invalid"),
    INVALID_PHONE(8, "INVALID_PHONE", "Input user phone number is invalid"),
    INVALID_REASON(9, "INVALID_REASON", "Input geolocation reason is invalid"),
    INVALID_CUSTOM_FIELDS(10, "INVALID_CUSTOM_FIELDS", "Input custom fields is invalid"),
    CANNOT_ESTABLISH_CONNECTION(11, "CANNOT_ESTABLISH_CONNECTION", "Can not establish connection to server"),
    LOCATION_DATA_EXPIRED(12, "LOCATION_DATA_EXPIRED", "Location data expired"),
    DEVICE_DATA_COLLECTION_ALERT(13, "DEVICE_DATA_COLLECTION_ALERT", "Device data collection alert"),
    FALLBACK_LICENSE_SERVICE_ERROR(14, "FALLBACK_LICENSE_SERVICE_ERROR", "License service error"),
    FALLBACK_RS_GENERATION_ERROR(15, "FALLBACK_RS_GENERATION_ERROR", "Random string generation error"),
    FALLBACK_AES_KEY_GENERATION_ERROR(16, "FALLBACK_AES_KEY_GENERATION_ERROR", "AES key generation error"),
    FALLBACK_UNSUPPORTED_FLOW_VERSION(17, "FALLBACK_UNSUPPORTED_FLOW_VERSION", "Unsupported flow version"),
    FALLBACK_CANNOT_CREATE_AES_ENCRYPTED_REQUEST(18, "FALLBACK_CANNOT_CREATE_AES_ENCRYPTED_REQUEST", "Cannot create AES encrypted request"),
    FALLBACK_CANNOT_CREATE_ENGINE_JSON_REQUEST(19, "FALLBACK_CANNOT_CREATE_ENGINE_JSON_REQUEST", "Cannot create engine JSON request"),
    FALLBACK_RESPONSE_DECRYPTION_ERROR(20, "FALLBACK_RESPONSE_DECRYPTION_ERROR", "Cannot decrypt engine response"),
    FALLBACK_ACCESS_SERVICE_TIMEOUT(21, "FALLBACK_ACCESS_SERVICE_TIMEOUT", "Access engine service timeout"),
    FALLBACK_ENGINE_HTTP_ERROR(22, "FALLBACK_ENGINE_HTTP_ERROR", "Engine service HTTP error"),
    FALLBACK_REQUEST_DECRYPTION_ERROR(23, "FALLBACK_REQUEST_DECRYPTION_ERROR", "Engine service decrypts request fail"),
    SERVICE_SIDE_EFFECT(24, "SERVICE_SIDE_EFFECT", "Side effect of service absent"),
    APP_CANCEL_REQUEST(25, "NO_REASON", "No reason"),
    UNKNOWN_HOST(26, "UNKNOWN_HOST", "The IP address of the host could not be determined"),
    CONNECTION_REFUSED(27, "CONNECTION_REFUSED", "The connection to host was refused remotely"),
    FALLBACK_CARBON(28, "FALLBACK_CARBON", "Fallback to Carbon flow"),
    TRANSACTION_LASTS_TOO_LONG(29, "TRANSACTION_LASTS_TOO_LONG", "Transaction lasts too long"),
    NO_INTERNET_FOR_ENGINE(30, "NO_INTERNET_FOR_ENGINE", "No internet connection when submitting to engine"),
    SERVER_RESPONSE_ALERT(99, "SERVER_RESPONSE_ALERT", "Logs collected due to engine response"),
    SERVICE_HTTP_ERROR(100, "SERVICE_HTTP_ERROR", "Service HTTP error");
    
    private final int getReasonCode;
    private String setLogEventListener;
    private String setReasonCode;

    private fromCode(int i10, String str, String str2) {
        this.getReasonCode = i10;
        this.setReasonCode = str;
        this.setLogEventListener = str2;
    }

    public final String BuildConfig() {
        return this.setLogEventListener;
    }

    public final String CancelReason() {
        return this.setReasonCode;
    }

    public final int getCode() {
        return this.getReasonCode;
    }

    public static fromCode getCode(int i10) {
        fromCode fromcode = NONE;
        fromCode[] values = values();
        int length = values.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                break;
            }
            fromCode fromcode2 = values[i11];
            if (i10 == fromcode2.getReasonCode) {
                fromcode = fromcode2;
                break;
            }
            i11++;
        }
        fromCode fromcode3 = SERVICE_HTTP_ERROR;
        return i10 >= fromcode3.getReasonCode ? fromcode3 : fromcode;
    }

    public final void BuildConfig(String str) {
        this.setReasonCode = str;
    }

    public final void values(String str) {
        this.setLogEventListener = str;
    }
}
