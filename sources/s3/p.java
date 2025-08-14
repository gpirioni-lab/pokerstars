package s3;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class p {

    /* renamed from: a  reason: collision with root package name */
    private static final String f14758a = androidx.work.p.i("PackageManagerHelper");

    public static void a(@NonNull Context context, @NonNull Class<?> cls, boolean z10) {
        int i10;
        String str;
        String str2 = "enabled";
        try {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, cls.getName());
            if (z10) {
                i10 = 1;
            } else {
                i10 = 2;
            }
            packageManager.setComponentEnabledSetting(componentName, i10, 1);
            androidx.work.p e10 = androidx.work.p.e();
            String str3 = f14758a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
            if (z10) {
                str = str2;
            } else {
                str = "disabled";
            }
            sb2.append(str);
            e10.a(str3, sb2.toString());
        } catch (Exception e11) {
            androidx.work.p e12 = androidx.work.p.e();
            String str4 = f14758a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            if (!z10) {
                str2 = "disabled";
            }
            sb3.append(str2);
            e12.b(str4, sb3.toString(), e11);
        }
    }
}
