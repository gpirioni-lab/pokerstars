package s9;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.core.content.FileProvider;
import com.liveperson.infra.i;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b0\u0010\u0012J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u001e\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0007R\u001a\u0010\u0013\u001a\u00020\u000e8FX\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0017\u001a\u00020\n8FX\u0004¢\u0006\f\u0012\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\u001e\u001a\u00020\u0019*\u00020\u00188FX\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001e\u0010\"\u001a\u00020\n*\u00020\u00188FX\u0004¢\u0006\f\u0012\u0004\b!\u0010\u001d\u001a\u0004\b\u001f\u0010 R\u001e\u0010%\u001a\u00020\n*\u00020\u00188FX\u0004¢\u0006\f\u0012\u0004\b$\u0010\u001d\u001a\u0004\b#\u0010 R\u001e\u0010*\u001a\u00020\u000e*\u00020\u00028FX\u0004¢\u0006\f\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\u001a\u0010/\u001a\u00020+8FX\u0004¢\u0006\f\u0012\u0004\b.\u0010\u0012\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Ls9/c;", "", "Landroid/content/Context;", "context", "Ljava/io/File;", "folder", "Landroid/net/Uri;", "h", "Landroid/app/Activity;", "activity", "", "resId", "Landroid/content/res/TypedArray;", "i", "", "e", "()Ljava/lang/String;", "getManufacturer$annotations", "()V", "manufacturer", "g", "()I", "getSdkVersion$annotations", "sdkVersion", "Landroid/view/WindowManager;", "Landroid/util/DisplayMetrics;", "b", "(Landroid/view/WindowManager;)Landroid/util/DisplayMetrics;", "getDisplayMetrics$annotations", "(Landroid/view/WindowManager;)V", "displayMetrics", "c", "(Landroid/view/WindowManager;)I", "getDisplayMetricsHeight$annotations", "displayMetricsHeight", "d", "getDisplayMetricsWidth$annotations", "displayMetricsWidth", "a", "(Landroid/content/Context;)Ljava/lang/String;", "getAppVersion$annotations", "(Landroid/content/Context;)V", "appVersion", "Landroid/content/res/Resources;", "f", "()Landroid/content/res/Resources;", "getResources$annotations", "resources", "<init>", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final c f27858a = new c();

    private c() {
    }

    @NotNull
    public static final String a(@NotNull Context context) {
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
    }

    @NotNull
    public static final DisplayMetrics b(@NotNull WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return displayMetrics;
    }

    public static final int c(@NotNull WindowManager windowManager) {
        return b(windowManager).heightPixels;
    }

    public static final int d(@NotNull WindowManager windowManager) {
        return b(windowManager).widthPixels;
    }

    @NotNull
    public static final String e() {
        return Build.MANUFACTURER;
    }

    @NotNull
    public static final Resources f() {
        return i.instance.getApplicationContext().getResources();
    }

    public static final int g() {
        return Build.VERSION.SDK_INT;
    }

    @NotNull
    public static final Uri h(@NotNull Context context, @NotNull File file) {
        File file2 = new File(file, "image" + System.currentTimeMillis() + ".jpg");
        file2.createNewFile();
        return FileProvider.getUriForFile(context, i.getFileProviderAuthorityPrefix() + context.getPackageName(), file2);
    }

    public static final TypedArray i(Activity activity, int i10) {
        Resources.Theme theme;
        if (activity == null || (theme = activity.getTheme()) == null) {
            return null;
        }
        return theme.obtainStyledAttributes(new int[]{i10});
    }
}
