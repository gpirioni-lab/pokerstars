package n;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import fd.e;
import p.c;
import r.f;
import r.q;
import r.x;
import v.b;

public class d {
    public static int a(int i10, @NonNull KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return 20;
        }
        if (i10 == 4) {
            return 23;
        }
        if (i10 == 61) {
            return 22;
        }
        if (i10 == 66) {
            return 21;
        }
        switch (i10) {
            case 19:
                return 25;
            case 20:
                return 26;
            case 21:
                return 24;
            case 22:
                return 22;
            case 23:
                return 21;
            default:
                return 20;
        }
    }

    @RequiresApi
    @NonNull
    public static GradientDrawable b(boolean z10, String str, String str2, String str3, String str4, @NonNull ImageView imageView) {
        float f10;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z10) {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(str));
            gradientDrawable.setColor(k(str2));
            f10 = 6.0f;
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(str3));
            gradientDrawable.setColor(k(str4));
            f10 = 0.0f;
        }
        imageView.setElevation(f10);
        return gradientDrawable;
    }

    public static void e(@NonNull TextView textView, @NonNull String str) {
        for (Drawable drawable : textView.getCompoundDrawables()) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(k(str), PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @RequiresApi
    public static void f(@NonNull f fVar, @NonNull Button button) {
        button.setVisibility(fVar.d());
        button.setText(fVar.a());
        i(false, fVar, button);
    }

    @RequiresApi
    public static void g(boolean z10, @NonNull Button button, @NonNull c cVar, String str, int i10, boolean z11) {
        String str2;
        String str3;
        String str4;
        x xVar = cVar.f13298k;
        f fVar = xVar.f14151y;
        q qVar = xVar.B;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i10);
        gradientDrawable.setCornerRadius(Float.parseFloat(str));
        if (z10) {
            str4 = fVar.f14047k;
            str3 = fVar.f14045i;
            str2 = fVar.f14046j;
            button.setElevation(6.0f);
        } else if (z11) {
            str2 = qVar.f14077f;
            str3 = qVar.f14076e;
            button.setElevation(0.0f);
            str4 = str2;
        } else {
            String str5 = fVar.f14040d;
            String str6 = fVar.f14038b;
            String c10 = fVar.c();
            button.setElevation(0.0f);
            str4 = str5;
            str3 = str6;
            str2 = c10;
        }
        gradientDrawable.setStroke(Integer.parseInt("2"), k(str4));
        gradientDrawable.setColor(k(str3));
        button.setTextColor(k(str2));
        button.setElevation(6.0f);
        button.setBackground(gradientDrawable);
        button.setMinHeight(0);
        button.setMinimumHeight(0);
    }

    @RequiresApi
    public static void h(boolean z10, @NonNull Button button, @NonNull f fVar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(Float.parseFloat("3"));
        if (z10) {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(fVar.f14047k));
            gradientDrawable.setColor(k(fVar.f14045i));
            button.setTextColor(k(fVar.f14046j));
            button.setElevation(6.0f);
        } else {
            gradientDrawable.setStroke(Integer.parseInt("2"), k(fVar.f14040d));
            gradientDrawable.setColor(k(fVar.f14038b));
            button.setTextColor(k(fVar.c()));
            button.setElevation(0.0f);
        }
        button.setBackground(gradientDrawable);
        button.setMinHeight(5);
        button.setMinimumHeight(5);
    }

    @RequiresApi
    public static void i(boolean z10, @NonNull f fVar, @NonNull Button button) {
        button.setElevation(0.0f);
        if (fVar.c() != null) {
            button.setTextColor(k(fVar.c()));
        }
        button.getBackground().setTint(k(fVar.f14038b));
        if (!b.c.o(fVar.f14040d)) {
            h(z10, button, fVar);
        }
    }

    @RequiresApi
    public static void j(boolean z10, @NonNull f fVar, @NonNull ImageView imageView) {
        String str;
        Drawable drawable;
        if (z10) {
            imageView.getDrawable().setTint(k(fVar.f14046j));
            if (!b.c.o(fVar.f14040d)) {
                imageView.setBackground(b(true, fVar.f14047k, fVar.f14045i, fVar.f14040d, fVar.f14038b, imageView));
                return;
            } else {
                drawable = imageView.getBackground();
                str = fVar.f14045i;
            }
        } else {
            imageView.getDrawable().setTint(k(fVar.c()));
            if (!b.c.o(fVar.f14040d)) {
                imageView.setBackground(b(false, fVar.f14047k, fVar.f14045i, fVar.f14040d, fVar.f14038b, imageView));
                return;
            } else {
                drawable = imageView.getBackground();
                str = fVar.f14038b;
            }
        }
        drawable.setTint(k(str));
    }

    public static int k(String str) {
        if (!b.c.o(str)) {
            return Color.parseColor(str);
        }
        return 0;
    }

    public static void l(boolean z10, Button button, f fVar) {
        if (z10) {
            button.setElevation(6.0f);
            if (!b.c.o(fVar.f14045i) && !b.c.o(fVar.f14046j)) {
                button.getBackground().setTint(k(fVar.f14045i));
                button.setTextColor(k(fVar.f14046j));
            }
        } else {
            button.setElevation(0.0f);
            button.getBackground().setTint(k(fVar.f14038b));
            button.setTextColor(k(fVar.c()));
        }
        if (!b.c.o(fVar.f14040d)) {
            h(z10, button, fVar);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0073  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String c(@androidx.annotation.NonNull java.lang.String r13) {
        /*
            r12 = this;
            r0 = 0
            r1 = 3
            r2 = 1
            java.lang.String r3 = r13.substring(r2, r1)     // Catch:{ Exception -> 0x0051 }
            r4 = 5
            java.lang.String r1 = r13.substring(r1, r4)     // Catch:{ Exception -> 0x0051 }
            r5 = 7
            java.lang.String r4 = r13.substring(r4, r5)     // Catch:{ Exception -> 0x0051 }
            r5 = 16
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3, r5)     // Catch:{ Exception -> 0x0051 }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x0051 }
            double r6 = (double) r3     // Catch:{ Exception -> 0x0051 }
            r8 = 4599057925072241033(0x3fd322d0e5604189, double:0.299)
            double r6 = r6 * r8
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1, r5)     // Catch:{ Exception -> 0x0051 }
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x0051 }
            double r8 = (double) r1     // Catch:{ Exception -> 0x0051 }
            r10 = 4603462445507809378(0x3fe2c8b439581062, double:0.587)
            double r8 = r8 * r10
            double r6 = r6 + r8
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4, r5)     // Catch:{ Exception -> 0x0051 }
            int r1 = r1.intValue()     // Catch:{ Exception -> 0x0051 }
            double r3 = (double) r1
            r8 = 4592878986383488713(0x3fbd2f1a9fbe76c9, double:0.114)
            double r3 = r3 * r8
            double r6 = r6 + r3
            r3 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x004f
            goto L_0x006d
        L_0x004f:
            r1 = 0
            goto L_0x006e
        L_0x0051:
            r1 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "error on computing dark colors "
            r3.append(r4)
            java.lang.String r1 = r1.getMessage()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r3 = 6
            java.lang.String r4 = "TV Utils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r4, r1)
        L_0x006d:
            r1 = 1
        L_0x006e:
            if (r1 == 0) goto L_0x0073
            java.lang.String r1 = "bb"
            goto L_0x0075
        L_0x0073:
            java.lang.String r1 = "F1"
        L_0x0075:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = r13.substring(r0, r2)
            r3.append(r0)
            r3.append(r1)
            int r0 = r13.length()
            java.lang.String r13 = r13.substring(r2, r0)
            r3.append(r13)
            java.lang.String r13 = r3.toString()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: n.d.c(java.lang.String):java.lang.String");
    }

    public void d(@Nullable Activity activity, String str, String str2, f fVar) {
        if (activity != null && b.i(activity, "TV Utils")) {
            AlertDialog.Builder builder = new AlertDialog.Builder(activity);
            View inflate = activity.getLayoutInflater().inflate(e.ot_tv_vendor_qrcode, (ViewGroup) null);
            LinearLayout linearLayout = (LinearLayout) inflate.findViewById(fd.d.vendor_qrcode_tv_layout);
            TextView textView = (TextView) inflate.findViewById(fd.d.ot_tv_qr_code_vendor_title);
            ImageView imageView = (ImageView) inflate.findViewById(fd.d.ot_tv_qr_code_vendor);
            textView.setText(str2);
            String str3 = fVar.f14045i;
            String str4 = fVar.f14046j;
            if (!b.c.o(str3)) {
                linearLayout.setBackgroundColor(k(str3));
            }
            if (!b.c.o(str4)) {
                textView.setTextColor(k(str4));
            }
            e.x.s(str, activity, "#00000000", str4, imageView, true);
            builder.setView(inflate);
            AlertDialog create = builder.create();
            create.setCancelable(true);
            create.show();
            int dimensionPixelSize = activity.getResources().getDimensionPixelSize(fd.b.ot_tv_margin_medium);
            int dimensionPixelSize2 = activity.getResources().getDimensionPixelSize(fd.b.ot_tv_qr_vendor_vertical_margin);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(create.getWindow().getAttributes());
            layoutParams.gravity = 49;
            layoutParams.x = dimensionPixelSize;
            layoutParams.y = dimensionPixelSize2;
            create.getWindow().setAttributes(layoutParams);
            create.getWindow().setLayout(activity.getResources().getDimensionPixelSize(fd.b.ot_tv_qr_code_view_width), activity.getResources().getDimensionPixelSize(fd.b.ot_tv_qr_code_view_height));
            Drawable background = create.getWindow().getDecorView().getBackground();
            if (background != null) {
                background.setTint(k(str3));
            }
        }
    }
}
