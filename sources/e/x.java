package e;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import b.c;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.common.BitMatrix;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.onetrust.otpublishers.headless.UI.Helper.FragmentViewBindingDelegate;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import com.pokerstars.mpsrv.mpsrvConstants;
import h.d;
import j3.a;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import m.i;
import m.j;
import n.k;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.f;
import r.m;

public final class x {
    public static boolean A(boolean z10, @NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, JSONObject jSONObject2, String str3) {
        if (jSONObject2.has(str3)) {
            if (!z10) {
                str = str2;
            }
            jSONObject.put("userConsentStatus", str);
            return true;
        }
        OTLogger.a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
        return false;
    }

    public static final String B(@NotNull JSONObject jSONObject, @NotNull String str) {
        try {
            return jSONObject.getString(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void C(@NotNull ImageView imageView, String str) {
        if (!(str == null || str.length() == 0)) {
            imageView.setColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN);
        }
    }

    public static int a(@NonNull JSONObject jSONObject, @NonNull String str) {
        if (!jSONObject.has(str)) {
            return -1;
        }
        String optString = jSONObject.optJSONObject(str).optString("userConsentStatus");
        return ("ACTIVE".equalsIgnoreCase(optString) || "OPT_IN".equalsIgnoreCase(optString)) ? 1 : 0;
    }

    public static BitMatrix b(@NonNull String str, int i10, int i11, boolean z10) {
        int i12 = z10 ? 1 : 2;
        try {
            EnumMap enumMap = new EnumMap(EncodeHintType.class);
            enumMap.put(EncodeHintType.CHARACTER_SET, WebComponentsConstants.UTF_8);
            enumMap.put(EncodeHintType.MARGIN, Integer.valueOf(i12));
            return new MultiFormatWriter().encode(str, BarcodeFormat.QR_CODE, i11, i10, enumMap);
        } catch (Exception e10) {
            OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e10);
            return null;
        }
    }

    @NotNull
    public static final <T extends a> FragmentViewBindingDelegate<T> c(@NotNull Fragment fragment, @NotNull Function1<? super View, ? extends T> function1) {
        return new FragmentViewBindingDelegate<>(fragment, function1);
    }

    public static final <T> T d(@NotNull LiveData<T> liveData) {
        if (liveData.getValue() != null) {
            return liveData.getValue();
        }
        throw new IllegalStateException("LiveData does not have any value");
    }

    public static String e(int i10) {
        ArrayList arrayList = new ArrayList();
        if (i10 >= 1) {
            arrayList.add(1);
            int i11 = 2;
            if (i10 >= 2) {
                arrayList.add(2);
                while (true) {
                    int i12 = i11 - 1;
                    int i13 = i11 - 2;
                    if (i10 < ((Integer) arrayList.get(i12)).intValue() + ((Integer) arrayList.get(i13)).intValue()) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(((Integer) arrayList.get(i12)).intValue() + ((Integer) arrayList.get(i13)).intValue()));
                    i11++;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int intValue = ((Integer) arrayList.get(size)).intValue();
            if (i10 >= intValue) {
                sb2.insert(0, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                i10 -= intValue;
            } else {
                sb2.insert(0, SessionDescription.SUPPORTED_SDP_VERSION);
            }
        }
        return sb2.toString();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x004e A[SYNTHETIC, Splitter:B:10:0x004e] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0082 A[Catch:{ JSONException -> 0x0088 }] */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String f(@androidx.annotation.NonNull h.d r8) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "OneTrust"
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r3 = 6
            android.content.SharedPreferences r4 = r8.a()     // Catch:{ JSONException -> 0x0020 }
            java.lang.String r5 = "OT_API_FETCH_STATUS_DATA"
            java.lang.String r4 = r4.getString(r5, r0)     // Catch:{ JSONException -> 0x0020 }
            boolean r5 = b.c.o(r4)     // Catch:{ JSONException -> 0x0020 }
            if (r5 != 0) goto L_0x0039
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0020 }
            r5.<init>(r4)     // Catch:{ JSONException -> 0x0020 }
            goto L_0x003e
        L_0x0020:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "error while getting status data json, err: "
            r5.append(r6)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r4)
        L_0x0039:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        L_0x003e:
            android.content.SharedPreferences r4 = r8.a()
            java.lang.String r6 = "OTT_DOMAIN_DATA"
            java.lang.String r4 = r4.getString(r6, r0)
            boolean r6 = b.c.o(r4)
            if (r6 != 0) goto L_0x006d
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0054 }
            r6.<init>(r4)     // Catch:{ JSONException -> 0x0054 }
            goto L_0x0072
        L_0x0054:
            r4 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "error while returning domain data, err: "
            r6.append(r7)
            java.lang.String r4 = r4.getMessage()
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r4)
        L_0x006d:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
        L_0x0072:
            android.content.SharedPreferences r8 = r8.a()     // Catch:{ JSONException -> 0x0088 }
            java.lang.String r4 = "OT_CULTURE_DATA"
            java.lang.String r8 = r8.getString(r4, r0)     // Catch:{ JSONException -> 0x0088 }
            boolean r0 = b.c.o(r8)     // Catch:{ JSONException -> 0x0088 }
            if (r0 != 0) goto L_0x00a1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0088 }
            r0.<init>(r8)     // Catch:{ JSONException -> 0x0088 }
            goto L_0x00a6
        L_0x0088:
            r8 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "Error while getting culture data json on getCultureData, err: "
            r0.append(r4)
            java.lang.String r8 = r8.getMessage()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r8)
        L_0x00a1:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L_0x00a6:
            java.lang.String r8 = "status"
            u(r2, r5, r8)
            java.lang.String r8 = "domain"
            u(r2, r6, r8)
            java.lang.String r8 = "culture"
            u(r2, r0, r8)
            java.lang.String r8 = r2.toString()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: e.x.f(h.d):java.lang.String");
    }

    @NotNull
    public static final String g(JSONObject jSONObject, @NotNull String str, @NotNull String str2) {
        String str3;
        if (jSONObject != null) {
            try {
                str3 = jSONObject.getString(str);
            } catch (Exception unused) {
                str3 = str2;
            }
        } else {
            str3 = null;
        }
        return str3 == null ? str2 : str3;
    }

    public static /* synthetic */ String h(JSONObject jSONObject, String str, String str2, int i10) {
        return g(jSONObject, str, (i10 & 2) != 0 ? "" : null);
    }

    @NotNull
    public static final List<i> i(JSONObject jSONObject, boolean z10) {
        JSONArray names;
        i iVar;
        j jVar;
        j jVar2;
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null || (names = jSONObject.names()) == null) {
            return arrayList;
        }
        int length = names.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(names.get(i10).toString());
            int i11 = -1;
            if (z10) {
                String obj = names.get(i10).toString();
                String h10 = h(jSONObject2, "Name", (String) null, 2);
                try {
                    i11 = jSONObject2.getInt(OTVendorUtils.CONSENT_TYPE);
                } catch (Exception unused) {
                }
                if (i11 == 0) {
                    jVar2 = j.Deny;
                } else if (i11 == 1) {
                    jVar2 = j.Grant;
                } else if (i11 != 2) {
                    jVar2 = j.NoToggle;
                } else {
                    jVar2 = j.AlwaysActive;
                }
                iVar = new i(obj, h10, jVar2);
            } else {
                String g10 = g(jSONObject2, TtmlNode.ATTR_ID, "-1");
                String h11 = h(jSONObject2, AppMeasurementSdk.ConditionalUserProperty.NAME, (String) null, 2);
                try {
                    i11 = jSONObject2.getInt(OTVendorUtils.CONSENT_TYPE);
                } catch (Exception unused2) {
                }
                if (i11 == 0) {
                    jVar = j.Deny;
                } else if (i11 == 1) {
                    jVar = j.Grant;
                } else if (i11 != 2) {
                    jVar = j.NoToggle;
                } else {
                    jVar = j.AlwaysActive;
                }
                iVar = new i(g10, h11, jVar);
            }
            arrayList.add(iVar);
        }
        return arrayList;
    }

    @NonNull
    public static JSONArray j(JSONObject jSONObject) {
        JSONArray optJSONArray = jSONObject.optJSONArray("Groups");
        return optJSONArray != null ? optJSONArray : new JSONArray();
    }

    @NotNull
    public static final JSONObject k(@NotNull JSONObject jSONObject, @NotNull String str, @NotNull JSONObject jSONObject2, boolean z10) {
        JSONArray names;
        JSONObject jSONObject3 = new JSONObject();
        if ((str.length() == 0) || (names = jSONObject2.names()) == null) {
            return jSONObject2;
        }
        String str2 = z10 ? "Name" : AppMeasurementSdk.ConditionalUserProperty.NAME;
        int length = names.length();
        for (int i10 = 0; i10 < length; i10++) {
            String string = names.getString(i10);
            JSONObject jSONObject4 = jSONObject2.getJSONObject(string);
            if (s.U(jSONObject4.getString(str2).toLowerCase(Locale.ENGLISH), str, true)) {
                jSONObject3.put(string, jSONObject4);
            }
        }
        return jSONObject3;
    }

    public static final void l(@NotNull View view, String str) {
        if (!(str == null || str.length() == 0)) {
            view.setBackgroundColor(Color.parseColor(str));
        }
    }

    public static final void m(@NotNull Button button, String str) {
        if (!(str == null || str.length() == 0)) {
            button.setTextColor(Color.parseColor(str));
        }
    }

    public static final void n(@NotNull Button button, @NotNull f fVar, String str, String str2, String str3, OTConfiguration oTConfiguration) {
        boolean z10;
        m mVar = fVar.f14037a;
        o(button, mVar, oTConfiguration);
        String str4 = mVar.f14060b;
        if (str4 == null || str4.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            button.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        m(button, str2);
        k.k(button.getContext(), button, fVar, str, str3);
    }

    public static final void o(@NotNull Button button, @NotNull m mVar, OTConfiguration oTConfiguration) {
        boolean z10;
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        String str = mVar.f14062d;
        boolean z11 = false;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = button.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            String str2 = mVar.f14059a;
            if (str2 == null || str2.length() == 0) {
                z11 = true;
            }
            if (!z11) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(button.getTypeface(), i10);
            }
            button.setTypeface(typeface);
            return;
        }
        button.setTypeface(otTypeFaceMap);
    }

    public static final void p(@NotNull ImageView imageView, String str) {
        if (!(str == null || str.length() == 0)) {
            imageView.getDrawable().setTint(Color.parseColor(str));
        }
    }

    public static final void q(@NotNull SwitchCompat switchCompat, String str, String str2) {
        boolean z10 = false;
        if (!(str == null || str.length() == 0)) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        } else {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(switchCompat.getContext(), fd.a.light_greyOT));
        }
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        }
        if (!z10) {
            switchCompat.getThumbDrawable().setTint(Color.parseColor(str2));
        } else {
            switchCompat.getThumbDrawable().setTint(androidx.core.content.a.getColor(switchCompat.getContext(), fd.a.contentTextColorOT));
        }
    }

    public static void r(d dVar, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3) {
        SharedPreferences.Editor edit = dVar.a().edit();
        edit.putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject));
        edit.putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject2));
        edit.putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject3));
        edit.apply();
    }

    public static void s(@NonNull String str, @NonNull Activity activity, String str2, String str3, ImageView imageView, boolean z10) {
        boolean z11;
        int i10;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            try {
                Class.forName("com.google.zxing.MultiFormatWriter");
                z11 = false;
            } catch (ClassNotFoundException unused) {
                OTLogger.a(6, "OTQRCodeUtils", "Add implementation 'com.google.zxing:core:3.3.0' to gradle file and try again to support QR code");
                z11 = true;
            }
            if (!z11) {
                int i11 = (int) (((double) displayMetrics.widthPixels) * 0.2d);
                String str4 = str;
                BitMatrix b10 = b(str, (int) (((double) displayMetrics.heightPixels) * 0.3d), i11, z10);
                if (b10 == null) {
                    OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): null bitMatrix");
                    return;
                }
                int width = b10.getWidth();
                int height = b10.getHeight();
                int[] iArr = new int[(width * height)];
                if (!c.o(str2) && !c.o(str3)) {
                    int parseColor = Color.parseColor(str2);
                    int parseColor2 = Color.parseColor(str3);
                    for (int i12 = 0; i12 < height; i12++) {
                        int i13 = i12 * width;
                        for (int i14 = 0; i14 < width; i14++) {
                            int i15 = i13 + i14;
                            if (b10.get(i14, i12)) {
                                i10 = parseColor2;
                            } else {
                                i10 = parseColor;
                            }
                            iArr[i15] = i10;
                        }
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.setPixels(iArr, 0, i11, 0, 0, width, height);
                    imageView.setImageBitmap(createBitmap);
                }
            }
        } catch (Exception e10) {
            OTLogger.a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e10);
        }
    }

    public static void t(@NonNull JSONArray jSONArray, SharedPreferences sharedPreferences) {
        JSONArray optJSONArray;
        try {
            JSONObject jSONObject = new JSONObject();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                jSONObject.put(jSONArray.optJSONObject(i10).optString("CustomGroupId"), jSONArray.optJSONObject(i10).optString("Type"));
                if (jSONArray.optJSONObject(i10).has("SubGroups") && (optJSONArray = jSONArray.optJSONObject(i10).optJSONArray("SubGroups")) != null) {
                    for (int i11 = 0; i11 < optJSONArray.length(); i11++) {
                        jSONObject.put(optJSONArray.optJSONObject(i11).optString("CustomGroupId"), optJSONArray.optJSONObject(i11).optString("Type"));
                    }
                }
            }
            OTLogger.a(3, "OTTemplateUtils", "Groups configured: " + jSONObject);
            sharedPreferences.edit().putString("OT_GROUP_ID_OBJECT", jSONObject.toString()).apply();
        } catch (JSONException e10) {
            OTLogger.a(6, "OTTemplateUtils", "Error while saving groups in template,err: " + e10);
        }
    }

    public static void u(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e10) {
            OTLogger.a(3, "OTSharedPreferenceHelper", "Exception thrown while constructing ott data, err : " + e10.getMessage());
        }
    }

    public static boolean v(@Nullable String str, boolean z10) {
        return c.o(str) ? z10 : mpsrvConstants.PYRC2LTrue.equalsIgnoreCase(str);
    }

    public static final boolean w(JSONObject jSONObject, @NotNull String str, boolean z10) {
        if (jSONObject == null) {
            return z10;
        }
        try {
            return jSONObject.getBoolean(str);
        } catch (Exception unused) {
            return z10;
        }
    }

    public static /* synthetic */ boolean x(JSONObject jSONObject, String str, boolean z10, int i10) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return w(jSONObject, str, z10);
    }

    public static final boolean y(@NotNull r.c cVar) {
        boolean z10;
        if (cVar.a()) {
            String str = cVar.f14003e;
            if (str == null || str.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return true;
            }
        }
        return false;
    }

    public static boolean z(boolean z10, @NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, String str3, String str4) {
        if (str3.equalsIgnoreCase(str4)) {
            if (!z10) {
                str = str2;
            }
            jSONObject.put("userConsentStatus", str);
            return true;
        }
        OTLogger.a(5, "UCPurposesDataHandler", "Invalid ID passed to update UCP Consent values");
        return false;
    }
}
