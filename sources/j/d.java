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
import fd.e;
import n.k;
import org.json.JSONObject;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f11707a;

    public static void d(View view, @Nullable Drawable drawable, String str, boolean z10) {
        if (drawable != null && !c.o(str)) {
            drawable.setTint(Color.parseColor(str));
        }
        view.setVisibility(z10 ? 0 : 8);
    }

    public static void e(@NonNull CardView cardView, @NonNull CardView cardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull ImageView imageView, @NonNull ImageView imageView2, JSONObject jSONObject, OTConfiguration oTConfiguration) {
        String str;
        String str2;
        String str3;
        boolean z10;
        String str4;
        String str5;
        String str6;
        int b10 = k.b(textView.getContext(), oTConfiguration);
        if (b10 == 22) {
            str = OTUXParamsKeys.OT_UX_TEXT_COLOR;
        } else {
            str = "textColorDark";
        }
        JSONObject a10 = a.a(jSONObject, "title");
        if (a10 != null) {
            textView.setText(a10.optString("text"));
            String optString = a10.optString(str);
            if (!c.o(optString)) {
                textView.setTextColor(Color.parseColor(optString));
            }
        }
        JSONObject a11 = a.a(jSONObject, OTUXParamsKeys.OT_UX_DESCRIPTION);
        if (a11 != null) {
            textView2.setText(a11.optString("text"));
            String optString2 = a11.optString(str);
            if (!c.o(optString2)) {
                textView2.setTextColor(Color.parseColor(optString2));
            }
        }
        JSONObject a12 = a.a(jSONObject, OTVendorListMode.GENERAL);
        if (b10 == 22) {
            str2 = OTUXParamsKeys.OT_UX_BORDER_COLOR;
        } else {
            str2 = "borderColorDark";
        }
        if (!a.d(a12)) {
            Drawable drawable = imageView.getDrawable();
            if (a10 != null) {
                str4 = a10.optString(str);
            } else {
                str4 = null;
            }
            d(imageView, drawable, str4, a12.optBoolean("showClose"));
            if (b10 == 22) {
                str5 = "iconBackgroundColor";
            } else {
                str5 = "iconBackgroundColorDark";
            }
            d(imageView2, imageView2.getBackground(), a12.optString(str5), a12.optBoolean("showIcon"));
            if (b10 == 22) {
                str6 = "backgroundColor";
            } else {
                str6 = "backgroundColorDark";
            }
            String optString3 = a12.optString(str6);
            String optString4 = a12.optString(str2);
            if (!c.o(optString3)) {
                cardView2.setBackgroundColor(Color.parseColor(optString3));
            }
            if (!c.o(optString4)) {
                cardView.setBackgroundColor(Color.parseColor(optString4));
            }
        }
        JSONObject a13 = a.a(jSONObject, "button");
        if (!a.d(a13) && a13.optBoolean("show")) {
            button.setVisibility(0);
            button.setText(a13.optString("text"));
            button.setTextColor(Color.parseColor(a13.optString(str)));
            if (a13.optBoolean("showAsLink")) {
                button.setBackgroundColor(Color.parseColor("#00000000"));
                button.setPaintFlags(button.getPaintFlags() | 8);
                return;
            }
            String optString5 = a13.optString(str2);
            if (b10 == 22) {
                str3 = "color";
            } else {
                str3 = "colorDark";
            }
            String optString6 = a13.optString(str3);
            String optString7 = a13.optString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            String str7 = "2";
            Context context = button.getContext();
            if (c.o(optString6)) {
                OTLogger.a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
            } else if (new c().B(context)) {
                button.setBackgroundColor(Color.parseColor(optString6));
            } else {
                if (!c.o(str7) || !c.o(optString7)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (c.o(str7)) {
                        str7 = "4";
                    }
                    if (c.o(optString5)) {
                        optString5 = optString6;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setStroke(Integer.parseInt(str7), Color.parseColor(optString5));
                    gradientDrawable.setColor(Color.parseColor(optString6));
                    if (!c.o(optString7)) {
                        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, (float) Integer.parseInt(optString7), context.getResources().getDisplayMetrics()));
                    }
                    button.setBackground(gradientDrawable);
                    return;
                }
                k.q(button, optString6, optString5, fd.d.cookies_setting_button);
            }
        }
    }

    /* access modifiers changed from: private */
    public void f(Snackbar snackbar, View view) {
        snackbar.dismiss();
        if (!this.f11707a) {
            this.f11707a = true;
        }
    }

    public static /* synthetic */ void g(OTPublishersHeadlessSDK oTPublishersHeadlessSDK, s sVar, OTConfiguration oTConfiguration, Snackbar snackbar, View view) {
        oTPublishersHeadlessSDK.showPreferenceCenterUI(sVar, oTConfiguration);
        snackbar.dismiss();
    }

    /* access modifiers changed from: private */
    public void h(k kVar, Snackbar snackbar, CardView cardView, CardView cardView2, TextView textView, TextView textView2, Button button, ImageView imageView, ImageView imageView2, OTConfiguration oTConfiguration) {
        k kVar2 = kVar;
        if (kVar2.f11735e < 12) {
            snackbar.dismiss();
            return;
        }
        if (this.f11707a) {
            snackbar.show();
        }
        e(cardView, cardView2, textView, textView2, button, imageView, imageView2, kVar2.f11732b, oTConfiguration);
        imageView2.setImageResource(fd.c.ot_notif_tick);
    }

    public Snackbar c(@NonNull s sVar, @Nullable OTConfiguration oTConfiguration, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, k kVar) {
        s sVar2 = sVar;
        OTConfiguration oTConfiguration2 = oTConfiguration;
        k kVar2 = kVar;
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
        ((TextView) snackbarLayout.findViewById(fd.d.U4)).setVisibility(4);
        View inflate = sVar.getLayoutInflater().inflate(e.ot_sync_notification, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(fd.d.ot_notif_progress_image);
        TextView textView = (TextView) inflate.findViewById(fd.d.ot_notif_title);
        TextView textView2 = (TextView) inflate.findViewById(fd.d.ot_notif_desc);
        Button button = (Button) inflate.findViewById(fd.d.ot_notif_button);
        ImageView imageView2 = (ImageView) inflate.findViewById(fd.d.ot_notif_close);
        CardView cardView = (CardView) inflate.findViewById(fd.d.ot_notif_secondary_layout);
        CardView cardView2 = (CardView) inflate.findViewById(fd.d.ot_notif_main_layout);
        JSONObject jSONObject = kVar2.f11731a;
        ImageView imageView3 = imageView2;
        Button button2 = button;
        View view = inflate;
        e(cardView2, cardView, textView, textView2, button, imageView2, imageView, jSONObject, oTConfiguration);
        imageView3.setOnClickListener(new a(this, make));
        button2.setOnClickListener(new b(oTPublishersHeadlessSDK, sVar2, oTConfiguration2, make));
        snackbarLayout.setPadding(6, 6, 6, 6);
        snackbarLayout.addView(view, 0);
        k kVar3 = kVar;
        make.setDuration(kVar3.f11734d);
        c cVar = r0;
        c cVar2 = new c(this, kVar3, make, cardView2, cardView, textView, textView2, button2, imageView3, imageView, oTConfiguration);
        view.postDelayed(cVar, 1500);
        return make;
    }
}
