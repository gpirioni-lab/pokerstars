package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import d.b;
import e.x;
import fd.g;
import h.e;
import h.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import l.a;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.m;
import r.v;
import r.w;
import s.j;
import s.t;
import v.c;
import v.d;

public class g0 extends BottomSheetDialogFragment implements View.OnClickListener, j.a, a, t {
    public SwitchCompat A0;
    public SwitchCompat B0;
    public SwitchCompat C0;
    public SwitchCompat D0;
    public RecyclerView E0;
    public RelativeLayout F0;
    public RelativeLayout G0;
    public String H0;
    public boolean I;
    public String I0;
    public String J0;
    public TextView K;
    public FrameLayout K0;
    public TextView L;
    public int L0;
    public ImageView M0;
    public TextView N0;
    public TextView O;
    public k2 O0;
    public TextView P;
    public a1 P0;
    public TextView Q;
    public d.a Q0 = new d.a();
    public TextView R;
    public boolean R0;
    public TextView S;
    public boolean S0;
    public TextView T;
    public boolean T0;
    public boolean U0;
    public JSONObject V0;
    public JSONObject W0;
    public TextView X;
    public String X0;
    public TextView Y;
    public k Y0;
    public TextView Z;
    public Map<String, String> Z0 = new HashMap();

    /* renamed from: a0  reason: collision with root package name */
    public TextView f15132a0;

    /* renamed from: a1  reason: collision with root package name */
    public String f15133a1;

    /* renamed from: b1  reason: collision with root package name */
    public w f15134b1;

    /* renamed from: c1  reason: collision with root package name */
    public OTConfiguration f15135c1;

    /* renamed from: d1  reason: collision with root package name */
    public v f15136d1;

    /* renamed from: e1  reason: collision with root package name */
    public c f15137e1;

    /* renamed from: f0  reason: collision with root package name */
    public TextView f15138f0;

    /* renamed from: f1  reason: collision with root package name */
    public d f15139f1;

    /* renamed from: g0  reason: collision with root package name */
    public TextView f15140g0;

    /* renamed from: g1  reason: collision with root package name */
    public String f15141g1;

    /* renamed from: h0  reason: collision with root package name */
    public TextView f15142h0;

    /* renamed from: h1  reason: collision with root package name */
    public JSONObject f15143h1;

    /* renamed from: i0  reason: collision with root package name */
    public TextView f15144i0;

    /* renamed from: j0  reason: collision with root package name */
    public TextView f15145j0;

    /* renamed from: k0  reason: collision with root package name */
    public TextView f15146k0;

    /* renamed from: l0  reason: collision with root package name */
    public TextView f15147l0;

    /* renamed from: m0  reason: collision with root package name */
    public TextView f15148m0;

    /* renamed from: n0  reason: collision with root package name */
    public TextView f15149n0;

    /* renamed from: o0  reason: collision with root package name */
    public TextView f15150o0;

    /* renamed from: p0  reason: collision with root package name */
    public TextView f15151p0;

    /* renamed from: q0  reason: collision with root package name */
    public TextView f15152q0;

    /* renamed from: r0  reason: collision with root package name */
    public TextView f15153r0;

    /* renamed from: s0  reason: collision with root package name */
    public TextView f15154s0;

    /* renamed from: t0  reason: collision with root package name */
    public BottomSheetDialog f15155t0;

    /* renamed from: u0  reason: collision with root package name */
    public j f15156u0;

    /* renamed from: v0  reason: collision with root package name */
    public Context f15157v0;

    /* renamed from: w0  reason: collision with root package name */
    public OTPublishersHeadlessSDK f15158w0;

    /* renamed from: x0  reason: collision with root package name */
    public a f15159x0;

    /* renamed from: y0  reason: collision with root package name */
    public SwitchCompat f15160y0;

    /* renamed from: z0  reason: collision with root package name */
    public SwitchCompat f15161z0;

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.f15155t0 = (BottomSheetDialog) dialogInterface;
        this.Y0.n(getActivity(), this.f15155t0);
        this.f15155t0.setCancelable(false);
        BottomSheetDialog bottomSheetDialog = this.f15155t0;
        if (!(bottomSheetDialog == null || (jSONObject = this.V0) == null)) {
            bottomSheetDialog.setTitle((CharSequence) this.Y0.g(jSONObject));
        }
        this.f15155t0.setOnKeyListener(new f0(this));
    }

    public static void H0(@NonNull View view, int i10, @Nullable View view2) {
        view.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public void N0(String str, View view) {
        try {
            O0(str, this.f15160y0.isChecked(), this.f15160y0);
            SwitchCompat switchCompat = this.f15160y0;
            JSONArray optJSONArray = this.V0.optJSONArray("FirstPartyCookies");
            if (!b.a.c(optJSONArray) && optJSONArray.length() > 0) {
                R0(switchCompat.isChecked(), str);
            }
            K0(this.f15160y0, false);
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggle " + e10.getMessage());
        }
    }

    public static void P0(@NonNull List<String> list, @NonNull JSONObject jSONObject) {
        if (!jSONObject.optBoolean("ShowSubgroup", false) || jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            list.add(jSONObject.getString("CustomGroupId"));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean S0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 4) {
            return false;
        }
        b(4);
        return false;
    }

    /* access modifiers changed from: private */
    public void T0(String str, View view) {
        try {
            O0(str, this.D0.isChecked(), this.D0);
            SwitchCompat switchCompat = this.D0;
            JSONArray optJSONArray = this.V0.optJSONArray("FirstPartyCookies");
            if (!b.a.c(optJSONArray) && optJSONArray.length() > 0) {
                R0(switchCompat.isChecked(), str);
            }
            K0(this.D0, false);
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupConsentToggleNonIab " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void V0(String str, View view) {
        try {
            U0(str, this.f15161z0.isChecked(), this.f15161z0);
            K0(this.f15161z0, true);
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error in setting subgroup consent parent for parentGroupLegitIntToggle " + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W0(String str, View view) {
        O0(str, this.A0.isChecked(), this.A0);
        R0(this.A0.isChecked(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X0(String str, View view) {
        O0(str, this.C0.isChecked(), this.C0);
        R0(this.C0.isChecked(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z0(String str, View view) {
        U0(str, this.B0.isChecked(), this.B0);
    }

    public final void I0(@NonNull TextView textView) {
        if (b.c.s(this.f15137e1.M)) {
            textView.setVisibility(8);
            if (k.z(this.V0)) {
                H0(this.f15142h0, 0, (View) null);
                return;
            }
            return;
        }
        textView.setVisibility(0);
    }

    @RequiresApi
    public final void J0(@NonNull TextView textView, r.c cVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        textView.setText(cVar.f14003e);
        textView.setTextColor(Color.parseColor(cVar.f14001c));
        m mVar = cVar.f13999a;
        OTConfiguration oTConfiguration = this.f15135c1;
        String str = mVar.f14062d;
        if (b.c.o(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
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
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!b.c.o(mVar.f14060b)) {
            textView.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        if (!b.c.o(cVar.f14000b)) {
            k.t(textView, Integer.parseInt(cVar.f14000b));
        }
    }

    public final void K0(SwitchCompat switchCompat, boolean z10) {
        JSONArray jSONArray;
        boolean z11;
        f fVar;
        if (this.V0.has("SubGroups")) {
            d dVar = this.f15139f1;
            JSONArray jSONArray2 = this.V0.getJSONArray("SubGroups");
            boolean isChecked = switchCompat.isChecked();
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f15158w0;
            dVar.getClass();
            boolean z12 = false;
            int i10 = 0;
            while (i10 < jSONArray2.length()) {
                JSONObject jSONObject = jSONArray2.getJSONObject(i10);
                boolean optBoolean = jSONObject.optBoolean("HasConsentOptOut", z12);
                String string = jSONObject.getString("CustomGroupId");
                if (z10) {
                    jSONArray = jSONArray2;
                    if (oTPublishersHeadlessSDK.getPurposeLegitInterestLocal(string) >= 0) {
                        oTPublishersHeadlessSDK.updatePurposeLegitInterest(string, isChecked);
                    }
                } else if (optBoolean) {
                    oTPublishersHeadlessSDK.updatePurposeConsent(string, isChecked);
                    Context context = dVar.f15667p;
                    new JSONObject();
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", z12 ? 1 : 0);
                    SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", z12);
                    Boolean bool = Boolean.FALSE;
                    if (x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), z12)) {
                        jSONArray = jSONArray2;
                        fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                        z11 = true;
                    } else {
                        jSONArray = jSONArray2;
                        fVar = null;
                        z11 = false;
                    }
                    if (z11) {
                        sharedPreferences = fVar;
                    }
                    SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                    if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        new f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    }
                    String string2 = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
                    JSONArray jSONArray3 = new JSONArray();
                    if (!b.c.o(string2)) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string2);
                            if (jSONObject2.has(string)) {
                                jSONArray3 = new JSONArray(jSONObject2.get(string).toString());
                            }
                        } catch (JSONException e10) {
                            OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e10.getMessage());
                        }
                    }
                    OTLogger.a(4, "PC Detail", "SDKs of group : " + string + " is " + jSONArray3);
                    for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                        try {
                            dVar.f15666o.updateSDKConsentStatus(jSONArray3.get(i11).toString(), isChecked);
                        } catch (JSONException e11) {
                            OTLogger.a(6, "OneTrust", "Error in setting group sdk status " + e11.getMessage());
                        }
                    }
                } else {
                    jSONArray = jSONArray2;
                }
                i10++;
                jSONArray2 = jSONArray;
                z12 = false;
            }
            this.f15156u0.notifyDataSetChanged();
        }
    }

    public final void L0(@Nullable String str) {
        TextView textView;
        int i10;
        if (str == null || b.c.o(str)) {
            textView = this.R;
            i10 = 8;
        } else {
            this.Y0.l(this.f15157v0, this.R, str);
            textView = this.R;
            i10 = 0;
        }
        H0(textView, i10, (View) null);
    }

    public void M0(String str, int i10, boolean z10, boolean z11) {
        SwitchCompat switchCompat;
        if (z11) {
            this.f15161z0.setChecked(z10);
            this.f15158w0.updatePurposeLegitInterest(str, z10);
            switchCompat = this.f15161z0;
        } else if (this.I) {
            this.f15160y0.setChecked(z10);
            this.f15158w0.updatePurposeConsent(str, z10);
            switchCompat = this.f15160y0;
        } else {
            this.D0.setChecked(z10);
            this.f15158w0.updatePurposeConsent(str, z10);
            switchCompat = this.D0;
        }
        Q0(z10, switchCompat);
    }

    public final void O0(String str, boolean z10, SwitchCompat switchCompat) {
        OTLogger.a(3, "OTPCDetail", "Updating consent of parent :" + z10);
        this.f15158w0.updatePurposeConsent(str, z10);
        b bVar = new b(7);
        bVar.f10790b = str;
        bVar.f10791c = z10 ? 1 : 0;
        this.Y0.v(bVar, this.Q0);
        Q0(z10, switchCompat);
    }

    public final void Q0(boolean z10, @NonNull SwitchCompat switchCompat) {
        k kVar;
        String str;
        String str2;
        Context context;
        if (z10) {
            kVar = this.Y0;
            context = this.f15157v0;
            w wVar = this.f15139f1.f15664m;
            str = wVar.f14115e;
            str2 = wVar.f14113c;
        } else {
            kVar = this.Y0;
            context = this.f15157v0;
            w wVar2 = this.f15139f1.f15664m;
            str = wVar2.f14115e;
            str2 = wVar2.f14114d;
        }
        kVar.m(context, switchCompat, str, str2);
    }

    public final void R0(boolean z10, @NonNull String str) {
        f fVar;
        boolean z11;
        Context context = this.f15157v0;
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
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
            try {
                this.f15158w0.updateSDKConsentStatus(jSONArray.get(i10).toString(), z10);
            } catch (JSONException e11) {
                OTLogger.a(6, "OTPCDetail", "Error while Updating consent of SDK " + e11.getMessage());
            }
        }
    }

    public final void U0(String str, boolean z10, SwitchCompat switchCompat) {
        this.f15158w0.updatePurposeLegitInterest(str, z10);
        b bVar = new b(11);
        bVar.f10790b = str;
        bVar.f10791c = z10 ? 1 : 0;
        this.Y0.v(bVar, this.Q0);
        Q0(z10, switchCompat);
    }

    public final void Y0() {
        boolean z10;
        String str;
        String str2;
        SwitchCompat switchCompat;
        Context context;
        k kVar;
        String str3 = this.f15139f1.f15655d;
        SwitchCompat switchCompat2 = this.B0;
        if (this.f15158w0.getPurposeLegitInterestLocal(str3) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        switchCompat2.setChecked(z10);
        if (this.f15158w0.getPurposeLegitInterestLocal(str3) == 1) {
            kVar = this.Y0;
            context = this.f15157v0;
            switchCompat = this.B0;
            w wVar = this.f15139f1.f15664m;
            str = wVar.f14115e;
            str2 = wVar.f14113c;
        } else {
            kVar = this.Y0;
            context = this.f15157v0;
            switchCompat = this.B0;
            w wVar2 = this.f15139f1.f15664m;
            str = wVar2.f14115e;
            str2 = wVar2.f14114d;
        }
        kVar.m(context, switchCompat, str, str2);
        this.B0.setOnClickListener(new e0(this, str3));
    }

    public void a() {
        d();
        j jVar = this.f15156u0;
        if (jVar != null) {
            jVar.notifyDataSetChanged();
        }
    }

    public void a(int i10) {
        if (i10 == 1) {
            dismiss();
            a aVar = this.f15159x0;
            if (aVar != null) {
                aVar.a(i10);
            }
        }
        if (i10 == 3) {
            k2 a10 = k2.f15206f0.a(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG, this.Q0, this.f15135c1);
            this.O0 = a10;
            a10.z0(this.f15158w0);
        }
    }

    public final void a1() {
        TextView textView = this.Y;
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        TextView textView2 = this.f15140g0;
        textView2.setPaintFlags(textView2.getPaintFlags() | 8);
        TextView textView3 = this.f15142h0;
        textView3.setPaintFlags(textView3.getPaintFlags() | 8);
        TextView textView4 = this.f15145j0;
        textView4.setPaintFlags(textView4.getPaintFlags() | 8);
        TextView textView5 = this.f15146k0;
        textView5.setPaintFlags(textView5.getPaintFlags() | 8);
        this.f15150o0.setPaintFlags(this.f15146k0.getPaintFlags() | 8);
        TextView textView6 = this.T;
        textView6.setPaintFlags(textView6.getPaintFlags() | 8);
        TextView textView7 = this.f15138f0;
        textView7.setPaintFlags(textView7.getPaintFlags() | 8);
        TextView textView8 = this.f15144i0;
        textView8.setPaintFlags(textView8.getPaintFlags() | 8);
        TextView textView9 = this.f15149n0;
        textView9.setPaintFlags(textView9.getPaintFlags() | 8);
        TextView textView10 = this.f15148m0;
        textView10.setPaintFlags(textView10.getPaintFlags() | 8);
        TextView textView11 = this.f15147l0;
        textView11.setPaintFlags(textView11.getPaintFlags() | 8);
        TextView textView12 = this.f15151p0;
        textView12.setPaintFlags(textView12.getPaintFlags() | 8);
        TextView textView13 = this.f15152q0;
        textView13.setPaintFlags(textView13.getPaintFlags() | 8);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x01d6, code lost:
        if (b.c.o(r9.f15133a1) == false) goto L_0x01e3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0247  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x02f6  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x030a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b() {
        /*
            r18 = this;
            r9 = r18
            androidx.recyclerview.widget.RecyclerView r0 = r9.E0
            r10 = 0
            r11 = 0
            H0(r0, r10, r11)
            android.widget.FrameLayout r0 = r9.K0
            r12 = 8
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.K
            H0(r0, r10, r11)
            android.widget.TextView r0 = r9.R
            java.lang.String r1 = r9.H0
            boolean r1 = b.c.o(r1)
            if (r1 != 0) goto L_0x0021
            r1 = 0
            goto L_0x0023
        L_0x0021:
            r1 = 8
        L_0x0023:
            r0.setVisibility(r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15160y0
            H0(r0, r10, r11)
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15161z0
            H0(r0, r10, r11)
            android.widget.TextView r0 = r9.L
            H0(r0, r10, r11)
            android.widget.TextView r0 = r9.X
            H0(r0, r10, r11)
            android.widget.RelativeLayout r0 = r9.G0
            r1 = 60
            r0.setPadding(r10, r10, r10, r1)
            org.json.JSONObject r0 = r9.W0
            java.lang.String r2 = "IsIabEnabled"
            boolean r0 = r0.optBoolean(r2, r10)
            java.lang.String r2 = "top"
            java.lang.String r3 = "bottom"
            java.lang.String r4 = "IAB"
            java.lang.String r5 = "legal"
            java.lang.String r6 = "user_friendly"
            r13 = 80
            java.lang.String r14 = "Type"
            if (r0 == 0) goto L_0x00a8
            org.json.JSONObject r0 = r9.V0
            java.lang.String r0 = r0.getString(r14)
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto L_0x00a8
            java.lang.String r0 = r9.J0
            if (r0 == 0) goto L_0x0146
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L_0x008a
            android.widget.TextView r0 = r9.f15149n0
            H0(r0, r10, r11)
            android.widget.TextView r0 = r9.f15150o0
            H0(r0, r10, r11)
            android.widget.TextView r0 = r9.f15144i0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15145j0
            H0(r0, r12, r11)
            android.widget.RelativeLayout r0 = r9.F0
            r0.setPadding(r10, r10, r10, r13)
            goto L_0x0146
        L_0x008a:
            java.lang.String r0 = r9.J0
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0146
            android.widget.TextView r0 = r9.f15144i0
            H0(r0, r10, r11)
            android.widget.TextView r0 = r9.f15145j0
            H0(r0, r10, r11)
            android.widget.TextView r0 = r9.f15149n0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15150o0
            H0(r0, r12, r11)
            goto L_0x0146
        L_0x00a8:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            org.json.JSONObject r7 = r9.V0
            java.lang.String r8 = "SubGroups"
            boolean r7 = r7.has(r8)
            if (r7 == 0) goto L_0x00bd
            org.json.JSONObject r0 = r9.V0
            org.json.JSONArray r0 = r0.getJSONArray(r8)
        L_0x00bd:
            r7 = 0
        L_0x00be:
            int r8 = r0.length()
            if (r7 >= r8) goto L_0x0146
            org.json.JSONObject r8 = r0.getJSONObject(r7)
            java.lang.String r8 = r8.getString(r14)
            boolean r8 = r8.contains(r4)
            if (r8 == 0) goto L_0x0142
            java.lang.String r8 = r9.J0
            boolean r8 = r8.equals(r3)
            if (r8 == 0) goto L_0x010b
            android.widget.TextView r8 = r9.f15149n0
            H0(r8, r10, r11)
            android.widget.TextView r8 = r9.f15144i0
            H0(r8, r12, r11)
            java.lang.String r8 = r9.f15133a1
            boolean r8 = r8.equalsIgnoreCase(r6)
            if (r8 == 0) goto L_0x00f7
            android.widget.TextView r8 = r9.f15150o0
            H0(r8, r10, r11)
        L_0x00f1:
            android.widget.TextView r8 = r9.f15145j0
            H0(r8, r12, r11)
            goto L_0x0105
        L_0x00f7:
            java.lang.String r8 = r9.f15133a1
            boolean r8 = r8.equalsIgnoreCase(r5)
            if (r8 == 0) goto L_0x0105
            android.widget.TextView r8 = r9.f15150o0
            H0(r8, r12, r11)
            goto L_0x00f1
        L_0x0105:
            android.widget.RelativeLayout r8 = r9.F0
            r8.setPadding(r10, r10, r10, r13)
            goto L_0x0142
        L_0x010b:
            java.lang.String r8 = r9.J0
            boolean r8 = r8.equals(r2)
            if (r8 == 0) goto L_0x0142
            android.widget.TextView r8 = r9.f15144i0
            H0(r8, r10, r11)
            android.widget.TextView r8 = r9.f15149n0
            H0(r8, r12, r11)
            java.lang.String r8 = r9.f15133a1
            boolean r8 = r8.equalsIgnoreCase(r6)
            if (r8 == 0) goto L_0x0130
            android.widget.TextView r8 = r9.f15150o0
            H0(r8, r12, r11)
            android.widget.TextView r8 = r9.f15145j0
            H0(r8, r10, r11)
            goto L_0x0142
        L_0x0130:
            java.lang.String r8 = r9.f15133a1
            boolean r8 = r8.equalsIgnoreCase(r5)
            if (r8 == 0) goto L_0x0142
            android.widget.TextView r8 = r9.f15150o0
            H0(r8, r12, r11)
            android.widget.TextView r8 = r9.f15145j0
            H0(r8, r12, r11)
        L_0x0142:
            int r7 = r7 + 1
            goto L_0x00be
        L_0x0146:
            v.c r0 = r9.f15137e1
            java.lang.String r0 = r0.M
            boolean r0 = b.c.s(r0)
            if (r0 == 0) goto L_0x015a
            android.widget.TextView r0 = r9.f15150o0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15145j0
            H0(r0, r12, r11)
        L_0x015a:
            org.json.JSONObject r0 = r9.V0
            java.lang.String r15 = "Status"
            java.lang.String r0 = r0.getString(r15)
            java.lang.String r8 = "always"
            boolean r0 = r0.contains(r8)
            r7 = 100
            if (r0 == 0) goto L_0x0171
            androidx.recyclerview.widget.RecyclerView r0 = r9.E0
            r0.setPadding(r10, r1, r10, r7)
        L_0x0171:
            java.lang.String r0 = r9.f15133a1
            boolean r0 = r0.equalsIgnoreCase(r6)
            if (r0 == 0) goto L_0x017a
            goto L_0x01d8
        L_0x017a:
            java.lang.String r0 = r9.f15133a1
            boolean r0 = r0.equalsIgnoreCase(r5)
            if (r0 == 0) goto L_0x01c6
            org.json.JSONObject r0 = r9.V0
            java.lang.String r0 = r0.getString(r14)
            java.lang.String r1 = "COOKIE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01ac
            android.widget.TextView r0 = r9.f15140g0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15145j0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.Y
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15146k0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15150o0
            H0(r0, r12, r11)
            java.lang.String r0 = r9.X0
            goto L_0x01c2
        L_0x01ac:
            android.widget.TextView r0 = r9.f15140g0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15145j0
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.Y
            H0(r0, r12, r11)
            android.widget.TextView r0 = r9.f15146k0
            H0(r0, r12, r11)
            java.lang.String r0 = r9.H0
        L_0x01c2:
            r9.L0(r0)
            goto L_0x01e3
        L_0x01c6:
            org.json.JSONObject r0 = r9.W0
            java.lang.String r1 = r9.f15133a1
            boolean r0 = r0.isNull(r1)
            if (r0 != 0) goto L_0x01d8
            java.lang.String r0 = r9.f15133a1
            boolean r0 = b.c.o(r0)
            if (r0 == 0) goto L_0x01e3
        L_0x01d8:
            n.k r0 = r9.Y0
            android.content.Context r1 = r9.f15157v0
            android.widget.TextView r2 = r9.R
            java.lang.String r3 = r9.H0
            r0.l(r1, r2, r3)
        L_0x01e3:
            s.j r6 = new s.j
            android.content.Context r2 = r9.f15157v0
            int r3 = r9.L0
            v.c r0 = r9.f15137e1
            boolean r4 = r0.f15640o
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r5 = r9.f15135c1
            v.d r1 = r9.f15139f1
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r9.f15158w0
            org.json.JSONObject r13 = r9.f15143h1
            r16 = r0
            r0 = r6
            r17 = r1
            r1 = r18
            r12 = r6
            r6 = r17
            r7 = r16
            r11 = r8
            r8 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f15156u0 = r12
            androidx.recyclerview.widget.RecyclerView r0 = r9.E0
            r0.setAdapter(r12)
            org.json.JSONObject r0 = r9.V0
            java.lang.String r1 = "HasLegIntOptOut"
            boolean r0 = r0.optBoolean(r1, r10)
            r9.S0 = r0
            org.json.JSONObject r0 = r9.V0
            java.lang.String r1 = "HasConsentOptOut"
            boolean r0 = r0.optBoolean(r1, r10)
            r9.T0 = r0
            v.d r0 = r9.f15139f1
            java.lang.String r0 = r0.f15653b
            r9.I0 = r0
            org.json.JSONObject r0 = r9.V0
            java.lang.String r0 = r0.optString(r14)
            org.json.JSONObject r1 = r9.V0
            java.lang.String r1 = r1.optString(r15)
            boolean r1 = r1.contains(r11)
            if (r1 != 0) goto L_0x030a
            boolean r1 = b.c.w(r0)
            if (r1 != 0) goto L_0x030a
            boolean r0 = b.c.u(r0)
            if (r0 == 0) goto L_0x0247
            goto L_0x030a
        L_0x0247:
            android.widget.TextView r0 = r9.K
            r1 = 25
            r0.setPadding(r10, r10, r10, r1)
            v.d r0 = r9.f15139f1
            java.lang.String r0 = r0.f15653b
            boolean r1 = r9.S0
            if (r1 == 0) goto L_0x0285
            java.lang.String r1 = "IAB2_PURPOSE"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L_0x0266
            java.lang.String r1 = "IAB2V2_PURPOSE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0285
        L_0x0266:
            boolean r0 = r9.R0
            if (r0 == 0) goto L_0x0285
            boolean r0 = r9.I
            if (r0 == 0) goto L_0x027a
            androidx.appcompat.widget.SwitchCompat r0 = r9.B0
            r1 = 0
            H0(r0, r10, r1)
            android.widget.TextView r0 = r9.P
            H0(r0, r10, r1)
            goto L_0x029c
        L_0x027a:
            r1 = 0
            androidx.appcompat.widget.SwitchCompat r0 = r9.B0
            r2 = 8
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.P
            goto L_0x0299
        L_0x0285:
            r1 = 0
            r2 = 8
            androidx.appcompat.widget.SwitchCompat r0 = r9.B0
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.P
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15161z0
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.X
        L_0x0299:
            H0(r0, r2, r1)
        L_0x029c:
            boolean r0 = r9.T0
            if (r0 == 0) goto L_0x02f6
            boolean r0 = r9.I
            if (r0 == 0) goto L_0x02b7
            androidx.appcompat.widget.SwitchCompat r0 = r9.A0
            H0(r0, r10, r1)
            android.widget.TextView r0 = r9.O
            H0(r0, r10, r1)
            android.widget.RelativeLayout r0 = r9.F0
            r1 = 100
        L_0x02b2:
            r0.setPadding(r10, r10, r10, r1)
            goto L_0x035d
        L_0x02b7:
            androidx.appcompat.widget.SwitchCompat r0 = r9.A0
            r2 = 8
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.O
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15160y0
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.L
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.C0
            H0(r0, r10, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.D0
            H0(r0, r10, r1)
            java.lang.String r0 = r9.H0
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x02e9
            android.widget.TextView r0 = r9.R
            H0(r0, r10, r1)
            android.widget.RelativeLayout r0 = r9.F0
            r1 = 80
            goto L_0x02b2
        L_0x02e9:
            android.widget.TextView r0 = r9.R
            r2 = 8
            H0(r0, r2, r1)
            android.widget.RelativeLayout r0 = r9.F0
            r0.setPadding(r10, r10, r10, r10)
            goto L_0x035d
        L_0x02f6:
            r2 = 8
            androidx.appcompat.widget.SwitchCompat r0 = r9.A0
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.O
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15160y0
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.L
            goto L_0x034a
        L_0x030a:
            r1 = 0
            r2 = 8
            androidx.appcompat.widget.SwitchCompat r0 = r9.A0
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.C0
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15160y0
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.D0
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.B0
            H0(r0, r2, r1)
            androidx.appcompat.widget.SwitchCompat r0 = r9.f15161z0
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.X
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.P
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.O
            H0(r0, r2, r1)
            boolean r0 = r9.I
            if (r0 == 0) goto L_0x034e
            android.widget.TextView r0 = r9.L
            H0(r0, r10, r1)
            android.widget.TextView r0 = r9.f15132a0
            H0(r0, r10, r1)
            android.widget.TextView r0 = r9.f15154s0
        L_0x034a:
            H0(r0, r2, r1)
            goto L_0x035d
        L_0x034e:
            android.widget.TextView r0 = r9.L
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.f15132a0
            H0(r0, r2, r1)
            android.widget.TextView r0 = r9.f15154s0
            H0(r0, r10, r1)
        L_0x035d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.g0.b():void");
    }

    public void b(int i10) {
        dismiss();
        a aVar = this.f15159x0;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:93:0x03bf, code lost:
        if (b.c.o(r13.f15133a1) == false) goto L_0x03cc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x02db  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0306  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x030b  */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c() {
        /*
            r13 = this;
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r13.f15158w0
            org.json.JSONObject r0 = r0.getPreferenceCenterData()
            r13.W0 = r0
            android.content.Context r0 = r13.f15157v0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "com.onetrust.otpublishers.headless.preference"
            r1.append(r2)
            java.lang.String r2 = "OTT_DEFAULT_USER"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r3 = 0
            android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r3)
            h.d r4 = new h.d
            r4.<init>(r0, r2, r3)
            android.content.SharedPreferences r2 = r4.a()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r2 = r2.getString(r5, r4)
            boolean r2 = e.x.v(r2, r3)
            java.lang.String r4 = ""
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x004e
            java.lang.String r2 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r2 = r1.getString(r2, r4)
            h.f r7 = new h.f
            r7.<init>(r0, r1, r2)
            r0 = 1
            goto L_0x0050
        L_0x004e:
            r7 = r6
            r0 = 0
        L_0x0050:
            if (r0 == 0) goto L_0x0053
            r1 = r7
        L_0x0053:
            java.lang.String r0 = "OT_TEMPLATE_TYPE"
            java.lang.String r0 = r1.getString(r0, r4)
            boolean r1 = b.c.o(r0)
            if (r1 == 0) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r4 = r0
        L_0x0061:
            java.lang.String r0 = "IAB2"
            boolean r0 = r0.equalsIgnoreCase(r4)
            if (r0 != 0) goto L_0x0074
            java.lang.String r0 = "IAB2V2"
            boolean r0 = r0.equalsIgnoreCase(r4)
            if (r0 == 0) goto L_0x0072
            goto L_0x0074
        L_0x0072:
            r0 = 0
            goto L_0x0075
        L_0x0074:
            r0 = 1
        L_0x0075:
            r13.I = r0
            r.w r0 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            if (r0 == 0) goto L_0x01bd
            android.widget.RelativeLayout r1 = r13.F0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r0 = r0.f14111a     // Catch:{ IllegalArgumentException -> 0x01a1 }
            int r0 = android.graphics.Color.parseColor(r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r1.setBackgroundColor(r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.K     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14117g     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.Q     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14118h     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.O     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14120j     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.L     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14120j     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.P     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14121k     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.X     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14121k     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.R     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14119i     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r0 = r13.S     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r1 = r1.f14119i     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r0, r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r0 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r0 = r0.f14122l     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.Z     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15132a0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15153r0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15154s0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r0 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.o r0 = r0.f14124n     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r0 = r0.f14064a     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.T     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15138f0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15144i0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15149n0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r0 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.o r0 = r0.f14123m     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r0 = r0.f14064a     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15148m0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15147l0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15152q0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15151p0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r0 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.o r0 = r0.f14125o     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.c r0 = r0.f14064a     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15146k0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15145j0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.Y     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15140g0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15142h0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15150o0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.J0(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r0 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.o r0 = r0.f14125o     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15146k0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r2 = r0.a()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            v.b.e(r1, r2)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15145j0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r2 = r0.a()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            v.b.e(r1, r2)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.Y     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r2 = r0.a()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            v.b.e(r1, r2)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15140g0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r2 = r0.a()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            v.b.e(r1, r2)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15142h0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r2 = r0.a()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            v.b.e(r1, r2)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.TextView r1 = r13.f15150o0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r0 = r0.a()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            v.b.e(r1, r0)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r13.h()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.ImageView r0 = r13.M0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r1 = r1.f14116f     // Catch:{ IllegalArgumentException -> 0x01a1 }
            int r1 = android.graphics.Color.parseColor(r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r0.setColorFilter(r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            android.widget.ImageView r0 = r13.M0     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.w r1 = r13.f15134b1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.n r1 = r1.f14126p     // Catch:{ IllegalArgumentException -> 0x01a1 }
            java.lang.String r1 = r1.a()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r0.setContentDescription(r1)     // Catch:{ IllegalArgumentException -> 0x01a1 }
            r.v r0 = r13.f15136d1     // Catch:{ IllegalArgumentException -> 0x01a1 }
            if (r0 == 0) goto L_0x019d
            boolean r0 = r0.f14109a     // Catch:{ IllegalArgumentException -> 0x01a1 }
            if (r0 == 0) goto L_0x01bd
        L_0x019d:
            r13.a1()     // Catch:{ IllegalArgumentException -> 0x01a1 }
            goto L_0x01bd
        L_0x01a1:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error while applying Styles to PC Details view, err : "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            java.lang.String r2 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x01bd:
            org.json.JSONObject r0 = r13.W0
            if (r0 == 0) goto L_0x04ed
            v.d r1 = r13.f15139f1
            java.lang.String r1 = r1.f15663l
            r13.f15133a1 = r1
            java.lang.String r1 = "ShowCookieList"
            boolean r0 = r0.getBoolean(r1)
            r13.U0 = r0
            org.json.JSONObject r0 = r13.V0
            java.lang.String r1 = "GroupDescription"
            java.lang.String r0 = r0.optString(r1)
            r13.H0 = r0
            org.json.JSONObject r0 = r13.V0
            java.lang.String r1 = "DescriptionLegal"
            boolean r0 = r0.has(r1)
            if (r0 == 0) goto L_0x01eb
            org.json.JSONObject r0 = r13.V0
            java.lang.String r0 = r0.getString(r1)
            r13.X0 = r0
        L_0x01eb:
            org.json.JSONObject r0 = r13.W0
            java.lang.String r1 = "PCGrpDescLinkPosition"
            boolean r0 = r0.has(r1)
            java.lang.String r2 = "bottom"
            if (r0 == 0) goto L_0x0211
            org.json.JSONObject r0 = r13.W0
            java.lang.String r0 = r0.getString(r1)
            r13.J0 = r0
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x020f
            java.lang.String r0 = r13.J0
            java.lang.String r1 = "null"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0211
        L_0x020f:
            r13.J0 = r2
        L_0x0211:
            e.m r0 = new e.m
            android.content.Context r1 = r13.f15157v0
            r0.<init>(r1)
            e.m r0 = r0.b()
            org.json.JSONObject r1 = r13.V0
            java.lang.String r4 = "SubGroups"
            boolean r1 = r1.has(r4)
            java.lang.String r7 = "top"
            java.lang.String r8 = "IsIabPurpose"
            r9 = 8
            if (r1 == 0) goto L_0x025f
            org.json.JSONObject r1 = r13.V0
            boolean r1 = v.d.i(r1)
            if (r1 == 0) goto L_0x0258
            boolean r1 = r13.U0
            if (r1 == 0) goto L_0x0258
            java.lang.String r1 = r13.J0
            if (r1 == 0) goto L_0x0258
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0248
            android.widget.TextView r1 = r13.f15151p0
        L_0x0244:
            r1.setVisibility(r3)
            goto L_0x0258
        L_0x0248:
            java.lang.String r1 = r13.J0
            boolean r1 = r1.equals(r7)
            if (r1 == 0) goto L_0x0258
            android.widget.TextView r1 = r13.f15151p0
            r1.setVisibility(r9)
            android.widget.TextView r1 = r13.f15147l0
            goto L_0x0244
        L_0x0258:
            org.json.JSONObject r1 = r13.V0
            android.widget.TextView r10 = r13.f15149n0
            android.widget.TextView r11 = r13.f15144i0
            goto L_0x0270
        L_0x025f:
            org.json.JSONObject r1 = r13.V0
            boolean r1 = r1.getBoolean(r8)
            if (r1 != 0) goto L_0x0275
            r13.i()
            org.json.JSONObject r1 = r13.V0
            android.widget.TextView r10 = r13.f15138f0
            android.widget.TextView r11 = r13.T
        L_0x0270:
            java.lang.String r12 = r13.J0
            v.d.c(r1, r10, r11, r12, r0)
        L_0x0275:
            android.widget.RelativeLayout r0 = r13.F0
            r1 = 80
            r0.setPadding(r3, r3, r3, r1)
            org.json.JSONObject r0 = r13.W0
            java.lang.String r1 = "IsIabEnabled"
            boolean r0 = r0.optBoolean(r1, r3)
            if (r0 == 0) goto L_0x02db
            org.json.JSONObject r0 = r13.V0
            boolean r0 = r0.optBoolean(r8, r3)
            if (r0 == 0) goto L_0x02db
            java.lang.String r0 = r13.J0
            if (r0 == 0) goto L_0x02db
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x02b7
            android.widget.TextView r0 = r13.f15138f0
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.P
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.X
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.T
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15140g0
            r13.I0(r0)
            android.widget.TextView r0 = r13.Y
        L_0x02b3:
            H0(r0, r9, r6)
            goto L_0x02fa
        L_0x02b7:
            java.lang.String r0 = r13.J0
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto L_0x02fa
            android.widget.TextView r0 = r13.T
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.P
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.X
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.Y
            r13.I0(r0)
            android.widget.TextView r0 = r13.f15138f0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15140g0
            goto L_0x02b3
        L_0x02db:
            android.widget.TextView r0 = r13.T
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.P
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.X
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.Y
            H0(r0, r9, r6)
            org.json.JSONObject r0 = r13.V0
            boolean r0 = r0.getBoolean(r8)
            if (r0 != 0) goto L_0x02fa
            r13.i()
        L_0x02fa:
            org.json.JSONObject r0 = r13.V0
            boolean r0 = r0.has(r4)
            java.lang.String r1 = "always"
            java.lang.String r2 = "Status"
            if (r0 == 0) goto L_0x030b
            r13.b()
            goto L_0x04c1
        L_0x030b:
            android.widget.RelativeLayout r0 = r13.G0
            r0.setPadding(r3, r3, r3, r3)
            android.widget.TextView r0 = r13.f15147l0
            H0(r0, r9, r6)
            android.widget.FrameLayout r0 = r13.K0
            H0(r0, r3, r6)
            androidx.recyclerview.widget.RecyclerView r0 = r13.E0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.K
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.S
            java.lang.String r4 = r13.H0
            boolean r4 = b.c.o(r4)
            if (r4 != 0) goto L_0x0330
            r4 = 0
            goto L_0x0332
        L_0x0330:
            r4 = 8
        L_0x0332:
            r0.setVisibility(r4)
            android.widget.TextView r0 = r13.R
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.f15160y0
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.f15161z0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.L
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.X
            H0(r0, r9, r6)
            n.k r0 = r13.Y0
            org.json.JSONObject r4 = r13.V0
            java.lang.String r0 = r0.g(r4)
            android.widget.TextView r4 = r13.Q
            r4.setText(r0)
            android.widget.TextView r0 = r13.Q
            androidx.core.view.n0.w0(r0, r5)
            android.widget.TextView r0 = r13.K
            androidx.core.view.n0.w0(r0, r5)
            org.json.JSONObject r0 = r13.W0
            java.lang.String r4 = "Type"
            if (r0 == 0) goto L_0x03cc
            java.lang.String r0 = r13.f15133a1
            java.lang.String r5 = "user_friendly"
            boolean r0 = r0.equalsIgnoreCase(r5)
            if (r0 == 0) goto L_0x0376
            goto L_0x03c1
        L_0x0376:
            java.lang.String r0 = r13.f15133a1
            java.lang.String r5 = "legal"
            boolean r0 = r0.equalsIgnoreCase(r5)
            if (r0 == 0) goto L_0x03af
            org.json.JSONObject r0 = r13.V0
            java.lang.String r0 = r0.getString(r4)
            java.lang.String r5 = "COOKIE"
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto L_0x038f
            goto L_0x03c1
        L_0x038f:
            n.k r0 = r13.Y0
            android.content.Context r5 = r13.f15157v0
            android.widget.TextView r7 = r13.S
            java.lang.String r8 = r13.X0
            r0.l(r5, r7, r8)
            android.widget.TextView r0 = r13.f15140g0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15145j0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.Y
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15146k0
            H0(r0, r9, r6)
            goto L_0x03cc
        L_0x03af:
            org.json.JSONObject r0 = r13.W0
            java.lang.String r5 = r13.f15133a1
            boolean r0 = r0.isNull(r5)
            if (r0 != 0) goto L_0x03c1
            java.lang.String r0 = r13.f15133a1
            boolean r0 = b.c.o(r0)
            if (r0 == 0) goto L_0x03cc
        L_0x03c1:
            n.k r0 = r13.Y0
            android.content.Context r5 = r13.f15157v0
            android.widget.TextView r7 = r13.S
            java.lang.String r8 = r13.H0
            r0.l(r5, r7, r8)
        L_0x03cc:
            org.json.JSONObject r0 = r13.V0
            java.lang.String r5 = "HasLegIntOptOut"
            boolean r0 = r0.optBoolean(r5, r3)
            r13.S0 = r0
            org.json.JSONObject r0 = r13.V0
            java.lang.String r5 = "HasConsentOptOut"
            boolean r0 = r0.optBoolean(r5, r3)
            r13.T0 = r0
            v.d r0 = r13.f15139f1
            java.lang.String r0 = r0.f15653b
            r13.I0 = r0
            org.json.JSONObject r0 = r13.V0
            java.lang.String r0 = r0.optString(r4)
            org.json.JSONObject r4 = r13.V0
            java.lang.String r4 = r4.optString(r2)
            boolean r4 = r4.contains(r1)
            if (r4 != 0) goto L_0x0479
            boolean r4 = b.c.w(r0)
            if (r4 != 0) goto L_0x0479
            boolean r0 = b.c.u(r0)
            if (r0 == 0) goto L_0x0406
            goto L_0x0479
        L_0x0406:
            boolean r0 = r13.S0
            if (r0 == 0) goto L_0x042d
            java.lang.String r0 = r13.I0
            java.lang.String r4 = "IAB2_PURPOSE"
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x041e
            java.lang.String r0 = r13.I0
            java.lang.String r4 = "IAB2V2_PURPOSE"
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x042d
        L_0x041e:
            boolean r0 = r13.R0
            if (r0 == 0) goto L_0x042d
            androidx.appcompat.widget.SwitchCompat r0 = r13.B0
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.P
            H0(r0, r3, r6)
            goto L_0x0442
        L_0x042d:
            androidx.appcompat.widget.SwitchCompat r0 = r13.B0
            r4 = 4
            H0(r0, r4, r6)
            android.widget.TextView r0 = r13.P
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.f15161z0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.X
            H0(r0, r9, r6)
        L_0x0442:
            boolean r0 = r13.T0
            if (r0 == 0) goto L_0x0464
            boolean r0 = r13.I
            if (r0 == 0) goto L_0x0452
            androidx.appcompat.widget.SwitchCompat r0 = r13.A0
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.O
            goto L_0x04be
        L_0x0452:
            androidx.appcompat.widget.SwitchCompat r0 = r13.A0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.O
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.C0
            H0(r0, r3, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.D0
            goto L_0x0475
        L_0x0464:
            androidx.appcompat.widget.SwitchCompat r0 = r13.A0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.O
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.f15160y0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.L
        L_0x0475:
            H0(r0, r9, r6)
            goto L_0x04c1
        L_0x0479:
            androidx.appcompat.widget.SwitchCompat r0 = r13.A0
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.f15160y0
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.B0
            H0(r0, r9, r6)
            androidx.appcompat.widget.SwitchCompat r0 = r13.f15161z0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.X
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.P
            H0(r0, r9, r6)
            boolean r0 = r13.I
            if (r0 == 0) goto L_0x04b2
            android.widget.TextView r0 = r13.L
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15132a0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15153r0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.O
            H0(r0, r3, r6)
            android.widget.TextView r0 = r13.Z
            goto L_0x04be
        L_0x04b2:
            android.widget.TextView r0 = r13.O
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.Z
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15153r0
        L_0x04be:
            H0(r0, r3, r6)
        L_0x04c1:
            r.w r0 = r13.f15134b1
            r.c r0 = r0.f14122l
            org.json.JSONObject r3 = r13.V0
            java.lang.String r2 = r3.optString(r2)
            boolean r1 = r2.contains(r1)
            if (r1 == 0) goto L_0x04ed
            java.lang.String r0 = r0.f14003e
            boolean r0 = b.c.o(r0)
            if (r0 == 0) goto L_0x04ed
            android.widget.TextView r0 = r13.L
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.f15132a0
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.Z
            H0(r0, r9, r6)
            android.widget.TextView r0 = r13.O
            H0(r0, r9, r6)
        L_0x04ed:
            android.content.Context r0 = r13.f15157v0
            boolean r0 = v.b.h(r0)
            if (r0 == 0) goto L_0x0533
            n.k r0 = r13.Y0
            org.json.JSONObject r1 = r13.V0
            java.lang.String r0 = r0.g(r1)
            android.content.Context r1 = r13.f15157v0
            android.widget.RelativeLayout r2 = r13.F0
            int r3 = fd.d.parent_group_consent_toggle
            v.b.b(r1, r0, r2, r3)
            android.content.Context r1 = r13.f15157v0
            android.widget.RelativeLayout r2 = r13.F0
            int r3 = fd.d.parent_group_li_toggle
            v.b.b(r1, r0, r2, r3)
            android.content.Context r1 = r13.f15157v0
            android.widget.RelativeLayout r2 = r13.F0
            int r3 = fd.d.consent_toggle
            v.b.b(r1, r0, r2, r3)
            android.content.Context r1 = r13.f15157v0
            android.widget.RelativeLayout r2 = r13.F0
            int r3 = fd.d.legitInt_toggle
            v.b.b(r1, r0, r2, r3)
            android.content.Context r1 = r13.f15157v0
            android.widget.RelativeLayout r2 = r13.F0
            int r3 = fd.d.consent_toggle_non_iab
            v.b.b(r1, r0, r2, r3)
            android.content.Context r1 = r13.f15157v0
            android.widget.RelativeLayout r2 = r13.F0
            int r3 = fd.d.parent_consent_toggle_non_iab
            v.b.b(r1, r0, r2, r3)
        L_0x0533:
            v.c r0 = r13.f15137e1
            android.widget.TextView r1 = r13.N0
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r13.f15135c1
            r0.d(r1, r2)
            r13.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.g0.c():void");
    }

    public final void d() {
        boolean z10;
        String str = this.f15139f1.f15655d;
        boolean z11 = false;
        if (this.f15158w0.getPurposeConsentLocal(str) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.I) {
            if (this.f15158w0.getPurposeLegitInterestLocal(str) == 1) {
                z11 = true;
            }
            this.f15160y0.setChecked(z10);
            this.f15161z0.setChecked(z11);
            Q0(z10, this.f15160y0);
            Q0(z11, this.f15161z0);
            this.A0.setChecked(z10);
            Q0(z10, this.A0);
            this.B0.setChecked(z11);
            Q0(z11, this.B0);
            return;
        }
        this.D0.setChecked(z10);
        Q0(z10, this.D0);
        this.C0.setChecked(z10);
        Q0(z10, this.C0);
    }

    public final void e() {
        String str = this.f15139f1.f15655d;
        this.f15160y0.setOnClickListener(new z(this, str));
        this.D0.setOnClickListener(new a0(this, str));
        this.f15161z0.setOnClickListener(new b0(this, str));
        this.A0.setOnClickListener(new c0(this, str));
        this.C0.setOnClickListener(new d0(this, str));
        Y0();
    }

    public final void h() {
        w wVar = this.f15134b1;
        String str = wVar.f14120j.f14003e;
        String str2 = wVar.f14121k.f14003e;
        this.f15160y0.setContentDescription(str);
        this.A0.setContentDescription(str);
        this.C0.setContentDescription(str);
        this.D0.setContentDescription(str);
        this.B0.setContentDescription(str2);
        this.f15161z0.setContentDescription(str2);
    }

    public void i() {
        TextView textView;
        if (!this.U0 || this.J0 == null || !d.i(this.V0)) {
            H0(this.f15147l0, 8, (View) null);
            H0(this.f15148m0, 8, (View) null);
        } else if (this.J0.equals("bottom")) {
            H0(this.f15152q0, 0, (View) null);
            H0(this.f15147l0, 8, (View) null);
            textView = this.f15148m0;
            H0(textView, 8, (View) null);
        } else if (this.J0.equals("top")) {
            H0(this.f15147l0, 0, (View) null);
            H0(this.f15148m0, 0, (View) null);
        } else {
            return;
        }
        H0(this.f15151p0, 8, (View) null);
        textView = this.f15152q0;
        H0(textView, 8, (View) null);
    }

    public void onClick(View view) {
        boolean z10;
        boolean z11;
        Bundle bundle;
        int id2 = view.getId();
        if (id2 == fd.d.back_to_pc) {
            b(4);
            return;
        }
        boolean z12 = true;
        if (id2 == fd.d.vendors_list_link || id2 == fd.d.vendors_list_link_below || id2 == fd.d.vendors_list_link_parent || id2 == fd.d.vendors_list_link_parent_below_combined) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (id2 != fd.d.view_legal_text) {
                if (id2 == fd.d.view_legal_text_below || id2 == fd.d.view_legal_text_parent || id2 == fd.d.view_legal_text_parent_below_combined || id2 == fd.d.view_legal_text_parent_below) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    if (!(id2 == fd.d.sdk_list_link || id2 == fd.d.sdk_list_link_child || id2 == fd.d.sdk_list_link_child_below || id2 == fd.d.sdk_list_link_parent_below_combined)) {
                        z12 = false;
                    }
                    if (z12) {
                        if (!this.P0.isAdded() && getActivity() != null) {
                            Bundle bundle2 = new Bundle();
                            try {
                                ArrayList arrayList = new ArrayList();
                                P0(arrayList, this.V0);
                                if (this.V0.has("SubGroups") && this.V0.optBoolean("ShowSubgroup", false)) {
                                    JSONArray jSONArray = this.V0.getJSONArray("SubGroups");
                                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                                        P0(arrayList, jSONArray.getJSONObject(i10));
                                    }
                                }
                                bundle2.putString("OT_GROUP_ID_LIST", arrayList.toString());
                                bundle2.putString("GroupName", this.V0.getString("GroupName"));
                                bundle2.putString("CustomGroupId", this.V0.getString("CustomGroupId"));
                                bundle2.putString("sdkLevelOptOutShow", this.f15141g1);
                                bundle2.putString("SDK_LIST_VIEW_TITLE", this.f15134b1.f14123m.f14064a.f14003e);
                                bundle2.putString("ALWAYS_ACTIVE_TEXT", this.f15134b1.f14122l.f14003e);
                                bundle2.putString("ALWAYS_ACTIVE_TEXT_COLOR", this.f15134b1.f14122l.f14001c);
                            } catch (JSONException e10) {
                                OTLogger.a(6, "OTPCDetail", "error in passing sdklist : " + e10.getMessage());
                            }
                            this.P0.setArguments(bundle2);
                            this.P0.show(getActivity().getSupportFragmentManager(), OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
                            return;
                        }
                        return;
                    } else if (id2 == fd.d.view_iab_illustration) {
                        OTConfiguration oTConfiguration = this.f15135c1;
                        JSONObject jSONObject = this.V0;
                        x xVar = new x();
                        Bundle bundle3 = new Bundle();
                        bundle3.putString("string", OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                        xVar.setArguments(bundle3);
                        xVar.Z = oTConfiguration;
                        xVar.f15313h0 = jSONObject;
                        xVar.R = this.f15158w0;
                        if (!xVar.isAdded()) {
                            xVar.show(((s) this.f15157v0).getSupportFragmentManager(), OTFragmentTags.OT_IAB_ILLUSTRATION_DETAILS_TAG);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
            }
            b.c.n(this.f15157v0, this.f15139f1.f15659h);
        } else if (!this.O0.isAdded() && getActivity() != null) {
            try {
                if (this.V0.optBoolean("IsIabPurpose") || !d.f(this.V0)) {
                    z12 = false;
                }
                if (z12) {
                    bundle = this.f15139f1.a(this.Z0);
                } else {
                    bundle = this.f15139f1.g(this.Z0);
                }
                bundle.putBoolean("generalVendors", z12);
                this.O0.setArguments(bundle);
                k2 k2Var = this.O0;
                k2Var.Q = this;
                k2Var.show(getActivity().getSupportFragmentManager(), OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG);
                this.Y0.v(new b(12), this.Q0);
            } catch (JSONException e11) {
                OTLogger.a(6, "OTPCDetail", "error thrown onClick: Vendor list link " + e11);
            }
        }
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.Y0.n(getActivity(), this.f15155t0);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        Context applicationContext = getContext().getApplicationContext();
        if (applicationContext != null && this.f15158w0 == null) {
            this.f15158w0 = new OTPublishersHeadlessSDK(applicationContext);
        }
        s activity = getActivity();
        if (v.b.i(activity, OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG)) {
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
        onCreateDialog.setOnShowListener(new y(this));
        return onCreateDialog;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x00fe A[Catch:{ JSONException -> 0x0245 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0100 A[Catch:{ JSONException -> 0x0245 }] */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r12, android.view.ViewGroup r13, android.os.Bundle r14) {
        /*
            r11 = this;
            java.lang.String r14 = "Type"
            android.content.Context r0 = r11.getContext()
            r11.f15157v0 = r0
            u.k2$a r0 = u.k2.f15206f0
            d.a r1 = r11.Q0
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r11.f15135c1
            java.lang.String r3 = "OT_VENDOR_LIST"
            u.k2 r0 = r0.a(r3, r1, r2)
            r11.O0 = r0
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r1 = r11.f15158w0
            r0.z0(r1)
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r0 = r11.f15135c1
            r1 = 1
            kotlin.Pair[] r2 = new kotlin.Pair[r1]
            java.lang.String r3 = "FRAGMENT_TAG"
            java.lang.String r4 = "OT_SDK_LIST"
            kotlin.Pair r3 = sk.y.a(r3, r4)
            r4 = 0
            r2[r4] = r3
            android.os.Bundle r2 = androidx.core.os.d.a(r2)
            u.a1 r3 = new u.a1
            r3.<init>()
            r3.setArguments(r2)
            r3.O = r0
            r11.P0 = r3
            r3.Q = r11
            u.a1 r0 = r11.P0
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r2 = r11.f15158w0
            r0.getClass()
            r0.L = r2
            n.k r0 = new n.k
            r0.<init>()
            r11.Y0 = r0
            android.os.Bundle r0 = r11.getArguments()
            v.d r2 = new v.d
            r2.<init>()
            r11.f15139f1 = r2
            java.lang.String r2 = ""
            if (r0 == 0) goto L_0x0073
            java.lang.String r3 = "SUBGROUP_ARRAY"
            java.lang.String r3 = r0.getString(r3)
            java.lang.String r5 = "PARENT_POSITION"
            int r5 = r0.getInt(r5)
            r11.L0 = r5
            java.lang.String r5 = "sdkLevelOptOutShow"
            java.lang.String r0 = r0.getString(r5)
            r11.f15141g1 = r0
            goto L_0x0074
        L_0x0073:
            r3 = r2
        L_0x0074:
            android.content.Context r0 = r11.f15157v0
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r5 = r11.f15135c1
            int r0 = n.k.b(r0, r5)
            v.d r5 = r11.f15139f1
            android.content.Context r6 = r11.f15157v0
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r7 = r11.f15158w0
            r5.getClass()
            boolean r8 = b.c.o(r3)
            r9 = 6
            if (r8 == 0) goto L_0x008e
            goto L_0x025c
        L_0x008e:
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0245 }
            r8.<init>(r3)     // Catch:{ JSONException -> 0x0245 }
            r5.f15652a = r8     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = "ShowSubgroup"
            boolean r3 = r8.optBoolean(r3, r4)     // Catch:{ JSONException -> 0x0245 }
            r5.f15656e = r3     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r3 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "ShowSubgroupToggle"
            boolean r3 = r3.optBoolean(r8, r4)     // Catch:{ JSONException -> 0x0245 }
            r5.f15657f = r3     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r3 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "ShowSubGroupDescription"
            boolean r3 = r3.optBoolean(r8, r4)     // Catch:{ JSONException -> 0x0245 }
            r5.f15658g = r3     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r3 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = r3.optString(r14, r2)     // Catch:{ JSONException -> 0x0245 }
            r5.f15653b = r3     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r3 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = r3.optString(r14)     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "IAB2_STACK"
            boolean r3 = r3.equalsIgnoreCase(r8)     // Catch:{ JSONException -> 0x0245 }
            if (r3 != 0) goto L_0x00d8
            org.json.JSONObject r3 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r14 = r3.optString(r14)     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = "IAB2V2_STACK"
            boolean r14 = r14.equalsIgnoreCase(r3)     // Catch:{ JSONException -> 0x0245 }
            if (r14 == 0) goto L_0x00d6
            goto L_0x00d8
        L_0x00d6:
            r14 = 0
            goto L_0x00d9
        L_0x00d8:
            r14 = 1
        L_0x00d9:
            r5.f15654c = r14     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r14 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = "CustomGroupId"
            java.lang.String r14 = r14.optString(r3)     // Catch:{ JSONException -> 0x0245 }
            r5.f15655d = r14     // Catch:{ JSONException -> 0x0245 }
            r.b0 r14 = new r.b0     // Catch:{ JSONException -> 0x0245 }
            r14.<init>(r6, r0)     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r14.d()     // Catch:{ JSONException -> 0x0245 }
            r5.f15664m = r3     // Catch:{ JSONException -> 0x0245 }
            r.g r14 = r14.f13993a     // Catch:{ JSONException -> 0x0245 }
            r.v r14 = r14.d()     // Catch:{ JSONException -> 0x0245 }
            r5.f15665n = r14     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r14 = r7.getPreferenceCenterData()     // Catch:{ JSONException -> 0x0245 }
            if (r14 != 0) goto L_0x0100
            goto L_0x025c
        L_0x0100:
            java.lang.String r3 = "IabLegalTextUrl"
            java.lang.String r3 = r14.optString(r3)     // Catch:{ JSONException -> 0x0245 }
            r5.f15659h = r3     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = "PCVendorsCountText"
            java.lang.String r3 = r14.optString(r3)     // Catch:{ JSONException -> 0x0245 }
            r5.f15660i = r3     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = "IsIabEnabled"
            boolean r3 = r14.optBoolean(r3)     // Catch:{ JSONException -> 0x0245 }
            r5.f15661j = r3     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = "IabType"
            java.lang.String r3 = r14.optString(r3)     // Catch:{ JSONException -> 0x0245 }
            r5.f15662k = r3     // Catch:{ JSONException -> 0x0245 }
            r5.f15666o = r7     // Catch:{ JSONException -> 0x0245 }
            r5.f15667p = r6     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = "PCGrpDescType"
            java.lang.String r3 = r14.optString(r3, r2)     // Catch:{ JSONException -> 0x0245 }
            r5.f15663l = r3     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.c r3 = r3.f14122l     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r6 = r3.f14003e     // Catch:{ JSONException -> 0x0245 }
            boolean r6 = b.c.o(r6)     // Catch:{ JSONException -> 0x0245 }
            if (r6 == 0) goto L_0x0140
            java.lang.String r6 = "AlwaysActiveText"
            java.lang.String r6 = r14.optString(r6, r2)     // Catch:{ JSONException -> 0x0245 }
            r3.f14003e = r6     // Catch:{ JSONException -> 0x0245 }
        L_0x0140:
            java.lang.String r6 = r3.f14001c     // Catch:{ JSONException -> 0x0245 }
            boolean r6 = b.c.o(r6)     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r7 = "PcLinksTextColor"
            if (r6 == 0) goto L_0x0163
            java.lang.String r6 = r3.f14001c     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = r14.optString(r7)     // Catch:{ JSONException -> 0x0245 }
            boolean r10 = b.c.o(r6)     // Catch:{ JSONException -> 0x0245 }
            if (r10 != 0) goto L_0x0157
            goto L_0x0161
        L_0x0157:
            boolean r6 = b.c.o(r8)     // Catch:{ JSONException -> 0x0245 }
            if (r6 != 0) goto L_0x015f
            r6 = r8
            goto L_0x0161
        L_0x015f:
            java.lang.String r6 = "#3860BE"
        L_0x0161:
            r3.f14001c = r6     // Catch:{ JSONException -> 0x0245 }
        L_0x0163:
            r.w r6 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r6.f14122l = r3     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = r6.f14116f     // Catch:{ JSONException -> 0x0245 }
            boolean r3 = b.c.o(r3)     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r6 = "PcTextColor"
            if (r3 == 0) goto L_0x0179
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = r14.getString(r6)     // Catch:{ JSONException -> 0x0245 }
            r3.f14116f = r8     // Catch:{ JSONException -> 0x0245 }
        L_0x0179:
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = r3.f14111a     // Catch:{ JSONException -> 0x0245 }
            boolean r3 = b.c.o(r3)     // Catch:{ JSONException -> 0x0245 }
            if (r3 == 0) goto L_0x018d
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "PcBackgroundColor"
            java.lang.String r8 = r14.getString(r8)     // Catch:{ JSONException -> 0x0245 }
            r3.f14111a = r8     // Catch:{ JSONException -> 0x0245 }
        L_0x018d:
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = r3.f14115e     // Catch:{ JSONException -> 0x0245 }
            boolean r3 = b.c.o(r3)     // Catch:{ JSONException -> 0x0245 }
            if (r3 == 0) goto L_0x019d
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "#d1d1d1"
            r3.f14115e = r8     // Catch:{ JSONException -> 0x0245 }
        L_0x019d:
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = r3.f14113c     // Catch:{ JSONException -> 0x0245 }
            boolean r3 = b.c.o(r3)     // Catch:{ JSONException -> 0x0245 }
            if (r3 == 0) goto L_0x01ad
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "#67B54B"
            r3.f14113c = r8     // Catch:{ JSONException -> 0x0245 }
        L_0x01ad:
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r3 = r3.f14114d     // Catch:{ JSONException -> 0x0245 }
            boolean r3 = b.c.o(r3)     // Catch:{ JSONException -> 0x0245 }
            if (r3 == 0) goto L_0x01bd
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "#788381"
            r3.f14114d = r8     // Catch:{ JSONException -> 0x0245 }
        L_0x01bd:
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.c r3 = r3.f14117g     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r8 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            v.d.d(r3, r8, r14, r6)     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.c r3 = r3.f14118h     // Catch:{ JSONException -> 0x0245 }
            org.json.JSONObject r8 = r5.f15652a     // Catch:{ JSONException -> 0x0245 }
            v.d.d(r3, r8, r14, r6)     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.c r3 = r3.f14120j     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "BConsentText"
            java.lang.String r8 = r14.optString(r8)     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r10 = r3.f14001c     // Catch:{ JSONException -> 0x0245 }
            boolean r10 = b.c.o(r10)     // Catch:{ JSONException -> 0x0245 }
            if (r10 == 0) goto L_0x01e7
            java.lang.String r10 = r14.optString(r6)     // Catch:{ JSONException -> 0x0245 }
            r3.f14001c = r10     // Catch:{ JSONException -> 0x0245 }
        L_0x01e7:
            r3.f14003e = r8     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.c r3 = r3.f14121k     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r8 = "BLegitInterestText"
            java.lang.String r8 = r14.optString(r8)     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r10 = r3.f14001c     // Catch:{ JSONException -> 0x0245 }
            boolean r10 = b.c.o(r10)     // Catch:{ JSONException -> 0x0245 }
            if (r10 == 0) goto L_0x0201
            java.lang.String r6 = r14.optString(r6)     // Catch:{ JSONException -> 0x0245 }
            r3.f14001c = r6     // Catch:{ JSONException -> 0x0245 }
        L_0x0201:
            r3.f14003e = r8     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.o r3 = r3.f14123m     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r6 = "ThirdPartyCookieListText"
            java.lang.String r8 = "First Party Cookies"
            java.lang.String r6 = r14.optString(r6, r8)     // Catch:{ JSONException -> 0x0245 }
            v.d.e(r3, r6, r14, r7)     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.o r3 = r3.f14124n     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r6 = "VendorListText"
            java.lang.String r6 = r14.getString(r6)     // Catch:{ JSONException -> 0x0245 }
            v.d.e(r3, r6, r14, r7)     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.o r3 = r3.f14125o     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r6 = "PCVendorFullLegalText"
            java.lang.String r6 = r14.optString(r6, r2)     // Catch:{ JSONException -> 0x0245 }
            v.d.e(r3, r6, r14, r7)     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.n r3 = r3.f14126p     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r6 = "PCenterBackText"
            java.lang.String r6 = r14.optString(r6)     // Catch:{ JSONException -> 0x0245 }
            r3.f14063a = r6     // Catch:{ JSONException -> 0x0245 }
            r.w r3 = r5.f15664m     // Catch:{ JSONException -> 0x0245 }
            r.o r3 = r3.f14125o     // Catch:{ JSONException -> 0x0245 }
            java.lang.String r5 = "PCPrivacyLinkActionAriaLabel"
            java.lang.String r14 = r14.optString(r5)     // Catch:{ JSONException -> 0x0245 }
            r3.f14068e = r14     // Catch:{ JSONException -> 0x0245 }
            goto L_0x025c
        L_0x0245:
            r14 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "No Data found to initialize PC Detail Config, "
            r3.append(r5)
            r3.append(r14)
            java.lang.String r14 = r3.toString()
            java.lang.String r3 = "PC Detail"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r3, r14)
        L_0x025c:
            v.d r14 = r11.f15139f1
            org.json.JSONObject r14 = r14.f15652a
            r11.V0 = r14
            v.c r14 = r11.f15137e1
            r3 = 0
            if (r14 != 0) goto L_0x027c
            v.c r14 = new v.c
            r14.<init>()
            r11.f15137e1 = r14
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r5 = r11.f15158w0
            android.content.Context r6 = r11.f15157v0
            boolean r14 = r14.m(r5, r6, r0)
            if (r14 != 0) goto L_0x027c
            r11.dismiss()
            return r3
        L_0x027c:
            v.c r14 = r11.f15137e1
            if (r14 == 0) goto L_0x0284
            boolean r14 = r14.f15640o
            r11.R0 = r14
        L_0x0284:
            v.d r14 = r11.f15139f1
            r.w r0 = r14.f15664m
            r11.f15134b1 = r0
            r.v r14 = r14.f15665n
            r11.f15136d1 = r14
            android.content.Context r14 = r11.f15157v0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            r0.append(r5)
            java.lang.String r5 = "OTT_DEFAULT_USER"
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            android.content.SharedPreferences r0 = r14.getSharedPreferences(r0, r4)
            h.d r6 = new h.d
            r6.<init>(r14, r5, r4)
            android.content.SharedPreferences r5 = r6.a()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r5 = r5.getString(r7, r6)
            boolean r5 = e.x.v(r5, r4)
            if (r5 == 0) goto L_0x02cf
            java.lang.String r3 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r3 = r0.getString(r3, r2)
            h.f r4 = new h.f
            r4.<init>(r14, r0, r3)
            r3 = r4
            r4 = 1
        L_0x02cf:
            if (r4 == 0) goto L_0x02d2
            r0 = r3
        L_0x02d2:
            java.lang.String r14 = "OT_VENDOR_COUNT_FOR_CATEGORIES"
            java.lang.String r14 = r0.getString(r14, r2)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Getting vendorCountForCategoryString = "
            r0.append(r2)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            r2 = 3
            java.lang.String r3 = "IAB2V2Flow"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
            boolean r0 = b.c.o(r14)
            if (r0 != 0) goto L_0x0316
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x02fb }
            r0.<init>(r14)     // Catch:{ JSONException -> 0x02fb }
            goto L_0x031b
        L_0x02fb:
            r14 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Error on getting vendor count for categories : "
            r0.append(r2)
            java.lang.String r14 = r14.getMessage()
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            java.lang.String r0 = "OTSPUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r0, r14)
        L_0x0316:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L_0x031b:
            r11.f15143h1 = r0
            n.k r14 = r11.Y0
            android.content.Context r0 = r11.f15157v0
            int r2 = fd.e.ot_preference_center_details_fragment
            android.view.View r12 = r14.c(r0, r12, r13, r2)
            int r13 = fd.d.main_sub_layout
            android.view.View r13 = r12.findViewById(r13)
            android.widget.RelativeLayout r13 = (android.widget.RelativeLayout) r13
            r11.G0 = r13
            int r13 = fd.d.parent_group_name
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.K = r13
            int r13 = fd.d.parent_group_desc
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.R = r13
            int r13 = fd.d.sub_group_name
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.Q = r13
            int r13 = fd.d.sub_group_desc
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.S = r13
            int r13 = fd.d.group_layout
            android.view.View r13 = r12.findViewById(r13)
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            r11.K0 = r13
            int r13 = fd.d.pc_details_main_layout
            android.view.View r13 = r12.findViewById(r13)
            android.widget.RelativeLayout r13 = (android.widget.RelativeLayout) r13
            r11.F0 = r13
            int r13 = fd.d.tv_consent
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.O = r13
            int r13 = fd.d.tv_legit_Int
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.P = r13
            int r13 = fd.d.parent_group_consent_toggle
            android.view.View r13 = r12.findViewById(r13)
            androidx.appcompat.widget.SwitchCompat r13 = (androidx.appcompat.widget.SwitchCompat) r13
            r11.f15160y0 = r13
            int r13 = fd.d.consent_toggle
            android.view.View r13 = r12.findViewById(r13)
            androidx.appcompat.widget.SwitchCompat r13 = (androidx.appcompat.widget.SwitchCompat) r13
            r11.A0 = r13
            int r13 = fd.d.legitInt_toggle
            android.view.View r13 = r12.findViewById(r13)
            androidx.appcompat.widget.SwitchCompat r13 = (androidx.appcompat.widget.SwitchCompat) r13
            r11.B0 = r13
            int r13 = fd.d.back_to_pc
            android.view.View r13 = r12.findViewById(r13)
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            r11.M0 = r13
            int r13 = fd.d.vendors_list_link
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.T = r13
            int r13 = fd.d.view_legal_text
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.Y = r13
            int r13 = fd.d.parent_tv_consent
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.L = r13
            int r13 = fd.d.parent_tv_legit_Int
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.X = r13
            int r13 = fd.d.parent_group_li_toggle
            android.view.View r13 = r12.findViewById(r13)
            androidx.appcompat.widget.SwitchCompat r13 = (androidx.appcompat.widget.SwitchCompat) r13
            r11.f15161z0 = r13
            int r13 = fd.d.consent_toggle_non_iab
            android.view.View r13 = r12.findViewById(r13)
            androidx.appcompat.widget.SwitchCompat r13 = (androidx.appcompat.widget.SwitchCompat) r13
            r11.C0 = r13
            int r13 = fd.d.parent_consent_toggle_non_iab
            android.view.View r13 = r12.findViewById(r13)
            androidx.appcompat.widget.SwitchCompat r13 = (androidx.appcompat.widget.SwitchCompat) r13
            r11.D0 = r13
            int r13 = fd.d.rv_pc_details
            android.view.View r13 = r12.findViewById(r13)
            androidx.recyclerview.widget.RecyclerView r13 = (androidx.recyclerview.widget.RecyclerView) r13
            r11.E0 = r13
            int r13 = fd.d.alwaysActiveText
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15132a0 = r13
            int r13 = fd.d.alwaysActiveTextChild
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.Z = r13
            int r13 = fd.d.alwaysActiveText_non_iab
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15153r0 = r13
            int r13 = fd.d.vendors_list_link_below
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15138f0 = r13
            int r13 = fd.d.view_legal_text_below
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15140g0 = r13
            int r13 = fd.d.vendors_list_link_parent
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15144i0 = r13
            int r13 = fd.d.view_legal_text_parent
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15145j0 = r13
            int r13 = fd.d.view_legal_text_parent_below
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15146k0 = r13
            int r13 = fd.d.sdk_list_link
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15147l0 = r13
            int r13 = fd.d.sdk_list_link_child
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15148m0 = r13
            int r13 = fd.d.sdk_list_link_parent_below_combined
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15151p0 = r13
            int r13 = fd.d.sdk_list_link_child_below
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15152q0 = r13
            int r13 = fd.d.vendors_list_link_parent_below_combined
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15149n0 = r13
            int r13 = fd.d.view_legal_text_parent_below_combined
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15150o0 = r13
            int r13 = fd.d.parent_alwaysActiveText_non_iab
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15154s0 = r13
            int r13 = fd.d.view_powered_by_logo
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.N0 = r13
            int r13 = fd.d.view_iab_illustration
            android.view.View r13 = r12.findViewById(r13)
            android.widget.TextView r13 = (android.widget.TextView) r13
            r11.f15142h0 = r13
            androidx.recyclerview.widget.RecyclerView r13 = r11.E0
            r13.setHasFixedSize(r1)
            androidx.recyclerview.widget.RecyclerView r13 = r11.E0
            androidx.recyclerview.widget.LinearLayoutManager r14 = new androidx.recyclerview.widget.LinearLayoutManager
            androidx.fragment.app.s r0 = r11.getActivity()
            r14.<init>(r0)
            r13.setLayoutManager(r14)
            android.widget.ImageView r13 = r11.M0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.T
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.Y
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15140g0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15142h0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15138f0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15144i0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15145j0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15149n0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15150o0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15146k0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15147l0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15148m0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15151p0
            r13.setOnClickListener(r11)
            android.widget.TextView r13 = r11.f15152q0
            r13.setOnClickListener(r11)
            r11.c()     // Catch:{ JSONException -> 0x0505 }
            goto L_0x0520
        L_0x0505:
            r13 = move-exception
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "error in populating views with data "
            r14.append(r0)
            java.lang.String r13 = r13.getMessage()
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            java.lang.String r14 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r14, r13)
        L_0x0520:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: u.g0.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.Q0 = null;
        this.f15159x0 = null;
    }

    public void onResume() {
        super.onResume();
        d();
    }
}
