package we;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.VisibleForTesting;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.h;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.l1;
import com.pokerstars.mpbba.api.FragmentDelegate;
import com.pokerstars.mpsrv.Logger;
import kotlin.jvm.internal.Intrinsics;
import ld.f0;
import ld.i1;
import ld.j1;
import ld.n1;
import org.jetbrains.annotations.NotNull;
import tf.q;

public final class g0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final g0 f28667a = new g0();

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28668a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation[] r0 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.PORTRAIT     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.LANDSCAPE     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.pokerstars.mpbba.api.FragmentDelegate$ScreenOrientation r1 = com.pokerstars.mpbba.api.FragmentDelegate.ScreenOrientation.SENSOR     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                f28668a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: we.g0.a.<clinit>():void");
        }
    }

    private g0() {
    }

    private final boolean B() {
        if (!d() && l1.h()) {
            q.a aVar = q.f39874p0;
            if (Intrinsics.a(aVar.c().n(), aVar.f())) {
                return true;
            }
        }
        return false;
    }

    public static final boolean D() {
        return !F();
    }

    public static final boolean E() {
        return Intrinsics.a(v(), "small");
    }

    public static final boolean F() {
        return f0.y0().getResources().getBoolean(i1.is_tablet);
    }

    public static final int G(int i10) {
        return (int) (((float) i10) / f28667a.g());
    }

    public static final void I(@NotNull View view, @NotNull Window window) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            WindowInsetsController a10 = window.getInsetsController();
            if (a10 != null) {
                a10.setSystemBarsAppearance(0, 16);
            }
        } else if (i10 >= 26) {
            view.setSystemUiVisibility(view.getSystemUiVisibility() & -17);
        }
    }

    public static final void J(@NotNull View view, @NotNull Window window) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            WindowInsetsController a10 = window.getInsetsController();
            if (a10 != null) {
                a10.setSystemBarsAppearance(0, 8);
            }
        } else if (i10 >= 23) {
            view.setSystemUiVisibility(view.getSystemUiVisibility() & -8193);
        }
    }

    public static final void K(@NotNull View view, @NotNull Window window) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            WindowInsetsController a10 = window.getInsetsController();
            if (a10 != null) {
                a10.setSystemBarsAppearance(16, 16);
            }
        } else if (i10 >= 26) {
            view.setSystemUiVisibility(view.getSystemUiVisibility() & 16);
        }
    }

    public static final void L(@NotNull View view, @NotNull Window window) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            WindowInsetsController a10 = window.getInsetsController();
            if (a10 != null) {
                a10.setSystemBarsAppearance(8, 8);
            }
            WindowInsetsController a11 = window.getInsetsController();
            if (a11 != null) {
                a11.setSystemBarsAppearance(16, 16);
            }
        } else if (i10 >= 23) {
            view.setSystemUiVisibility(view.getSystemUiVisibility() | 8192);
        }
    }

    public static final void M(@NotNull Activity activity, @NotNull View view, int i10, boolean z10) {
        int color;
        if ((z10 || Build.VERSION.SDK_INT >= 26) && activity.getWindow().getNavigationBarColor() != (color = androidx.core.content.a.getColor(activity, i10))) {
            activity.getWindow().setNavigationBarColor(color);
            if (z10) {
                I(view, activity.getWindow());
            } else {
                K(view, activity.getWindow());
            }
        }
    }

    public static final int O(@NotNull Context context, float f10) {
        return (int) TypedValue.applyDimension(2, f10, context.getResources().getDisplayMetrics());
    }

    public static final void P(@NotNull View view, @NotNull View view2, int i10, int i11, int i12, boolean z10) {
        if ((view.getLayoutParams() instanceof ConstraintLayout.b) && (view2.getLayoutParams() instanceof ConstraintLayout.b)) {
            ConstraintLayout.b bVar = (ConstraintLayout.b) view2.getLayoutParams();
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) view.getLayoutParams();
            if (z10) {
                bVar2.f3681t = -1;
                bVar.f3681t = i10;
                bVar.f3683u = i12;
                bVar2.f3679s = i11;
                bVar2.f3685v = i10;
                if (view2 instanceof TextView) {
                    ((TextView) view2).setGravity(8388629);
                }
            } else {
                bVar2.f3681t = i10;
                bVar.f3681t = -1;
                bVar.f3679s = i12;
                if (view2 instanceof TextView) {
                    ((TextView) view2).setGravity(8388627);
                }
            }
            view.setLayoutParams(bVar2);
            view2.setLayoutParams(bVar);
        } else if (!(view.getLayoutParams() instanceof LinearLayout.LayoutParams) || !(view2.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
            h.w("Layout Params are not instance of Constraint or Linear Layout", "DisplayUtils.switchViews()", f28667a.toString());
        } else {
            LinearLayout linearLayout = (LinearLayout) view.getParent();
            linearLayout.removeView(view);
            linearLayout.removeView(view2);
            if (z10) {
                linearLayout.addView(view2);
                linearLayout.addView(view);
            } else {
                linearLayout.addView(view);
                linearLayout.addView(view2);
            }
            linearLayout.invalidate();
        }
    }

    @NotNull
    public static final RectF a(View view) {
        int i10;
        int i11;
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationInWindow(iArr);
        }
        if (view != null) {
            i10 = view.getMeasuredWidth();
        } else {
            i10 = 0;
        }
        if (view != null) {
            i11 = view.getMeasuredHeight();
        } else {
            i11 = 0;
        }
        int i12 = iArr[0];
        int i13 = iArr[1];
        return new RectF((float) i12, (float) i13, (float) (i12 + i10), (float) (i13 + i11));
    }

    @NotNull
    public static final RectF b(View view) {
        int i10;
        int i11;
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
        }
        if (view != null) {
            i10 = view.getMeasuredWidth();
        } else {
            i10 = 0;
        }
        if (view != null) {
            i11 = view.getMeasuredHeight();
        } else {
            i11 = 0;
        }
        int i12 = iArr[0];
        int i13 = iArr[1];
        return new RectF((float) i12, (float) i13, (float) (i12 + i10), (float) (i13 + i11));
    }

    public static final boolean d() {
        int i10 = f0.y0().getResources().getConfiguration().uiMode & 48;
        return (i10 == 0 || i10 == 16 || i10 != 32) ? false : true;
    }

    public static final int e(@NotNull Context context, float f10) {
        return (int) TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public static final int f() {
        return f28667a.c(s());
    }

    public static final int j(@NotNull Resources resources) {
        if (D()) {
            return 1;
        }
        return resources.getInteger(n1.grid_layout_columns);
    }

    public static final int k() {
        String str;
        Configuration configuration = Resources.getSystem().getConfiguration();
        boolean z10 = true;
        if (configuration == null || configuration.orientation != 1) {
            z10 = false;
        }
        if (z10) {
            str = "navigation_bar_height";
        } else {
            str = "navigation_bar_height_landscape";
        }
        int identifier = Resources.getSystem().getIdentifier(str, "dimen", "android");
        if (identifier > 0) {
            return Resources.getSystem().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final FragmentDelegate.ScreenOrientation l() {
        return FragmentDelegate.ScreenOrientation.PORTRAIT;
    }

    @NotNull
    public static final Point n() {
        Point point = new Point();
        ((WindowManager) f0.y0().getSystemService("window")).getDefaultDisplay().getRealSize(point);
        return point;
    }

    @NotNull
    public static final Point o() {
        Point n10 = n();
        float g10 = f28667a.g();
        return new Point((int) (((float) n10.x) / g10), (int) (((float) n10.y) / g10));
    }

    @NotNull
    public static final String p() {
        g0 g0Var = f28667a;
        return g0Var.q(g0Var.r(), F());
    }

    private final int r() {
        return f0.y0().getResources().getConfiguration().screenHeightDp;
    }

    @NotNull
    public static final FragmentDelegate.ScreenOrientation s() {
        if (D()) {
            return f28667a.l();
        }
        return f28667a.y();
    }

    @NotNull
    public static final Point t(@NotNull Context context) {
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
        return point;
    }

    @NotNull
    public static final String v() {
        g0 g0Var = f28667a;
        return g0Var.u(g0Var.x(), F());
    }

    @NotNull
    public static final Point w(@NotNull Context context) {
        Point t10 = t(context);
        float g10 = f28667a.g();
        return new Point((int) (((float) t10.x) / g10), (int) (((float) t10.y) / g10));
    }

    private final int x() {
        return f0.y0().getResources().getConfiguration().smallestScreenWidthDp;
    }

    private final FragmentDelegate.ScreenOrientation y() {
        if (!k1.RESPONSIVE_TABLET_ORIENTATION.on() || !k1.NEW_LAYOUT.off()) {
            return FragmentDelegate.ScreenOrientation.LANDSCAPE;
        }
        return FragmentDelegate.ScreenOrientation.SENSOR;
    }

    public static final boolean z() {
        return 1 == f0.y0().getResources().getConfiguration().orientation;
    }

    public final boolean A() {
        return Intrinsics.a(v(), "large");
    }

    public final boolean C() {
        return Intrinsics.a(v(), "medium");
    }

    public final int H(@NotNull Context context) {
        return context.getResources().getDisplayMetrics().densityDpi;
    }

    public final void N(@NotNull Activity activity, @NotNull View view) {
        Window window = activity.getWindow();
        if (window == null) {
            return;
        }
        if (!f28667a.B()) {
            int d10 = h.d(activity.getResources(), j1.colorPrimaryDark, (Resources.Theme) null);
            if (window.getStatusBarColor() != d10) {
                window.setStatusBarColor(d10);
                J(view, window);
            }
        } else if (window.getStatusBarColor() != -1) {
            window.setStatusBarColor(-1);
            L(view, window);
        }
    }

    public final int c(@NotNull FragmentDelegate.ScreenOrientation screenOrientation) {
        int i10 = a.f28668a[screenOrientation.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 6;
        }
        if (!(i10 == 3 || i10 == 4)) {
            d1.f(new IllegalArgumentException("Unexpected FragmentDelegate.ScreenOrientation value: " + screenOrientation));
        }
        return 4;
    }

    public final float g() {
        return f0.y0().getResources().getDisplayMetrics().density;
    }

    public final Drawable h(@NotNull String str) {
        Resources resources = f0.y0().getResources();
        int identifier = resources.getIdentifier(str, "drawable", f0.y0().getPackageName());
        if (identifier != 0) {
            return h.f(resources, identifier, (Resources.Theme) null);
        }
        Logger.log(true, "DisplayUtils: Cannot find drawable with name: " + str);
        return null;
    }

    public final int i(@NotNull Resources resources) {
        return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
    }

    @NotNull
    public final Rect m(@NotNull Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getApplicationContext().getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
        return new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    @NotNull
    @VisibleForTesting
    public final String q(int i10, boolean z10) {
        if (z10) {
            if (i10 < 720) {
                if (i10 > 600) {
                    return "medium";
                }
                return "small";
            }
        } else if (i10 < 680) {
            if (i10 > 580) {
                return "medium";
            }
            return "small";
        }
        return "large";
    }

    @NotNull
    @VisibleForTesting
    public final String u(int i10, boolean z10) {
        if (z10) {
            if (i10 < 720) {
                if (i10 > 600) {
                    return "medium";
                }
                return "small";
            }
        } else if (i10 < 360) {
            if (i10 > 320) {
                return "medium";
            }
            return "small";
        }
        return "large";
    }
}
