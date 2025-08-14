package com.onetrust.otpublishers.headless.Public.OTUIDisplayReason;

import androidx.annotation.NonNull;

public class OTUIDisplayReason {

    /* renamed from: a  reason: collision with root package name */
    public final String f21413a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21414b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21415c;

    public OTUIDisplayReason(int i10, @NonNull String str) {
        this.f21414b = i10;
        this.f21415c = str;
        this.f21413a = i10 + " - " + str;
    }

    @NonNull
    public static String getResponseMessage(int i10) {
        switch (i10) {
            case 101:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_GEO_RULE_ENABLED;
            case 102:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_RE_CONSENT;
            case 103:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_RE_CONSENT_EXPIRED;
            case 104:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_TC_STRING_EXPIRED;
            case 105:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_CONSENT_EXPIRED;
            case 106:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_SERVICE_SPECIFIC_OFF;
            case 107:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_SYNC_FAILED;
            case 108:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_BACKWARD_COMPATIBILITY;
            case 109:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_MOVED_REGION;
            case 110:
                return OTUIDisplayReasonMessage.BANNER_SHOWN_SHOW_BANNER_CALLED;
            case 111:
                return "Displaying OT Banner because new category or purpose addition is detected.";
            default:
                switch (i10) {
                    case 201:
                        return OTUIDisplayReasonMessage.PC_SHOWN_GEO_RULE_ENABLED;
                    case 202:
                        return OTUIDisplayReasonMessage.PC_SHOWN_RE_CONSENT;
                    case 203:
                        return OTUIDisplayReasonMessage.PC_SHOWN_RE_CONSENT_EXPIRED;
                    case 204:
                        return OTUIDisplayReasonMessage.PC_SHOWN_TC_STRING_EXPIRED;
                    case 205:
                        return OTUIDisplayReasonMessage.PC_SHOWN_CONSENT_EXPIRED;
                    case 206:
                        return OTUIDisplayReasonMessage.PC_SHOWN_SERVICE_SPECIFIC_OFF;
                    case 207:
                        return OTUIDisplayReasonMessage.PC_SHOWN_SYNC_FAILED;
                    case 208:
                        return OTUIDisplayReasonMessage.PC_SHOWN_BACKWARD_COMPATIBILITY;
                    case 209:
                        return OTUIDisplayReasonMessage.PC_SHOWN_MOVED_REGION;
                    case 210:
                        return OTUIDisplayReasonMessage.PC_SHOWN_SHOW_PC_CALLED;
                    case 211:
                        return "Displaying OT Banner because new category or purpose addition is detected.";
                    default:
                        return "Banner / PC shown, not defined reason code.";
                }
        }
    }

    public int getResponseCode() {
        return this.f21414b;
    }

    @NonNull
    public String getResponseMessage() {
        return this.f21415c;
    }

    @NonNull
    public String logReason() {
        return this.f21413a;
    }

    @NonNull
    public String toString() {
        return "OTUIDisplayReason{logMessage='" + this.f21413a + '\'' + ", responseCode=" + this.f21414b + ", responseMessage='" + this.f21415c + '\'' + '}';
    }
}
