package q;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.core.widget.d;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import d.b;
import e.x;
import fd.g;
import h.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import n.k;
import o.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import r.o;

public class f extends Fragment implements j.a, View.OnKeyListener, View.OnFocusChangeListener {
    public LinearLayout A0;
    public LinearLayout B0;
    public LinearLayout C0;
    public LinearLayout D0;
    public TextView E0;
    public TextView F0;
    public TextView G0;
    public RelativeLayout H0;
    public TextView I;
    public TextView I0;
    public CheckBox J0;
    public TextView K;
    public CheckBox K0;
    public TextView L;
    public CheckBox L0;
    public CheckBox M0;
    public boolean N0 = true;
    public TextView O;
    public boolean O0 = true;
    public TextView P;
    public String P0;
    public RecyclerView Q;
    public ImageView Q0;
    public Context R;
    public LinearLayout R0;
    public LinearLayout S;
    public TextView S0;
    public LinearLayout T;
    public View T0;
    public TextView X;
    public OTPublishersHeadlessSDK Y;
    public TextView Z;

    /* renamed from: a0  reason: collision with root package name */
    public TextView f13629a0;

    /* renamed from: f0  reason: collision with root package name */
    public TextView f13630f0;

    /* renamed from: g0  reason: collision with root package name */
    public TextView f13631g0;

    /* renamed from: h0  reason: collision with root package name */
    public TextView f13632h0;

    /* renamed from: i0  reason: collision with root package name */
    public View f13633i0;

    /* renamed from: j0  reason: collision with root package name */
    public Button f13634j0;

    /* renamed from: k0  reason: collision with root package name */
    public Button f13635k0;

    /* renamed from: l0  reason: collision with root package name */
    public TextView f13636l0;

    /* renamed from: m0  reason: collision with root package name */
    public JSONObject f13637m0;

    /* renamed from: n0  reason: collision with root package name */
    public LinearLayout f13638n0;

    /* renamed from: o0  reason: collision with root package name */
    public d.a f13639o0;

    /* renamed from: p0  reason: collision with root package name */
    public a f13640p0;

    /* renamed from: q0  reason: collision with root package name */
    public boolean f13641q0;

    /* renamed from: r0  reason: collision with root package name */
    public j f13642r0;

    /* renamed from: s0  reason: collision with root package name */
    public View f13643s0;

    /* renamed from: t0  reason: collision with root package name */
    public c f13644t0;

    /* renamed from: u0  reason: collision with root package name */
    public CardView f13645u0;

    /* renamed from: v0  reason: collision with root package name */
    public CardView f13646v0;

    /* renamed from: w0  reason: collision with root package name */
    public CardView f13647w0;

    /* renamed from: x0  reason: collision with root package name */
    public CardView f13648x0;

    /* renamed from: y0  reason: collision with root package name */
    public CardView f13649y0;

    /* renamed from: z0  reason: collision with root package name */
    public LinearLayout f13650z0;

    public interface a {
    }

    /* access modifiers changed from: private */
    public void A0(CompoundButton compoundButton, boolean z10) {
        String optString = this.f13637m0.optString("CustomGroupId");
        this.Y.updatePurposeLegitInterest(optString, z10);
        F0(z10, optString, 11);
        if (this.f13637m0.has("SubGroups") && b.c.o(this.f13637m0.optString("Parent")) && this.O0) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.Y;
            JSONObject jSONObject = this.f13637m0;
            int i10 = 0;
            while (i10 < jSONObject.getJSONArray("SubGroups").length()) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i10).optString("CustomGroupId"), z10);
                    i10++;
                } catch (Exception e10) {
                    OTLogger.a(6, "OneTrust", "error while updating subgroup LI status on TV, err : " + e10.getMessage());
                }
            }
        }
        j jVar = this.f13642r0;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
        this.O0 = true;
    }

    public final void B0(@NonNull TextView textView, @NonNull r.c cVar) {
        textView.setText(cVar.f14003e);
        textView.setTextColor(Color.parseColor(this.f13644t0.r()));
        textView.setVisibility(cVar.f14004f);
    }

    public final void C0(String str, String str2) {
        int[][] iArr = {new int[]{16842912}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        d.d(this.J0, new ColorStateList(iArr, iArr2));
        d.d(this.L0, new ColorStateList(iArr, iArr2));
        this.I0.setTextColor(Color.parseColor(str));
        this.O.setTextColor(Color.parseColor(str));
        this.S.setBackgroundColor(Color.parseColor(str2));
        n.d.e(this.O, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0054 A[Catch:{ JSONException -> 0x005a }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void D0(boolean r7) {
        /*
            r6 = this;
            org.json.JSONObject r0 = r6.f13637m0
            java.lang.String r1 = "CustomGroupId"
            java.lang.String r0 = r0.optString(r1)
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x0090
            org.json.JSONObject r0 = r6.f13637m0
            java.lang.String r0 = r0.optString(r1)
            r1 = 0
            r6.N0 = r1
            r2 = 1
            if (r7 != 0) goto L_0x0020
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.Y
            r7.updatePurposeConsent(r0, r1)
            goto L_0x0076
        L_0x0020:
            p.c r7 = p.c.o()     // Catch:{ JSONException -> 0x005a }
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r6.Y     // Catch:{ JSONException -> 0x005a }
            org.json.JSONObject r7 = r7.f13290c     // Catch:{ JSONException -> 0x005a }
            org.json.JSONArray r4 = r7.names()     // Catch:{ JSONException -> 0x005a }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x005a }
            boolean r4 = r4.contains(r0)     // Catch:{ JSONException -> 0x005a }
            if (r4 == 0) goto L_0x0051
            org.json.JSONArray r7 = r7.optJSONArray(r0)     // Catch:{ JSONException -> 0x005a }
            r4 = 0
        L_0x003b:
            int r5 = r7.length()     // Catch:{ JSONException -> 0x005a }
            if (r4 >= r5) goto L_0x004f
            java.lang.String r5 = r7.getString(r4)     // Catch:{ JSONException -> 0x005a }
            int r5 = r3.getPurposeConsentLocal(r5)     // Catch:{ JSONException -> 0x005a }
            if (r5 != 0) goto L_0x004c
            goto L_0x0051
        L_0x004c:
            int r4 = r4 + 1
            goto L_0x003b
        L_0x004f:
            r7 = 1
            goto L_0x0052
        L_0x0051:
            r7 = 0
        L_0x0052:
            if (r7 == 0) goto L_0x0076
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.Y     // Catch:{ JSONException -> 0x005a }
            r7.updatePurposeConsent(r0, r2)     // Catch:{ JSONException -> 0x005a }
            goto L_0x0076
        L_0x005a:
            r7 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "error while updating parent category status on TV, err: "
            r3.append(r4)
            java.lang.String r7 = r7.getMessage()
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            r3 = 6
            java.lang.String r4 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r4, r7)
        L_0x0076:
            p.c r7 = r6.f13644t0
            boolean r7 = r7.t()
            if (r7 == 0) goto L_0x008d
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r6.Y
            int r7 = r7.getPurposeConsentLocal(r0)
            if (r7 != r2) goto L_0x0087
            r1 = 1
        L_0x0087:
            android.widget.CheckBox r7 = r6.J0
            r7.setChecked(r1)
            goto L_0x0090
        L_0x008d:
            r6.d()
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q.f.D0(boolean):void");
    }

    public final void E0(boolean z10, @NonNull String str) {
        h.f fVar;
        boolean z11;
        if (!this.f13637m0.optBoolean("IsIabPurpose")) {
            Context requireContext = requireContext();
            new JSONObject();
            SharedPreferences sharedPreferences = requireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(new h.d(requireContext, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new h.f(requireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                fVar = null;
                z11 = false;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            new e(requireContext);
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.Y;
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
                try {
                    oTPublishersHeadlessSDK.updateSDKConsentStatus(jSONArray.get(i10).toString(), z10);
                } catch (JSONException e11) {
                    OTLogger.a(6, "SdkListHelper", "Error while Updating consent of SDK " + e11.getMessage());
                }
            }
        }
    }

    public final void F0(boolean z10, @NonNull String str, int i10) {
        b bVar = new b(i10);
        bVar.f10790b = str;
        bVar.f10791c = z10 ? 1 : 0;
        d.a aVar = this.f13639o0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void G0(boolean z10, r.f fVar, CardView cardView, LinearLayout linearLayout, TextView textView) {
        String str;
        if (z10) {
            cardView.setElevation(6.0f);
            if (!b.c.o(fVar.f14045i) && !b.c.o(fVar.f14046j)) {
                linearLayout.setBackgroundColor(Color.parseColor(fVar.f14045i));
                str = fVar.f14046j;
            } else {
                return;
            }
        } else {
            cardView.setElevation(1.0f);
            linearLayout.setBackgroundColor(Color.parseColor(this.P0));
            str = this.f13644t0.r();
        }
        textView.setTextColor(Color.parseColor(str));
    }

    public final void H0(String str, String str2) {
        int[][] iArr = {new int[]{16842912}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        d.d(this.K0, new ColorStateList(iArr, iArr2));
        d.d(this.M0, new ColorStateList(iArr, iArr2));
        this.P.setTextColor(Color.parseColor(str));
        this.T.setBackgroundColor(Color.parseColor(str2));
        n.d.e(this.P, str);
    }

    public void I0(boolean z10) {
        if (!b.c.o(this.f13637m0.optString("CustomGroupId"))) {
            String optString = this.f13637m0.optString("CustomGroupId");
            boolean z11 = false;
            this.O0 = false;
            if (!z10) {
                this.Y.updatePurposeLegitInterest(optString, false);
            } else {
                try {
                    if (c.o().i(optString, this.Y)) {
                        this.Y.updatePurposeLegitInterest(optString, true);
                    }
                } catch (JSONException e10) {
                    OTLogger.a(6, "OneTrust", "error while updating parent LI status on TV, err: " + e10.getMessage());
                }
            }
            CheckBox checkBox = this.K0;
            if (this.Y.getPurposeLegitInterestLocal(optString) == 1) {
                z11 = true;
            }
            checkBox.setChecked(z11);
        }
    }

    public final void J0(boolean z10) {
        String optString = this.f13637m0.optString("CustomGroupId");
        this.Y.updatePurposeConsent(optString, z10);
        F0(z10, optString, 7);
        E0(z10, optString);
        if (this.f13637m0.has("SubGroups") && b.c.o(this.f13637m0.optString("Parent")) && this.N0) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.Y;
            JSONObject jSONObject = this.f13637m0;
            int i10 = 0;
            while (i10 < jSONObject.getJSONArray("SubGroups").length()) {
                try {
                    String optString2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i10).optString("CustomGroupId");
                    oTPublishersHeadlessSDK.updatePurposeConsent(optString2, z10);
                    E0(z10, optString2);
                    i10++;
                } catch (Exception e10) {
                    OTLogger.a(6, "OneTrust", "error while updating subgroup status on TV, err : " + e10.getMessage());
                }
            }
        }
        j jVar = this.f13642r0;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
        this.N0 = true;
    }

    public void a() {
        ((p) this.f13640p0).a(24);
    }

    public final void b() {
        String str;
        String str2;
        String str3;
        boolean z10;
        h.f fVar;
        String str4;
        JSONObject jSONObject;
        h.f fVar2;
        boolean z11;
        k kVar = new k();
        this.f13644t0 = c.o();
        p.b a10 = p.b.a();
        Context context = this.R;
        TextView textView = this.I;
        JSONObject jSONObject2 = this.f13637m0;
        String str5 = "GroupNameOTT";
        if (b.c.o(jSONObject2.optString(str5))) {
            str5 = "GroupName";
        }
        kVar.l(context, textView, jSONObject2.optString(str5));
        this.O.setText(a10.f13266b);
        this.P.setText(a10.f13267c);
        this.X.setVisibility(this.f13644t0.q(this.f13637m0));
        kVar.l(this.R, this.X, c.n(this.f13637m0));
        this.E0.setText(this.f13644t0.f13298k.E.f14064a.f14003e);
        this.F0.setText(this.f13644t0.f13304q);
        if (!b.c.o(c.l(this.f13637m0))) {
            kVar.l(this.R, this.K, c.l(this.f13637m0));
        } else {
            this.K.setVisibility(8);
        }
        c cVar = this.f13644t0;
        this.P0 = new n.d().c(cVar.k());
        String r10 = cVar.r();
        this.K.setTextColor(Color.parseColor(r10));
        this.I.setTextColor(Color.parseColor(r10));
        this.f13638n0.setBackgroundColor(Color.parseColor(cVar.k()));
        this.f13643s0.setBackgroundColor(Color.parseColor(r10));
        this.L.setTextColor(Color.parseColor(r10));
        this.X.setTextColor(Color.parseColor(r10));
        G0(false, cVar.f13298k.f14151y, this.f13647w0, this.f13650z0, this.E0);
        G0(false, cVar.f13298k.f14151y, this.f13648x0, this.A0, this.F0);
        C0(r10, this.P0);
        H0(r10, this.P0);
        this.f13645u0.setCardElevation(1.0f);
        this.f13646v0.setCardElevation(1.0f);
        d();
        if (this.f13637m0.optBoolean("IS_PARTNERS_LINK")) {
            this.f13645u0.setVisibility(8);
            this.f13646v0.setVisibility(8);
            this.C0.setVisibility(8);
            this.D0.setVisibility(0);
            this.f13634j0.setText(this.f13644t0.f13299l);
            k kVar2 = new k();
            Context context2 = getContext();
            TextView textView2 = this.f13636l0;
            String str6 = this.f13644t0.f13301n;
            if (str6 == null) {
                str6 = "";
            }
            kVar2.l(context2, textView2, str6);
            this.f13636l0.setTextColor(Color.parseColor(this.f13644t0.r()));
            Context context3 = getContext();
            SharedPreferences sharedPreferences = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar2 = new h.f(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z11 = true;
            } else {
                z11 = false;
                fVar2 = null;
            }
            if (z11) {
                sharedPreferences = fVar2;
            }
            if (sharedPreferences.getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false)) {
                this.f13635k0.setVisibility(0);
                this.f13635k0.setText(this.f13644t0.f13300m);
            }
            n.d.i(false, this.f13644t0.f13298k.f14151y, this.f13634j0);
            n.d.i(false, this.f13644t0.f13298k.f14151y, this.f13635k0);
            if (!b.c.o(this.f13644t0.f13298k.f14151y.f14040d)) {
                this.f13634j0.setMinHeight(0);
                this.f13634j0.setMinimumHeight(0);
                this.f13635k0.setMinHeight(0);
                this.f13635k0.setMinimumHeight(0);
                this.f13634j0.setPadding(15, 5, 15, 5);
                this.f13635k0.setPadding(15, 5, 15, 5);
            } else {
                this.f13634j0.setMinHeight(70);
                this.f13634j0.setMinimumHeight(70);
                this.f13635k0.setMinHeight(70);
                this.f13635k0.setMinimumHeight(70);
            }
            str2 = "IsIabPurpose";
            str = "";
            str3 = "OTT_DEFAULT_USER";
        } else if (!this.f13637m0.optBoolean("isAlertNotice")) {
            this.C0.setVisibility(8);
            this.f13645u0.setVisibility(this.f13644t0.u(this.f13637m0));
            this.f13646v0.setVisibility(this.f13644t0.u(this.f13637m0));
            if (this.f13637m0.optBoolean("IsIabPurpose")) {
                this.f13645u0.setVisibility(this.f13637m0.optBoolean("HasConsentOptOut") ? 0 : 8);
                this.f13646v0.setVisibility(this.f13637m0.optBoolean("HasLegIntOptOut") ? 0 : 8);
            }
            this.f13649y0.setVisibility(this.f13644t0.s(this.f13637m0));
            this.G0.setText(this.f13644t0.f13298k.F.f14064a.f14003e);
            str2 = "IsIabPurpose";
            str = "";
            str3 = "OTT_DEFAULT_USER";
            G0(false, this.f13644t0.f13298k.f14151y, this.f13649y0, this.B0, this.G0);
        } else {
            str2 = "IsIabPurpose";
            str = "";
            str3 = "OTT_DEFAULT_USER";
            this.f13645u0.setVisibility(8);
            this.f13646v0.setVisibility(8);
            r.x xVar = this.f13644t0.f13298k;
            if (Boolean.parseBoolean(xVar.I)) {
                B0(this.Z, xVar.f14139m);
                B0(this.f13629a0, xVar.f14140n);
                B0(this.f13630f0, xVar.f14141o);
                B0(this.f13631g0, xVar.f14142p);
                B0(this.f13632h0, xVar.f14144r);
                this.f13633i0.setBackgroundColor(Color.parseColor(this.f13644t0.r()));
            } else {
                this.C0.setVisibility(8);
            }
            o oVar = this.f13644t0.f13298k.D;
            String str7 = oVar.f14065b;
            r.c cVar2 = oVar.f14064a;
            String str8 = cVar2.f14003e;
            boolean a11 = cVar2.a();
            if (b.c.o(str7) || !a11 || !v.b.i(getActivity(), OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
                this.R0.setVisibility(8);
            } else {
                this.R0.setVisibility(0);
                try {
                    x.s(str7, getActivity(), this.f13644t0.k(), this.f13644t0.r(), this.Q0, false);
                    this.S0.setText(str8);
                    this.S0.setTextColor(Color.parseColor(this.f13644t0.r()));
                    this.T0.setBackgroundColor(Color.parseColor(this.f13644t0.r()));
                } catch (Exception e10) {
                    OTLogger.a(6, "OneTrust", "Exception while rendering QR code," + e10);
                }
            }
        }
        String str9 = str2;
        this.f13647w0.setVisibility(this.f13637m0.optBoolean(str9) ? 0 : 8);
        this.f13648x0.setVisibility((!this.f13637m0.optBoolean(str9) || !k.z(this.f13637m0)) ? 8 : 0);
        if (this.f13637m0.optString("Status").contains("always")) {
            if (!this.f13637m0.optBoolean("isAlertNotice")) {
                this.f13645u0.setVisibility(0);
            }
            String b10 = this.f13644t0.b();
            if (this.f13644t0.t()) {
                z10 = true;
                this.O.setText(this.f13644t0.c(!this.f13637m0.optBoolean(str9)));
                this.I0.setVisibility(0);
                this.I0.setText(b10);
            } else {
                z10 = true;
                this.O.setText(b10);
                d();
            }
            this.L0.setVisibility(8);
            if (b.c.o(b10)) {
                this.f13645u0.setVisibility(8);
            }
        } else {
            z10 = true;
            if (this.f13644t0.t() && !this.f13637m0.optBoolean("isAlertNotice")) {
                OTLogger.a(3, "TVPCDetail", "Showing Consent Toggle UI");
                this.L0.setVisibility(8);
                this.M0.setVisibility(8);
                this.O.setText(this.f13644t0.c(!this.f13637m0.optBoolean(str9)));
                this.P.setText(this.f13644t0.f13296i);
                int purposeLegitInterestLocal = this.Y.getPurposeLegitInterestLocal(this.f13637m0.optString("CustomGroupId"));
                int a12 = this.f13644t0.a(purposeLegitInterestLocal);
                this.f13646v0.setVisibility(a12);
                this.K0.setVisibility(a12);
                this.J0.setVisibility(0);
                if (a12 == 0) {
                    this.K0.setChecked(purposeLegitInterestLocal == 1);
                }
                this.J0.setChecked(this.Y.getPurposeConsentLocal(this.f13637m0.optString("CustomGroupId")) == 1);
            }
        }
        this.L.setVisibility(8);
        this.f13643s0.setVisibility(this.f13647w0.getVisibility());
        if (!this.f13641q0 && !c.w(this.f13637m0)) {
            Context context4 = this.R;
            SharedPreferences sharedPreferences2 = context4.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str3, 0);
            if (x.v(new h.d(context4, str3, false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                str4 = str;
                fVar = new h.f(context4, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", str4));
            } else {
                str4 = str;
                z10 = false;
                fVar = null;
            }
            if (z10) {
                sharedPreferences2 = fVar;
            }
            String string = sharedPreferences2.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", str4);
            OTLogger.a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
            if (!b.c.o(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e11) {
                    OTLogger.a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e11.getMessage());
                }
                JSONArray optJSONArray = this.f13637m0.optJSONArray("SubGroups");
                Objects.requireNonNull(optJSONArray);
                j jVar = new j(optJSONArray, this.R, this.Y, this, jSONObject);
                this.f13642r0 = jVar;
                this.Q.setAdapter(jVar);
                this.L.setText(a10.f13268d);
                this.L.setVisibility(0);
                this.f13643s0.setVisibility(0);
            }
            jSONObject = new JSONObject();
            JSONArray optJSONArray2 = this.f13637m0.optJSONArray("SubGroups");
            Objects.requireNonNull(optJSONArray2);
            j jVar2 = new j(optJSONArray2, this.R, this.Y, this, jSONObject);
            this.f13642r0 = jVar2;
            this.Q.setAdapter(jVar2);
            this.L.setText(a10.f13268d);
            this.L.setVisibility(0);
            this.f13643s0.setVisibility(0);
        }
    }

    public void c() {
        View view;
        if (this.f13637m0.optBoolean("IS_PARTNERS_LINK")) {
            this.f13634j0.requestFocus();
            return;
        }
        if (this.f13645u0.getVisibility() == 0) {
            view = this.f13645u0;
        } else if (this.f13646v0.getVisibility() == 0) {
            view = this.f13646v0;
        } else if (this.K.getVisibility() == 0) {
            view = this.K;
        } else {
            return;
        }
        view.requestFocus();
    }

    public final void d() {
        CheckBox checkBox;
        if (this.Y.getPurposeConsentLocal(this.f13637m0.optString("CustomGroupId")) == 1) {
            this.L0.setChecked(true);
            checkBox = this.M0;
        } else {
            this.M0.setChecked(true);
            checkBox = this.L0;
        }
        checkBox.setChecked(false);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.R = getContext();
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.R;
        int i10 = fd.e.ot_pc_groupdetail_tv;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        z0(inflate);
        b();
        return inflate;
    }

    @RequiresApi
    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.tv_sg_card_on) {
            if (z10) {
                r.f fVar = this.f13644t0.f13298k.f14151y;
                C0(fVar.f14046j, fVar.f14045i);
                this.f13645u0.setCardElevation(6.0f);
            } else {
                C0(this.f13644t0.r(), this.P0);
                this.f13645u0.setCardElevation(1.0f);
            }
        }
        if (view.getId() == fd.d.tv_sg_card_off) {
            if (z10) {
                r.f fVar2 = this.f13644t0.f13298k.f14151y;
                H0(fVar2.f14046j, fVar2.f14045i);
                this.f13646v0.setCardElevation(6.0f);
            } else {
                H0(this.f13644t0.r(), this.P0);
                this.f13646v0.setCardElevation(1.0f);
            }
        }
        if (view.getId() == fd.d.card_list_of_partners) {
            G0(z10, this.f13644t0.f13298k.f14151y, this.f13647w0, this.f13650z0, this.E0);
        }
        if (view.getId() == fd.d.card_list_of_policy_link) {
            G0(z10, this.f13644t0.f13298k.f14151y, this.f13648x0, this.A0, this.F0);
        }
        if (view.getId() == fd.d.card_list_of_sdks) {
            G0(z10, this.f13644t0.f13298k.f14151y, this.f13649y0, this.B0, this.G0);
        }
        if (view.getId() == fd.d.tv_btn_google_vendor) {
            n.d.l(z10, this.f13635k0, this.f13644t0.f13298k.f14151y);
        }
        if (view.getId() == fd.d.tv_btn_iab_vendor) {
            n.d.l(z10, this.f13634j0, this.f13644t0.f13298k.f14151y);
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (!this.f13644t0.t()) {
            if (view.getId() == fd.d.tv_sg_card_on && n.d.a(i10, keyEvent) == 21) {
                if (!this.L0.isChecked()) {
                    J0(true);
                    this.L0.setChecked(true);
                    this.M0.setChecked(false);
                }
            } else if (view.getId() == fd.d.tv_sg_card_off && n.d.a(i10, keyEvent) == 21 && !this.M0.isChecked()) {
                J0(false);
                this.L0.setChecked(false);
                this.M0.setChecked(true);
            }
        } else if (view.getId() == fd.d.tv_sg_card_on && n.d.a(i10, keyEvent) == 21) {
            boolean z10 = !this.J0.isChecked();
            this.J0.setChecked(z10);
            J0(z10);
        } else if (view.getId() == fd.d.tv_sg_card_off && n.d.a(i10, keyEvent) == 21) {
            CheckBox checkBox = this.K0;
            checkBox.setChecked(!checkBox.isChecked());
        }
        if (view.getId() == fd.d.card_list_of_partners && n.d.a(i10, keyEvent) == 21) {
            HashMap hashMap = new HashMap();
            if (!this.f13637m0.optString("Type").equals("IAB2_STACK") && !this.f13637m0.optString("Type").equals("IAB2V2_STACK")) {
                hashMap.put(this.f13637m0.optString("CustomGroupId"), this.f13637m0.optString("Type"));
            }
            JSONArray v10 = c.v(this.f13637m0);
            if (v10 != null) {
                for (int i11 = 0; i11 < v10.length(); i11++) {
                    JSONObject optJSONObject = v10.optJSONObject(i11);
                    if (optJSONObject.optBoolean("IsIabPurpose")) {
                        hashMap.put(optJSONObject.optString("CustomGroupId"), optJSONObject.optString("Type"));
                    }
                }
            }
            ((p) this.f13640p0).a((Map<String, String>) hashMap);
        }
        if (view.getId() == fd.d.card_list_of_policy_link && n.d.a(i10, keyEvent) == 21) {
            ((p) this.f13640p0).t(this.f13637m0, false, true);
        }
        if (i10 == 4 && keyEvent.getAction() == 1) {
            ((p) this.f13640p0).a(1);
        }
        if (n.d.a(i10, keyEvent) == 24 || (view.getId() == fd.d.qrcode_img_tv && n.d.a(i10, keyEvent) == 24)) {
            ((p) this.f13640p0).a(24);
            return true;
        }
        if (view.getId() == fd.d.ot_iab_legal_desc_tv && n.d.a(i10, keyEvent) == 24) {
            ((p) this.f13640p0).a(24);
        }
        if (view.getId() == fd.d.tv_category_desc && n.d.a(i10, keyEvent) == 24) {
            ((p) this.f13640p0).a(24);
        }
        if (view.getId() == fd.d.tv_category_title && n.d.a(i10, keyEvent) == 24) {
            ((p) this.f13640p0).a(24);
        }
        if (view.getId() == fd.d.tv_btn_google_vendor && n.d.a(i10, keyEvent) == 21) {
            ((p) this.f13640p0).a(18);
        }
        if (view.getId() == fd.d.tv_btn_iab_vendor && n.d.a(i10, keyEvent) == 21) {
            ((p) this.f13640p0).a(17);
        }
        if (view.getId() == fd.d.card_list_of_sdks && n.d.a(i10, keyEvent) == 21) {
            ArrayList arrayList = new ArrayList();
            if (!b.a.c(this.f13637m0.optJSONArray("FirstPartyCookies"))) {
                arrayList.add(this.f13637m0.optString("CustomGroupId"));
            }
            JSONArray v11 = c.v(this.f13637m0);
            if (v11 != null) {
                for (int i12 = 0; i12 < v11.length(); i12++) {
                    JSONObject optJSONObject2 = v11.optJSONObject(i12);
                    if (!optJSONObject2.optBoolean("IsIabPurpose") && optJSONObject2.optBoolean("ShowSDKListLink")) {
                        arrayList.add(optJSONObject2.optString("CustomGroupId"));
                    }
                }
            }
            ((p) this.f13640p0).D0(arrayList);
        }
        return false;
    }

    public void t(JSONObject jSONObject, boolean z10, boolean z11) {
        ((p) this.f13640p0).t(jSONObject, z10, z11);
    }

    public final void z0(@NonNull View view) {
        this.I = (TextView) view.findViewById(fd.d.tv_category_title);
        this.K = (TextView) view.findViewById(fd.d.tv_category_desc);
        this.S = (LinearLayout) view.findViewById(fd.d.group_status_on);
        this.T = (LinearLayout) view.findViewById(fd.d.group_status_off);
        this.f13636l0 = (TextView) view.findViewById(fd.d.tv_vl_desc);
        this.Q = (RecyclerView) view.findViewById(fd.d.tv_subgroup_list);
        this.L = (TextView) view.findViewById(fd.d.subgroup_list_title);
        this.f13643s0 = view.findViewById(fd.d.ot_grp_dtl_sg_div);
        this.f13638n0 = (LinearLayout) view.findViewById(fd.d.tv_grp_detail_lyt);
        this.f13645u0 = (CardView) view.findViewById(fd.d.tv_sg_card_on);
        this.f13646v0 = (CardView) view.findViewById(fd.d.tv_sg_card_off);
        this.L0 = (CheckBox) view.findViewById(fd.d.tv_consent_on_cb);
        this.M0 = (CheckBox) view.findViewById(fd.d.tv_consent_off_cb);
        this.Q.setHasFixedSize(true);
        this.Q.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f13645u0.setOnKeyListener(this);
        this.f13646v0.setOnKeyListener(this);
        this.f13645u0.setOnFocusChangeListener(this);
        this.f13646v0.setOnFocusChangeListener(this);
        this.O = (TextView) view.findViewById(fd.d.group_status_on_tv);
        this.P = (TextView) view.findViewById(fd.d.group_status_off_tv);
        this.X = (TextView) view.findViewById(fd.d.ot_iab_legal_desc_tv);
        this.I0 = (TextView) view.findViewById(fd.d.always_active_status_iab);
        this.J0 = (CheckBox) view.findViewById(fd.d.tv_consent_cb);
        this.K0 = (CheckBox) view.findViewById(fd.d.tv_li_cb);
        this.C0 = (LinearLayout) view.findViewById(fd.d.tv_dsid_layout);
        this.Z = (TextView) view.findViewById(fd.d.tv_dsid_title);
        this.f13629a0 = (TextView) view.findViewById(fd.d.tv_dsid);
        this.f13630f0 = (TextView) view.findViewById(fd.d.tv_timestamp_title);
        this.f13631g0 = (TextView) view.findViewById(fd.d.tv_timestamp);
        this.f13632h0 = (TextView) view.findViewById(fd.d.tv_dsid_description);
        this.f13633i0 = view.findViewById(fd.d.tv_dsid_divider);
        this.D0 = (LinearLayout) view.findViewById(fd.d.tv_partners_layout);
        this.f13634j0 = (Button) view.findViewById(fd.d.tv_btn_iab_vendor);
        this.f13635k0 = (Button) view.findViewById(fd.d.tv_btn_google_vendor);
        this.K0.setOnCheckedChangeListener(new e(this));
        this.f13647w0 = (CardView) view.findViewById(fd.d.card_list_of_partners);
        this.f13648x0 = (CardView) view.findViewById(fd.d.card_list_of_policy_link);
        this.f13650z0 = (LinearLayout) view.findViewById(fd.d.list_of_partners_lyt);
        this.A0 = (LinearLayout) view.findViewById(fd.d.list_of_policy_link_layout);
        this.E0 = (TextView) view.findViewById(fd.d.list_of_partners_tv);
        this.F0 = (TextView) view.findViewById(fd.d.list_of_policy_link_tv);
        this.f13649y0 = (CardView) view.findViewById(fd.d.card_list_of_sdks);
        this.B0 = (LinearLayout) view.findViewById(fd.d.list_of_sdks_lyt);
        this.G0 = (TextView) view.findViewById(fd.d.list_of_sdks_tv);
        this.H0 = (RelativeLayout) view.findViewById(fd.d.ot_tv_pc_detail_parent_lyt);
        this.f13647w0.setOnKeyListener(this);
        this.f13647w0.setOnFocusChangeListener(this);
        this.f13648x0.setOnKeyListener(this);
        this.f13648x0.setOnFocusChangeListener(this);
        this.f13649y0.setOnKeyListener(this);
        this.f13649y0.setOnFocusChangeListener(this);
        this.X.setOnKeyListener(this);
        this.K.setOnKeyListener(this);
        this.I.setOnKeyListener(this);
        this.f13634j0.setOnKeyListener(this);
        this.f13634j0.setOnFocusChangeListener(this);
        this.f13635k0.setOnFocusChangeListener(this);
        this.f13635k0.setOnKeyListener(this);
        this.f13636l0.setOnKeyListener(this);
        this.R0 = (LinearLayout) view.findViewById(fd.d.tv_qr_code);
        this.Q0 = (ImageView) view.findViewById(fd.d.qrcode_img_tv);
        this.S0 = (TextView) view.findViewById(fd.d.tv_qr_code_text);
        this.T0 = view.findViewById(fd.d.ot_qr_code_tv_div);
        this.Q0.setOnKeyListener(this);
        this.S0.setOnKeyListener(this);
    }
}
