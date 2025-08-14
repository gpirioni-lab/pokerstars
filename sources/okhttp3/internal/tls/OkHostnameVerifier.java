package okhttp3.internal.tls;

import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okio.e0;
import org.jetbrains.annotations.NotNull;

public final class OkHostnameVerifier implements HostnameVerifier {
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    @NotNull
    public static final OkHostnameVerifier INSTANCE = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    private final String asciiToLowercase(String str) {
        return isAscii(str) ? str.toLowerCase(Locale.US) : str;
    }

    private final List<String> getSubjectAltNames(X509Certificate x509Certificate, int i10) {
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return r.j();
            }
            ArrayList arrayList = new ArrayList();
            for (List next : subjectAlternativeNames) {
                if (next != null) {
                    if (next.size() >= 2) {
                        if (Intrinsics.a(next.get(0), Integer.valueOf(i10))) {
                            Object obj = next.get(1);
                            if (obj != null) {
                                arrayList.add((String) obj);
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return r.j();
        }
    }

    private final boolean isAscii(String str) {
        return str.length() == ((int) e0.b(str, 0, 0, 3, (Object) null));
    }

    private final boolean verifyHostname(String str, X509Certificate x509Certificate) {
        String asciiToLowercase = asciiToLowercase(str);
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 2);
        if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
            return false;
        }
        for (String verifyHostname : subjectAltNames) {
            if (INSTANCE.verifyHostname(asciiToLowercase, verifyHostname)) {
                return true;
            }
        }
        return false;
    }

    private final boolean verifyIpAddress(String str, X509Certificate x509Certificate) {
        String canonicalHost = HostnamesKt.toCanonicalHost(str);
        List<String> subjectAltNames = getSubjectAltNames(x509Certificate, 7);
        if ((subjectAltNames instanceof Collection) && subjectAltNames.isEmpty()) {
            return false;
        }
        for (String canonicalHost2 : subjectAltNames) {
            if (Intrinsics.a(canonicalHost, HostnamesKt.toCanonicalHost(canonicalHost2))) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final List<String> allSubjectAltNames(@NotNull X509Certificate x509Certificate) {
        return z.C0(getSubjectAltNames(x509Certificate, 7), getSubjectAltNames(x509Certificate, 2));
    }

    public boolean verify(@NotNull String str, @NotNull SSLSession sSLSession) {
        if (!isAscii(str)) {
            return false;
        }
        try {
            return verify(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    public final boolean verify(@NotNull String str, @NotNull X509Certificate x509Certificate) {
        if (Util.canParseAsIpAddress(str)) {
            return verifyIpAddress(str, x509Certificate);
        }
        return verifyHostname(str, x509Certificate);
    }

    private final boolean verifyHostname(String str, String str2) {
        String str3;
        String str4 = str;
        String str5 = str2;
        if ((str4 == null || str.length() == 0) || r.R(str4, ".", false, 2, (Object) null) || r.A(str4, "..", false, 2, (Object) null)) {
            return false;
        }
        if ((str5 == null || str2.length() == 0) || r.R(str5, ".", false, 2, (Object) null) || r.A(str5, "..", false, 2, (Object) null)) {
            return false;
        }
        if (!r.A(str4, ".", false, 2, (Object) null)) {
            str4 = str4 + '.';
        }
        String str6 = str4;
        if (!r.A(str5, ".", false, 2, (Object) null)) {
            str3 = str5 + '.';
        } else {
            str3 = str5;
        }
        String asciiToLowercase = asciiToLowercase(str3);
        if (!s.W(asciiToLowercase, StyleConstants.SpecialSymbols.WILD_CARD, false, 2, (Object) null)) {
            return Intrinsics.a(str6, asciiToLowercase);
        }
        if (!r.R(asciiToLowercase, "*.", false, 2, (Object) null) || s.k0(asciiToLowercase, '*', 1, false, 4, (Object) null) != -1 || str6.length() < asciiToLowercase.length() || Intrinsics.a("*.", asciiToLowercase)) {
            return false;
        }
        String substring = asciiToLowercase.substring(1);
        if (!r.A(str6, substring, false, 2, (Object) null)) {
            return false;
        }
        int length = str6.length() - substring.length();
        return length <= 0 || s.p0(str6, '.', length + -1, false, 4, (Object) null) == -1;
    }
}
