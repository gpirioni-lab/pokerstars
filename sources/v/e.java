package v;

import android.content.Context;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.b0;
import r.f;
import r.z;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public z f15668a;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f15669b;

    public static void d(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, int i10, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
        if (!jSONObject2.has("ShowSDKListLink") || jSONObject2.getBoolean("ShowSDKListLink")) {
            if ((jSONObject2.getString("Type").equals("COOKIE") && jSONObject2.getJSONArray("FirstPartyCookies").length() > 0) || !jSONObject2.optBoolean("ShowSubgroup", false)) {
                String optString = jSONObject2.optString("GroupNameMobile");
                if (c.o(optString)) {
                    optString = jSONObject2.optString("GroupName");
                }
                jSONObject.put("GroupName", optString);
                jSONObject.put("CustomGroupId", jSONObject2.getString("CustomGroupId"));
                jSONArray2.put(jSONObject);
            }
            if (jSONObject2.has("SubGroups") && jSONObject2.optBoolean("ShowSubgroup", false)) {
                JSONArray jSONArray3 = jSONObject2.getJSONArray("SubGroups");
                for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i11).getString("Type").equals("COOKIE") && jSONArray3.getJSONObject(i11).getJSONArray("FirstPartyCookies").length() > 0) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i11);
                        String optString2 = jSONObject4.optString("GroupNameMobile");
                        if (c.o(optString2)) {
                            optString2 = jSONObject4.optString("GroupName");
                        }
                        jSONObject3.put("GroupName", optString2);
                        jSONObject3.put("CustomGroupId", jSONArray3.getJSONObject(i11).getString("CustomGroupId"));
                        jSONArray2.put(jSONObject3);
                    }
                }
            }
        }
    }

    @NonNull
    public List<String> a(@NonNull JSONArray jSONArray) {
        JSONArray e10 = e(jSONArray);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < e10.length(); i10++) {
            try {
                JSONObject jSONObject = e10.getJSONObject(i10);
                if (jSONObject.has("CustomGroupId")) {
                    arrayList.add(jSONObject.getString("CustomGroupId"));
                }
            } catch (JSONException e11) {
                OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list to get category string list. Error msg = " + e11.getMessage());
            }
        }
        return arrayList;
    }

    public z b() {
        return this.f15668a;
    }

    public void c(@NonNull Context context, @NonNull int i10, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f15669b = oTPublishersHeadlessSDK.getPreferenceCenterData();
        z e10 = new b0(context).e(i10);
        this.f15668a = e10;
        String str = e10.f14154a;
        String optString = this.f15669b.optString("PcBackgroundColor");
        String str2 = "#FFFFFF";
        if (c.o(str)) {
            if (!c.o(optString)) {
                str = optString;
            } else if (i10 == 11) {
                str = "#2F2F2F";
            } else {
                str = str2;
            }
        }
        try {
            e10.f14154a = str;
            z zVar = this.f15668a;
            String str3 = zVar.f14163j;
            String optString2 = this.f15669b.optString("PcButtonColor");
            if (c.o(str3)) {
                if (!c.o(optString2)) {
                    str3 = optString2;
                } else if (i10 == 11) {
                    str3 = "#80BE5A";
                } else {
                    str3 = "#6CC04A";
                }
            }
            zVar.f14163j = str3;
            r.c cVar = this.f15668a.f14165l;
            String str4 = cVar.f14001c;
            String optString3 = this.f15669b.optString("PcTextColor");
            if (!c.o(str4)) {
                str2 = str4;
            } else if (!c.o(optString3)) {
                str2 = optString3;
            } else if (i10 != 11) {
                str2 = "#696969";
            }
            cVar.f14001c = str2;
            f fVar = this.f15668a.f14166m;
            fVar.f14043g = this.f15669b.optString("PCenterApplyFiltersText");
            if (c.o(fVar.c())) {
                fVar.f14039c = this.f15669b.optString("PcButtonTextColor");
            }
            if (c.o(fVar.f14038b)) {
                fVar.f14038b = this.f15669b.optString("PcButtonColor");
            }
            r.c cVar2 = this.f15668a.f14164k;
            if (c.o(cVar2.f14003e)) {
                cVar2.f14003e = this.f15669b.optString("PCenterCancelFiltersText");
            }
            if (c.o(cVar2.f14001c)) {
                cVar2.f14001c = this.f15669b.optString("PcTextColor");
            }
            r.c cVar3 = this.f15668a.f14165l;
            if (c.o(cVar3.f14001c)) {
                cVar3.f14001c = this.f15669b.optString("PcTextColor");
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OTSDKListFilter", "failed to initialize SDK list filter data, e: " + e11);
        }
    }

    @NonNull
    public JSONArray e(@NonNull JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        int i10 = 0;
        while (i10 < jSONArray.length()) {
            try {
                d(jSONArray, jSONArray2, i10, new JSONObject());
                i10++;
            } catch (JSONException e10) {
                OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e10.getMessage());
            }
        }
        return jSONArray2;
    }
}
