package bg;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import cg.a;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.scottyab.rootbeer.RootBeerNative;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f29262a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f29263b = true;

    public b(Context context) {
        this.f29262a = context;
    }

    private boolean m(List<String> list) {
        PackageManager packageManager = this.f29262a.getPackageManager();
        boolean z10 = false;
        for (String next : list) {
            try {
                packageManager.getPackageInfo(next, 0);
                a.b(next + " ROOT management app detected!");
                z10 = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z10;
    }

    private String[] o() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec("mount").getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
        } catch (IOException | NoSuchElementException e10) {
            a.a(e10);
            return null;
        }
    }

    private String[] p() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec("getprop").getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter("\\A").next().split("\n");
        } catch (IOException | NoSuchElementException e10) {
            a.a(e10);
            return null;
        }
    }

    public boolean a() {
        return new RootBeerNative().a();
    }

    public boolean b(String str) {
        boolean z10 = false;
        for (String str2 : a.a()) {
            String str3 = str2 + str;
            if (new File(str2, str).exists()) {
                a.f(str3 + " binary detected!");
                z10 = true;
            }
        }
        return z10;
    }

    public boolean c() {
        HashMap hashMap = new HashMap();
        hashMap.put("ro.debuggable", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        hashMap.put("ro.secure", SessionDescription.SUPPORTED_SDP_VERSION);
        String[] p10 = p();
        if (p10 == null) {
            return false;
        }
        boolean z10 = false;
        for (String str : p10) {
            for (String str2 : hashMap.keySet()) {
                if (str.contains(str2)) {
                    String str3 = "[" + ((String) hashMap.get(str2)) + "]";
                    if (str.contains(str3)) {
                        a.f(str2 + " = " + str3 + " detected!");
                        z10 = true;
                    }
                }
            }
        }
        return z10;
    }

    public boolean d() {
        return b("magisk");
    }

    public boolean e() {
        String str;
        String str2;
        String[] strArr;
        String[] o10 = o();
        if (o10 == null) {
            return false;
        }
        int i10 = Build.VERSION.SDK_INT;
        int length = o10.length;
        int i11 = 0;
        boolean z10 = false;
        while (i11 < length) {
            String str3 = o10[i11];
            String[] split = str3.split(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            int i12 = 23;
            if ((i10 > 23 || split.length >= 4) && (i10 <= 23 || split.length >= 6)) {
                if (i10 > 23) {
                    str = split[2];
                    str2 = split[5];
                } else {
                    str = split[1];
                    str2 = split[3];
                }
                String[] strArr2 = a.f29261e;
                int length2 = strArr2.length;
                int i13 = 0;
                while (i13 < length2) {
                    String str4 = strArr2[i13];
                    if (str.equalsIgnoreCase(str4)) {
                        if (Build.VERSION.SDK_INT > i12) {
                            str2 = str2.replace("(", "").replace(")", "");
                        }
                        String[] split2 = str2.split(",");
                        int length3 = split2.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length3) {
                                break;
                            }
                            strArr = o10;
                            if (split2[i14].equalsIgnoreCase("rw")) {
                                a.f(str4 + " path is mounted with rw permissions! " + str3);
                                z10 = true;
                                break;
                            }
                            i14++;
                            o10 = strArr;
                        }
                    }
                    strArr = o10;
                    i13++;
                    o10 = strArr;
                    i12 = 23;
                }
            } else {
                a.b("Error formatting mount line: " + str3);
            }
            i11++;
            o10 = o10;
        }
        return z10;
    }

    public boolean f() {
        if (!a()) {
            a.b("We could not load the native library to test for root");
            return false;
        }
        String[] a10 = a.a();
        int length = a10.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = a10[i10] + "su";
        }
        RootBeerNative rootBeerNative = new RootBeerNative();
        try {
            rootBeerNative.setLogDebugMessages(this.f29263b);
            if (rootBeerNative.checkForRoot(strArr) > 0) {
                return true;
            }
            return false;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public boolean g() {
        boolean z10 = false;
        Process process = null;
        try {
            Process exec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            if (new BufferedReader(new InputStreamReader(exec.getInputStream())).readLine() != null) {
                z10 = true;
            }
            exec.destroy();
            return z10;
        } catch (Throwable unused) {
            if (process != null) {
                process.destroy();
            }
            return false;
        }
    }

    public boolean h() {
        return i((String[]) null);
    }

    public boolean i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(a.f29258b));
        if (strArr != null && strArr.length > 0) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return m(arrayList);
    }

    public boolean j() {
        return k((String[]) null);
    }

    public boolean k(String[] strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(a.f29257a));
        if (strArr != null && strArr.length > 0) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return m(arrayList);
    }

    public boolean l() {
        String str = Build.TAGS;
        if (str == null || !str.contains("test-keys")) {
            return false;
        }
        return true;
    }

    public boolean n() {
        if (j() || h() || b("su") || c() || e() || l() || g() || f() || d()) {
            return true;
        }
        return false;
    }
}
