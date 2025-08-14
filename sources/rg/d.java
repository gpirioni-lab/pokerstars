package rg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.sumsub.sentry.e;
import com.urbanairship.json.matchers.VersionMatcher;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import qg.i;
import tg.b;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private static final String f39668a = "d";

    public static void a(@Nullable String str, @Nullable Object obj, @NonNull Map<String, Object> map) {
        if (str != null && obj != null && !str.isEmpty()) {
            map.put(str, obj);
        }
    }

    @NonNull
    public static String b(@NonNull String str) {
        return Base64.encodeToString(str.getBytes(), 2);
    }

    @Nullable
    public static Map<String, String> c(@NonNull byte[] bArr) {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            HashMap hashMap = (HashMap) objectInputStream.readObject();
            objectInputStream.close();
            byteArrayInputStream.close();
            return hashMap;
        } catch (IOException | ClassNotFoundException | NullPointerException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Nullable
    public static b d(@NonNull Context context) {
        String str;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String str2 = packageInfo.versionName;
            if (Build.VERSION.SDK_INT >= 28) {
                str = String.valueOf(packageInfo.getLongVersionCode());
            } else {
                str = String.valueOf(packageInfo.versionCode);
            }
            if (str2 == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            a(VersionMatcher.ALTERNATE_VERSION_KEY, str2, hashMap);
            a("build", str, hashMap);
            return new b("iglu:com.snowplowanalytics.mobile/application/jsonschema/1-0-0", (Object) hashMap);
        } catch (PackageManager.NameNotFoundException e10) {
            i.b(f39668a, "Failed to find application context: %s", e10.getMessage());
            return null;
        }
    }

    public static String e(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(e.f32806d, new Locale("en"));
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(new Date(j10));
    }

    @Nullable
    public static b f(@NonNull Context context) {
        Location g10 = g(context);
        if (g10 == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        a("latitude", Double.valueOf(g10.getLatitude()), hashMap);
        a("longitude", Double.valueOf(g10.getLongitude()), hashMap);
        a("altitude", Double.valueOf(g10.getAltitude()), hashMap);
        a("latitudeLongitudeAccuracy", Float.valueOf(g10.getAccuracy()), hashMap);
        a("speed", Float.valueOf(g10.getSpeed()), hashMap);
        a("bearing", Float.valueOf(g10.getBearing()), hashMap);
        a("timestamp", Long.valueOf(System.currentTimeMillis()), hashMap);
        if (m(hashMap, "latitude", "longitude")) {
            return new b("iglu:com.snowplowanalytics.snowplow/geolocation_context/jsonschema/1-1-0", (Object) hashMap);
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    @Nullable
    public static Location g(@NonNull Context context) {
        String str = "gps";
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        try {
            if (!locationManager.isProviderEnabled(str)) {
                if (locationManager.isProviderEnabled("network")) {
                    str = "network";
                } else {
                    List<String> providers = locationManager.getProviders(true);
                    if (providers.size() > 0) {
                        str = providers.get(0);
                    } else {
                        str = null;
                    }
                }
            }
            if (str == null || str.equals("")) {
                return null;
            }
            return locationManager.getLastKnownLocation(str);
        } catch (SecurityException e10) {
            i.b(f39668a, "Exception occurred when retrieving location: %s", e10.toString());
            return null;
        }
    }

    @NonNull
    public static String h() {
        return Long.toString(System.currentTimeMillis());
    }

    public static long i(@NonNull String str) {
        long j10;
        long j11 = 0;
        int i10 = 0;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt <= 127) {
                j10 = 1;
            } else if (charAt <= 2047) {
                j10 = 2;
            } else if (charAt >= 55296 && charAt <= 57343) {
                j11 += 4;
                i10++;
                i10++;
            } else if (charAt < 65535) {
                j10 = 3;
            } else {
                j11 += 4;
                i10++;
            }
            j11 += j10;
            i10++;
        }
        return j11;
    }

    @NonNull
    public static String j() {
        return UUID.randomUUID().toString();
    }

    public static boolean k(@NonNull Context context) {
        boolean z10;
        String str = f39668a;
        i.j(str, "Checking tracker internet connectivity.", new Object[0]);
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                z10 = false;
            } else {
                z10 = true;
            }
            i.a(str, "Tracker connection online: %s", Boolean.valueOf(z10));
            return z10;
        } catch (SecurityException e10) {
            i.b(f39668a, "Security exception checking connection: %s", e10.toString());
            return true;
        }
    }

    @NonNull
    public static String l(@NonNull List<Long> list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10) != null) {
                sb2.append(list.get(i10));
                if (i10 < list.size() - 1) {
                    sb2.append(",");
                }
            }
        }
        if (sb2.toString().endsWith(",")) {
            sb2 = new StringBuilder(sb2.substring(0, sb2.length() - 1));
        }
        return sb2.toString();
    }

    public static boolean m(@NonNull Map<String, Object> map, @NonNull String... strArr) {
        for (String containsKey : strArr) {
            if (!map.containsKey(containsKey)) {
                return false;
            }
        }
        return true;
    }

    @Nullable
    public static byte[] n(@NonNull Map<String, String> map) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(map);
            objectOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @NonNull
    public static String o(@NonNull Throwable th2) {
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }
}
