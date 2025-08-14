package s9;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.liveperson.infra.i;
import u7.c;

public class x0 {
    @NonNull
    public static String a(@NonNull Context context) {
        try {
            return c.a(context);
        } catch (NullPointerException e10) {
            c.f17176a.q("VersionUtils", "NPE while trying to fetch our app's version number!", e10);
            return "";
        }
    }

    public static boolean b(String str) {
        String hostVersion = i.instance.getHostVersion();
        if (c(hostVersion, str).intValue() < 0) {
            c cVar = c.f17176a;
            cVar.p("VersionUtils", "isValidSdkVersion: Current SDK version (" + hostVersion + ") is smaller than the one from the server (" + str + "). ");
            return false;
        }
        c.f17176a.a("VersionUtils", "isValidSdkVersion: Version check is OK");
        return true;
    }

    private static Integer c(String str, String str2) throws NullPointerException {
        c cVar = c.f17176a;
        cVar.a("VersionUtils", "versionCompare str1 " + str);
        cVar.a("VersionUtils", "versionCompare str2 " + str2);
        int i10 = 0;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            cVar.p("VersionUtils", "versionCompare: one of the compared version is null or empty");
            return 0;
        }
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        while (i10 < split.length && i10 < split2.length && split[i10].equals(split2[i10])) {
            i10++;
        }
        if (i10 >= split.length || i10 >= split2.length) {
            return Integer.valueOf(Integer.signum(split.length - split2.length));
        }
        return Integer.valueOf(Integer.signum(Integer.valueOf(split[i10]).compareTo(Integer.valueOf(split2[i10]))));
    }
}
