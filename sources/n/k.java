package n;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.DisplayMetrics;
import android.util.Size;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets$Type;
import android.view.WindowMetrics;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import b.c;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import d.b;
import e.x;
import fd.d;
import fd.g;
import java.util.Objects;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.XMLReader;
import r.f;
import r.m;

public class k {

    public static class a implements Html.TagHandler {

        /* renamed from: a  reason: collision with root package name */
        public boolean f12430a = true;

        /* renamed from: b  reason: collision with root package name */
        public String f12431b;

        /* renamed from: c  reason: collision with root package name */
        public int f12432c = 1;

        public void handleTag(boolean z10, @NonNull String str, @NonNull Editable editable, @NonNull XMLReader xMLReader) {
            if ("ul".equals(str)) {
                this.f12431b = "UL";
            } else if ("ol".equals(str)) {
                this.f12431b = "OL";
            }
            if ("li".equals(str)) {
                if ("UL".equals(this.f12431b)) {
                    if (this.f12430a) {
                        editable.append("\n\t•");
                        this.f12430a = false;
                        return;
                    }
                } else if (this.f12430a) {
                    editable.append("\n\t").append(String.valueOf(this.f12432c)).append(". ");
                    this.f12430a = false;
                    this.f12432c++;
                    return;
                }
                this.f12430a = true;
            }
        }
    }

    public static boolean A(@Nullable JSONObject jSONObject, boolean z10) {
        if (jSONObject == null) {
            return false;
        }
        if (z10) {
            if (!jSONObject.has("BannerMPButtonColor")) {
                OTLogger.a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
                return true;
            }
        } else if (!jSONObject.has("IsIabEnabled") || !jSONObject.has("PCGrpDescType") || !jSONObject.has("BConsentText")) {
            OTLogger.a(6, "OneTrust", "Downloaded data does not contain the required fields to render the UI. \nPlease publish the application to a version that matches the SDK version from the admin UI.");
            return true;
        }
        return false;
    }

    public static int b(@NonNull Context context, @Nullable OTConfiguration oTConfiguration) {
        return (oTConfiguration == null || c.o(oTConfiguration.getDarkModeThemeValue())) ? 32 == (context.getResources().getConfiguration().uiMode & 48) ? 11 : 22 : x.v(oTConfiguration.getDarkModeThemeValue(), false) ? 11 : 22;
    }

    @NonNull
    public static String e(@NonNull String str) {
        int i10;
        if (c.o(str)) {
            return "";
        }
        if (TtmlNode.CENTER.equalsIgnoreCase(str)) {
            i10 = 4;
        } else if (TtmlNode.LEFT.equalsIgnoreCase(str)) {
            i10 = 2;
        } else if (!TtmlNode.RIGHT.equalsIgnoreCase(str)) {
            return "";
        } else {
            i10 = 3;
        }
        return String.valueOf(i10);
    }

    @NonNull
    public static String h(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (c.o(str) || !jSONObject.has(str)) {
            return "";
        }
        try {
            return jSONObject.getString(str);
        } catch (JSONException e10) {
            OTLogger.a(6, "UIUtils", "Error on getting vendor count for category : " + e10.getMessage());
            return "";
        }
    }

    public static void k(@NonNull Context context, @NonNull Button button, @Nullable f fVar, @Nullable String str, @Nullable String str2) {
        boolean z10;
        if (c.o(str)) {
            OTLogger.a(3, "UIUtils", "Button set background color called with empty buttonBackGroundColor.");
        } else if (new c().B(context)) {
            button.setBackgroundColor(Color.parseColor(str));
        } else {
            if (fVar != null) {
                String str3 = fVar.f14041e;
                String str4 = fVar.f14042f;
                if (!c.o(str3) || !c.o(str4)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    String str5 = fVar.f14041e;
                    if (c.o(str5)) {
                        str5 = "4";
                    }
                    if (c.o(str2)) {
                        str2 = str;
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setStroke(Integer.parseInt(str5), Color.parseColor(str2));
                    gradientDrawable.setColor(Color.parseColor(str));
                    if (!c.o(fVar.f14042f)) {
                        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, (float) Integer.parseInt(fVar.f14042f), context.getResources().getDisplayMetrics()));
                    }
                    button.setBackground(gradientDrawable);
                    return;
                }
            }
            q(button, str, str2, d.cookies_setting_button);
        }
    }

    public static void o(@NonNull View view, int i10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i10;
        }
        view.setLayoutParams(layoutParams);
    }

    public static void q(@NonNull Button button, @Nullable String str, @Nullable String str2, int i10) {
        if (button.getId() == i10) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setStroke(Integer.parseInt("3"), Color.parseColor(str2));
            gradientDrawable.setColor(Color.parseColor(str));
            gradientDrawable.setCornerRadius(Float.parseFloat(SessionDescription.SUPPORTED_SDP_VERSION));
            button.setBackground(gradientDrawable);
            return;
        }
        button.setBackgroundColor(Color.parseColor(str));
    }

    public static void s(@NonNull ImageView imageView, @NonNull String str) {
        imageView.getDrawable().setTint(Color.parseColor(str));
    }

    public static void t(@NonNull TextView textView, int i10) {
        boolean z10;
        if ((textView.getContext().getApplicationInfo().flags & 4194304) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            int i11 = 8388613;
            int i12 = 8388611;
            if (textView.getContext().getResources().getConfiguration().getLayoutDirection() != 1) {
                i11 = 8388611;
                i12 = 8388613;
            }
            if (i10 == 2) {
                textView.setGravity(3);
            } else if (i10 == 3) {
                textView.setGravity(5);
            } else if (i10 == 4) {
                textView.setGravity(1);
            } else if (i10 == 5) {
                textView.setGravity(i11);
            } else if (i10 == 6) {
                textView.setGravity(i12);
            }
        } else {
            textView.setTextAlignment(i10);
        }
    }

    public static void w(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = jSONObject.getJSONArray("SubGroups");
            for (int i10 = 0; i10 < jSONArray3.length(); i10++) {
                if (!jSONArray3.getJSONObject(i10).getString("Type").contains("COOKIE")) {
                    jSONArray2.put(jSONArray3.getJSONObject(i10));
                }
            }
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                x(jSONArray, jSONObject2, jSONObject3, "IAB2_STACK".equals(jSONObject3.getString("Type")) || "IAB2V2_STACK".equals(jSONObject3.getString("Type")));
            }
        }
    }

    public static void x(JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2, boolean z10) {
        if (!z10 && !jSONObject2.getString("Type").contains("COOKIE") && !jSONObject2.getString("Type").contains("BRANCH")) {
            jSONObject.put("CustomGroupId", jSONObject2.optString("CustomGroupId", ""));
            jSONObject.put("GroupName", jSONObject2.optString("GroupName", ""));
            jSONObject.put("Type", jSONObject2.optString("Type", ""));
            jSONArray.put(jSONObject);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0032 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean z(@androidx.annotation.NonNull org.json.JSONObject r2) {
        /*
            java.lang.String r0 = "IabIllustrations"
            boolean r1 = r2.has(r0)
            if (r1 == 0) goto L_0x0029
            org.json.JSONArray r2 = r2.getJSONArray(r0)     // Catch:{ JSONException -> 0x000d }
            goto L_0x002a
        L_0x000d:
            r2 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error on getting iab illustration array. Error = "
            r0.append(r1)
            java.lang.String r2 = r2.getMessage()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r0 = 6
            java.lang.String r1 = "UIUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r2)
        L_0x0029:
            r2 = 0
        L_0x002a:
            if (r2 == 0) goto L_0x0034
            int r2 = r2.length()
            if (r2 <= 0) goto L_0x0034
            r2 = 1
            return r2
        L_0x0034:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: n.k.z(org.json.JSONObject):boolean");
    }

    public int a(Context context) {
        if (Build.VERSION.SDK_INT >= 30) {
            Objects.requireNonNull(context);
            WindowMetrics a10 = ((Activity) context).getWindowManager().getCurrentWindowMetrics();
            Insets a11 = a10.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets$Type.navigationBars() | WindowInsets$Type.displayCutout());
            int i10 = a11.right + a11.left;
            Rect bounds = a10.getBounds();
            return new Size(bounds.width() - i10, bounds.height() - (a11.top + a11.bottom)).getHeight();
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Objects.requireNonNull(context);
        ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    @NonNull
    public View c(@NonNull Context context, @NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, int i10) {
        return new c().B(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b)).inflate(i10, viewGroup, false) : layoutInflater.inflate(i10, viewGroup, false);
    }

    @NonNull
    public String d(long j10, @NonNull JSONObject jSONObject) {
        String str;
        String str2;
        StringBuilder sb2;
        String str3;
        if (j10 <= 0) {
            return "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
        }
        int i10 = (int) (j10 / 2629746);
        int i11 = ((int) (j10 % 2629746)) / 86400;
        String str4 = "";
        boolean z10 = true;
        if (i10 != 0) {
            if (i10 != 1) {
                sb2.append(i10);
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                str3 = jSONObject.optString("PCenterVendorListLifespanMonths");
            } else {
                sb2 = new StringBuilder();
                sb2.append(i10);
                sb2.append(StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX);
                str3 = jSONObject.optString("PCenterVendorListLifespanMonth");
            }
            sb2.append(str3);
            str = sb2.toString();
        } else {
            str = str4;
        }
        if (i11 == 0) {
            if (i10 != 0) {
                z10 = false;
            }
            String str5 = "0 " + jSONObject.optString("PCenterVendorListLifespanDays");
            if (z10) {
                str4 = str5;
            }
        } else if (i11 != 1) {
            if (30 != i11) {
                str4 = i11 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + jSONObject.optString("PCenterVendorListLifespanDays");
            }
            if (30 == i11) {
                int i12 = i10 + 1;
                if (i12 == 1) {
                    str2 = jSONObject.optString("PCenterVendorListLifespanMonth");
                } else {
                    str2 = jSONObject.optString("PCenterVendorListLifespanMonths");
                }
                str = i12 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2;
            }
        } else {
            str4 = i11 + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + jSONObject.optString("PCenterVendorListLifespanDay");
        }
        return str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str4;
    }

    @NonNull
    public String f(@Nullable String str, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @Nullable String str2, boolean z10) {
        if (!c.s(str2) || str == null || c.o(str) || !y(jSONObject2, z10)) {
            return "";
        }
        String h10 = h(jSONObject, jSONObject2.optString("CustomGroupId"));
        return (c.o(h10) || Integer.parseInt(h10) <= 0) ? "" : str.replace("[VENDOR_NUMBER]", h10);
    }

    @NonNull
    public String g(@NonNull JSONObject jSONObject) {
        String optString = jSONObject.optString("GroupNameMobile");
        return c.o(optString) ? jSONObject.optString("GroupName") : optString;
    }

    @NonNull
    public String i(@NonNull r.c cVar, @NonNull String str) {
        if (!c.o(cVar.f14001c)) {
            return cVar.f14001c;
        }
        return str;
    }

    @NonNull
    public JSONArray j(@NonNull JSONArray jSONArray) {
        boolean z10;
        JSONArray jSONArray2 = new JSONArray();
        int i10 = 0;
        while (i10 < jSONArray.length()) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                OTLogger.a(3, "UIUtils", "Individual Purpose List: " + jSONObject2.getString("Type") + "  " + jSONObject2.getString("GroupName"));
                if (!jSONObject2.getString("Type").contains("IAB2_STACK")) {
                    if (!jSONObject2.getString("Type").contains("IAB2V2_STACK")) {
                        z10 = false;
                        x(jSONArray2, jSONObject, jSONObject2, z10);
                        w(jSONArray2, jSONObject2);
                        i10++;
                    }
                }
                z10 = true;
                x(jSONArray2, jSONObject, jSONObject2, z10);
                w(jSONArray2, jSONObject2);
                i10++;
            } catch (JSONException e10) {
                OTLogger.a(6, "UIUtils", "getPurposeList: " + e10.getMessage());
            }
        }
        return jSONArray2;
    }

    public void l(@NonNull Context context, @NonNull TextView textView, @Nullable String str) {
        Spanned spanned;
        if (str == null || c.o(str)) {
            OTLogger.a(3, "UIUtils", "renderHtmlText called with 'null' text content.");
        } else if (!Pattern.compile(".*\\<[^>]+>.*", 32).matcher(str).matches()) {
            textView.setText(str);
        } else {
            OTLogger.a(3, "UIUtils", "Rendering html content");
            if (Build.VERSION.SDK_INT >= 24) {
                spanned = Html.fromHtml(str, 0);
            } else {
                spanned = Html.fromHtml(str, (Html.ImageGetter) null, new a());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spanned);
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spanned.length(), URLSpan.class)) {
                spannableStringBuilder.setSpan(new e(this, context, uRLSpan), spannableStringBuilder.getSpanStart(uRLSpan), spannableStringBuilder.getSpanEnd(uRLSpan), spannableStringBuilder.getSpanFlags(uRLSpan));
                spannableStringBuilder.removeSpan(uRLSpan);
            }
            textView.setText(spannableStringBuilder);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public void m(@NonNull Context context, @NonNull SwitchCompat switchCompat, @Nullable String str, @Nullable String str2) {
        if (!c.o(str)) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        } else {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(context, fd.a.light_greyOT));
        }
        if (!c.o(str2)) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        } else {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(context, fd.a.contentTextColorOT));
        }
    }

    public void n(Context context, BottomSheetDialog bottomSheetDialog) {
        if (context != null && bottomSheetDialog == null) {
            OTLogger.a(3, "UIUtils", "setupFullHeight: null instance found, recreating bottomSheetDialog");
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (!c.o(string)) {
                str = string;
            }
            if (str.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                bottomSheetDialog = new BottomSheetDialog(context, g.OTSDKTheme);
            } else {
                bottomSheetDialog = new BottomSheetDialog(context);
            }
        }
        FrameLayout frameLayout = (FrameLayout) bottomSheetDialog.findViewById(d.f25321d1);
        if (frameLayout != null) {
            BottomSheetBehavior from = BottomSheetBehavior.from(frameLayout);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            int a10 = a(context);
            if (layoutParams != null) {
                layoutParams.height = a10;
            }
            frameLayout.setLayoutParams(layoutParams);
            from.setState(3);
            from.setPeekHeight(a(context));
        }
    }

    public void p(@NonNull View view, @NonNull Context context) {
        RelativeLayout.LayoutParams layoutParams;
        int i10;
        if (Build.VERSION.SDK_INT >= 28) {
            DisplayCutout displayCutout = null;
            Objects.requireNonNull(context);
            View decorView = ((Activity) context).getWindow().getDecorView();
            if (decorView.getRootWindowInsets() != null) {
                displayCutout = decorView.getRootWindowInsets().getDisplayCutout();
            }
            if (displayCutout != null) {
                OTLogger.a(5, "UIUtils", "Device is notch enabled");
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams2.setMargins(0, 0, 0, 50);
                view.setLayoutParams(layoutParams2);
                return;
            }
            OTLogger.a(5, "UIUtils", "Device is not notch enabled");
            layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            i10 = 70;
        } else {
            layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            i10 = 60;
        }
        layoutParams.setMargins(0, 0, 0, i10);
        view.setLayoutParams(layoutParams);
    }

    public void r(@NonNull Button button, @NonNull m mVar, @Nullable OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        String str = mVar.f14062d;
        if (c.o(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = button.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!c.o(mVar.f14059a)) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(button.getTypeface(), i10);
            }
            button.setTypeface(typeface);
            return;
        }
        button.setTypeface(otTypeFaceMap);
    }

    public void u(@NonNull TextView textView, @NonNull m mVar, @Nullable OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        String str = mVar.f14062d;
        if (c.o(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!c.o(mVar.f14059a)) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(textView.getTypeface(), i10);
            }
            textView.setTypeface(typeface);
            return;
        }
        textView.setTypeface(otTypeFaceMap);
    }

    public void v(@NonNull b bVar, @Nullable d.a aVar) {
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final boolean y(@NonNull JSONObject jSONObject, boolean z10) {
        if (z10 && jSONObject.optString("Type").contains("IAB")) {
            return true;
        }
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("SubGroups")) {
            jSONArray = jSONObject.getJSONArray("SubGroups");
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (jSONArray.getJSONObject(i10).optString("Type").contains("IAB")) {
                return true;
            }
        }
        return false;
    }
}
