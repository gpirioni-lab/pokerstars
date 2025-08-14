package s;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import d.b;
import fd.d;
import h.e;
import h.f;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.m;
import r.x;
import u.g0;
import v.c;

public class n extends RecyclerView.h<a> implements l.a {

    /* renamed from: f  reason: collision with root package name */
    public final l.a f14455f;

    /* renamed from: g  reason: collision with root package name */
    public final OTConfiguration f14456g;

    /* renamed from: h  reason: collision with root package name */
    public OTPublishersHeadlessSDK f14457h;

    /* renamed from: i  reason: collision with root package name */
    public JSONArray f14458i;

    /* renamed from: j  reason: collision with root package name */
    public Context f14459j;

    /* renamed from: k  reason: collision with root package name */
    public final d.a f14460k;

    /* renamed from: l  reason: collision with root package name */
    public g0 f14461l;

    /* renamed from: m  reason: collision with root package name */
    public x f14462m;

    /* renamed from: n  reason: collision with root package name */
    public String f14463n;

    /* renamed from: o  reason: collision with root package name */
    public String f14464o;

    /* renamed from: p  reason: collision with root package name */
    public String f14465p;

    /* renamed from: q  reason: collision with root package name */
    public final c f14466q;

    /* renamed from: r  reason: collision with root package name */
    public final k f14467r = new k();

    /* renamed from: s  reason: collision with root package name */
    public final JSONObject f14468s;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14469d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f14470e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f14471f;

        /* renamed from: g  reason: collision with root package name */
        public SwitchCompat f14472g;

        /* renamed from: h  reason: collision with root package name */
        public ImageView f14473h;

        /* renamed from: i  reason: collision with root package name */
        public View f14474i;

        public a(View view) {
            super(view);
            this.f14469d = (TextView) view.findViewById(d.group_name);
            this.f14470e = (TextView) view.findViewById(d.group_vendor_count);
            this.f14472g = (SwitchCompat) view.findViewById(d.consent_switch);
            this.f14471f = (TextView) view.findViewById(d.alwaysActiveText);
            this.f14474i = view.findViewById(d.view3);
            this.f14473h = (ImageView) view.findViewById(d.show_more);
        }
    }

    public n(@NonNull Context context, @NonNull c cVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull d.a aVar, @Nullable l.a aVar2, @Nullable OTConfiguration oTConfiguration) {
        f fVar;
        JSONObject jSONObject;
        this.f14466q = cVar;
        this.f14458i = cVar.n();
        this.f14459j = context;
        this.f14457h = oTPublishersHeadlessSDK;
        this.f14460k = aVar;
        this.f14455f = aVar2;
        this.f14462m = cVar.a();
        this.f14456g = oTConfiguration;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (e.x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        String string = (z10 ? fVar : sharedPreferences).getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
        if (!b.c.o(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e10.getMessage());
            }
            this.f14468s = jSONObject;
        }
        jSONObject = new JSONObject();
        this.f14468s = jSONObject;
    }

    /* access modifiers changed from: private */
    public void H(int i10, JSONObject jSONObject, View view) {
        if (!this.f14461l.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putString("SUBGROUP_ARRAY", jSONObject.toString());
            if (jSONObject.has("SubGroups")) {
                bundle.putInt("PARENT_POSITION", i10);
            }
            bundle.putString("sdkLevelOptOutShow", this.f14466q.H);
            this.f14461l.setArguments(bundle);
            this.f14461l.show(((s) this.f14459j).getSupportFragmentManager(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        }
    }

    /* access modifiers changed from: private */
    public void K(JSONObject jSONObject, a aVar, CompoundButton compoundButton, boolean z10) {
        try {
            String string = jSONObject.getString("CustomGroupId");
            this.f14457h.updatePurposeConsent(string, z10);
            OTLogger.a(3, "OTPCGroupsAdapter", "updated consent of group : " + string + ":" + this.f14457h.getPurposeConsentLocal(string));
            b bVar = new b(7);
            bVar.f10790b = string;
            bVar.f10791c = z10 ? 1 : 0;
            d.a aVar2 = this.f14460k;
            if (aVar2 != null) {
                aVar2.a(bVar);
            } else {
                OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
            }
            if (z10) {
                P(aVar.f14472g);
            } else {
                J(aVar.f14472g);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while updating parent " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void L(JSONObject jSONObject, a aVar, String str, View view) {
        try {
            if (jSONObject.has("SubGroups")) {
                JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
                boolean isChecked = aVar.f14472g.isChecked();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                    String string = jSONObject2.getString("CustomGroupId");
                    if (jSONObject2.optBoolean("HasConsentOptOut", false)) {
                        N(isChecked, string);
                        this.f14457h.updatePurposeConsent(string, isChecked);
                    }
                }
            }
            N(aVar.f14472g.isChecked(), str);
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error in setting subgroup consent parent " + e10.getMessage());
        }
    }

    @RequiresApi
    @SuppressLint({"WrongConstant"})
    public final void I(@NonNull TextView textView, String str, n.a aVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        textView.setText(str);
        textView.setTextColor(Color.parseColor(aVar.c()));
        if (!b.c.o(aVar.f12424o)) {
            textView.setTextSize(Float.parseFloat(aVar.f12424o));
        }
        k.t(textView, aVar.f12423n);
        textView.setVisibility(aVar.f12422m);
        m mVar = aVar.f14037a;
        OTConfiguration oTConfiguration = this.f14456g;
        String str2 = mVar.f14062d;
        if (b.c.o(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!b.c.o(mVar.f14059a)) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(textView.getTypeface(), i10);
            }
            textView.setTypeface(typeface);
            return;
        }
        textView.setTypeface(otTypeFaceMap);
    }

    public final void J(@NonNull SwitchCompat switchCompat) {
        Context context = this.f14459j;
        String str = this.f14463n;
        String str2 = this.f14465p;
        if (!b.c.o(str)) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        } else {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(context, fd.a.light_greyOT));
        }
        switchCompat.getThumbDrawable().setTint(!b.c.o(str2) ? Color.parseColor(str2) : androidx.core.content.a.getColor(context, fd.a.contentTextColorOT));
    }

    @RequiresApi
    /* renamed from: M */
    public void onBindViewHolder(@NonNull a aVar, int i10) {
        boolean z10;
        try {
            int adapterPosition = aVar.getAdapterPosition();
            JSONObject jSONObject = this.f14458i.getJSONObject(adapterPosition);
            x xVar = this.f14462m;
            this.f14463n = xVar.f14131e;
            this.f14464o = xVar.f14129c;
            this.f14465p = xVar.f14130d;
            String str = this.f14466q.f15644s;
            if (!b.c.o(str)) {
                k.s(aVar.f14473h, str);
            }
            int i11 = 0;
            boolean optBoolean = jSONObject.optBoolean("HasConsentOptOut", false);
            String string = jSONObject.getString("CustomGroupId");
            n.a aVar2 = this.f14466q.f15648w;
            I(aVar.f14471f, aVar2.a(), aVar2);
            I(aVar.f14469d, this.f14467r.g(jSONObject), this.f14466q.f15649x);
            k kVar = this.f14467r;
            c cVar = this.f14466q;
            String f10 = kVar.f(cVar.O, this.f14468s, jSONObject, cVar.M, cVar.L);
            if (!b.c.o(f10)) {
                aVar.f14470e.setVisibility(0);
                O(aVar.f14470e, f10, this.f14466q.f15650y);
            } else {
                aVar.f14470e.setText("");
                aVar.f14470e.setVisibility(8);
            }
            v.b.c(aVar.f14474i, this.f14466q.f15645t);
            if (aVar.getAdapterPosition() == 0) {
                OTLogger.a(3, "OT_Automation", "setLineBreakColor PC List: " + this.f14466q.f15645t);
            }
            if (this.f14458i.getJSONObject(adapterPosition).getString("Status").contains("always")) {
                aVar.f14472g.setVisibility(8);
                aVar.f14471f.setVisibility(0);
            } else {
                aVar.f14471f.setVisibility(4);
                if (optBoolean) {
                    aVar.f14472g.setVisibility(0);
                } else {
                    aVar.f14472g.setVisibility(8);
                }
            }
            aVar.f14472g.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) null);
            aVar.f14472g.setOnClickListener((View.OnClickListener) null);
            aVar.f14472g.setContentDescription(this.f14466q.I);
            aVar.f14469d.setLabelFor(d.consent_switch);
            SwitchCompat switchCompat = aVar.f14472g;
            boolean z11 = true;
            if (this.f14457h.getPurposeConsentLocal(string) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            switchCompat.setChecked(z10);
            if (this.f14457h.getPurposeConsentLocal(string) == 1) {
                P(aVar.f14472g);
            } else {
                J(aVar.f14472g);
            }
            aVar.f14472g.setOnClickListener(new k(this, jSONObject, aVar, string));
            aVar.f14472g.setOnCheckedChangeListener(new l(this, jSONObject, aVar));
            d.a aVar3 = this.f14460k;
            OTConfiguration oTConfiguration = this.f14456g;
            c cVar2 = this.f14466q;
            g0 g0Var = new g0();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            g0Var.setArguments(bundle);
            g0Var.Q0 = aVar3;
            g0Var.f15135c1 = oTConfiguration;
            g0Var.f15137e1 = cVar2;
            this.f14461l = g0Var;
            g0Var.f15159x0 = this;
            g0Var.f15158w0 = this.f14457h;
            aVar.itemView.setOnClickListener(new m(this, adapterPosition, jSONObject));
            View view = aVar.f14474i;
            if (i10 == this.f14458i.length() - 1) {
                z11 = false;
            }
            if (!z11) {
                i11 = 8;
            }
            view.setVisibility(i11);
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error in rendering groups " + e10.getMessage());
        }
    }

    public final void N(boolean z10, @NonNull String str) {
        f fVar;
        boolean z11;
        Context context = this.f14459j;
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (e.x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        new e(context);
        String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
        JSONArray jSONArray = new JSONArray();
        if (!b.c.o(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has(str)) {
                    jSONArray = new JSONArray(jSONObject.get(str).toString());
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e10.getMessage());
            }
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            this.f14457h.updateSDKConsentStatus(jSONArray.get(i10).toString(), z10);
        }
    }

    @RequiresApi
    @SuppressLint({"WrongConstant"})
    public final void O(@NonNull TextView textView, String str, n.a aVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        textView.setText(str);
        textView.setTextColor(Color.parseColor(aVar.c()));
        if (!b.c.o(aVar.f12424o)) {
            textView.setTextSize(Float.parseFloat(aVar.f12424o));
        }
        k.t(textView, aVar.f12423n);
        m mVar = aVar.f14037a;
        OTConfiguration oTConfiguration = this.f14456g;
        String str2 = mVar.f14062d;
        if (b.c.o(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!b.c.o(mVar.f14059a)) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(textView.getTypeface(), i10);
            }
            textView.setTypeface(typeface);
            return;
        }
        textView.setTypeface(otTypeFaceMap);
    }

    public final void P(@NonNull SwitchCompat switchCompat) {
        Context context = this.f14459j;
        String str = this.f14463n;
        String str2 = this.f14464o;
        if (!b.c.o(str)) {
            switchCompat.getTrackDrawable().setTint(Color.parseColor(str));
        } else {
            switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(context, fd.a.light_greyOT));
        }
        switchCompat.getThumbDrawable().setTint(!b.c.o(str2) ? Color.parseColor(str2) : androidx.core.content.a.getColor(context, fd.a.contentTextColorOT));
    }

    public void a(int i10) {
        if (i10 == 4) {
            notifyDataSetChanged();
        }
        l.a aVar = this.f14455f;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public int getItemCount() {
        return this.f14458i.length();
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_preference_center_item, viewGroup, false));
    }
}
