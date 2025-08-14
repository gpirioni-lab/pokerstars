package v;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.n;
import androidx.core.view.accessibility.l;
import androidx.core.view.n0;
import androidx.fragment.app.s;
import b.c;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.UI.mobiledatautils.OTFragmentUtils$1;
import fd.d;

public class b {

    public class a extends androidx.core.view.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f15625a;

        public a(String str) {
            this.f15625a = str;
        }

        public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
            super.onInitializeAccessibilityNodeInfo(view, lVar);
            lVar.b(new l.a(16, this.f15625a));
        }
    }

    public static void b(@NonNull Context context, @NonNull String str, ViewGroup viewGroup, int i10) {
        if (viewGroup != null) {
            TextView textView = new TextView(context);
            textView.setVisibility(0);
            textView.setHeight(0);
            textView.setWidth(0);
            textView.setText(str);
            viewGroup.addView(textView);
            n0.I0(textView, i10);
        }
    }

    public static void c(@NonNull View view, @Nullable String str) {
        if (!c.o(str)) {
            view.setBackgroundColor(Color.parseColor(str));
        }
    }

    public static void d(@NonNull CompoundButton compoundButton, int i10, int i11) {
        compoundButton.setButtonTintList(new ColorStateList(new int[][]{new int[]{16842912}, new int[0]}, new int[]{i10, i11}));
    }

    public static void e(@NonNull TextView textView, String str) {
        n0.v0(textView, new a(str));
    }

    public static void f(@NonNull s sVar, @NonNull n nVar, @NonNull String str) {
        try {
            nVar.show(sVar.getSupportFragmentManager(), str);
        } catch (IllegalStateException e10) {
            OTLogger.a(3, "OneTrust", "Activity in illegal state to add a Banner fragment " + e10);
            if (sVar == null) {
                OTLogger.a(6, "OneTrust", "showUIOnForeground : Activity is null - " + str);
            } else if (sVar.isDestroyed()) {
                OTLogger.a(6, "OneTrust", "showUIOnForeground : Activity is destroyed - " + str);
            } else {
                sVar.getLifecycle().a(new OTFragmentUtils$1(nVar, sVar, str));
            }
        }
    }

    public static boolean g(int i10, KeyEvent keyEvent) {
        return i10 == 4 && keyEvent.getAction() == 1;
    }

    public static boolean h(@NonNull Context context) {
        if (!((AccessibilityManager) context.getSystemService("accessibility")).isEnabled()) {
            return false;
        }
        OTLogger.a(3, "OneTrust", "isAccessibilityEnabled - true");
        return true;
    }

    public static boolean i(@Nullable Context context, String str) {
        if (context != null) {
            return true;
        }
        OTLogger.a(6, "OneTrust", "Context is null - " + str);
        return false;
    }

    public void a(Context context, BottomSheetDialog bottomSheetDialog) {
        int i10;
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(d.f25321d1);
        if (frameLayout != null) {
            BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (context == null) {
                i10 = 0;
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                i10 = displayMetrics.heightPixels;
            }
            if (layoutParams != null) {
                layoutParams.height = (i10 * 2) / 3;
            }
            frameLayout.setLayoutParams(layoutParams);
            from.setState(3);
            from.setPeekHeight(frameLayout.getMeasuredHeight());
        }
    }
}
