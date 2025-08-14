package org.cocos2dx.lib;

import android.util.Log;
import com.google.common.net.HttpHeaders;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.urbanairship.json.matchers.VersionMatcher;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;

public class Cocos2dxHttpURLConnection {
    private static final String POST_METHOD = "POST";
    private static final String PUT_METHOD = "PUT";

    static void addRequestHeader(HttpURLConnection httpURLConnection, String str, String str2) {
        httpURLConnection.setRequestProperty(str, str2);
    }

    public static String combinCookies(List<String> list, String str) {
        StringBuilder sb2 = new StringBuilder();
        String str2 = "FALSE";
        String str3 = null;
        String str4 = null;
        String str5 = "/";
        String str6 = null;
        String str7 = str;
        for (String split : list) {
            int i10 = 0;
            for (String str8 : split.split(";")) {
                int indexOf = str8.indexOf("=");
                if (-1 != indexOf) {
                    String[] strArr = new String[2];
                    strArr[i10] = str8.substring(i10, indexOf);
                    strArr[1] = str8.substring(indexOf + 1);
                    if ("expires".equalsIgnoreCase(strArr[i10].trim())) {
                        str4 = str2Seconds(strArr[1].trim());
                    } else if (mpsrvConstants.PYRInfoParamPath.equalsIgnoreCase(strArr[0].trim())) {
                        str5 = strArr[1];
                    } else if ("secure".equalsIgnoreCase(strArr[0].trim())) {
                        str2 = strArr[1];
                    } else if ("domain".equalsIgnoreCase(strArr[0].trim())) {
                        str7 = strArr[1];
                    } else {
                        i10 = 0;
                        if (!VersionMatcher.ALTERNATE_VERSION_KEY.equalsIgnoreCase(strArr[0].trim()) && !"max-age".equalsIgnoreCase(strArr[0].trim())) {
                            str6 = strArr[0];
                            str3 = strArr[1];
                        }
                    }
                    i10 = 0;
                }
            }
            if (str7 == null) {
                str7 = "none";
            }
            sb2.append(str7);
            sb2.append(9);
            sb2.append("FALSE");
            sb2.append(9);
            sb2.append(str5);
            sb2.append(9);
            sb2.append(str2);
            sb2.append(9);
            sb2.append(str4);
            sb2.append("\t");
            sb2.append(str6);
            sb2.append("\t");
            sb2.append(str3);
            sb2.append(10);
        }
        return sb2.toString();
    }

    static int connect(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.connect();
            return 0;
        } catch (IOException e10) {
            Log.e("cocos2d-x debug info", "come in connect");
            Log.e("cocos2d-x debug info", e10.toString());
            return 1;
        }
    }

    static HttpURLConnection createHttpURLConnection(String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT_ENCODING, "identity");
            httpURLConnection.setDoInput(true);
            return httpURLConnection;
        } catch (Exception e10) {
            Log.e("URLConnection exception", e10.toString());
            return null;
        }
    }

    static void disconnect(HttpURLConnection httpURLConnection) {
        httpURLConnection.disconnect();
    }

    static int getResponseCode(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e10) {
            Log.e("URLConnection exception", e10.toString());
            return 0;
        }
    }

    static byte[] getResponseContent(HttpURLConnection httpURLConnection) {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            String contentEncoding = httpURLConnection.getContentEncoding();
            if (contentEncoding != null) {
                if (contentEncoding.equalsIgnoreCase("gzip")) {
                    inputStream = new GZIPInputStream(httpURLConnection.getInputStream());
                } else if (contentEncoding.equalsIgnoreCase("deflate")) {
                    inputStream = new InflaterInputStream(httpURLConnection.getInputStream());
                }
            }
        } catch (IOException unused) {
            inputStream = httpURLConnection.getErrorStream();
        } catch (Exception e10) {
            Log.e("URLConnection exception", e10.toString());
            return null;
        }
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = inputStream.read(bArr, 0, 1024);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
            }
        } catch (Exception e11) {
            Log.e("URLConnection exception", e11.toString());
            return null;
        }
    }

    static String getResponseHeaderByIdx(HttpURLConnection httpURLConnection, int i10) {
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields == null) {
            return null;
        }
        int i11 = 0;
        for (Map.Entry next : headerFields.entrySet()) {
            if (i11 == i10) {
                String str = (String) next.getKey();
                if (str == null) {
                    return listToString((List) next.getValue(), ",") + "\n";
                }
                return str + ":" + listToString((List) next.getValue(), ",") + "\n";
            }
            i11++;
        }
        return null;
    }

    static String getResponseHeaderByKey(HttpURLConnection httpURLConnection, String str) {
        Map<String, List<String>> headerFields;
        if (str == null || (headerFields = httpURLConnection.getHeaderFields()) == null) {
            return null;
        }
        for (Map.Entry next : headerFields.entrySet()) {
            if (str.equalsIgnoreCase((String) next.getKey())) {
                if ("set-cookie".equalsIgnoreCase(str)) {
                    return combinCookies((List) next.getValue(), httpURLConnection.getURL().getHost());
                }
                return listToString((List) next.getValue(), ",");
            }
        }
        return null;
    }

    static int getResponseHeaderByKeyInt(HttpURLConnection httpURLConnection, String str) {
        String headerField = httpURLConnection.getHeaderField(str);
        if (headerField == null) {
            return 0;
        }
        return Integer.parseInt(headerField);
    }

    static String getResponseHeaders(HttpURLConnection httpURLConnection) {
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        if (headerFields == null) {
            return null;
        }
        String str = "";
        for (Map.Entry next : headerFields.entrySet()) {
            String str2 = (String) next.getKey();
            if (str2 == null) {
                str = str + listToString((List) next.getValue(), ",") + "\n";
            } else {
                str = str + str2 + ":" + listToString((List) next.getValue(), ",") + "\n";
            }
        }
        return str;
    }

    static String getResponseMessage(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseMessage();
        } catch (IOException e10) {
            String obj = e10.toString();
            Log.e("URLConnection exception", obj);
            return obj;
        }
    }

    public static String listToString(List<String> list, String str) {
        if (list == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        for (String next : list) {
            if (z10) {
                sb2.append(str);
            }
            if (next == null) {
                next = "";
            }
            sb2.append(next);
            z10 = true;
        }
        return sb2.toString();
    }

    static void sendRequest(HttpURLConnection httpURLConnection, byte[] bArr) {
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            if (bArr != null) {
                outputStream.write(bArr);
                outputStream.flush();
            }
            outputStream.close();
        } catch (IOException e10) {
            Log.e("URLConnection exception", e10.toString());
        }
    }

    static void setReadAndConnectTimeout(HttpURLConnection httpURLConnection, int i10, int i11) {
        httpURLConnection.setReadTimeout(i10);
        httpURLConnection.setConnectTimeout(i11);
    }

    static void setRequestMethod(HttpURLConnection httpURLConnection, String str) {
        try {
            httpURLConnection.setRequestMethod(str);
            if (str.equalsIgnoreCase("POST") || str.equalsIgnoreCase("PUT")) {
                httpURLConnection.setDoOutput(true);
            }
        } catch (ProtocolException e10) {
            Log.e("URLConnection exception", e10.toString());
        }
    }

    static void setVerifySSL(HttpURLConnection httpURLConnection, String str) {
        BufferedInputStream bufferedInputStream;
        if (httpURLConnection instanceof HttpsURLConnection) {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
            try {
                if (str.startsWith("/")) {
                    bufferedInputStream = new BufferedInputStream(new FileInputStream(str));
                } else {
                    bufferedInputStream = new BufferedInputStream(Cocos2dxHelper.getActivity().getAssets().open(str.substring(7)));
                }
                Certificate generateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(bufferedInputStream);
                PrintStream printStream = System.out;
                printStream.println("ca=" + ((X509Certificate) generateCertificate).getSubjectDN());
                bufferedInputStream.close();
                KeyStore instance = KeyStore.getInstance(KeyStore.getDefaultType());
                instance.load((InputStream) null, (char[]) null);
                instance.setCertificateEntry(OTCCPAGeolocationConstants.CA, generateCertificate);
                TrustManagerFactory instance2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                instance2.init(instance);
                SSLContext instance3 = SSLContext.getInstance("TLS");
                instance3.init((KeyManager[]) null, instance2.getTrustManagers(), (SecureRandom) null);
                httpsURLConnection.setSSLSocketFactory(instance3.getSocketFactory());
            } catch (Exception e10) {
                Log.e("URLConnection exception", e10.toString());
            }
        }
    }

    private static String str2Seconds(String str) {
        long j10;
        Calendar instance = Calendar.getInstance();
        try {
            instance.setTime(new SimpleDateFormat("EEE, dd-MMM-yy hh:mm:ss zzz", Locale.US).parse(str));
            j10 = instance.getTimeInMillis() / 1000;
        } catch (ParseException e10) {
            Log.e("URLConnection exception", e10.toString());
            j10 = 0;
        }
        return Long.toString(j10);
    }
}
