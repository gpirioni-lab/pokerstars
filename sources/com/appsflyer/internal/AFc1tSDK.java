package com.appsflyer.internal;

import android.util.Base64;
import com.google.android.exoplayer2.PlaybackException;
import java.net.HttpURLConnection;
import java.security.MessageDigest;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.b;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

public interface AFc1tSDK {
    void valueOf(@NotNull byte[] bArr, Map<String, String> map, int i10);

    public static final class AFa1wSDK {
        public final String AFInAppEventParameterName;
        public final Boolean AFInAppEventType;
        public Boolean AFKeystoreWrapper;

        public AFa1wSDK() {
        }

        public AFa1wSDK(String str, Boolean bool) {
            this.AFInAppEventParameterName = str;
            this.AFInAppEventType = bool;
        }

        @NotNull
        public static JSONArray AFInAppEventParameterName(List<AFb1bSDK> list) {
            ArrayList arrayList = new ArrayList(s.u(list, 10));
            for (AFb1bSDK AFKeystoreWrapper2 : list) {
                arrayList.add(AFKeystoreWrapper2.AFKeystoreWrapper());
            }
            return new JSONArray(arrayList);
        }

        public static double AFInAppEventType(String str) throws ParseException {
            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException unused) {
                Number parse = NumberFormat.getInstance(Locale.getDefault()).parse(str);
                if (parse != null) {
                    return parse.doubleValue();
                }
                throw new ParseException("Failed parse String into number", 0);
            }
        }

        @NotNull
        public static String AFKeystoreWrapper(String str) {
            return Base64.encodeToString(str.getBytes(b.f43366b), 2);
        }

        public static boolean valueOf(HttpURLConnection httpURLConnection) {
            return httpURLConnection.getResponseCode() / 100 == 2;
        }

        public static int values(String str) {
            int i10;
            int i11;
            String a10;
            Integer q10;
            String a11;
            Integer q11;
            String a12;
            Integer q12;
            MatchResult f10 = new Regex("(\\d+).?(\\d+)?.?(\\d+)?(-rc\\d+)?(_.*)?").f(str);
            if (f10 == null) {
                return -1;
            }
            MatchGroup matchGroup = f10.c().get(1);
            int i12 = 0;
            if (matchGroup == null || (a12 = matchGroup.a()) == null || (q12 = q.q(a12)) == null) {
                i10 = 0;
            } else {
                i10 = q12.intValue();
            }
            int i13 = i10 * PlaybackException.CUSTOM_ERROR_CODE_BASE;
            MatchGroup matchGroup2 = f10.c().get(2);
            if (matchGroup2 == null || (a11 = matchGroup2.a()) == null || (q11 = q.q(a11)) == null) {
                i11 = 0;
            } else {
                i11 = q11.intValue();
            }
            int i14 = i13 + (i11 * 1000);
            MatchGroup matchGroup3 = f10.c().get(3);
            if (!(matchGroup3 == null || (a10 = matchGroup3.a()) == null || (q10 = q.q(a10)) == null)) {
                i12 = q10.intValue();
            }
            return i14 + i12;
        }

        @NotNull
        public static String AFInAppEventParameterName(String str) {
            String str2 = "";
            for (byte valueOf : MessageDigest.getInstance("SHA-256").digest(str.getBytes(b.f43366b))) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(valueOf)}, 1)));
                str2 = sb2.toString();
            }
            return str2;
        }
    }
}
