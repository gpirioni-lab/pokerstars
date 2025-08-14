package com.google.android.gms.internal.gtm;

final class zzabp implements zzxm {
    zzabp() {
    }

    public final /* synthetic */ zzxl zza(int i10) {
        zzabq zzabq = zzabq.LOGSID_NONE;
        if (i10 == 100) {
            return zzabq.LOGSID_OTHER_IDENTIFYING_USER_INFO;
        }
        switch (i10) {
            case 0:
                return zzabq.LOGSID_NONE;
            case 1:
                return zzabq.LOGSID_IP_ADDRESS;
            case 2:
                return zzabq.LOGSID_IP_ADDRESS_INTERNAL;
            case 3:
                return zzabq.LOGSID_USER_AGENT;
            case 4:
                return zzabq.LOGSID_SENSITIVE_TIMESTAMP;
            case 5:
                return zzabq.LOGSID_SENSITIVE_LOCATION;
            case 6:
                return zzabq.LOGSID_COARSE_LOCATION;
            case 7:
                return zzabq.LOGSID_OTHER_VERSION_ID;
            case 8:
                return zzabq.LOGSID_REFERER;
            case 9:
                return zzabq.LOGSID_OTHER_LOCATION;
            case 10:
                return zzabq.LOGSID_OTHER_PSEUDONYMOUS_ID;
            case 11:
                return zzabq.LOGSID_PREF;
            case 12:
                return zzabq.LOGSID_ZWIEBACK;
            case 13:
                return zzabq.LOGSID_BISCOTTI;
            case 14:
                return zzabq.LOGSID_CUSTOM_SESSION_ID;
            case 15:
                return zzabq.LOGSID_APPROXIMATE_LOCATION;
            case 16:
                return zzabq.LOGSID_THIRD_PARTY_PARAMETERS;
            default:
                switch (i10) {
                    case 20:
                        return zzabq.LOGSID_OTHER_PERSONAL_ID;
                    case 21:
                        return zzabq.LOGSID_GAIA_ID;
                    case 22:
                        return zzabq.LOGSID_EMAIL;
                    case 23:
                        return zzabq.LOGSID_USERNAME;
                    case 24:
                        return zzabq.LOGSID_PHONE_NUMBER;
                    default:
                        switch (i10) {
                            case 30:
                                return zzabq.LOGSID_OTHER_AUTHENTICATED_ID;
                            case 31:
                                return zzabq.LOGSID_OTHER_UNAUTHENTICATED_ID;
                            case 32:
                                return zzabq.LOGSID_PARTNER_OR_CUSTOMER_ID;
                            case 33:
                                return zzabq.LOGSID_DASHER_ID;
                            case 34:
                                return zzabq.LOGSID_FOCUS_GROUP_ID;
                            case 35:
                                return zzabq.LOGSID_PUBLISHER_ID;
                            default:
                                switch (i10) {
                                    case 50:
                                        return zzabq.LOGSID_OTHER_MOBILE_DEVICE_ID;
                                    case 51:
                                        return zzabq.LOGSID_GSERVICES_ANDROID_ID;
                                    case 52:
                                        return zzabq.LOGSID_HARDWARE_ID;
                                    case 53:
                                        return zzabq.LOGSID_MSISDN_ID;
                                    case 54:
                                        return zzabq.LOGSID_BUILD_SERIAL_ID;
                                    case 55:
                                        return zzabq.LOGSID_UDID_ID;
                                    case 56:
                                        return zzabq.LOGSID_ANDROID_LOGGING_ID;
                                    case 57:
                                        return zzabq.LOGSID_SECURE_SETTINGS_ANDROID_ID;
                                    default:
                                        switch (i10) {
                                            case 200:
                                                return zzabq.LOGSID_USER_INPUT;
                                            case 201:
                                                return zzabq.LOGSID_DEMOGRAPHIC_INFO;
                                            case 202:
                                                return zzabq.LOGSID_GENERIC_KEY;
                                            case 203:
                                                return zzabq.LOGSID_GENERIC_VALUE;
                                            case 204:
                                                return zzabq.LOGSID_COOKIE;
                                            case 205:
                                                return zzabq.LOGSID_URL;
                                            case 206:
                                                return zzabq.LOGSID_HTTPHEADER;
                                            case 207:
                                                return zzabq.LOGSID_GAIA_ID_PUBLIC;
                                            default:
                                                return null;
                                        }
                                }
                        }
                }
        }
    }
}
