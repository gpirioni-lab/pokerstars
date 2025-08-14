package j;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.s;
import b.a;
import b.c;
import com.google.android.material.snackbar.Snackbar;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import fd.d;
import fd.e;
import n.k;
import org.json.JSONObject;
import p.b;
import r.f;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public boolean f11730a;

    public static void d(View view, @Nullable Drawable drawable, String str, boolean z10) {
        if (drawable != null && !c.o(str)) {
            drawable.setTint(Color.parseColor(str));
        }
        view.setVisibility(z10 ? 0 : 8);
    }

    public static void e(@NonNull Button button, JSONObject jSONObject, int i10, String str, String str2) {
        String str3;
        boolean z10;
        JSONObject a10 = a.a(jSONObject, "button");
        if (!a.d(a10) && a10.optBoolean("show")) {
            button.setVisibility(0);
            button.setText(a10.optString("text"));
            button.setTextColor(Color.parseColor(a10.optString(str)));
            if (a10.optBoolean("showAsLink")) {
                button.setBackgroundColor(Color.parseColor("#00000000"));
                button.setPaintFlags(button.getPaintFlags() | 8);
                return;
            }
            String optString = a10.optString(str2);
            if (i10 == 22) {
                str3 = "color";
            } else {
                str3 = "colorDark";
            }
            String optString2 = a10.optString(str3);
            String optString3 = a10.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            String str4 = "2";
            Context context = button.getContext();
            if (c.o(optString2)) {
                OTLogger.a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            } else if (new c().B(context)) {
                button.setBackgroundColor(Color.parseColor(optString2));
            } else {
                if (!c.o(str4) || !c.o(optString3)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (c.o(str4)) {
                        str4 = "4";
                    }
                    if (c.o(optString)) {
                        optString = optString2;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setStroke(Integer.parseInt(str4), Color.parseColor(optString));
                    gradientDrawable.setColor(Color.parseColor(optString2));
                    if (!c.o(optString3)) {
                        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, (float) Integer.parseInt(optString3), context.getResources().getDisplayMetrics()));
                    }
                    button.setBackground(gradientDrawable);
                    return;
                }
                k.q(button, optString2, optString, d.cookies_setting_button);
            }
        }
    }

    public static void f(Button button, f fVar, k kVar, View view, boolean z10) {
        if (z10) {
            OTLogger.a(3, "SyncNotification", "focus: " + z10);
            button.getBackground().setTint(Color.parseColor(fVar.f14045i));
            button.setTextColor(Color.parseColor(fVar.f14046j));
            return;
        }
        OTLogger.a(3, "SyncNotification", "focus: " + z10);
        e(button, kVar.f11732b, 22, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
    }

    public static void g(ImageView imageView, f fVar, k kVar, View view, boolean z10) {
        if (z10) {
            imageView.getBackground().setTint(Color.parseColor(fVar.f14045i));
            imageView.getDrawable().setTint(Color.parseColor(fVar.f14046j));
            return;
        }
        k(kVar, imageView);
    }

    public static void h(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView, @NonNull ImageView imageView2, JSONObject jSONObject) {
        String str;
        JSONObject a10 = a.a(jSONObject, "title");
        if (a10 != null) {
            textView.setText(a10.optString("text"));
            String optString = a10.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!c.o(optString)) {
                textView.setTextColor(Color.parseColor(optString));
            }
        }
        JSONObject a11 = a.a(jSONObject, OTUXParamsKeys.OT_UX_DESCRIPTION);
        if (a11 != null) {
            textView2.setText(a11.optString("text"));
            String optString2 = a11.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            if (!c.o(optString2)) {
                textView2.setTextColor(Color.parseColor(optString2));
            }
        }
        JSONObject a12 = a.a(jSONObject, OTVendorListMode.GENERAL);
        if (!a.d(a12)) {
            Drawable drawable = imageView.getDrawable();
            if (a10 != null) {
                str = a10.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            } else {
                str = null;
            }
            d(imageView, drawable, str, a12.optBoolean("showClose"));
            d(imageView2, imageView2.getBackground(), a12.optString("iconBackgroundColor"), a12.optBoolean("showIcon"));
            String optString3 = a12.optString("backgroundColor");
            String optString4 = a12.optString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
            if (!c.o(optString3)) {
                cardView2.setBackgroundColor(Color.parseColor(optString3));
            }
            if (!c.o(optString4)) {
                cardView.setBackgroundColor(Color.parseColor(optString4));
            }
        }
        e(button, jSONObject, 22, OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_BORDER_COLOR);
    }

    /* access modifiers changed from: private */
    public void i(Snackbar snackbar, View view) {
        snackbar.dismiss();
        if (!this.f11730a) {
            this.f11730a = true;
        }
    }

    public static /* synthetic */ void j(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, s sVar, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(sVar, oTConfiguration);
        snackbar.dismiss();
    }

    @RequiresApi
    public static void k(k kVar, ImageView imageView) {
        JSONObject a10 = a.a(kVar.f11732b, "button");
        if (a10 != null) {
            String optString = a10.optString("color");
            String optString2 = a10.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            imageView.getBackground().setTint(Color.parseColor(optString));
            imageView.getDrawable().setTint(Color.parseColor(optString2));
        }
    }

    /* access modifiers changed from: private */
    public void l(k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2) {
        k kVar2 = kVar;
        if (kVar2.f11735e < 12) {
            snackbar.dismiss();
            return;
        }
        if (this.f11730a) {
            snackbar.show();
        }
        h(cardView, cardView2, textView, textView2, button, imageView, imageView2, kVar2.f11732b);
        imageView2.setImageResource(fd.c.ot_notif_tick);
        k(kVar, imageView);
    }

    @RequiresApi
    public Snackbar c(@NonNull s sVar, @Nullable OTConfiguration oTConfiguration, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, k kVar) {
        String str;
        s sVar2 = sVar;
        OTConfiguration oTConfiguration2 = oTConfiguration;
        k kVar2 = kVar;
        try {
            b.a().c(sVar2);
            p.a h10 = p.a.h();
            h10.b(sVar2);
            View findViewById = sVar2.findViewById(16908290);
            if (findViewById == null) {
                OTLogger.a(5, "SyncNotification", "could not find view from activity");
                if (!(oTConfiguration2 == null || oTConfiguration.getView() == null)) {
                    OTLogger.a(4, "SyncNotification", "checking for view passed by app");
                    findViewById = oTConfiguration.getView();
                }
            }
            if (findViewById == null) {
                OTLogger.a(6, "SyncNotification", "expected valid view but found null, not showing sync notification");
                return null;
            }
            Snackbar make = Snackbar.make(findViewById, (CharSequence) "", 0);
            Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) make.getView();
            snackbarLayout.setBackgroundColor(Color.parseColor("#00000000"));
            ((TextView) snackbarLayout.findViewById(d.U4)).setVisibility(4);
            View inflate = sVar.getLayoutInflater().inflate(e.ot_tv_sync_notification, (ViewGroup) null);
            ImageView imageView = (ImageView) inflate.findViewById(d.ot_notif_progress_image);
            TextView textView = (TextView) inflate.findViewById(d.ot_notif_title);
            TextView textView2 = (TextView) inflate.findViewById(d.ot_notif_desc);
            Button button = (Button) inflate.findViewById(d.ot_notif_button);
            ImageView imageView2 = (ImageView) inflate.findViewById(d.ot_tv_notif_close);
            CardView cardView = (CardView) inflate.findViewById(d.ot_notif_secondary_layout);
            CardView cardView2 = (CardView) inflate.findViewById(d.ot_notif_main_layout);
            h(cardView2, cardView, textView, textView2, button, imageView2, imageView, kVar2.f11731a);
            k(kVar2, imageView2);
            str = "SyncNotification";
            try {
                imageView2.setOnClickListener(new e(this, make));
                button.setOnClickListener(new f(oTPublishersHeadlessSDK, sVar2, oTConfiguration2, make));
                f fVar = h10.f13262f.f14102i;
                button.setOnFocusChangeListener(new g(button, fVar, kVar2));
                imageView2.setOnFocusChangeListener(new h(imageView2, fVar, kVar2));
                snackbarLayout.setPadding(6, 6, 6, 6);
                snackbarLayout.addView(inflate, 0);
                make.setDuration(kVar2.f11734d);
                inflate.postDelayed(new i(this, kVar, make, cardView2, cardView, textView, textView2, button, imageView2, imageView), 1500);
                return make;
            } catch (Exception e10) {
                e = e10;
                OTLogger.a(6, str, e.toString());
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            str = "SyncNotification";
            OTLogger.a(6, str, e.toString());
            return null;
        }
    }
}
