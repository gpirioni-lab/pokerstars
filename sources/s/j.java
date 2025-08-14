package s;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import fd.e;
import h.f;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.m;
import r.v;
import r.w;
import u.g0;
import u.x;
import v.d;

public class j extends RecyclerView.h<b> {
    public d A;
    public String B;
    public String C;
    public String D;
    public boolean E;

    /* renamed from: f  reason: collision with root package name */
    public final OTConfiguration f14382f;

    /* renamed from: g  reason: collision with root package name */
    public final JSONObject f14383g;

    /* renamed from: h  reason: collision with root package name */
    public final v f14384h;

    /* renamed from: i  reason: collision with root package name */
    public JSONArray f14385i;

    /* renamed from: j  reason: collision with root package name */
    public String f14386j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f14387k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f14388l;

    /* renamed from: m  reason: collision with root package name */
    public Boolean f14389m;

    /* renamed from: n  reason: collision with root package name */
    public OTPublishersHeadlessSDK f14390n;

    /* renamed from: o  reason: collision with root package name */
    public Context f14391o;

    /* renamed from: p  reason: collision with root package name */
    public int f14392p;

    /* renamed from: q  reason: collision with root package name */
    public a f14393q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f14394r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f14395s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f14396t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f14397u;

    /* renamed from: v  reason: collision with root package name */
    public d.a f14398v = new d.a();

    /* renamed from: w  reason: collision with root package name */
    public String f14399w;

    /* renamed from: x  reason: collision with root package name */
    public String f14400x;

    /* renamed from: y  reason: collision with root package name */
    public w f14401y;

    /* renamed from: z  reason: collision with root package name */
    public JSONObject f14402z;

    public interface a {
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f14403d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f14404e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f14405f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f14406g;

        /* renamed from: h  reason: collision with root package name */
        public TextView f14407h;

        /* renamed from: i  reason: collision with root package name */
        public TextView f14408i;

        /* renamed from: j  reason: collision with root package name */
        public TextView f14409j;

        /* renamed from: k  reason: collision with root package name */
        public TextView f14410k;

        /* renamed from: l  reason: collision with root package name */
        public SwitchCompat f14411l;

        /* renamed from: m  reason: collision with root package name */
        public SwitchCompat f14412m;

        /* renamed from: n  reason: collision with root package name */
        public SwitchCompat f14413n;

        /* renamed from: o  reason: collision with root package name */
        public View f14414o;

        /* renamed from: p  reason: collision with root package name */
        public LinearLayout f14415p;

        public b(View view) {
            super(view);
            this.f14406g = (TextView) view.findViewById(fd.d.sub_group_name);
            this.f14407h = (TextView) view.findViewById(fd.d.pc_details_group_vendor_count);
            this.f14408i = (TextView) view.findViewById(fd.d.sub_group_desc);
            this.f14403d = (TextView) view.findViewById(fd.d.view_iab_illustration);
            this.f14411l = (SwitchCompat) view.findViewById(fd.d.consent_toggle);
            this.f14412m = (SwitchCompat) view.findViewById(fd.d.legitInt_toggle);
            this.f14404e = (TextView) view.findViewById(fd.d.tv_consent);
            this.f14405f = (TextView) view.findViewById(fd.d.tv_legit_Int);
            this.f14409j = (TextView) view.findViewById(fd.d.alwaysActiveTextChild);
            this.f14410k = (TextView) view.findViewById(fd.d.alwaysActiveText_non_iab);
            this.f14413n = (SwitchCompat) view.findViewById(fd.d.consent_toggle_non_iab);
            this.f14414o = view.findViewById(fd.d.item_divider);
            this.f14415p = (LinearLayout) view.findViewById(fd.d.group_name_layout);
        }
    }

    public j(a aVar, @Nullable Context context, @NonNull int i10, boolean z10, @Nullable OTConfiguration oTConfiguration, d dVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull JSONObject jSONObject) {
        this.A = dVar;
        this.f14385i = dVar.b().optJSONArray("SubGroups");
        this.f14387k = Boolean.valueOf(z10);
        this.f14388l = Boolean.valueOf(dVar.m());
        this.f14389m = Boolean.valueOf(dVar.n());
        this.f14394r = dVar.l();
        this.f14390n = oTPublishersHeadlessSDK;
        this.f14391o = context;
        this.f14392p = i10;
        this.f14393q = aVar;
        this.f14400x = dVar.h();
        this.f14401y = dVar.k();
        this.f14382f = oTConfiguration;
        this.B = dVar.k().c();
        this.C = dVar.k().b();
        this.D = dVar.k().a();
        this.f14383g = jSONObject;
        this.f14384h = this.A.j();
        L();
    }

    /* access modifiers changed from: private */
    public void M(int i10, b bVar, View view) {
        try {
            P(this.f14385i.getJSONObject(i10).getString("Parent"), this.f14385i.getJSONObject(i10).optString("CustomGroupId", ""), bVar.f14411l.isChecked(), false);
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while setting parent status " + e10.getMessage());
        }
    }

    public static void N(@NonNull TextView textView, int i10, @Nullable View view) {
        textView.setVisibility(i10);
        if (view != null) {
            view.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public void Q(JSONObject jSONObject, int i10, b bVar, View view) {
        try {
            P(jSONObject.getString("Parent"), this.f14385i.getJSONObject(i10).optString("CustomGroupId", ""), bVar.f14412m.isChecked(), true);
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating parent status " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void R(JSONObject jSONObject, View view) {
        OTConfiguration oTConfiguration = this.f14382f;
        x xVar = new x();
        Bundle bundle = new Bundle();
        bundle.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        xVar.setArguments(bundle);
        xVar.Z = oTConfiguration;
        xVar.f15313h0 = jSONObject;
        xVar.R = this.f14390n;
        if (!xVar.isAdded()) {
            xVar.show(((s) this.f14391o).getSupportFragmentManager(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
        }
    }

    /* access modifiers changed from: private */
    public void S(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z10) {
        int i10;
        Drawable drawable;
        Drawable drawable2;
        int i11;
        int i12;
        Drawable drawable3;
        int i13;
        Drawable drawable4;
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f14390n.updatePurposeLegitInterest(string, z10);
            d.b bVar2 = new d.b(11);
            bVar2.f10790b = string;
            bVar2.f10791c = z10 ? 1 : 0;
            d.a aVar = this.f14398v;
            if (aVar != null) {
                aVar.a(bVar2);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z10) {
                Context context = this.f14391o;
                SwitchCompat switchCompat = bVar.f14412m;
                String str = this.B;
                String str2 = this.C;
                if (!c.o(str)) {
                    drawable4 = switchCompat.getTrackDrawable();
                    i13 = Color.parseColor(str);
                } else {
                    drawable4 = switchCompat.getTrackDrawable();
                    i13 = androidx.core.content.a.getColor(context, fd.a.light_greyOT);
                }
                drawable4.setTint(i13);
                if (!c.o(str2)) {
                    drawable = switchCompat.getThumbDrawable();
                    i10 = Color.parseColor(str2);
                    drawable.setTint(i10);
                }
                drawable2 = switchCompat.getThumbDrawable();
                i11 = androidx.core.content.a.getColor(context, fd.a.contentTextColorOT);
            } else {
                Context context2 = this.f14391o;
                SwitchCompat switchCompat2 = bVar.f14412m;
                String str3 = this.B;
                String str4 = this.D;
                if (!c.o(str3)) {
                    drawable3 = switchCompat2.getTrackDrawable();
                    i12 = Color.parseColor(str3);
                } else {
                    drawable3 = switchCompat2.getTrackDrawable();
                    i12 = androidx.core.content.a.getColor(context2, fd.a.light_greyOT);
                }
                drawable3.setTint(i12);
                if (!c.o(str4)) {
                    drawable = switchCompat2.getThumbDrawable();
                    i10 = Color.parseColor(str4);
                    drawable.setTint(i10);
                }
                drawable2 = switchCompat2.getThumbDrawable();
                i11 = androidx.core.content.a.getColor(context2, fd.a.contentTextColorOT);
            }
            Drawable drawable5 = drawable2;
            i10 = i11;
            drawable = drawable5;
            drawable.setTint(i10);
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating LI status " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void Z(int i10, b bVar, View view) {
        try {
            P(this.f14385i.getJSONObject(i10).getString("Parent"), this.f14385i.getJSONObject(i10).optString("CustomGroupId", ""), bVar.f14413n.isChecked(), false);
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while setting parent status " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void b0(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z10) {
        int i10;
        Drawable drawable;
        Drawable drawable2;
        int i11;
        int i12;
        Drawable drawable3;
        int i13;
        Drawable drawable4;
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f14390n.updatePurposeConsent(string, z10);
            d.b bVar2 = new d.b(7);
            bVar2.f10790b = string;
            bVar2.f10791c = z10 ? 1 : 0;
            d.a aVar = this.f14398v;
            if (aVar != null) {
                aVar.a(bVar2);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z10) {
                Context context = this.f14391o;
                SwitchCompat switchCompat = bVar.f14411l;
                String str = this.B;
                String str2 = this.C;
                if (!c.o(str)) {
                    drawable4 = switchCompat.getTrackDrawable();
                    i13 = Color.parseColor(str);
                } else {
                    drawable4 = switchCompat.getTrackDrawable();
                    i13 = androidx.core.content.a.getColor(context, fd.a.light_greyOT);
                }
                drawable4.setTint(i13);
                if (!c.o(str2)) {
                    drawable = switchCompat.getThumbDrawable();
                    i10 = Color.parseColor(str2);
                    drawable.setTint(i10);
                }
                drawable2 = switchCompat.getThumbDrawable();
                i11 = androidx.core.content.a.getColor(context, fd.a.contentTextColorOT);
            } else {
                Context context2 = this.f14391o;
                SwitchCompat switchCompat2 = bVar.f14411l;
                String str3 = this.B;
                String str4 = this.D;
                if (!c.o(str3)) {
                    drawable3 = switchCompat2.getTrackDrawable();
                    i12 = Color.parseColor(str3);
                } else {
                    drawable3 = switchCompat2.getTrackDrawable();
                    i12 = androidx.core.content.a.getColor(context2, fd.a.light_greyOT);
                }
                drawable3.setTint(i12);
                if (!c.o(str4)) {
                    drawable = switchCompat2.getThumbDrawable();
                    i10 = Color.parseColor(str4);
                    drawable.setTint(i10);
                }
                drawable2 = switchCompat2.getThumbDrawable();
                i11 = androidx.core.content.a.getColor(context2, fd.a.contentTextColorOT);
            }
            Drawable drawable5 = drawable2;
            i10 = i11;
            drawable = drawable5;
            drawable.setTint(i10);
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating consent status " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void e0(JSONObject jSONObject, b bVar, CompoundButton compoundButton, boolean z10) {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f14390n.updatePurposeConsent(string, z10);
            d.b bVar2 = new d.b(7);
            bVar2.f10790b = string;
            bVar2.f10791c = z10 ? 1 : 0;
            d.a aVar = this.f14398v;
            if (aVar != null) {
                aVar.a(bVar2);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            Y(z10, bVar);
        } catch (JSONException e10) {
            OTLogger.a(6, "OTPCDetailsAdapter", "Error while updating consent status " + e10.getMessage());
        }
    }

    public final void L() {
        boolean z10;
        v vVar = this.f14384h;
        if (vVar == null || vVar.f14109a) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.E = z10;
    }

    @RequiresApi
    public final void O(@NonNull TextView textView, r.c cVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        textView.setText(cVar.f14003e);
        textView.setTextColor(Color.parseColor(cVar.f14001c));
        m mVar = cVar.f13999a;
        OTConfiguration oTConfiguration = this.f14382f;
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
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!c.o(mVar.f14060b)) {
            textView.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        if (!c.o(cVar.f14000b)) {
            textView.setTextAlignment(Integer.parseInt(cVar.f14000b));
        }
    }

    public final void P(@NonNull String str, @NonNull String str2, boolean z10, boolean z11) {
        int purposeLegitInterestLocal;
        boolean z12 = true;
        if (!z10) {
            ((g0) this.f14393q).M0(str, this.f14392p, false, z11);
        } else {
            int length = this.f14385i.length();
            int i10 = 0;
            for (int i11 = 0; i11 < this.f14385i.length(); i11++) {
                OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f14390n;
                JSONObject jSONObject = this.f14385i.getJSONObject(i11);
                if (!z11) {
                    purposeLegitInterestLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(jSONObject.optString("CustomGroupId", ""));
                } else if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(jSONObject.optString("CustomGroupId", "")) >= 0) {
                    purposeLegitInterestLocal = this.f14390n.getPurposeLegitInterestLocal(this.f14385i.getJSONObject(i11).optString("CustomGroupId", ""));
                } else {
                    length--;
                }
                i10 += purposeLegitInterestLocal;
            }
            if (!z11) {
                if (this.f14385i.length() == i10) {
                    ((g0) this.f14393q).M0(str, this.f14392p, true, false);
                }
            } else if (i10 == length) {
                ((g0) this.f14393q).M0(str, this.f14392p, true, true);
            }
        }
        Context context = this.f14391o;
        new JSONObject();
        f fVar = null;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (e.x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            z12 = false;
        }
        if (z12) {
            sharedPreferences = fVar;
        }
        new h.d(context, "OTT_DEFAULT_USER");
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!c.o(string)) {
            try {
                JSONObject jSONObject2 = new JSONObject(string);
                if (jSONObject2.has(str2)) {
                    jSONArray = new JSONArray(jSONObject2.get(str2).toString());
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e10.getMessage());
            }
        }
        OTLogger.a(4, "OTPCDetailsAdapter", "SDK Ids of  : " + str2 + " is " + jSONArray);
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            try {
                this.f14390n.updateSDKConsentStatus(jSONArray.get(i12).toString(), z10);
            } catch (JSONException e11) {
                OTLogger.a(6, "OneTrust", "Error in setting group sdk status " + e11.getMessage());
            }
        }
    }

    @RequiresApi
    public final void T(@NonNull b bVar) {
        try {
            w wVar = this.f14401y;
            if (wVar != null) {
                O(bVar.f14406g, wVar.f14118h);
                O(bVar.f14408i, this.f14401y.f14119i);
                a0(bVar.f14407h, this.f14401y.f14119i);
                O(bVar.f14404e, this.f14401y.f14120j);
                O(bVar.f14405f, this.f14401y.f14121k);
                O(bVar.f14409j, this.f14401y.f14122l);
                O(bVar.f14410k, this.f14401y.f14122l);
                String str = this.f14401y.f14112b;
                v.b.c(bVar.f14414o, str);
                if (bVar.getAdapterPosition() == 0) {
                    OTLogger.a(3, "OT_Automation", "setLineBreakColor PC Detail Subgroups List: " + str);
                }
                String str2 = this.f14401y.f14120j.f14003e;
                bVar.f14411l.setContentDescription(str2);
                bVar.f14413n.setContentDescription(str2);
                bVar.f14412m.setContentDescription(this.f14401y.f14121k.f14003e);
            }
        } catch (IllegalArgumentException e10) {
            OTLogger.a(6, "OneTrust", "Error while applying Styles to PC Details view, err : " + e10.getMessage());
        }
    }

    public final void U(@NonNull b bVar, int i10, JSONObject jSONObject) {
        bVar.f14412m.setOnClickListener(new c(this, jSONObject, i10, bVar));
        bVar.f14412m.setOnCheckedChangeListener(new d(this, jSONObject, bVar));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0058, code lost:
        if (b.c.o(r1) == false) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0086, code lost:
        if (b.c.o(r1) == false) goto L_0x0088;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0094, code lost:
        r6 = r6.getThumbDrawable();
        r7 = androidx.core.content.a.getColor(r7, fd.a.contentTextColorOT);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void V(@androidx.annotation.NonNull s.j.b r6, @androidx.annotation.NonNull org.json.JSONObject r7) {
        /*
            r5 = this;
            androidx.appcompat.widget.SwitchCompat r0 = r6.f14412m
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L_0x009f
            androidx.appcompat.widget.SwitchCompat r0 = r6.f14412m
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r1 = r5.f14390n
            java.lang.String r2 = "CustomGroupId"
            java.lang.String r3 = ""
            java.lang.String r4 = r7.optString(r2, r3)
            int r1 = r1.getPurposeLegitInterestLocal(r4)
            r4 = 1
            if (r1 != r4) goto L_0x001d
            r1 = 1
            goto L_0x001e
        L_0x001d:
            r1 = 0
        L_0x001e:
            r0.setChecked(r1)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r5.f14390n
            java.lang.String r7 = r7.optString(r2, r3)
            int r7 = r0.getPurposeLegitInterestLocal(r7)
            if (r7 != r4) goto L_0x005b
            android.content.Context r7 = r5.f14391o
            androidx.appcompat.widget.SwitchCompat r6 = r6.f14412m
            java.lang.String r0 = r5.B
            java.lang.String r1 = r5.C
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x0047
            android.graphics.drawable.Drawable r2 = r6.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x0054
        L_0x0047:
            android.graphics.drawable.Drawable r0 = r6.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r7, r2)
            r0.setTint(r2)
        L_0x0054:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x0094
            goto L_0x0088
        L_0x005b:
            android.content.Context r7 = r5.f14391o
            androidx.appcompat.widget.SwitchCompat r6 = r6.f14412m
            java.lang.String r0 = r5.B
            java.lang.String r1 = r5.D
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x0075
            android.graphics.drawable.Drawable r2 = r6.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x0082
        L_0x0075:
            android.graphics.drawable.Drawable r0 = r6.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r7, r2)
            r0.setTint(r2)
        L_0x0082:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x0094
        L_0x0088:
            android.graphics.drawable.Drawable r6 = r6.getThumbDrawable()
            int r7 = android.graphics.Color.parseColor(r1)
        L_0x0090:
            r6.setTint(r7)
            goto L_0x009f
        L_0x0094:
            android.graphics.drawable.Drawable r6 = r6.getThumbDrawable()
            int r0 = fd.a.contentTextColorOT
            int r7 = androidx.core.content.a.getColor(r7, r0)
            goto L_0x0090
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.j.V(s.j$b, org.json.JSONObject):void");
    }

    public final void W(@NonNull b bVar, @NonNull JSONObject jSONObject, @NonNull String str) {
        if (this.f14402z != null) {
            k kVar = new k();
            if (!c.o(str)) {
                N(bVar.f14408i, 0, (View) null);
            } else {
                N(bVar.f14408i, 8, (View) null);
            }
            if (!this.f14400x.equalsIgnoreCase("user_friendly")) {
                if (this.f14400x.equalsIgnoreCase("legal")) {
                    if (!jSONObject.getString("Type").equals("COOKIE")) {
                        kVar.l(this.f14391o, bVar.f14408i, this.f14399w);
                        return;
                    }
                } else if (!this.f14402z.isNull(this.f14400x) && !c.o(this.f14400x)) {
                    return;
                }
            }
            kVar.l(this.f14391o, bVar.f14408i, str);
        }
    }

    public final void X(@NonNull b bVar, @NonNull JSONObject jSONObject, boolean z10) {
        boolean z11;
        TextView textView;
        if (this.f14389m.booleanValue()) {
            N(bVar.f14406g, 0, bVar.f14414o);
            String optString = jSONObject.optString("Type");
            if (!jSONObject.optString("Status").contains("always") && !c.w(optString) && !c.u(optString)) {
                if (!this.f14395s || ((!this.f14386j.equals("IAB2_PURPOSE") && !this.f14386j.equals("IAB2V2_PURPOSE")) || !this.f14387k.booleanValue())) {
                    N(bVar.f14412m, 8, (View) null);
                    N(bVar.f14405f, 8, (View) null);
                } else {
                    N(bVar.f14412m, 0, (View) null);
                    N(bVar.f14405f, 0, (View) null);
                }
                if (!this.A.f15652a.getString("Status").contains("always") || !jSONObject.getString("Type").equals("COOKIE")) {
                    if (!this.f14397u) {
                        N(bVar.f14411l, 8, (View) null);
                        N(bVar.f14404e, 8, (View) null);
                        N(bVar.f14409j, 8, (View) null);
                        textView = bVar.f14410k;
                    } else if (this.f14396t) {
                        N(bVar.f14411l, 0, (View) null);
                        textView = bVar.f14409j;
                    } else {
                        N(bVar.f14411l, 8, (View) null);
                        N(bVar.f14409j, 8, (View) null);
                        N(bVar.f14413n, 0, (View) null);
                        N(bVar.f14410k, 8, (View) null);
                    }
                    N(textView, 8, (View) null);
                } else if (this.f14396t) {
                    N(bVar.f14411l, 8, (View) null);
                    N(bVar.f14409j, 0, (View) null);
                } else {
                    N(bVar.f14411l, 8, (View) null);
                    N(bVar.f14409j, 8, (View) null);
                    N(bVar.f14410k, 0, (View) null);
                }
                textView = bVar.f14404e;
                N(textView, 8, (View) null);
            } else if (this.f14396t) {
                N(bVar.f14411l, 8, (View) null);
                N(bVar.f14412m, 8, (View) null);
                N(bVar.f14404e, 0, (View) null);
                N(bVar.f14405f, 8, (View) null);
                N(bVar.f14409j, 0, (View) null);
            } else {
                N(bVar.f14411l, 8, (View) null);
                N(bVar.f14409j, 8, (View) null);
                N(bVar.f14410k, 0, (View) null);
                N(bVar.f14404e, 8, (View) null);
            }
            if (this.f14388l.booleanValue()) {
                if (z10) {
                    String optString2 = jSONObject.optString("CustomGroupId", "");
                    if (optString2.startsWith("IABV2_") || optString2.startsWith("IAB2V2_")) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11 && this.f14387k.booleanValue()) {
                        N(bVar.f14412m, 0, (View) null);
                        N(bVar.f14405f, 0, (View) null);
                    }
                }
                N(bVar.f14412m, 8, (View) null);
                N(bVar.f14405f, 8, (View) null);
            } else {
                N(bVar.f14411l, 8, (View) null);
                N(bVar.f14412m, 8, (View) null);
                N(bVar.f14405f, 8, (View) null);
                N(bVar.f14404e, 8, (View) null);
                N(bVar.f14409j, 8, (View) null);
                N(bVar.f14410k, 8, (View) null);
                N(bVar.f14413n, 8, (View) null);
            }
            try {
                k kVar = new k();
                d dVar = this.A;
                String f10 = kVar.f(dVar.f15660i, this.f14383g, jSONObject, dVar.f15662k, dVar.f15661j);
                if (!c.o(f10)) {
                    bVar.f14407h.setText(f10);
                    N(bVar.f14407h, 0, (View) null);
                    return;
                }
                N(bVar.f14407h, 8, (View) null);
            } catch (JSONException e10) {
                OTLogger.a(6, "OTPCDetailsAdapter", "Error on displaying vendor count on pc details page. Error = " + e10.getMessage());
            }
        } else {
            N(bVar.f14406g, 8, (View) null);
            N(bVar.f14408i, 8, (View) null);
            N(bVar.f14411l, 8, (View) null);
            N(bVar.f14412m, 8, (View) null);
            N(bVar.f14405f, 8, (View) null);
            N(bVar.f14404e, 8, (View) null);
            N(bVar.f14409j, 8, (View) null);
            N(bVar.f14410k, 8, (View) null);
            N(bVar.f14413n, 8, (View) null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005b, code lost:
        if (b.c.o(r1) == false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0069, code lost:
        r5.getThumbDrawable().setTint(androidx.core.content.a.getColor(r4, fd.a.contentTextColorOT));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x002d, code lost:
        if (b.c.o(r1) == false) goto L_0x005d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Y(boolean r4, @androidx.annotation.NonNull s.j.b r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L_0x0030
            android.content.Context r4 = r3.f14391o
            androidx.appcompat.widget.SwitchCompat r5 = r5.f14413n
            java.lang.String r0 = r3.B
            java.lang.String r1 = r3.C
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x001c
            android.graphics.drawable.Drawable r2 = r5.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x0029
        L_0x001c:
            android.graphics.drawable.Drawable r0 = r5.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r4, r2)
            r0.setTint(r2)
        L_0x0029:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x0069
            goto L_0x005d
        L_0x0030:
            android.content.Context r4 = r3.f14391o
            androidx.appcompat.widget.SwitchCompat r5 = r5.f14413n
            java.lang.String r0 = r3.B
            java.lang.String r1 = r3.D
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x004a
            android.graphics.drawable.Drawable r2 = r5.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x0057
        L_0x004a:
            android.graphics.drawable.Drawable r0 = r5.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r4, r2)
            r0.setTint(r2)
        L_0x0057:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x0069
        L_0x005d:
            android.graphics.drawable.Drawable r4 = r5.getThumbDrawable()
            int r5 = android.graphics.Color.parseColor(r1)
            r4.setTint(r5)
            goto L_0x0076
        L_0x0069:
            android.graphics.drawable.Drawable r5 = r5.getThumbDrawable()
            int r0 = fd.a.contentTextColorOT
            int r4 = androidx.core.content.a.getColor(r4, r0)
            r5.setTint(r4)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.j.Y(boolean, s.j$b):void");
    }

    @RequiresApi
    public final void a0(@NonNull TextView textView, r.c cVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        textView.setTextColor(Color.parseColor(cVar.f14001c));
        m mVar = cVar.f13999a;
        OTConfiguration oTConfiguration = this.f14382f;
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
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!c.o(mVar.f14060b)) {
            textView.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        if (!c.o(cVar.f14000b)) {
            textView.setTextAlignment(Integer.parseInt(cVar.f14000b));
        }
    }

    public final void c0(@NonNull b bVar, int i10, @NonNull JSONObject jSONObject) {
        bVar.f14411l.setOnClickListener(new e(this, i10, bVar));
        bVar.f14413n.setOnClickListener(new f(this, i10, bVar));
        bVar.f14403d.setOnClickListener(new g(this, jSONObject));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0053, code lost:
        if (b.c.o(r1) == false) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0082, code lost:
        if (b.c.o(r1) == false) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00cf, code lost:
        if (b.c.o(r1) == false) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00fd, code lost:
        if (b.c.o(r1) == false) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x010b, code lost:
        r8 = r8.getThumbDrawable();
        r9 = androidx.core.content.a.getColor(r9, fd.a.contentTextColorOT);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0(@androidx.annotation.NonNull s.j.b r8, @androidx.annotation.NonNull org.json.JSONObject r9) {
        /*
            r7 = this;
            boolean r0 = r7.f14396t
            r1 = 0
            java.lang.String r2 = ""
            java.lang.String r3 = "CustomGroupId"
            r4 = 1
            if (r0 == 0) goto L_0x0086
            androidx.appcompat.widget.SwitchCompat r0 = r8.f14411l
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r5 = r7.f14390n
            java.lang.String r6 = r9.optString(r3, r2)
            int r5 = r5.getPurposeConsentLocal(r6)
            if (r5 != r4) goto L_0x0019
            r1 = 1
        L_0x0019:
            r0.setChecked(r1)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r7.f14390n
            java.lang.String r9 = r9.optString(r3, r2)
            int r9 = r0.getPurposeConsentLocal(r9)
            if (r9 != r4) goto L_0x0057
            android.content.Context r9 = r7.f14391o
            androidx.appcompat.widget.SwitchCompat r8 = r8.f14411l
            java.lang.String r0 = r7.B
            java.lang.String r1 = r7.C
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x0042
            android.graphics.drawable.Drawable r2 = r8.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x004f
        L_0x0042:
            android.graphics.drawable.Drawable r0 = r8.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r9, r2)
            r0.setTint(r2)
        L_0x004f:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x010b
            goto L_0x00ff
        L_0x0057:
            android.content.Context r9 = r7.f14391o
            androidx.appcompat.widget.SwitchCompat r8 = r8.f14411l
            java.lang.String r0 = r7.B
            java.lang.String r1 = r7.D
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x0071
            android.graphics.drawable.Drawable r2 = r8.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x007e
        L_0x0071:
            android.graphics.drawable.Drawable r0 = r8.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r9, r2)
            r0.setTint(r2)
        L_0x007e:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x010b
            goto L_0x00ff
        L_0x0086:
            androidx.appcompat.widget.SwitchCompat r0 = r8.f14413n
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r5 = r7.f14390n
            java.lang.String r6 = r9.optString(r3, r2)
            int r5 = r5.getPurposeConsentLocal(r6)
            if (r5 != r4) goto L_0x0095
            r1 = 1
        L_0x0095:
            r0.setChecked(r1)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r7.f14390n
            java.lang.String r9 = r9.optString(r3, r2)
            int r9 = r0.getPurposeConsentLocal(r9)
            if (r9 != r4) goto L_0x00d2
            android.content.Context r9 = r7.f14391o
            androidx.appcompat.widget.SwitchCompat r8 = r8.f14413n
            java.lang.String r0 = r7.B
            java.lang.String r1 = r7.C
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x00be
            android.graphics.drawable.Drawable r2 = r8.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x00cb
        L_0x00be:
            android.graphics.drawable.Drawable r0 = r8.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r9, r2)
            r0.setTint(r2)
        L_0x00cb:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x010b
            goto L_0x00ff
        L_0x00d2:
            android.content.Context r9 = r7.f14391o
            androidx.appcompat.widget.SwitchCompat r8 = r8.f14413n
            java.lang.String r0 = r7.B
            java.lang.String r1 = r7.D
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x00ec
            android.graphics.drawable.Drawable r2 = r8.getTrackDrawable()
            int r0 = android.graphics.Color.parseColor(r0)
            r2.setTint(r0)
            goto L_0x00f9
        L_0x00ec:
            android.graphics.drawable.Drawable r0 = r8.getTrackDrawable()
            int r2 = fd.a.light_greyOT
            int r2 = androidx.core.content.a.getColor(r9, r2)
            r0.setTint(r2)
        L_0x00f9:
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x010b
        L_0x00ff:
            android.graphics.drawable.Drawable r8 = r8.getThumbDrawable()
            int r9 = android.graphics.Color.parseColor(r1)
        L_0x0107:
            r8.setTint(r9)
            goto L_0x0116
        L_0x010b:
            android.graphics.drawable.Drawable r8 = r8.getThumbDrawable()
            int r0 = fd.a.contentTextColorOT
            int r9 = androidx.core.content.a.getColor(r9, r0)
            goto L_0x0107
        L_0x0116:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.j.d0(s.j$b, org.json.JSONObject):void");
    }

    public final void f0(@NonNull b bVar, JSONObject jSONObject) {
        bVar.f14411l.setOnCheckedChangeListener(new h(this, jSONObject, bVar));
        bVar.f14413n.setOnCheckedChangeListener(new i(this, jSONObject, bVar));
    }

    public int getItemCount() {
        JSONArray jSONArray = this.f14385i;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c3 A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c9 A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00da A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00f2 A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0119 A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0145 A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x014b A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01a7 A[Catch:{ JSONException -> 0x01b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.f0 r12, int r13) {
        /*
            r11 = this;
            java.lang.String r0 = "DescriptionLegal"
            java.lang.String r1 = "Type"
            java.lang.String r2 = "HasLegIntOptOut"
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            java.lang.String r4 = "OTT_DEFAULT_USER"
            s.j$b r12 = (s.j.b) r12
            r5 = 0
            r12.setIsRecyclable(r5)
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r6 = r11.f14390n     // Catch:{ JSONException -> 0x01b2 }
            org.json.JSONObject r6 = r6.getPreferenceCenterData()     // Catch:{ JSONException -> 0x01b2 }
            r11.f14402z = r6     // Catch:{ JSONException -> 0x01b2 }
            android.content.Context r6 = r11.f14391o     // Catch:{ JSONException -> 0x01b2 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x01b2 }
            r7.<init>()     // Catch:{ JSONException -> 0x01b2 }
            r7.append(r3)     // Catch:{ JSONException -> 0x01b2 }
            r7.append(r4)     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r7 = r7.toString()     // Catch:{ JSONException -> 0x01b2 }
            android.content.SharedPreferences r7 = r6.getSharedPreferences(r7, r5)     // Catch:{ JSONException -> 0x01b2 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x01b2 }
            r8.<init>()     // Catch:{ JSONException -> 0x01b2 }
            r8.append(r3)     // Catch:{ JSONException -> 0x01b2 }
            r8.append(r4)     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r3 = r8.toString()     // Catch:{ JSONException -> 0x01b2 }
            android.content.SharedPreferences r3 = r6.getSharedPreferences(r3, r5)     // Catch:{ JSONException -> 0x01b2 }
            java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r8 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r3 = r3.getString(r8, r4)     // Catch:{ JSONException -> 0x01b2 }
            boolean r3 = e.x.v(r3, r5)     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r4 = ""
            r8 = 1
            r9 = 0
            if (r3 == 0) goto L_0x0063
            java.lang.String r3 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r3 = r7.getString(r3, r4)     // Catch:{ JSONException -> 0x01b2 }
            h.f r10 = new h.f     // Catch:{ JSONException -> 0x01b2 }
            r10.<init>(r6, r7, r3)     // Catch:{ JSONException -> 0x01b2 }
            r3 = 1
            goto L_0x0065
        L_0x0063:
            r10 = r9
            r3 = 0
        L_0x0065:
            if (r3 == 0) goto L_0x0068
            r7 = r10
        L_0x0068:
            java.lang.String r3 = "OT_TEMPLATE_TYPE"
            java.lang.String r3 = r7.getString(r3, r4)     // Catch:{ JSONException -> 0x01b2 }
            boolean r6 = b.c.o(r3)     // Catch:{ JSONException -> 0x01b2 }
            if (r6 == 0) goto L_0x0075
            goto L_0x0076
        L_0x0075:
            r4 = r3
        L_0x0076:
            java.lang.String r3 = "IAB2"
            boolean r3 = r3.equalsIgnoreCase(r4)     // Catch:{ JSONException -> 0x01b2 }
            if (r3 != 0) goto L_0x0089
            java.lang.String r3 = "IAB2V2"
            boolean r3 = r3.equalsIgnoreCase(r4)     // Catch:{ JSONException -> 0x01b2 }
            if (r3 == 0) goto L_0x0087
            goto L_0x0089
        L_0x0087:
            r3 = 0
            goto L_0x008a
        L_0x0089:
            r3 = 1
        L_0x008a:
            r11.f14396t = r3     // Catch:{ JSONException -> 0x01b2 }
            r11.T(r12)     // Catch:{ JSONException -> 0x01b2 }
            org.json.JSONArray r3 = r11.f14385i     // Catch:{ JSONException -> 0x01b2 }
            int r4 = r12.getAdapterPosition()     // Catch:{ JSONException -> 0x01b2 }
            org.json.JSONObject r3 = r3.getJSONObject(r4)     // Catch:{ JSONException -> 0x01b2 }
            boolean r4 = r3.optBoolean(r2, r5)     // Catch:{ JSONException -> 0x01b2 }
            r11.f14395s = r4     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r4 = "HasConsentOptOut"
            boolean r4 = r3.optBoolean(r4, r5)     // Catch:{ JSONException -> 0x01b2 }
            r11.f14397u = r4     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r4 = r3.getString(r1)     // Catch:{ JSONException -> 0x01b2 }
            r11.f14386j = r4     // Catch:{ JSONException -> 0x01b2 }
            boolean r2 = r3.optBoolean(r2, r5)     // Catch:{ JSONException -> 0x01b2 }
            boolean r4 = r11.f14396t     // Catch:{ JSONException -> 0x01b2 }
            r6 = 8
            if (r4 == 0) goto L_0x00c9
            java.lang.String r1 = r3.getString(r1)     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r4 = "IAB"
            boolean r1 = r1.contains(r4)     // Catch:{ JSONException -> 0x01b2 }
            if (r1 == 0) goto L_0x00c9
            android.widget.TextView r1 = r12.f14405f     // Catch:{ JSONException -> 0x01b2 }
            N(r1, r5, r9)     // Catch:{ JSONException -> 0x01b2 }
            goto L_0x00ce
        L_0x00c9:
            android.widget.TextView r1 = r12.f14405f     // Catch:{ JSONException -> 0x01b2 }
            N(r1, r6, r9)     // Catch:{ JSONException -> 0x01b2 }
        L_0x00ce:
            java.lang.String r1 = "GroupNameMobile"
            java.lang.String r1 = r3.optString(r1)     // Catch:{ JSONException -> 0x01b2 }
            boolean r4 = b.c.o(r1)     // Catch:{ JSONException -> 0x01b2 }
            if (r4 == 0) goto L_0x00e0
            java.lang.String r1 = "GroupName"
            java.lang.String r1 = r3.optString(r1)     // Catch:{ JSONException -> 0x01b2 }
        L_0x00e0:
            android.widget.TextView r4 = r12.f14406g     // Catch:{ JSONException -> 0x01b2 }
            r4.setText(r1)     // Catch:{ JSONException -> 0x01b2 }
            android.widget.TextView r4 = r12.f14406g     // Catch:{ JSONException -> 0x01b2 }
            androidx.core.view.n0.w0(r4, r8)     // Catch:{ JSONException -> 0x01b2 }
            android.content.Context r4 = r11.f14391o     // Catch:{ JSONException -> 0x01b2 }
            boolean r4 = v.b.h(r4)     // Catch:{ JSONException -> 0x01b2 }
            if (r4 == 0) goto L_0x010d
            android.content.Context r4 = r11.f14391o     // Catch:{ JSONException -> 0x01b2 }
            android.widget.LinearLayout r7 = r12.f14415p     // Catch:{ JSONException -> 0x01b2 }
            int r8 = fd.d.consent_toggle     // Catch:{ JSONException -> 0x01b2 }
            v.b.b(r4, r1, r7, r8)     // Catch:{ JSONException -> 0x01b2 }
            android.content.Context r4 = r11.f14391o     // Catch:{ JSONException -> 0x01b2 }
            android.widget.LinearLayout r7 = r12.f14415p     // Catch:{ JSONException -> 0x01b2 }
            int r8 = fd.d.legitInt_toggle     // Catch:{ JSONException -> 0x01b2 }
            v.b.b(r4, r1, r7, r8)     // Catch:{ JSONException -> 0x01b2 }
            android.content.Context r4 = r11.f14391o     // Catch:{ JSONException -> 0x01b2 }
            android.widget.LinearLayout r7 = r12.f14415p     // Catch:{ JSONException -> 0x01b2 }
            int r8 = fd.d.consent_toggle_non_iab     // Catch:{ JSONException -> 0x01b2 }
            v.b.b(r4, r1, r7, r8)     // Catch:{ JSONException -> 0x01b2 }
        L_0x010d:
            java.lang.String r1 = "GroupDescription"
            java.lang.String r1 = r3.optString(r1)     // Catch:{ JSONException -> 0x01b2 }
            boolean r4 = r3.has(r0)     // Catch:{ JSONException -> 0x01b2 }
            if (r4 == 0) goto L_0x011f
            java.lang.String r0 = r3.getString(r0)     // Catch:{ JSONException -> 0x01b2 }
            r11.f14399w = r0     // Catch:{ JSONException -> 0x01b2 }
        L_0x011f:
            r.w r0 = r11.f14401y     // Catch:{ JSONException -> 0x01b2 }
            r.c r0 = r0.f14122l     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r0 = r0.f14003e     // Catch:{ JSONException -> 0x01b2 }
            android.widget.TextView r4 = r12.f14409j     // Catch:{ JSONException -> 0x01b2 }
            r4.setText(r0)     // Catch:{ JSONException -> 0x01b2 }
            android.widget.TextView r4 = r12.f14410k     // Catch:{ JSONException -> 0x01b2 }
            r4.setText(r0)     // Catch:{ JSONException -> 0x01b2 }
            r11.W(r12, r3, r1)     // Catch:{ JSONException -> 0x01b2 }
            r11.d0(r12, r3)     // Catch:{ JSONException -> 0x01b2 }
            r11.c0(r12, r13, r3)     // Catch:{ JSONException -> 0x01b2 }
            r11.f0(r12, r3)     // Catch:{ JSONException -> 0x01b2 }
            r11.V(r12, r3)     // Catch:{ JSONException -> 0x01b2 }
            r11.U(r12, r13, r3)     // Catch:{ JSONException -> 0x01b2 }
            boolean r13 = r11.f14394r     // Catch:{ JSONException -> 0x01b2 }
            if (r13 == 0) goto L_0x014b
            android.widget.TextView r13 = r12.f14408i     // Catch:{ JSONException -> 0x01b2 }
            N(r13, r5, r9)     // Catch:{ JSONException -> 0x01b2 }
            goto L_0x0150
        L_0x014b:
            android.widget.TextView r13 = r12.f14408i     // Catch:{ JSONException -> 0x01b2 }
            N(r13, r6, r9)     // Catch:{ JSONException -> 0x01b2 }
        L_0x0150:
            r11.X(r12, r3, r2)     // Catch:{ JSONException -> 0x01b2 }
            android.widget.TextView r13 = r12.f14409j     // Catch:{ JSONException -> 0x01b2 }
            android.widget.TextView r1 = r12.f14404e     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r2 = "Status"
            java.lang.String r2 = r3.optString(r2)     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r4 = "always"
            boolean r2 = r2.contains(r4)     // Catch:{ JSONException -> 0x01b2 }
            if (r2 == 0) goto L_0x0171
            boolean r0 = b.c.o(r0)     // Catch:{ JSONException -> 0x01b2 }
            if (r0 == 0) goto L_0x0171
            r13.setVisibility(r6)     // Catch:{ JSONException -> 0x01b2 }
            r1.setVisibility(r6)     // Catch:{ JSONException -> 0x01b2 }
        L_0x0171:
            org.json.JSONObject r13 = r11.f14402z     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r0 = "IsIabEnabled"
            boolean r13 = r13.optBoolean(r0, r5)     // Catch:{ JSONException -> 0x01b2 }
            if (r13 == 0) goto L_0x0198
            java.lang.String r13 = "IsIabPurpose"
            boolean r13 = r3.optBoolean(r13, r5)     // Catch:{ JSONException -> 0x01b2 }
            if (r13 == 0) goto L_0x0198
            v.d r13 = r11.A     // Catch:{ JSONException -> 0x01b2 }
            java.lang.String r13 = r13.f15662k     // Catch:{ JSONException -> 0x01b2 }
            boolean r13 = b.c.s(r13)     // Catch:{ JSONException -> 0x01b2 }
            if (r13 == 0) goto L_0x0198
            boolean r13 = n.k.z(r3)     // Catch:{ JSONException -> 0x01b2 }
            if (r13 == 0) goto L_0x0198
            android.widget.TextView r13 = r12.f14403d     // Catch:{ JSONException -> 0x01b2 }
            N(r13, r5, r9)     // Catch:{ JSONException -> 0x01b2 }
        L_0x0198:
            r.w r13 = r11.f14401y     // Catch:{ JSONException -> 0x01b2 }
            r.o r13 = r13.f14125o     // Catch:{ JSONException -> 0x01b2 }
            r.c r13 = r13.f14064a     // Catch:{ JSONException -> 0x01b2 }
            android.widget.TextView r0 = r12.f14403d     // Catch:{ JSONException -> 0x01b2 }
            r11.O(r0, r13)     // Catch:{ JSONException -> 0x01b2 }
            boolean r13 = r11.E     // Catch:{ JSONException -> 0x01b2 }
            if (r13 == 0) goto L_0x01ce
            android.widget.TextView r12 = r12.f14403d     // Catch:{ JSONException -> 0x01b2 }
            int r13 = r12.getPaintFlags()     // Catch:{ JSONException -> 0x01b2 }
            r13 = r13 | r6
            r12.setPaintFlags(r13)     // Catch:{ JSONException -> 0x01b2 }
            goto L_0x01ce
        L_0x01b2:
            r12 = move-exception
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "error while rendering purpose items in Vendor detail screen "
            r13.append(r0)
            java.lang.String r12 = r12.getMessage()
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r13 = 6
            java.lang.String r0 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r0, r12)
        L_0x01ce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.j.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$f0, int):void");
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_preference_center_details_item, viewGroup, false));
    }
}
