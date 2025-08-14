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
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import d.b;
import e.x;
import fd.d;
import fd.g;
import h.e;
import h.f;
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

public class m extends Fragment implements j.a, View.OnKeyListener, View.OnFocusChangeListener {
    public CardView A0;
    public LinearLayout B0;
    public TextView C0;
    public String D0;
    public TextView I;
    public TextView K;
    public TextView L;
    public TextView O;
    public TextView P;
    public RecyclerView Q;
    public Context R;
    public LinearLayout S;
    public LinearLayout T;
    public TextView X;
    public OTPublishersHeadlessSDK Y;
    public JSONObject Z;

    /* renamed from: a0  reason: collision with root package name */
    public LinearLayout f13658a0;

    /* renamed from: f0  reason: collision with root package name */
    public d.a f13659f0;

    /* renamed from: g0  reason: collision with root package name */
    public a f13660g0;

    /* renamed from: h0  reason: collision with root package name */
    public boolean f13661h0;

    /* renamed from: i0  reason: collision with root package name */
    public j f13662i0;

    /* renamed from: j0  reason: collision with root package name */
    public View f13663j0;

    /* renamed from: k0  reason: collision with root package name */
    public c f13664k0;

    /* renamed from: l0  reason: collision with root package name */
    public CardView f13665l0;

    /* renamed from: m0  reason: collision with root package name */
    public CardView f13666m0;

    /* renamed from: n0  reason: collision with root package name */
    public TextView f13667n0;

    /* renamed from: o0  reason: collision with root package name */
    public CheckBox f13668o0;

    /* renamed from: p0  reason: collision with root package name */
    public CheckBox f13669p0;

    /* renamed from: q0  reason: collision with root package name */
    public CheckBox f13670q0;

    /* renamed from: r0  reason: collision with root package name */
    public CheckBox f13671r0;

    /* renamed from: s0  reason: collision with root package name */
    public ImageView f13672s0;

    /* renamed from: t0  reason: collision with root package name */
    public int f13673t0;

    /* renamed from: u0  reason: collision with root package name */
    public CardView f13674u0;

    /* renamed from: v0  reason: collision with root package name */
    public CardView f13675v0;

    /* renamed from: w0  reason: collision with root package name */
    public LinearLayout f13676w0;

    /* renamed from: x0  reason: collision with root package name */
    public LinearLayout f13677x0;

    /* renamed from: y0  reason: collision with root package name */
    public TextView f13678y0;

    /* renamed from: z0  reason: collision with root package name */
    public TextView f13679z0;

    public interface a {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(CompoundButton compoundButton, boolean z10) {
        int i10 = 1;
        if (this.f13673t0 > 1) {
            i10 = 3;
        }
        this.f13673t0 = i10;
    }

    /* access modifiers changed from: private */
    public void G0(CompoundButton compoundButton, boolean z10) {
        String optString = this.Z.optString("CustomGroupId");
        this.Y.updatePurposeLegitInterest(optString, z10);
        E0(z10, optString, 11);
        int i10 = 0;
        if (this.Z.has("SubGroups") && b.c.o(this.Z.optString("Parent"))) {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.Y;
            JSONObject jSONObject = this.Z;
            while (i10 < jSONObject.getJSONArray("SubGroups").length()) {
                try {
                    oTPublishersHeadlessSDK.updatePurposeLegitInterest(jSONObject.getJSONArray("SubGroups").getJSONObject(i10).optString("CustomGroupId"), z10);
                    i10++;
                } catch (Exception e10) {
                    OTLogger.a(6, "OneTrust", "error while updating subgroup LI status on TV, err : " + e10.getMessage());
                }
            }
        } else if (!this.Z.has("SubGroups") && !b.c.o(this.Z.optString("Parent"))) {
            String optString2 = this.Z.optString("Parent");
            if (!z10) {
                this.Y.updatePurposeLegitInterest(optString2, false);
            } else {
                try {
                    if (c.o().i(optString2, this.Y)) {
                        this.Y.updatePurposeLegitInterest(optString2, true);
                    }
                } catch (JSONException e11) {
                    OTLogger.a(6, "OneTrust", "error while updating parent LI status on TV, err: " + e11.getMessage());
                }
            }
        }
        j jVar = this.f13662i0;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
        int i11 = this.f13673t0;
        int i12 = 2;
        if (!(i11 == 0 || i11 == 2)) {
            i12 = 3;
        }
        this.f13673t0 = i12;
    }

    public final void A0(@NonNull View view) {
        this.I = (TextView) view.findViewById(d.tv_category_title);
        this.K = (TextView) view.findViewById(d.tv_category_desc);
        this.S = (LinearLayout) view.findViewById(d.group_status_on);
        this.T = (LinearLayout) view.findViewById(d.group_status_off);
        this.Q = (RecyclerView) view.findViewById(d.tv_subgroup_list);
        this.L = (TextView) view.findViewById(d.subgroup_list_title);
        this.f13663j0 = view.findViewById(d.ot_grp_dtl_sg_div);
        this.f13658a0 = (LinearLayout) view.findViewById(d.tv_grp_detail_lyt);
        this.f13665l0 = (CardView) view.findViewById(d.tv_sg_card_on);
        this.f13666m0 = (CardView) view.findViewById(d.tv_sg_card_off);
        this.f13670q0 = (CheckBox) view.findViewById(d.tv_consent_on_sg_cb);
        this.f13671r0 = (CheckBox) view.findViewById(d.tv_consent_off_sg_cb);
        this.O = (TextView) view.findViewById(d.group_status_on_tv);
        this.P = (TextView) view.findViewById(d.group_status_off_tv);
        this.X = (TextView) view.findViewById(d.ot_iab_legal_desc_tv);
        this.f13667n0 = (TextView) view.findViewById(d.always_active_status_iab);
        this.f13668o0 = (CheckBox) view.findViewById(d.tv_consent_cb);
        this.f13669p0 = (CheckBox) view.findViewById(d.tv_li_cb);
        this.f13672s0 = (ImageView) view.findViewById(d.tv_sub_grp_back);
        this.Q.setHasFixedSize(true);
        this.Q.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f13665l0.setOnKeyListener(this);
        this.f13666m0.setOnKeyListener(this);
        this.f13665l0.setOnFocusChangeListener(this);
        this.f13666m0.setOnFocusChangeListener(this);
        this.f13672s0.setOnKeyListener(this);
        this.X.setOnKeyListener(this);
        this.f13672s0.setOnFocusChangeListener(this);
        this.A0 = (CardView) view.findViewById(d.card_list_of_sdks_sg);
        this.B0 = (LinearLayout) view.findViewById(d.list_of_sdks_lyt_sg);
        this.C0 = (TextView) view.findViewById(d.list_of_sdks_sg_tv);
        this.f13668o0.setOnCheckedChangeListener(new k(this));
        this.f13669p0.setOnCheckedChangeListener(new l(this));
        this.f13674u0 = (CardView) view.findViewById(d.card_list_of_partners);
        this.f13676w0 = (LinearLayout) view.findViewById(d.list_of_partners_lyt);
        this.f13678y0 = (TextView) view.findViewById(d.list_of_partners_tv);
        this.f13675v0 = (CardView) view.findViewById(d.card_list_of_policy_link);
        this.f13677x0 = (LinearLayout) view.findViewById(d.list_of_policy_link_layout);
        this.f13679z0 = (TextView) view.findViewById(d.list_of_policy_link_tv);
        this.f13674u0.setOnKeyListener(this);
        this.f13674u0.setOnFocusChangeListener(this);
        this.f13675v0.setOnKeyListener(this);
        this.f13675v0.setOnFocusChangeListener(this);
        this.A0.setOnKeyListener(this);
        this.A0.setOnFocusChangeListener(this);
    }

    public final void C0(String str, String str2) {
        int[][] iArr = {new int[]{16842912}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        androidx.core.widget.d.d(this.f13668o0, new ColorStateList(iArr, iArr2));
        androidx.core.widget.d.d(this.f13670q0, new ColorStateList(iArr, iArr2));
        this.f13667n0.setTextColor(Color.parseColor(str));
        this.O.setTextColor(Color.parseColor(str));
        this.S.setBackgroundColor(Color.parseColor(str2));
        n.d.e(this.O, str);
    }

    public final void D0(boolean z10) {
        f fVar;
        boolean z11;
        String optString = this.Z.optString("CustomGroupId");
        E0(z10, optString, 7);
        this.Y.updatePurposeConsent(optString, z10);
        if (!this.Z.optBoolean("IsIabPurpose")) {
            Context requireContext = requireContext();
            new JSONObject();
            SharedPreferences sharedPreferences = requireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(new h.d(requireContext, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(requireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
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
                    if (jSONObject.has(optString)) {
                        jSONArray = new JSONArray(jSONObject.get(optString).toString());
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

    public final void E0(boolean z10, @NonNull String str, int i10) {
        b bVar = new b(i10);
        bVar.f10790b = str;
        bVar.f10791c = z10 ? 1 : 0;
        d.a aVar = this.f13659f0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void F0(boolean z10, r.f fVar, CardView cardView, LinearLayout linearLayout, TextView textView) {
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
            linearLayout.setBackgroundColor(Color.parseColor(this.D0));
            str = this.f13664k0.r();
        }
        textView.setTextColor(Color.parseColor(str));
    }

    public final void H0(String str, String str2) {
        int[][] iArr = {new int[]{16842912}, new int[0]};
        int[] iArr2 = {Color.parseColor(str), Color.parseColor(str)};
        androidx.core.widget.d.d(this.f13669p0, new ColorStateList(iArr, iArr2));
        androidx.core.widget.d.d(this.f13671r0, new ColorStateList(iArr, iArr2));
        this.P.setTextColor(Color.parseColor(str));
        this.T.setBackgroundColor(Color.parseColor(str2));
        n.d.e(this.P, str);
    }

    public void a() {
    }

    @RequiresApi
    public final void b() {
        int i10;
        ImageView imageView;
        int i11;
        int i12;
        JSONObject jSONObject;
        boolean z10;
        boolean z11;
        int i13;
        int i14;
        k kVar = new k();
        this.f13664k0 = c.o();
        p.b a10 = p.b.a();
        Context context = this.R;
        TextView textView = this.I;
        JSONObject jSONObject2 = this.Z;
        String str = "GroupNameOTT";
        if (b.c.o(jSONObject2.optString(str))) {
            str = "GroupName";
        }
        kVar.l(context, textView, jSONObject2.optString(str));
        this.O.setText(a10.f13266b);
        this.P.setText(a10.f13267c);
        this.X.setVisibility(this.f13664k0.q(this.Z));
        kVar.l(this.R, this.X, c.n(this.Z));
        this.f13678y0.setText(this.f13664k0.f13298k.E.f14064a.f14003e);
        this.f13679z0.setText(this.f13664k0.f13304q);
        this.f13672s0.setVisibility(0);
        if (!b.c.o(c.l(this.Z))) {
            kVar.l(this.R, this.K, c.l(this.Z));
        } else {
            this.K.setVisibility(8);
        }
        c cVar = this.f13664k0;
        this.D0 = new n.d().c(cVar.k());
        String r10 = cVar.r();
        this.K.setTextColor(Color.parseColor(r10));
        this.I.setTextColor(Color.parseColor(r10));
        this.f13658a0.setBackgroundColor(Color.parseColor(cVar.k()));
        this.f13663j0.setBackgroundColor(Color.parseColor(r10));
        this.L.setTextColor(Color.parseColor(r10));
        this.X.setTextColor(Color.parseColor(r10));
        F0(false, cVar.f13298k.f14151y, this.f13674u0, this.f13676w0, this.f13678y0);
        F0(false, cVar.f13298k.f14151y, this.f13675v0, this.f13677x0, this.f13679z0);
        C0(r10, this.D0);
        H0(r10, this.D0);
        this.f13665l0.setCardElevation(1.0f);
        this.f13666m0.setCardElevation(1.0f);
        n.d.j(false, cVar.f13298k.f14151y, this.f13672s0);
        d();
        this.f13665l0.setVisibility(this.f13664k0.u(this.Z));
        this.f13666m0.setVisibility(this.f13664k0.u(this.Z));
        if (this.Z.optBoolean("IsIabPurpose")) {
            CardView cardView = this.f13665l0;
            if (this.Z.optBoolean("HasConsentOptOut")) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            cardView.setVisibility(i13);
            CardView cardView2 = this.f13666m0;
            if (this.Z.optBoolean("HasLegIntOptOut")) {
                i14 = 0;
            } else {
                i14 = 8;
            }
            cardView2.setVisibility(i14);
        }
        if (this.f13665l0.getVisibility() == 0) {
            imageView = this.f13672s0;
            i10 = d.tv_sg_card_on;
        } else {
            imageView = this.f13672s0;
            i10 = d.tv_category_desc;
        }
        imageView.setNextFocusDownId(i10);
        CardView cardView3 = this.f13674u0;
        if (this.Z.optBoolean("IsIabPurpose")) {
            i11 = 0;
        } else {
            i11 = 8;
        }
        cardView3.setVisibility(i11);
        CardView cardView4 = this.f13675v0;
        boolean optBoolean = this.Z.optBoolean("IsIabPurpose");
        JSONObject jSONObject3 = this.Z;
        if (!optBoolean || !k.z(jSONObject3)) {
            i12 = 8;
        } else {
            i12 = 0;
        }
        cardView4.setVisibility(i12);
        this.A0.setVisibility(this.f13664k0.s(this.Z));
        this.C0.setText(this.f13664k0.f13298k.F.f14064a.f14003e);
        F0(false, this.f13664k0.f13298k.f14151y, this.A0, this.B0, this.C0);
        boolean z12 = true;
        if (this.Z.optString("Status").contains("always")) {
            if (!this.Z.optBoolean("isAlertNotice")) {
                this.f13665l0.setVisibility(0);
            }
            String b10 = this.f13664k0.b();
            if (this.f13664k0.t()) {
                this.O.setText(this.f13664k0.c(!this.Z.optBoolean("IsIabPurpose")));
                this.f13667n0.setVisibility(0);
                this.f13667n0.setText(b10);
            } else {
                this.O.setText(b10);
                d();
            }
            this.f13670q0.setVisibility(8);
            if (b.c.o(b10)) {
                this.f13665l0.setVisibility(8);
            }
        } else if (this.f13664k0.t()) {
            OTLogger.a(3, "TVPCDetail", "Showing Consent Toggle UI");
            this.f13670q0.setVisibility(8);
            this.f13671r0.setVisibility(8);
            this.O.setText(this.f13664k0.c(!this.Z.optBoolean("IsIabPurpose")));
            this.P.setText(this.f13664k0.f13296i);
            int purposeLegitInterestLocal = this.Y.getPurposeLegitInterestLocal(this.Z.optString("CustomGroupId"));
            int a11 = this.f13664k0.a(purposeLegitInterestLocal);
            this.f13666m0.setVisibility(a11);
            this.f13669p0.setVisibility(a11);
            this.f13668o0.setVisibility(0);
            if (a11 == 0) {
                CheckBox checkBox = this.f13669p0;
                if (purposeLegitInterestLocal == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                checkBox.setChecked(z11);
            }
            int purposeConsentLocal = this.Y.getPurposeConsentLocal(this.Z.optString("CustomGroupId"));
            CheckBox checkBox2 = this.f13668o0;
            if (purposeConsentLocal == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            checkBox2.setChecked(z10);
        }
        this.L.setVisibility(8);
        this.f13663j0.setVisibility(this.f13674u0.getVisibility());
        this.f13663j0.setVisibility(this.f13675v0.getVisibility());
        if (!this.f13661h0 && !c.w(this.Z)) {
            Context context2 = this.R;
            f fVar = null;
            SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(new h.d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            } else {
                z12 = false;
            }
            if (z12) {
                sharedPreferences = fVar;
            }
            String string = sharedPreferences.getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
            OTLogger.a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
            if (!b.c.o(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e10) {
                    OTLogger.a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e10.getMessage());
                }
                JSONObject jSONObject4 = jSONObject;
                JSONArray optJSONArray = this.Z.optJSONArray("SubGroups");
                Objects.requireNonNull(optJSONArray);
                JSONArray jSONArray = optJSONArray;
                j jVar = new j(optJSONArray, this.R, this.Y, this, jSONObject4);
                this.f13662i0 = jVar;
                this.Q.setAdapter(jVar);
                this.L.setText(a10.f13268d);
                this.L.setVisibility(0);
                this.f13663j0.setVisibility(this.f13666m0.getVisibility());
            }
            jSONObject = new JSONObject();
            JSONObject jSONObject42 = jSONObject;
            JSONArray optJSONArray2 = this.Z.optJSONArray("SubGroups");
            Objects.requireNonNull(optJSONArray2);
            JSONArray jSONArray2 = optJSONArray2;
            j jVar2 = new j(optJSONArray2, this.R, this.Y, this, jSONObject42);
            this.f13662i0 = jVar2;
            this.Q.setAdapter(jVar2);
            this.L.setText(a10.f13268d);
            this.L.setVisibility(0);
            this.f13663j0.setVisibility(this.f13666m0.getVisibility());
        }
    }

    public void c() {
        CardView cardView;
        CardView cardView2 = this.f13665l0;
        if (cardView2 == null || cardView2.getVisibility() != 0) {
            CardView cardView3 = this.f13666m0;
            if (cardView3 == null || cardView3.getVisibility() != 0) {
                TextView textView = this.K;
                if (textView != null) {
                    textView.requestFocus();
                    return;
                }
                return;
            }
            cardView = this.f13666m0;
        } else {
            cardView = this.f13665l0;
        }
        cardView.requestFocus();
    }

    public final void d() {
        (this.Y.getPurposeConsentLocal(this.Z.optString("CustomGroupId")) == 1 ? this.f13670q0 : this.f13671r0).setChecked(true);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.R = getContext();
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.R;
        int i10 = fd.e.ot_pc_subgroupdetail_tv;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        A0(inflate);
        b();
        return inflate;
    }

    @RequiresApi
    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == d.tv_sg_card_on) {
            if (z10) {
                r.f fVar = this.f13664k0.f13298k.f14151y;
                C0(fVar.f14046j, fVar.f14045i);
                this.f13665l0.setCardElevation(6.0f);
            } else {
                C0(this.f13664k0.r(), this.D0);
                this.f13665l0.setCardElevation(1.0f);
            }
        }
        if (view.getId() == d.tv_sg_card_off) {
            if (z10) {
                r.f fVar2 = this.f13664k0.f13298k.f14151y;
                H0(fVar2.f14046j, fVar2.f14045i);
                this.f13666m0.setCardElevation(6.0f);
            } else {
                H0(this.f13664k0.r(), this.D0);
                this.f13666m0.setCardElevation(1.0f);
            }
        }
        if (view.getId() == d.card_list_of_partners) {
            F0(z10, this.f13664k0.f13298k.f14151y, this.f13674u0, this.f13676w0, this.f13678y0);
        }
        if (view.getId() == d.card_list_of_policy_link) {
            F0(z10, this.f13664k0.f13298k.f14151y, this.f13675v0, this.f13677x0, this.f13679z0);
        }
        if (view.getId() == d.card_list_of_sdks_sg) {
            F0(z10, this.f13664k0.f13298k.f14151y, this.A0, this.B0, this.C0);
        }
        if (view.getId() == d.tv_sub_grp_back) {
            n.d.j(z10, this.f13664k0.f13298k.f14151y, this.f13672s0);
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        if (!this.f13664k0.t()) {
            if (view.getId() == d.tv_sg_card_on && n.d.a(i10, keyEvent) == 21) {
                if (!this.f13670q0.isChecked()) {
                    D0(true);
                    this.f13670q0.setChecked(true);
                    this.f13671r0.setChecked(false);
                }
            } else if (view.getId() == d.tv_sg_card_off && n.d.a(i10, keyEvent) == 21 && !this.f13671r0.isChecked()) {
                D0(false);
                this.f13670q0.setChecked(false);
                this.f13671r0.setChecked(true);
            }
            this.f13673t0 = 1;
        } else if (view.getId() == d.tv_sg_card_on && n.d.a(i10, keyEvent) == 21) {
            boolean z12 = !this.f13668o0.isChecked();
            this.f13668o0.setChecked(z12);
            D0(z12);
        } else if (view.getId() == d.tv_sg_card_off && n.d.a(i10, keyEvent) == 21) {
            CheckBox checkBox = this.f13669p0;
            checkBox.setChecked(!checkBox.isChecked());
        }
        if (view.getId() == d.card_list_of_partners && n.d.a(i10, keyEvent) == 21) {
            HashMap hashMap = new HashMap();
            hashMap.put(this.Z.optString("CustomGroupId"), this.Z.optString("Type"));
            ((p) this.f13660g0).a((Map<String, String>) hashMap);
        }
        if (view.getId() == d.card_list_of_policy_link && n.d.a(i10, keyEvent) == 21) {
            ((p) this.f13660g0).t(this.Z, true, true);
        }
        if (view.getId() == d.tv_sub_grp_back && n.d.a(i10, keyEvent) == 21) {
            if (this.Y.getPurposeConsentLocal(this.Z.optString("CustomGroupId")) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.Y.getPurposeLegitInterestLocal(this.Z.optString("CustomGroupId")) == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            ((p) this.f13660g0).B0(this.f13673t0, z10, z11);
        }
        if (view.getId() == d.ot_iab_legal_desc_tv && keyEvent.getKeyCode() == 20) {
            ((p) this.f13660g0).a();
            return true;
        }
        if (view.getId() == d.card_list_of_sdks_sg && n.d.a(i10, keyEvent) == 21) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.Z.optString("CustomGroupId"));
            ((p) this.f13660g0).D0(arrayList);
        }
        return false;
    }

    public void t(JSONObject jSONObject, boolean z10, boolean z11) {
        ((p) this.f13660g0).t(jSONObject, z10, z11);
    }
}
