package com.onetrust.otpublishers.headless.Internal.Log;

import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class OTLogger {

    /* renamed from: a  reason: collision with root package name */
    public static int f21343a = 4;

    /* renamed from: b  reason: collision with root package name */
    public static String f21344b;

    /* renamed from: c  reason: collision with root package name */
    public static File f21345c;

    /* renamed from: d  reason: collision with root package name */
    public static BufferedWriter f21346d;

    /* renamed from: e  reason: collision with root package name */
    public static int f21347e;

    /* renamed from: f  reason: collision with root package name */
    public static int f21348f;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f21349g;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f21350h;

    public static int a(int i10, @NonNull String str, @NonNull String str2) {
        int i11 = f21343a;
        int i12 = -1;
        if (i11 != -1 && i11 <= i10) {
            switch (i10) {
                case 2:
                    i12 = Log.v(str, str2);
                    break;
                case 3:
                    i12 = Log.d(str, str2);
                    break;
                case 4:
                    i12 = Log.i(str, str2);
                    break;
                case 5:
                    i12 = Log.w(str, str2);
                    break;
                case 6:
                    i12 = Log.e(str, str2);
                    break;
                case 7:
                    i12 = Log.wtf(str, str2);
                    break;
            }
        }
        if ((f21350h && f21349g) || (f21349g && i10 > 3)) {
            d(i10, str, str2, (Throwable) null);
        }
        return i12;
    }

    public static int b(@NonNull String str, @NonNull String str2) {
        if (!c.o(str2)) {
            a(4, "OTLogger", "device : " + str + " - " + str2);
        }
        d(4, str, str2, (Throwable) null);
        return Log.v(str, str2);
    }

    public static String c(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        String str4;
        Object[] objArr = new Object[4];
        try {
            str4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
        } catch (Exception e10) {
            Log.e("OTLogger", "Error : " + e10.getMessage());
            str4 = null;
        }
        objArr[0] = str4;
        objArr[1] = str;
        objArr[2] = str2;
        objArr[3] = str3;
        return String.format("%s: /%s %s - %s", objArr);
    }

    public static void d(int i10, @NonNull String str, @Nullable String str2, Throwable th2) {
        if (i10 >= f21347e && f21346d != null) {
            try {
                if (e()) {
                    f21346d = new BufferedWriter(new FileWriter(f21345c, true));
                }
                f21346d.write(c(i10 == 2 ? "V" : i10 == 3 ? "D" : i10 == 4 ? "I" : i10 == 5 ? "W" : i10 == 6 ? "E" : i10 == 7 ? "A" : "", str, str2));
                f21346d.newLine();
                f21346d.flush();
            } catch (IOException e10) {
                Log.e("OTLogger", "Error : " + e10.getMessage());
            }
        }
        if (f21346d == null) {
            Log.e("OTLogger", "You have to call OTLogger.open(...) before starting to log");
        }
    }

    public static boolean e() {
        try {
            if (f21345c.length() > ((long) f21348f)) {
                File file = new File(f21344b + ".old");
                if (file.exists()) {
                    boolean delete = file.delete();
                    Log.v("OTLogger", "file deleted : " + delete);
                }
                boolean renameTo = f21345c.renameTo(file);
                Log.v("OTLogger", "file renamed : " + renameTo);
                File file2 = new File(f21344b);
                f21345c = file2;
                boolean createNewFile = file2.createNewFile();
                Log.v("OTLogger", "file created  : " + createNewFile);
                return true;
            }
        } catch (IOException e10) {
            Log.e("OTLogger", "Error : " + e10.getMessage());
        }
        return false;
    }

    public static int f(@NonNull String str, @NonNull String str2) {
        return a(6, str, str2);
    }

    public static int g(@NonNull String str, @NonNull String str2) {
        return a(4, str, str2);
    }

    @Keep
    public static void open(@NonNull String str, int i10, int i11) {
        f21344b = str;
        f21347e = i10;
        f21348f = i11;
        File file = new File(f21344b);
        f21345c = file;
        if (!file.exists()) {
            try {
                boolean createNewFile = f21345c.createNewFile();
                Log.v("OTLogger", "file deleted in open method : " + createNewFile);
                f21346d = new BufferedWriter(new FileWriter(f21345c, true));
                b("***********************************", "DEVICE LOGS -***********************************");
                b("MODEL", Build.MODEL);
                b("Manufacture", Build.MANUFACTURER);
                b("SDK", Build.VERSION.SDK);
                b("BRAND", Build.BRAND);
                b("Version Code", Build.VERSION.RELEASE);
                b("***********************************", "SDK LOGS -***********************************");
            } catch (IOException e10) {
                Log.e("OTLogger", "Error : " + e10.getMessage());
            }
        }
        e();
        try {
            f21346d = new BufferedWriter(new FileWriter(f21345c, true));
        } catch (IOException e11) {
            Log.e("OTLogger", Log.getStackTraceString(e11));
        }
    }
}
