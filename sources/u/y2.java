package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.view.n0;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import e.x;
import fd.f;
import fd.g;
import g.e;
import g.h;
import h.d;
import n.k;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.b0;
import r.c0;
import r.m;
import r.v;
import retrofit2.v;
import s.j0;
import s.l0;
import s.m0;
import v.c;

public class y2 extends BottomSheetDialogFragment implements View.OnClickListener {
    public RecyclerView A0;
    public RecyclerView B0;
    public RecyclerView C0;
    public RelativeLayout D0;
    public RelativeLayout E0;
    public LinearLayout F0;
    public LinearLayout G0;
    public String H0;
    public String I;
    public b I0;
    public View J0;
    public String K;
    public View K0;
    public TextView L;
    public String L0;
    public String M0;
    public String N0;
    public TextView O;
    public String O0;
    public TextView P;
    public String P0;
    public TextView Q;
    public c0 Q0;
    public TextView R;
    public OTConfiguration R0;
    public TextView S;
    public v S0;
    public TextView T;
    public k T0;
    public d.a U0;
    public TextView V0;
    public c W0;
    public TextView X;
    public TextView Y;
    public TextView Z;

    /* renamed from: a0  reason: collision with root package name */
    public TextView f15322a0;

    /* renamed from: f0  reason: collision with root package name */
    public TextView f15323f0;

    /* renamed from: g0  reason: collision with root package name */
    public TextView f15324g0;

    /* renamed from: h0  reason: collision with root package name */
    public TextView f15325h0;

    /* renamed from: i0  reason: collision with root package name */
    public TextView f15326i0;

    /* renamed from: j0  reason: collision with root package name */
    public TextView f15327j0;

    /* renamed from: k0  reason: collision with root package name */
    public TextView f15328k0;

    /* renamed from: l0  reason: collision with root package name */
    public TextView f15329l0;

    /* renamed from: m0  reason: collision with root package name */
    public TextView f15330m0;

    /* renamed from: n0  reason: collision with root package name */
    public RecyclerView f15331n0;

    /* renamed from: o0  reason: collision with root package name */
    public RelativeLayout f15332o0;

    /* renamed from: p0  reason: collision with root package name */
    public BottomSheetDialog f15333p0;

    /* renamed from: q0  reason: collision with root package name */
    public ImageView f15334q0;

    /* renamed from: r0  reason: collision with root package name */
    public Context f15335r0;

    /* renamed from: s0  reason: collision with root package name */
    public OTPublishersHeadlessSDK f15336s0;

    /* renamed from: t0  reason: collision with root package name */
    public JSONObject f15337t0;

    /* renamed from: u0  reason: collision with root package name */
    public SwitchCompat f15338u0;

    /* renamed from: v0  reason: collision with root package name */
    public SwitchCompat f15339v0;

    /* renamed from: w0  reason: collision with root package name */
    public RecyclerView f15340w0;

    /* renamed from: x0  reason: collision with root package name */
    public RecyclerView f15341x0;

    /* renamed from: y0  reason: collision with root package name */
    public RecyclerView f15342y0;

    /* renamed from: z0  reason: collision with root package name */
    public RecyclerView f15343z0;

    public interface a {
        void a(JSONObject jSONObject);
    }

    public interface b {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f15333p0 = (BottomSheetDialog) dialogInterface;
        this.T0.n(getActivity(), this.f15333p0);
        this.f15333p0.setCancelable(false);
        BottomSheetDialog bottomSheetDialog = this.f15333p0;
        if (!(bottomSheetDialog == null || (jSONObject = this.f15337t0) == null)) {
            bottomSheetDialog.setTitle((CharSequence) jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.NAME));
        }
        this.f15333p0.setOnKeyListener(new x2(this));
    }

    /* access modifiers changed from: private */
    public void G0(View view) {
        d.b bVar = new d.b(15);
        bVar.f10790b = this.H0;
        bVar.f10791c = this.f15338u0.isChecked() ? 1 : 0;
        d.a aVar = this.U0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
        bVar.f10793e = OTVendorListMode.IAB;
        d.a aVar2 = this.U0;
        if (aVar2 != null) {
            aVar2.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0(CompoundButton compoundButton, boolean z10) {
        Context context;
        String str;
        String str2;
        SwitchCompat switchCompat;
        this.f15336s0.updateVendorConsent(OTVendorListMode.IAB, this.H0, z10);
        k kVar = this.T0;
        if (z10) {
            context = this.f15335r0;
            switchCompat = this.f15338u0;
            str2 = this.P0;
            str = this.N0;
        } else {
            context = this.f15335r0;
            switchCompat = this.f15338u0;
            str2 = this.P0;
            str = this.O0;
        }
        kVar.m(context, switchCompat, str2, str);
    }

    /* access modifiers changed from: private */
    public void L0(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        l0 l0Var = new l0(jSONObject3, this.f15336s0, this.Q0, jSONObject);
        try {
            if (b.a.d(jSONObject3)) {
                this.f15332o0.setVisibility(8);
            }
            if (!b.a.d(jSONObject3) && jSONObject3.has("disclosures") && jSONObject3.getJSONArray("disclosures").length() > 0) {
                this.f15332o0.setVisibility(0);
                this.f15329l0.setVisibility(0);
                this.C0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
                this.C0.setAdapter(l0Var);
            }
            JSONArray jSONArray = new JSONArray();
            if (jSONObject3.has("domains")) {
                jSONArray = jSONObject3.getJSONArray("domains");
            }
            if (!b.a.c(jSONArray)) {
                this.f15332o0.setVisibility(0);
                this.f15330m0.setVisibility(0);
                this.f15330m0.setText(jSONObject2.optString("PCVLSDomainsUsed"));
                m0 m0Var = new m0(jSONArray, jSONObject2, this.Q0);
                this.f15331n0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
                this.f15331n0.setAdapter(m0Var);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "VendorDetail", "showVendorDisclosureDetails: " + e10);
        }
    }

    /* access modifiers changed from: private */
    public boolean M0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 4) {
            return false;
        }
        dismiss();
        b bVar = this.I0;
        if (bVar == null) {
            return false;
        }
        bVar.a();
        return false;
    }

    /* access modifiers changed from: private */
    public void N0(View view) {
        d.b bVar = new d.b(16);
        bVar.f10790b = this.H0;
        bVar.f10791c = this.f15339v0.isChecked() ? 1 : 0;
        d.a aVar = this.U0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(CompoundButton compoundButton, boolean z10) {
        Context context;
        String str;
        String str2;
        SwitchCompat switchCompat;
        this.f15336s0.updateVendorLegitInterest(OTVendorListMode.IAB, this.H0, z10);
        k kVar = this.T0;
        if (z10) {
            context = this.f15335r0;
            switchCompat = this.f15339v0;
            str2 = this.P0;
            str = this.N0;
        } else {
            context = this.f15335r0;
            switchCompat = this.f15339v0;
            str2 = this.P0;
            str = this.O0;
        }
        kVar.m(context, switchCompat, str2, str);
    }

    public final void I0(@NonNull String str, @NonNull String str2, @NonNull String str3, @NonNull String str4, @NonNull String str5, @NonNull String str6) {
        this.L.setTextColor(Color.parseColor(this.M0));
        this.f15323f0.setTextColor(Color.parseColor(this.M0));
        this.f15324g0.setTextColor(Color.parseColor(str2));
        this.f15325h0.setTextColor(Color.parseColor(str3));
        this.E0.setBackgroundColor(Color.parseColor(str));
        this.D0.setBackgroundColor(Color.parseColor(str));
        this.G0.setBackgroundColor(Color.parseColor(str));
        this.F0.setBackgroundColor(Color.parseColor(str));
        this.f15334q0.setColorFilter(Color.parseColor(str5), PorterDuff.Mode.SRC_IN);
        this.O.setTextColor(Color.parseColor(str6));
        this.P.setTextColor(Color.parseColor(str6));
        this.Q.setTextColor(Color.parseColor(str4));
        this.R.setTextColor(Color.parseColor(str4));
        this.S.setTextColor(Color.parseColor(str4));
        this.Z.setTextColor(Color.parseColor(str4));
        this.f15322a0.setTextColor(Color.parseColor(str4));
        this.Y.setTextColor(Color.parseColor(str4));
        this.X.setTextColor(Color.parseColor(str4));
        this.f15326i0.setTextColor(Color.parseColor(str4));
        this.f15328k0.setTextColor(Color.parseColor(this.L0));
        this.T.setTextColor(Color.parseColor(this.L0));
        this.f15327j0.setTextColor(Color.parseColor(this.L0));
        this.f15329l0.setTextColor(Color.parseColor(str4));
        this.f15330m0.setTextColor(Color.parseColor(str4));
    }

    public final void J0(@NonNull JSONObject jSONObject) {
        String str;
        String str2;
        r.c cVar = this.Q0.f14009e;
        if (!b.c.o(cVar.f14001c)) {
            str = cVar.f14001c;
        } else {
            str = jSONObject.optString("PcTextColor");
        }
        this.M0 = str;
        r.c cVar2 = this.Q0.f14011g;
        if (!b.c.o(cVar2.f14001c)) {
            str2 = cVar2.f14001c;
        } else {
            str2 = jSONObject.optString("PcTextColor");
        }
        this.L0 = str2;
    }

    public final void K0(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        JSONObject jSONObject5 = jSONObject;
        JSONObject jSONObject6 = jSONObject2;
        if (this.f15337t0.getJSONArray("purposes").length() > 0) {
            this.Q.setVisibility(0);
            TextView textView = this.Q;
            textView.setText(jSONObject5.optString("BConsentPurposesText", getString(f.ot_vd_purposes_consent_title)));
            n0.w0(textView, true);
            this.f15340w0.setVisibility(0);
            this.f15340w0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
            if (jSONObject6 == null || !jSONObject6.has("purposes")) {
                jSONObject4 = null;
            } else {
                jSONObject4 = jSONObject6.getJSONObject("purposes");
            }
            RecyclerView recyclerView = this.f15340w0;
            j0 j0Var = r10;
            j0 j0Var2 = new j0(this.f15337t0.getJSONArray("purposes"), this.L0, this.Q0, this.R0, OTVendorListMode.IAB, jSONObject4, jSONObject5.optString("PCenterVendorListLifespanDays", "Days"));
            recyclerView.setAdapter(j0Var);
            this.f15340w0.setNestedScrollingEnabled(false);
        }
        if (this.f15337t0.getJSONArray("legIntPurposes").length() > 0) {
            this.X.setVisibility(0);
            TextView textView2 = this.X;
            textView2.setText(jSONObject5.optString("BLegitimateInterestPurposesText", getString(f.ot_vd_LIPurposes_consent_title)));
            n0.w0(textView2, true);
            this.f15342y0.setVisibility(0);
            this.f15342y0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
            RecyclerView recyclerView2 = this.f15342y0;
            j0 j0Var3 = r10;
            j0 j0Var4 = new j0(this.f15337t0.getJSONArray("legIntPurposes"), this.L0, this.Q0, this.R0, OTVendorListMode.IAB, (JSONObject) null, (String) null);
            recyclerView2.setAdapter(j0Var3);
            this.f15342y0.setNestedScrollingEnabled(false);
        }
        if (this.f15337t0.getJSONArray("features").length() > 0) {
            this.Y.setVisibility(0);
            TextView textView3 = this.Y;
            textView3.setText(jSONObject5.optString("BFeaturesText", getString(f.ot_vd_feature_consent_title)));
            n0.w0(textView3, true);
            this.f15343z0.setVisibility(0);
            this.f15343z0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
            this.f15343z0.setAdapter(new j0(this.f15337t0.getJSONArray("features"), this.L0, this.Q0, this.R0, OTVendorListMode.IAB, (JSONObject) null, (String) null));
            this.f15343z0.setNestedScrollingEnabled(false);
        }
        if (this.f15337t0.getJSONArray("specialFeatures").length() > 0) {
            this.f15322a0.setVisibility(0);
            TextView textView4 = this.f15322a0;
            textView4.setText(jSONObject5.optString("BSpecialFeaturesText", getString(f.ot_vd_SpFeature_consent_title)));
            n0.w0(textView4, true);
            this.A0.setVisibility(0);
            this.A0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
            this.A0.setAdapter(new j0(this.f15337t0.getJSONArray("specialFeatures"), this.L0, this.Q0, this.R0, OTVendorListMode.IAB, (JSONObject) null, (String) null));
            this.A0.setNestedScrollingEnabled(false);
        }
        if (this.f15337t0.getJSONArray("specialPurposes").length() > 0) {
            this.Z.setVisibility(0);
            TextView textView5 = this.Z;
            textView5.setText(jSONObject5.optString("BSpecialPurposesText", getString(f.ot_vd_SpPurposes_consent_title)));
            n0.w0(textView5, true);
            this.B0.setVisibility(0);
            this.B0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
            if (jSONObject6 == null || !jSONObject6.has("purposes")) {
                jSONObject3 = null;
            } else {
                jSONObject3 = jSONObject6.getJSONObject("specialPurposes");
            }
            this.B0.setAdapter(new j0(this.f15337t0.getJSONArray("specialPurposes"), this.L0, this.Q0, this.R0, OTVendorListMode.IAB, jSONObject3, jSONObject5.optString("PCenterVendorListLifespanDays", "Days")));
            this.B0.setNestedScrollingEnabled(false);
        }
        if (this.f15337t0.getJSONArray("dataDeclaration").length() > 0) {
            this.R.setText(jSONObject5.optString("PCVListDataDeclarationText", getString(f.ot_vd_data_declaration_title)));
            this.R.setVisibility(0);
            n0.w0(this.R, true);
            this.f15341x0.setVisibility(0);
            this.f15341x0.setLayoutManager(new LinearLayoutManager(this.f15335r0));
            this.f15341x0.setAdapter(new j0(this.f15337t0.getJSONArray("dataDeclaration"), this.L0, this.Q0, this.R0, OTVendorListMode.IAB, (JSONObject) null, (String) null));
            this.f15341x0.setNestedScrollingEnabled(false);
        }
    }

    public final void P0(@NonNull JSONObject jSONObject) {
        String str;
        try {
            int b10 = k.b(this.f15335r0, this.R0);
            b0 b0Var = new b0(this.f15335r0, b10);
            this.Q0 = b0Var.f();
            this.S0 = b0Var.f13993a.d();
            J0(jSONObject);
            String str2 = this.Q0.f14010f.f14001c;
            String optString = jSONObject.optString("PcTextColor");
            String str3 = "#696969";
            if (!b.c.o(str2)) {
                str = str2;
            } else if (!b.c.o(optString)) {
                str = optString;
            } else if (b10 == 11) {
                str = "#FFFFFF";
            } else {
                str = str3;
            }
            String str4 = this.Q0.f14012h.f14001c;
            String optString2 = jSONObject.optString("PcTextColor");
            if (b.c.o(str4)) {
                if (!b.c.o(optString2)) {
                    str4 = optString2;
                } else if (b10 == 11) {
                    str4 = "#FFFFFF";
                } else {
                    str4 = str3;
                }
            }
            String str5 = this.Q0.f14013i.f14001c;
            String optString3 = jSONObject.optString("PcTextColor");
            if (b.c.o(str5)) {
                if (!b.c.o(optString3)) {
                    str5 = optString3;
                } else if (b10 == 11) {
                    str5 = "#FFFFFF";
                } else {
                    str5 = str3;
                }
            }
            String str6 = this.Q0.f14005a;
            String optString4 = jSONObject.optString("PcBackgroundColor");
            if (b.c.o(str6)) {
                if (!b.c.o(optString4)) {
                    str6 = optString4;
                } else if (b10 == 11) {
                    str6 = "#2F2F2F";
                } else {
                    str6 = "#FFFFFF";
                }
            }
            String str7 = this.Q0.f14015k;
            String optString5 = jSONObject.optString("PcTextColor");
            if (!b.c.o(str7)) {
                str3 = str7;
            } else if (!b.c.o(optString5)) {
                str3 = optString5;
            } else if (b10 == 11) {
                str3 = "#FFFFFF";
            }
            e();
            String i10 = this.T0.i(this.Q0.f14014j.f14064a, jSONObject.optString("PcLinksTextColor"));
            v vVar = this.S0;
            if (vVar == null || vVar.f14109a) {
                TextView textView = this.O;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
                TextView textView2 = this.P;
                textView2.setPaintFlags(textView2.getPaintFlags() | 8);
            }
            a();
            b();
            d();
            I0(str6, str4, str5, str, str3, i10);
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e10.getMessage());
        }
    }

    public final void Q0(@Nullable JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        if (b.c.s(this.W0.M)) {
            this.S.setText(jSONObject2.optString("PCVListDataRetentionText", getString(f.ot_vd_data_retention_title)));
            this.S.setVisibility(0);
            n0.w0(this.S, true);
            if (jSONObject != null && jSONObject.has("stdRetention") && !b.c.o(jSONObject.getString("stdRetention"))) {
                String string = jSONObject.getString("stdRetention");
                if (!b.c.o(string) && Integer.parseInt(string) >= 0) {
                    this.T.setVisibility(0);
                    this.T.setText(jSONObject2.optString("PCVListStdRetentionText", getString(f.ot_vd_standard_data_retention)) + " (" + string + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + jSONObject2.optString("PCenterVendorListLifespanDays") + ")");
                }
            }
        }
    }

    public final void R0(@NonNull JSONObject jSONObject) {
        if (this.f15337t0.has("deviceStorageDisclosureUrl")) {
            this.f15329l0.setVisibility(8);
            boolean z10 = false;
            this.f15329l0.setText(String.format("%s:", new Object[]{jSONObject.optString("PCenterVendorListDisclosure")}));
            String string = this.f15337t0.getString("deviceStorageDisclosureUrl");
            Context context = this.f15335r0;
            h.f fVar = null;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new h.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z10 = true;
            }
            if (z10) {
                sharedPreferences = fVar;
            }
            String string2 = sharedPreferences.getString("OT_IAB_PURPOSES_TRANSLATED", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!b.c.o(string2)) {
                jSONObject2 = new JSONObject(string2);
            }
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject2.has("purposes")) {
                jSONObject3 = jSONObject2.getJSONObject("purposes");
            }
            e eVar = new e(this.f15335r0);
            w2 w2Var = new w2(this, jSONObject3, jSONObject);
            OTLogger.a(3, "NetworkRequestHandler", "IAB Vendor Disclosure API called ");
            ((g.a) new v.b().c("https://geolocation.1trust.app/").b(wo.k.f()).g(new OkHttpClient.Builder().build()).e().b(g.a.class)).a(string).enqueue(new h(eVar, new JSONObject[1], w2Var));
            return;
        }
        this.f15332o0.setVisibility(8);
    }

    public final void a() {
        if (!b.c.o(this.Q0.f14009e.f13999a.f14060b)) {
            this.L.setTextSize(Float.parseFloat(this.Q0.f14009e.f13999a.f14060b));
        }
        if (!b.c.o(this.Q0.f14012h.f13999a.f14060b)) {
            this.f15324g0.setTextSize(Float.parseFloat(this.Q0.f14012h.f13999a.f14060b));
        }
        if (!b.c.o(this.Q0.f14013i.f13999a.f14060b)) {
            this.f15325h0.setTextSize(Float.parseFloat(this.Q0.f14013i.f13999a.f14060b));
        }
        String str = this.Q0.f14014j.f14064a.f13999a.f14060b;
        if (!b.c.o(str)) {
            this.O.setTextSize(Float.parseFloat(str));
            this.P.setTextSize(Float.parseFloat(str));
        }
        if (!b.c.o(this.Q0.f14010f.f13999a.f14060b)) {
            float parseFloat = Float.parseFloat(this.Q0.f14010f.f13999a.f14060b);
            this.Q.setTextSize(parseFloat);
            this.R.setTextSize(parseFloat);
            this.S.setTextSize(parseFloat);
            this.X.setTextSize(parseFloat);
            this.Z.setTextSize(parseFloat);
            this.f15322a0.setTextSize(parseFloat);
            this.Y.setTextSize(parseFloat);
            this.f15326i0.setTextSize(parseFloat);
            this.f15329l0.setTextSize(parseFloat);
            this.f15330m0.setTextSize(parseFloat);
        }
        if (!b.c.o(this.Q0.f14011g.f13999a.f14060b)) {
            float parseFloat2 = Float.parseFloat(this.Q0.f14011g.f13999a.f14060b);
            this.f15327j0.setTextSize(parseFloat2);
            this.f15328k0.setTextSize(parseFloat2);
            this.T.setTextSize(parseFloat2);
        }
    }

    public final void b() {
        if (!b.c.o(this.Q0.f14009e.f14000b)) {
            this.L.setTextAlignment(Integer.parseInt(this.Q0.f14009e.f14000b));
        }
        if (!b.c.o(this.Q0.f14012h.f14000b)) {
            this.f15324g0.setTextAlignment(Integer.parseInt(this.Q0.f14012h.f14000b));
        }
        if (!b.c.o(this.Q0.f14013i.f14000b)) {
            this.f15325h0.setTextAlignment(Integer.parseInt(this.Q0.f14013i.f14000b));
        }
        if (!b.c.o(this.Q0.f14010f.f14000b)) {
            int parseInt = Integer.parseInt(this.Q0.f14010f.f14000b);
            this.Q.setTextAlignment(parseInt);
            this.R.setTextAlignment(parseInt);
            this.S.setTextAlignment(parseInt);
            this.Y.setTextAlignment(parseInt);
            this.f15322a0.setTextAlignment(parseInt);
            this.Z.setTextAlignment(parseInt);
            this.X.setTextAlignment(parseInt);
            this.f15326i0.setTextAlignment(parseInt);
            this.f15329l0.setTextAlignment(parseInt);
            this.f15330m0.setTextAlignment(parseInt);
        }
        if (!b.c.o(this.Q0.f14011g.f14000b)) {
            int parseInt2 = Integer.parseInt(this.Q0.f14011g.f14000b);
            this.f15327j0.setTextAlignment(parseInt2);
            this.f15328k0.setTextAlignment(parseInt2);
        }
    }

    public final void c() {
        this.O.setOnClickListener(this);
        this.P.setOnClickListener(this);
        this.f15334q0.setOnClickListener(this);
        this.f15338u0.setOnCheckedChangeListener(new r2(this));
        this.f15339v0.setOnCheckedChangeListener(new s2(this));
        this.f15338u0.setOnClickListener(new t2(this));
        this.f15339v0.setOnClickListener(new u2(this));
    }

    public final void d() {
        this.T0.u(this.L, this.Q0.f14009e.f13999a, this.R0);
        m mVar = this.Q0.f14014j.f14064a.f13999a;
        this.T0.u(this.O, mVar, this.R0);
        this.T0.u(this.P, mVar, this.R0);
        m mVar2 = this.Q0.f14010f.f13999a;
        this.T0.u(this.Q, mVar2, this.R0);
        this.T0.u(this.R, mVar2, this.R0);
        this.T0.u(this.S, mVar2, this.R0);
        this.T0.u(this.X, mVar2, this.R0);
        this.T0.u(this.Z, mVar2, this.R0);
        this.T0.u(this.f15322a0, mVar2, this.R0);
        this.T0.u(this.Y, mVar2, this.R0);
        this.T0.u(this.f15326i0, mVar2, this.R0);
        this.T0.u(this.f15329l0, mVar2, this.R0);
        this.T0.u(this.f15330m0, mVar2, this.R0);
        m mVar3 = this.Q0.f14011g.f13999a;
        this.T0.u(this.f15327j0, mVar3, this.R0);
        this.T0.u(this.f15328k0, mVar3, this.R0);
        this.T0.u(this.f15324g0, this.Q0.f14012h.f13999a, this.R0);
        this.T0.u(this.f15325h0, this.Q0.f14013i.f13999a, this.R0);
    }

    public final void e() {
        String str = this.Q0.f14007c;
        if (str != null && !b.c.o(str)) {
            this.O0 = this.Q0.f14007c;
        }
        String str2 = this.Q0.f14006b;
        if (str2 != null && !b.c.o(str2)) {
            this.N0 = this.Q0.f14006b;
        }
        String str3 = this.Q0.f14008d;
        if (str3 != null && !b.c.o(str3)) {
            this.P0 = this.Q0.f14008d;
        }
    }

    public void onClick(View view) {
        Context context;
        String str;
        int id2 = view.getId();
        if (id2 == fd.d.vendor_detail_back) {
            dismiss();
            b bVar = this.I0;
            if (bVar != null) {
                bVar.a();
                return;
            }
            return;
        }
        if (id2 == fd.d.VD_vendors_privacy_notice) {
            context = this.f15335r0;
            str = this.I;
        } else if (id2 == fd.d.VD_vendors_li_privacy_notice) {
            context = this.f15335r0;
            str = this.K;
        } else {
            return;
        }
        b.c.n(context, str);
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.T0.n(getActivity(), this.f15333p0);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.f15336s0 == null && getActivity() != null) {
            this.f15336s0 = new OTPublishersHeadlessSDK(getActivity());
        }
        s activity = getActivity();
        if (v.b.i(activity, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (b.c.o(string)) {
                string = str;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", str);
                if (!b.c.o(string2)) {
                    str = string2;
                }
                if (!str.equals(OTThemeConstants.OT_THEME_APP_COMPACT_LIGHT_NO_ACTION_BAR_LANDSCAPE_FULL_SCREEN)) {
                    return;
                }
            }
            OTLogger.a(3, "OneTrust", "set theme to OT defined theme ");
            setStyle(0, g.OTSDKTheme);
        }
    }

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setOnShowListener(new v2(this));
        return onCreateDialog;
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        String str2;
        this.f15335r0 = getContext();
        this.W0 = new c();
        if (!this.W0.m(this.f15336s0, this.f15335r0, k.b(this.f15335r0, this.R0))) {
            dismiss();
            return null;
        }
        Context context = this.f15335r0;
        int i10 = fd.e.ot_vendors_details_fragment;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        this.L = (TextView) inflate.findViewById(fd.d.VD_vendor_name);
        this.O = (TextView) inflate.findViewById(fd.d.VD_vendors_privacy_notice);
        this.P = (TextView) inflate.findViewById(fd.d.VD_vendors_li_privacy_notice);
        this.D0 = (RelativeLayout) inflate.findViewById(fd.d.vendor_detail_header);
        this.E0 = (RelativeLayout) inflate.findViewById(fd.d.vendor_detail_RL);
        this.f15323f0 = (TextView) inflate.findViewById(fd.d.VD_page_title);
        this.f15334q0 = (ImageView) inflate.findViewById(fd.d.vendor_detail_back);
        int i11 = fd.d.VD_consent_switch;
        this.f15338u0 = (SwitchCompat) inflate.findViewById(i11);
        int i12 = fd.d.VD_LI_switch;
        this.f15339v0 = (SwitchCompat) inflate.findViewById(i12);
        this.F0 = (LinearLayout) inflate.findViewById(fd.d.vd_linearLyt);
        this.f15324g0 = (TextView) inflate.findViewById(fd.d.VD_consent_title);
        this.f15325h0 = (TextView) inflate.findViewById(fd.d.VD_LISwitch_title);
        this.J0 = inflate.findViewById(fd.d.name_view);
        this.K0 = inflate.findViewById(fd.d.consent_title_view);
        this.f15340w0 = (RecyclerView) inflate.findViewById(fd.d.vd_purpose_rv);
        this.f15341x0 = (RecyclerView) inflate.findViewById(fd.d.vd_declaration_rv);
        this.f15342y0 = (RecyclerView) inflate.findViewById(fd.d.vd_liPurpose_rv);
        this.f15343z0 = (RecyclerView) inflate.findViewById(fd.d.vd_feature_rv);
        this.A0 = (RecyclerView) inflate.findViewById(fd.d.vd_spFeature_rv);
        this.B0 = (RecyclerView) inflate.findViewById(fd.d.vd_SpPurpose_rv);
        this.Q = (TextView) inflate.findViewById(fd.d.VD_purpose_title);
        this.R = (TextView) inflate.findViewById(fd.d.VD_declaration_title);
        this.S = (TextView) inflate.findViewById(fd.d.VD_retention_title);
        this.T = (TextView) inflate.findViewById(fd.d.VD_standard_retention_title);
        this.X = (TextView) inflate.findViewById(fd.d.VD_LIPurpose_title);
        this.Y = (TextView) inflate.findViewById(fd.d.VD_Feature_title);
        this.f15322a0 = (TextView) inflate.findViewById(fd.d.VD_SpFeature_title);
        this.Z = (TextView) inflate.findViewById(fd.d.VD_SpPurpose_title);
        this.f15326i0 = (TextView) inflate.findViewById(fd.d.VD_lifespan_label);
        this.f15327j0 = (TextView) inflate.findViewById(fd.d.VD_lifespan_value);
        this.f15328k0 = (TextView) inflate.findViewById(fd.d.VD_lifespan_desc);
        this.f15332o0 = (RelativeLayout) inflate.findViewById(fd.d.disclosure_RL);
        this.f15329l0 = (TextView) inflate.findViewById(fd.d.VD_disclosure_title);
        this.C0 = (RecyclerView) inflate.findViewById(fd.d.VD_disclosure_rv);
        this.G0 = (LinearLayout) inflate.findViewById(fd.d.f25323o4);
        this.V0 = (TextView) inflate.findViewById(fd.d.view_powered_by_logo);
        this.f15330m0 = (TextView) inflate.findViewById(fd.d.VD_domain_used_title);
        this.f15331n0 = (RecyclerView) inflate.findViewById(fd.d.VD_domains_rv);
        this.T0 = new k();
        c();
        try {
            JSONObject preferenceCenterData = this.f15336s0.getPreferenceCenterData();
            P0(preferenceCenterData);
            String optString = preferenceCenterData.optString("BConsentText");
            this.f15324g0.setText(optString);
            this.f15338u0.setContentDescription(optString);
            String optString2 = preferenceCenterData.optString("BLegitInterestText");
            this.f15325h0.setText(optString2);
            this.f15339v0.setContentDescription(optString2);
            if (preferenceCenterData.has("PCenterViewPrivacyPolicyText")) {
                this.O.setText(preferenceCenterData.getString("PCenterViewPrivacyPolicyText"));
                if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    v.b.e(this.O, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                }
            }
            if (preferenceCenterData.has("PCIABVendorLegIntClaimText")) {
                this.P.setText(preferenceCenterData.getString("PCIABVendorLegIntClaimText"));
                if (preferenceCenterData.has("PCPrivacyLinkActionAriaLabel")) {
                    v.b.e(this.P, preferenceCenterData.optString("PCPrivacyLinkActionAriaLabel"));
                }
            }
            if (preferenceCenterData.has("PCenterBackText")) {
                this.f15334q0.setContentDescription(preferenceCenterData.optString("PCenterBackText"));
            }
            if (getArguments() != null) {
                String string = getArguments().getString("vendorId");
                this.H0 = string;
                JSONObject vendorDetails = this.f15336s0.getVendorDetails(OTVendorListMode.IAB, string);
                this.f15337t0 = vendorDetails;
                if (vendorDetails != null) {
                    String string2 = vendorDetails.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                    JSONObject optJSONObject = this.f15337t0.optJSONObject("dataRetention");
                    this.L.setText(string2);
                    n0.w0(this.L, true);
                    if (v.b.h(this.f15335r0)) {
                        v.b.b(this.f15335r0, string2, this.F0, i11);
                        v.b.b(this.f15335r0, string2, this.F0, i12);
                    }
                    String str3 = this.W0.M;
                    JSONObject jSONObject = this.f15337t0;
                    if (b.c.s(str3)) {
                        str = p.e.a(preferenceCenterData, jSONObject, false);
                    } else {
                        str = jSONObject.optString("policyUrl");
                    }
                    this.I = str;
                    if (b.c.o(str)) {
                        this.O.setVisibility(8);
                    }
                    String str4 = this.W0.M;
                    JSONObject jSONObject2 = this.f15337t0;
                    if (b.c.s(str4)) {
                        str2 = p.e.a(preferenceCenterData, jSONObject2, true);
                    } else {
                        str2 = "";
                    }
                    this.K = str2;
                    if (!b.c.o(str2)) {
                        this.P.setVisibility(0);
                    }
                    TextView textView = this.f15326i0;
                    textView.setText(String.format("%s:", new Object[]{preferenceCenterData.optString("PCenterVendorListLifespan")}));
                    this.f15328k0.setText(preferenceCenterData.optString("PCenterVendorListNonCookieUsage"));
                    this.f15327j0.setText(new k().d(this.f15337t0.optLong("cookieMaxAgeSeconds"), preferenceCenterData));
                    R0(preferenceCenterData);
                    K0(preferenceCenterData, optJSONObject);
                    Q0(optJSONObject, preferenceCenterData);
                }
            }
            this.W0.d(this.V0, this.R0);
        } catch (Exception e10) {
            OTLogger.a(6, "VendorDetail", "error while populating Vendor Detail fields" + e10.getMessage());
        }
        return inflate;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x004f A[Catch:{ JSONException -> 0x0084 }] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0071 A[Catch:{ JSONException -> 0x0084 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onResume() {
        /*
            r9 = this;
            super.onResume()
            org.json.JSONObject r0 = r9.f15337t0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r1 = "consent"
            int r0 = r0.getInt(r1)     // Catch:{ JSONException -> 0x0084 }
            org.json.JSONObject r1 = r9.f15337t0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r2 = "legIntStatus"
            int r1 = r1.getInt(r2)     // Catch:{ JSONException -> 0x0084 }
            r2 = 0
            r3 = 1
            r4 = 8
            if (r0 == 0) goto L_0x003b
            if (r0 == r3) goto L_0x002b
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15338u0     // Catch:{ JSONException -> 0x0084 }
            r0.setVisibility(r4)     // Catch:{ JSONException -> 0x0084 }
            android.widget.TextView r0 = r9.f15324g0     // Catch:{ JSONException -> 0x0084 }
            r0.setVisibility(r4)     // Catch:{ JSONException -> 0x0084 }
            android.view.View r0 = r9.J0     // Catch:{ JSONException -> 0x0084 }
            r0.setVisibility(r4)     // Catch:{ JSONException -> 0x0084 }
            goto L_0x004d
        L_0x002b:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15338u0     // Catch:{ JSONException -> 0x0084 }
            r0.setChecked(r3)     // Catch:{ JSONException -> 0x0084 }
            n.k r0 = r9.T0     // Catch:{ JSONException -> 0x0084 }
            android.content.Context r5 = r9.f15335r0     // Catch:{ JSONException -> 0x0084 }
            androidx.appcompat.widget.SwitchCompat r6 = r9.f15338u0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r7 = r9.P0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r8 = r9.N0     // Catch:{ JSONException -> 0x0084 }
            goto L_0x004a
        L_0x003b:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15338u0     // Catch:{ JSONException -> 0x0084 }
            r0.setChecked(r2)     // Catch:{ JSONException -> 0x0084 }
            n.k r0 = r9.T0     // Catch:{ JSONException -> 0x0084 }
            android.content.Context r5 = r9.f15335r0     // Catch:{ JSONException -> 0x0084 }
            androidx.appcompat.widget.SwitchCompat r6 = r9.f15338u0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r7 = r9.P0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r8 = r9.O0     // Catch:{ JSONException -> 0x0084 }
        L_0x004a:
            r0.m(r5, r6, r7, r8)     // Catch:{ JSONException -> 0x0084 }
        L_0x004d:
            if (r1 == 0) goto L_0x0071
            if (r1 == r3) goto L_0x0061
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15339v0     // Catch:{ JSONException -> 0x0084 }
            r0.setVisibility(r4)     // Catch:{ JSONException -> 0x0084 }
            android.widget.TextView r0 = r9.f15325h0     // Catch:{ JSONException -> 0x0084 }
            r0.setVisibility(r4)     // Catch:{ JSONException -> 0x0084 }
            android.view.View r0 = r9.K0     // Catch:{ JSONException -> 0x0084 }
            r0.setVisibility(r4)     // Catch:{ JSONException -> 0x0084 }
            goto L_0x00a0
        L_0x0061:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15339v0     // Catch:{ JSONException -> 0x0084 }
            r0.setChecked(r3)     // Catch:{ JSONException -> 0x0084 }
            n.k r0 = r9.T0     // Catch:{ JSONException -> 0x0084 }
            android.content.Context r1 = r9.f15335r0     // Catch:{ JSONException -> 0x0084 }
            androidx.appcompat.widget.SwitchCompat r2 = r9.f15339v0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r3 = r9.P0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r4 = r9.N0     // Catch:{ JSONException -> 0x0084 }
            goto L_0x0080
        L_0x0071:
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15339v0     // Catch:{ JSONException -> 0x0084 }
            r0.setChecked(r2)     // Catch:{ JSONException -> 0x0084 }
            n.k r0 = r9.T0     // Catch:{ JSONException -> 0x0084 }
            android.content.Context r1 = r9.f15335r0     // Catch:{ JSONException -> 0x0084 }
            androidx.appcompat.widget.SwitchCompat r2 = r9.f15339v0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r3 = r9.P0     // Catch:{ JSONException -> 0x0084 }
            java.lang.String r4 = r9.O0     // Catch:{ JSONException -> 0x0084 }
        L_0x0080:
            r0.m(r1, r2, r3, r4)     // Catch:{ JSONException -> 0x0084 }
            goto L_0x00a0
        L_0x0084:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error while setting toggle values"
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            java.lang.String r2 = "VendorDetail"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x00a0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.y2.onResume():void");
    }
}
