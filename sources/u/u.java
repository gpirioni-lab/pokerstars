package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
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
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import d.b;
import e.x;
import fd.d;
import fd.g;
import h.f;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.b0;
import r.c0;
import r.v;
import v.c;

public class u extends BottomSheetDialogFragment implements View.OnClickListener {
    public String I;
    public TextView K;
    public TextView L;
    public TextView O;
    public RecyclerView P;
    public BottomSheetDialog Q;
    public ImageView R;
    public Context S;
    public OTPublishersHeadlessSDK T;
    public JSONObject X;
    public SwitchCompat Y;
    public RelativeLayout Z;

    /* renamed from: a0  reason: collision with root package name */
    public RelativeLayout f15277a0;

    /* renamed from: f0  reason: collision with root package name */
    public LinearLayout f15278f0;

    /* renamed from: g0  reason: collision with root package name */
    public String f15279g0;

    /* renamed from: h0  reason: collision with root package name */
    public a f15280h0;

    /* renamed from: i0  reason: collision with root package name */
    public View f15281i0;

    /* renamed from: j0  reason: collision with root package name */
    public String f15282j0;

    /* renamed from: k0  reason: collision with root package name */
    public String f15283k0;

    /* renamed from: l0  reason: collision with root package name */
    public String f15284l0;

    /* renamed from: m0  reason: collision with root package name */
    public String f15285m0;

    /* renamed from: n0  reason: collision with root package name */
    public c0 f15286n0;

    /* renamed from: o0  reason: collision with root package name */
    public OTConfiguration f15287o0;

    /* renamed from: p0  reason: collision with root package name */
    public v f15288p0;

    /* renamed from: q0  reason: collision with root package name */
    public k f15289q0;

    /* renamed from: r0  reason: collision with root package name */
    public String f15290r0;

    /* renamed from: s0  reason: collision with root package name */
    public String f15291s0;

    /* renamed from: t0  reason: collision with root package name */
    public d.a f15292t0;

    /* renamed from: u0  reason: collision with root package name */
    public c f15293u0;

    public interface a {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(DialogInterface dialogInterface) {
        JSONObject jSONObject;
        this.Q = (BottomSheetDialog) dialogInterface;
        this.f15289q0.n(getActivity(), this.Q);
        this.Q.setCancelable(false);
        BottomSheetDialog bottomSheetDialog = this.Q;
        if (!(bottomSheetDialog == null || (jSONObject = this.X) == null)) {
            bottomSheetDialog.setTitle((CharSequence) jSONObject.optString("Name"));
        }
        this.Q.setOnKeyListener(new t(this));
    }

    /* access modifiers changed from: private */
    public void C0(View view) {
        this.T.updateVendorConsent(OTVendorListMode.GENERAL, this.f15279g0, this.Y.isChecked());
        if (this.Y.isChecked()) {
            G0(this.Y);
        } else {
            D0(this.Y);
        }
        String optString = this.X.optString("VendorCustomId");
        b bVar = new b(15);
        bVar.f10790b = optString;
        bVar.f10791c = this.Y.isChecked() ? 1 : 0;
        bVar.f10793e = OTVendorListMode.GENERAL;
        d.a aVar = this.f15292t0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    /* access modifiers changed from: private */
    public boolean F0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (!v.b.g(i10, keyEvent)) {
            return false;
        }
        dismiss();
        this.f15280h0.a();
        return false;
    }

    @RequiresApi
    public final void D0(SwitchCompat switchCompat) {
        int i10;
        Drawable drawable;
        if (this.f15285m0 != null) {
            drawable = switchCompat.getTrackDrawable();
            i10 = Color.parseColor(this.f15285m0);
        } else {
            drawable = switchCompat.getTrackDrawable();
            i10 = androidx.core.content.a.getColor(this.S, fd.a.light_greyOT);
        }
        drawable.setTint(i10);
        switchCompat.getThumbDrawable().setTint(this.f15284l0 != null ? Color.parseColor(this.f15284l0) : androidx.core.content.a.getColor(this.S, fd.a.contentTextColorOT));
    }

    @RequiresApi
    public final void E0(@NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = this.X;
        if (jSONObject2 != null) {
            this.K.setText(jSONObject2.getString("Name"));
            n0.w0(this.K, true);
            this.K.setLabelFor(d.general_consent_switch);
            this.I = this.X.getString("PrivacyPolicyUrl");
            String string = this.X.getString("Description");
            JSONArray jSONArray = this.X.getJSONArray("Sdks");
            if (!b.a.c(jSONArray) || !b.c.o(string) || this.f15293u0.f15646u.f14135i) {
                String optString = jSONObject.optString("PCenterCookiesListText");
                if (b.a.c(jSONArray)) {
                    jSONArray = new JSONArray();
                    optString = "";
                }
                this.P.setLayoutManager(new LinearLayoutManager(this.S));
                RecyclerView recyclerView = this.P;
                Context context = this.S;
                String str = this.f15290r0;
                c0 c0Var = this.f15286n0;
                OTConfiguration oTConfiguration = this.f15287o0;
                OTConfiguration oTConfiguration2 = oTConfiguration;
                recyclerView.setAdapter(new s.a(context, jSONArray, str, c0Var, oTConfiguration2, OTVendorListMode.GENERAL, optString, oTConfiguration, Color.parseColor(this.f15291s0), this.f15286n0, string, this.f15293u0));
            }
        }
    }

    @RequiresApi
    public final void G0(SwitchCompat switchCompat) {
        int i10;
        Drawable drawable;
        if (this.f15285m0 != null) {
            drawable = switchCompat.getTrackDrawable();
            i10 = Color.parseColor(this.f15285m0);
        } else {
            drawable = switchCompat.getTrackDrawable();
            i10 = androidx.core.content.a.getColor(this.S, fd.a.light_greyOT);
        }
        drawable.setTint(i10);
        switchCompat.getThumbDrawable().setTint(this.f15283k0 != null ? Color.parseColor(this.f15283k0) : androidx.core.content.a.getColor(this.S, fd.a.colorPrimaryOT));
    }

    public final void H0(@NonNull JSONObject jSONObject) {
        String str;
        try {
            int b10 = k.b(this.S, this.f15287o0);
            b0 b0Var = new b0(this.S, b10);
            this.f15286n0 = b0Var.f();
            this.f15288p0 = b0Var.f13993a.d();
            r.c cVar = this.f15286n0.f14009e;
            if (!b.c.o(cVar.f14001c)) {
                str = cVar.f14001c;
            } else {
                str = jSONObject.optString("PcTextColor");
            }
            this.f15282j0 = str;
            String str2 = this.f15286n0.f14011g.f14001c;
            String optString = jSONObject.optString("PcTextColor");
            String str3 = "#696969";
            if (b.c.o(str2)) {
                if (!b.c.o(optString)) {
                    str2 = optString;
                } else if (b10 == 11) {
                    str2 = "#FFFFFF";
                } else {
                    str2 = str3;
                }
            }
            this.f15290r0 = str2;
            String str4 = this.f15286n0.f14010f.f14001c;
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
            this.f15291s0 = str4;
            String str5 = this.f15286n0.f14012h.f14001c;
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
            String str6 = this.f15286n0.f14005a;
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
            String str7 = this.f15286n0.f14015k;
            String optString5 = jSONObject.optString("PcTextColor");
            if (!b.c.o(str7)) {
                str3 = str7;
            } else if (!b.c.o(optString5)) {
                str3 = optString5;
            } else if (b10 == 11) {
                str3 = "#FFFFFF";
            }
            d();
            String i10 = this.f15289q0.i(this.f15286n0.f14014j.f14064a, jSONObject.optString("PcLinksTextColor"));
            v vVar = this.f15288p0;
            if (vVar == null || vVar.f14109a) {
                TextView textView = this.L;
                textView.setPaintFlags(textView.getPaintFlags() | 8);
            }
            a();
            b();
            this.f15289q0.u(this.K, this.f15286n0.f14009e.f13999a, this.f15287o0);
            this.f15289q0.u(this.L, this.f15286n0.f14014j.f14064a.f13999a, this.f15287o0);
            this.f15289q0.u(this.O, this.f15286n0.f14012h.f13999a, this.f15287o0);
            this.K.setTextColor(Color.parseColor(this.f15282j0));
            this.O.setTextColor(Color.parseColor(str5));
            this.f15277a0.setBackgroundColor(Color.parseColor(str6));
            this.Z.setBackgroundColor(Color.parseColor(str6));
            this.f15278f0.setBackgroundColor(Color.parseColor(str6));
            this.R.setColorFilter(Color.parseColor(str3));
            this.L.setTextColor(Color.parseColor(i10));
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor details, err : " + e10.getMessage());
        }
    }

    public final void a() {
        if (!b.c.o(this.f15286n0.f14009e.f13999a.f14060b)) {
            this.K.setTextSize(Float.parseFloat(this.f15286n0.f14009e.f13999a.f14060b));
        }
        if (!b.c.o(this.f15286n0.f14012h.f13999a.f14060b)) {
            this.O.setTextSize(Float.parseFloat(this.f15286n0.f14012h.f13999a.f14060b));
        }
        String str = this.f15286n0.f14014j.f14064a.f13999a.f14060b;
        if (!b.c.o(str)) {
            this.L.setTextSize(Float.parseFloat(str));
        }
    }

    public final void b() {
        if (!b.c.o(this.f15286n0.f14009e.f14000b)) {
            this.K.setTextAlignment(Integer.parseInt(this.f15286n0.f14009e.f14000b));
        }
        if (!b.c.o(this.f15286n0.f14012h.f14000b)) {
            this.O.setTextAlignment(Integer.parseInt(this.f15286n0.f14012h.f14000b));
        }
    }

    @RequiresApi
    public final void c() {
        this.L.setOnClickListener(this);
        this.R.setOnClickListener(this);
        this.Y.setOnClickListener(new r(this));
    }

    public final void d() {
        String str = this.f15286n0.f14007c;
        if (str != null && !b.c.o(str)) {
            this.f15284l0 = this.f15286n0.f14007c;
        }
        String str2 = this.f15286n0.f14006b;
        if (str2 != null && !b.c.o(str2)) {
            this.f15283k0 = this.f15286n0.f14006b;
        }
        String str3 = this.f15286n0.f14008d;
        if (str3 != null && !b.c.o(str3)) {
            this.f15285m0 = this.f15286n0.f14008d;
        }
    }

    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == d.general_vendor_detail_back) {
            dismiss();
            this.f15280h0.a();
        } else if (id2 == d.general_vendors_privacy_notice) {
            b.c.n(this.S, this.I);
        }
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15289q0.n(getActivity(), this.Q);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.T == null) {
            dismiss();
        }
        s activity = getActivity();
        if (v.b.i(activity, OTFragmentTags.OT_GENERAL_VENDOR_DETAILS_TAG)) {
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
        onCreateDialog.setOnShowListener(new s(this));
        return onCreateDialog;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x011f A[Catch:{ Exception -> 0x0138 }] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x012e A[Catch:{ Exception -> 0x0138 }] */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r7, android.view.ViewGroup r8, android.os.Bundle r9) {
        /*
            r6 = this;
            java.lang.String r9 = "PCenterBackText"
            java.lang.String r0 = "PCPrivacyLinkActionAriaLabel"
            android.content.Context r1 = r6.getContext()
            r6.S = r1
            v.c r1 = new v.c
            r1.<init>()
            r6.f15293u0 = r1
            android.content.Context r1 = r6.S
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r6.f15287o0
            int r1 = n.k.b(r1, r2)
            v.c r2 = r6.f15293u0
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r6.T
            android.content.Context r4 = r6.S
            boolean r1 = r2.m(r3, r4, r1)
            if (r1 != 0) goto L_0x002a
            r6.dismiss()
            r7 = 0
            return r7
        L_0x002a:
            android.content.Context r1 = r6.S
            int r2 = fd.e.ot_general_vendors_details_fragment
            b.c r3 = new b.c
            r3.<init>()
            boolean r3 = r3.B(r1)
            r4 = 0
            if (r3 == 0) goto L_0x0045
            androidx.appcompat.view.d r3 = new androidx.appcompat.view.d
            int r5 = fd.g.f25324b
            r3.<init>((android.content.Context) r1, (int) r5)
            android.view.LayoutInflater r7 = r7.cloneInContext(r3)
        L_0x0045:
            android.view.View r7 = r7.inflate(r2, r8, r4)
            int r8 = fd.d.general_vendor_name
            android.view.View r8 = r7.findViewById(r8)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r6.K = r8
            int r8 = fd.d.general_vendors_privacy_notice
            android.view.View r8 = r7.findViewById(r8)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r6.L = r8
            int r8 = fd.d.general_vendor_detail_header
            android.view.View r8 = r7.findViewById(r8)
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8
            r6.Z = r8
            int r8 = fd.d.general_vendor_detail_RL
            android.view.View r8 = r7.findViewById(r8)
            android.widget.RelativeLayout r8 = (android.widget.RelativeLayout) r8
            r6.f15277a0 = r8
            int r8 = fd.d.general_vendor_detail_back
            android.view.View r8 = r7.findViewById(r8)
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r6.R = r8
            int r8 = fd.d.general_consent_switch
            android.view.View r8 = r7.findViewById(r8)
            androidx.appcompat.widget.SwitchCompat r8 = (androidx.appcompat.widget.SwitchCompat) r8
            r6.Y = r8
            int r8 = fd.d.gvd_linearLyt
            android.view.View r8 = r7.findViewById(r8)
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            r6.f15278f0 = r8
            int r8 = fd.d.general_consent_title
            android.view.View r8 = r7.findViewById(r8)
            android.widget.TextView r8 = (android.widget.TextView) r8
            r6.O = r8
            int r8 = fd.d.general_vendor_name_view
            android.view.View r8 = r7.findViewById(r8)
            r6.f15281i0 = r8
            int r8 = fd.d.general_vendor_sdk_list
            android.view.View r8 = r7.findViewById(r8)
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            r6.P = r8
            n.k r8 = new n.k
            r8.<init>()
            r6.f15289q0 = r8
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r8 = r6.T     // Catch:{ Exception -> 0x0138 }
            org.json.JSONObject r8 = r8.getPreferenceCenterData()     // Catch:{ Exception -> 0x0138 }
            if (r8 != 0) goto L_0x00bc
            goto L_0x0154
        L_0x00bc:
            r6.H0(r8)     // Catch:{ Exception -> 0x0138 }
            java.lang.String r1 = "BConsentText"
            java.lang.String r1 = r8.optString(r1)     // Catch:{ Exception -> 0x0138 }
            android.widget.TextView r2 = r6.O     // Catch:{ Exception -> 0x0138 }
            r2.setText(r1)     // Catch:{ Exception -> 0x0138 }
            androidx.appcompat.widget.SwitchCompat r2 = r6.Y     // Catch:{ Exception -> 0x0138 }
            r2.setContentDescription(r1)     // Catch:{ Exception -> 0x0138 }
            e.m r1 = new e.m     // Catch:{ Exception -> 0x0138 }
            android.content.Context r2 = r6.S     // Catch:{ Exception -> 0x0138 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0138 }
            e.m r1 = r1.b()     // Catch:{ Exception -> 0x0138 }
            android.os.Bundle r2 = r6.getArguments()     // Catch:{ Exception -> 0x0138 }
            if (r2 == 0) goto L_0x0154
            android.os.Bundle r2 = r6.getArguments()     // Catch:{ Exception -> 0x0138 }
            java.lang.String r3 = "vendorId"
            java.lang.String r2 = r2.getString(r3)     // Catch:{ Exception -> 0x0138 }
            r6.f15279g0 = r2     // Catch:{ Exception -> 0x0138 }
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r3 = r6.T     // Catch:{ Exception -> 0x0138 }
            java.lang.String r4 = "general"
            org.json.JSONObject r2 = r3.getVendorDetails((java.lang.String) r4, (java.lang.String) r2)     // Catch:{ Exception -> 0x0138 }
            r6.X = r2     // Catch:{ Exception -> 0x0138 }
            r6.E0(r8)     // Catch:{ Exception -> 0x0138 }
            java.lang.String r2 = r1.f11020c     // Catch:{ Exception -> 0x0138 }
            boolean r2 = b.c.o(r2)     // Catch:{ Exception -> 0x0138 }
            if (r2 != 0) goto L_0x0112
            java.lang.String r2 = r6.I     // Catch:{ Exception -> 0x0138 }
            boolean r2 = b.c.o(r2)     // Catch:{ Exception -> 0x0138 }
            if (r2 == 0) goto L_0x010a
            goto L_0x0112
        L_0x010a:
            android.widget.TextView r2 = r6.L     // Catch:{ Exception -> 0x0138 }
            java.lang.String r1 = r1.f11020c     // Catch:{ Exception -> 0x0138 }
            r2.setText(r1)     // Catch:{ Exception -> 0x0138 }
            goto L_0x0119
        L_0x0112:
            android.widget.TextView r1 = r6.L     // Catch:{ Exception -> 0x0138 }
            r2 = 8
            r1.setVisibility(r2)     // Catch:{ Exception -> 0x0138 }
        L_0x0119:
            boolean r1 = r8.has(r0)     // Catch:{ Exception -> 0x0138 }
            if (r1 == 0) goto L_0x0128
            android.widget.TextView r1 = r6.L     // Catch:{ Exception -> 0x0138 }
            java.lang.String r0 = r8.optString(r0)     // Catch:{ Exception -> 0x0138 }
            v.b.e(r1, r0)     // Catch:{ Exception -> 0x0138 }
        L_0x0128:
            boolean r0 = r8.has(r9)     // Catch:{ Exception -> 0x0138 }
            if (r0 == 0) goto L_0x0154
            android.widget.ImageView r0 = r6.R     // Catch:{ Exception -> 0x0138 }
            java.lang.String r8 = r8.optString(r9)     // Catch:{ Exception -> 0x0138 }
            r0.setContentDescription(r8)     // Catch:{ Exception -> 0x0138 }
            goto L_0x0154
        L_0x0138:
            r8 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "error while populating Vendor Detail fields"
            r9.append(r0)
            java.lang.String r8 = r8.getMessage()
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r9 = 6
            java.lang.String r0 = "VendorDetail"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r0, r8)
        L_0x0154:
            r6.c()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: u.u.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @RequiresApi
    public void onResume() {
        boolean z10;
        View view;
        super.onResume();
        try {
            Context context = this.S;
            f fVar = null;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                sharedPreferences = fVar;
            }
            if (!sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                this.Y.setVisibility(8);
                this.O.setVisibility(8);
                view = this.f15281i0;
            } else {
                int i10 = this.X.getInt(OTVendorUtils.CONSENT_TYPE);
                if (i10 == 0) {
                    this.Y.setChecked(false);
                    D0(this.Y);
                    return;
                } else if (i10 == 1) {
                    this.Y.setChecked(true);
                    G0(this.Y);
                    return;
                } else if (i10 != 2) {
                    this.Y.setVisibility(8);
                    this.O.setVisibility(8);
                    view = this.f15281i0;
                } else {
                    this.Y.setChecked(true);
                    G0(this.Y);
                    this.Y.setEnabled(false);
                    this.Y.setAlpha(0.5f);
                    return;
                }
            }
            view.setVisibility(8);
        } catch (JSONException e10) {
            OTLogger.a(6, "VendorDetail", "error while setting toggle values" + e10.getMessage());
        }
    }
}
