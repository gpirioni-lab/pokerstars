package okhttp3.internal.http;

import com.google.firebase.perf.FirebasePerformance;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.sf.scuba.smartcards.ISO7816;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.e;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class HttpHeaders {
    @NotNull
    private static final h QUOTED_STRING_DELIMITERS;
    @NotNull
    private static final h TOKEN_DELIMITERS;

    static {
        h.a aVar = h.f44232d;
        QUOTED_STRING_DELIMITERS = aVar.d("\"\\");
        TOKEN_DELIMITERS = aVar.d("\t ,=");
    }

    public static final boolean hasBody(@NotNull Response response) {
        return promisesBody(response);
    }

    @NotNull
    public static final List<Challenge> parseChallenges(@NotNull Headers headers, @NotNull String str) {
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (r.B(str, headers.name(i10), true)) {
                try {
                    readChallengeHeader(new e().O(headers.value(i10)), arrayList);
                } catch (EOFException e10) {
                    Platform.Companion.get().log("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean promisesBody(@NotNull Response response) {
        if (Intrinsics.a(response.request().method(), FirebasePerformance.HttpMethod.HEAD)) {
            return false;
        }
        int code = response.code();
        if (((code >= 100 && code < 200) || code == 204 || code == 304) && Util.headersContentLength(response) == -1 && !r.B("chunked", Response.header$default(response, com.google.common.net.HttpHeaders.TRANSFER_ENCODING, (String) null, 2, (Object) null), true)) {
            return false;
        }
        return true;
    }

    private static final void readChallengeHeader(e eVar, List<Challenge> list) throws EOFException {
        String readToken;
        int skipAll;
        String str;
        while (true) {
            String str2 = null;
            while (true) {
                if (str2 == null) {
                    skipCommasAndWhitespace(eVar);
                    str2 = readToken(eVar);
                    if (str2 == null) {
                        return;
                    }
                }
                boolean skipCommasAndWhitespace = skipCommasAndWhitespace(eVar);
                readToken = readToken(eVar);
                if (readToken != null) {
                    skipAll = Util.skipAll(eVar, (byte) 61);
                    boolean skipCommasAndWhitespace2 = skipCommasAndWhitespace(eVar);
                    if (skipCommasAndWhitespace || (!skipCommasAndWhitespace2 && !eVar.u0())) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        int skipAll2 = skipAll + Util.skipAll(eVar, (byte) 61);
                        while (true) {
                            if (readToken == null) {
                                readToken = readToken(eVar);
                                if (skipCommasAndWhitespace(eVar)) {
                                    continue;
                                    break;
                                }
                                skipAll2 = Util.skipAll(eVar, (byte) 61);
                            }
                            if (skipAll2 == 0) {
                                continue;
                                break;
                            } else if (skipAll2 <= 1 && !skipCommasAndWhitespace(eVar)) {
                                if (startsWith(eVar, ISO7816.INS_MSE)) {
                                    str = readQuotedString(eVar);
                                } else {
                                    str = readToken(eVar);
                                }
                                if (str == null || ((String) linkedHashMap.put(readToken, str)) != null) {
                                    return;
                                }
                                if (skipCommasAndWhitespace(eVar) || eVar.u0()) {
                                    readToken = null;
                                } else {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        list.add(new Challenge(str2, (Map<String, String>) linkedHashMap));
                        str2 = readToken;
                    }
                } else if (eVar.u0()) {
                    list.add(new Challenge(str2, (Map<String, String>) n0.i()));
                    return;
                } else {
                    return;
                }
            }
            list.add(new Challenge(str2, (Map<String, String>) Collections.singletonMap((Object) null, readToken + r.H("=", skipAll))));
        }
    }

    private static final String readQuotedString(e eVar) throws EOFException {
        boolean z10;
        if (eVar.readByte() == 34) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            e eVar2 = new e();
            while (true) {
                long B = eVar.B(QUOTED_STRING_DELIMITERS);
                if (B == -1) {
                    return null;
                }
                if (eVar.E(B) == 34) {
                    eVar2.write(eVar, B);
                    eVar.readByte();
                    return eVar2.h0();
                } else if (eVar.size() == B + 1) {
                    return null;
                } else {
                    eVar2.write(eVar, B);
                    eVar.readByte();
                    eVar2.write(eVar, 1);
                }
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    private static final String readToken(e eVar) {
        long B = eVar.B(TOKEN_DELIMITERS);
        if (B == -1) {
            B = eVar.size();
        }
        if (B != 0) {
            return eVar.q0(B);
        }
        return null;
    }

    public static final void receiveHeaders(@NotNull CookieJar cookieJar, @NotNull HttpUrl httpUrl, @NotNull Headers headers) {
        if (cookieJar != CookieJar.NO_COOKIES) {
            List<Cookie> parseAll = Cookie.Companion.parseAll(httpUrl, headers);
            if (!parseAll.isEmpty()) {
                cookieJar.saveFromResponse(httpUrl, parseAll);
            }
        }
    }

    private static final boolean skipCommasAndWhitespace(e eVar) {
        boolean z10;
        boolean z11 = false;
        while (!eVar.u0()) {
            byte E = eVar.E(0);
            if (E != 44) {
                if (E == 32 || E == 9) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    break;
                }
                eVar.readByte();
            } else {
                eVar.readByte();
                z11 = true;
            }
        }
        return z11;
    }

    private static final boolean startsWith(e eVar, byte b10) {
        return !eVar.u0() && eVar.E(0) == b10;
    }
}
