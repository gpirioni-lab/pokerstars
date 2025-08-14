package u;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTThemeConstants;
import fd.d;
import fd.g;
import java.util.Map;
import r.d0;
import s.p;
import v.b;

public class m0 extends BottomSheetDialogFragment implements p.a, View.OnClickListener, l.a {
    public TextView I;
    public RecyclerView K;
    public Button L;
    public BottomSheetDialog O;
    public p P;
    public RelativeLayout Q;
    public Context R;
    public RelativeLayout S;
    public OTPublishersHeadlessSDK T;
    public a X;
    public Map<String, String> Y;
    public Map<String, String> Z;

    /* renamed from: a0  reason: collision with root package name */
    public d0 f15221a0;

    /* renamed from: f0  reason: collision with root package name */
    public OTConfiguration f15222f0;

    /* renamed from: g0  reason: collision with root package name */
    public View f15223g0;

    /* renamed from: h0  reason: collision with root package name */
    public b f15224h0;

    /* renamed from: i0  reason: collision with root package name */
    public String f15225i0;

    public interface a {
        void a(@NonNull Map<String, String> map);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(DialogInterface dialogInterface) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        this.O = bottomSheetDialog;
        this.f15224h0.a(this.R, bottomSheetDialog);
        this.O.setCancelable(false);
        this.O.setCanceledOnTouchOutside(false);
        this.O.setOnKeyListener(new l0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean B0(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (!b.g(i10, keyEvent)) {
            return false;
        }
        this.Z = this.Y;
        dismiss();
        return false;
    }

    public void a(int i10) {
        if (i10 == 1) {
            this.X.a(this.P.F());
            dismiss();
        }
    }

    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == d.btn_apply_filter) {
            this.X.a(this.P.F());
            dismiss();
        } else if (id2 == d.ot_cancel_filter) {
            this.Z = this.Y;
            dismiss();
        }
    }

    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f15224h0.a(this.R, this.O);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        if (this.T == null) {
            dismiss();
        }
        s activity = getActivity();
        if (b.i(activity, OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG)) {
            SharedPreferences sharedPreferences = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0);
            String str = OTThemeConstants.NO_SDK_THEME_OVERRIDE;
            String string = sharedPreferences.getString("OT_UX_SDK_THEME", str);
            if (c.o(string)) {
                string = str;
            }
            if (!string.equals(OTThemeConstants.OT_SDK_UI_THEME)) {
                String string2 = activity.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OT_SDK_APP_CONFIGURATION", 0).getString("OT_UX_SDK_THEME", str);
                if (!c.o(string2)) {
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
        onCreateDialog.setOnShowListener(new k0(this));
        return onCreateDialog;
    }

    /* JADX WARNING: Removed duplicated region for block: B:62:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0223 A[Catch:{ JSONException -> 0x0239 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0264  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x028a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) {
        /*
            r12 = this;
            java.lang.String r15 = "PcButtonColor"
            java.lang.String r0 = "PcTextColor"
            android.content.Context r1 = r12.getContext()
            r12.R = r1
            v.b r2 = new v.b
            r2.<init>()
            r12.f15224h0 = r2
            int r2 = fd.e.fragment_ot_purpose_list
            b.c r3 = new b.c
            r3.<init>()
            boolean r3 = r3.B(r1)
            r4 = 0
            if (r3 == 0) goto L_0x002a
            androidx.appcompat.view.d r3 = new androidx.appcompat.view.d
            int r5 = fd.g.f25324b
            r3.<init>((android.content.Context) r1, (int) r5)
            android.view.LayoutInflater r13 = r13.cloneInContext(r3)
        L_0x002a:
            android.view.View r13 = r13.inflate(r2, r14, r4)
            android.content.Context r14 = r12.R
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r1 = r12.f15222f0
            int r14 = n.k.b(r14, r1)
            android.content.Context r1 = r12.R
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r2 = r12.T
            r3 = 6
            r5 = 0
            org.json.JSONObject r2 = r2.getPreferenceCenterData()     // Catch:{ JSONException -> 0x0109 }
            r.b0 r6 = new r.b0     // Catch:{ JSONException -> 0x0106 }
            r6.<init>(r1)     // Catch:{ JSONException -> 0x0106 }
            r.d0 r1 = r6.g(r14)     // Catch:{ JSONException -> 0x0106 }
            java.lang.String r6 = r1.f14017a     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r7 = "PcBackgroundColor"
            java.lang.String r7 = r2.optString(r7)     // Catch:{ JSONException -> 0x0104 }
            boolean r8 = b.c.o(r6)     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r9 = "#FFFFFF"
            r10 = 11
            if (r8 != 0) goto L_0x005c
            goto L_0x006a
        L_0x005c:
            boolean r6 = b.c.o(r7)     // Catch:{ JSONException -> 0x0104 }
            if (r6 != 0) goto L_0x0064
            r6 = r7
            goto L_0x006a
        L_0x0064:
            if (r14 != r10) goto L_0x0069
            java.lang.String r6 = "#2F2F2F"
            goto L_0x006a
        L_0x0069:
            r6 = r9
        L_0x006a:
            r1.f14017a = r6     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r6 = r1.f14024h     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r7 = r2.optString(r15)     // Catch:{ JSONException -> 0x0104 }
            boolean r8 = b.c.o(r6)     // Catch:{ JSONException -> 0x0104 }
            if (r8 != 0) goto L_0x0079
            goto L_0x0088
        L_0x0079:
            boolean r6 = b.c.o(r7)     // Catch:{ JSONException -> 0x0104 }
            if (r6 != 0) goto L_0x0081
            r6 = r7
            goto L_0x0088
        L_0x0081:
            if (r14 != r10) goto L_0x0086
            java.lang.String r6 = "#80BE5A"
            goto L_0x0088
        L_0x0086:
            java.lang.String r6 = "#6CC04A"
        L_0x0088:
            r1.f14024h = r6     // Catch:{ JSONException -> 0x0104 }
            r.c r6 = r1.f14029m     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r7 = r6.f14001c     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r8 = r2.optString(r0)     // Catch:{ JSONException -> 0x0104 }
            boolean r11 = b.c.o(r7)     // Catch:{ JSONException -> 0x0104 }
            if (r11 != 0) goto L_0x009a
            r9 = r7
            goto L_0x00a7
        L_0x009a:
            boolean r7 = b.c.o(r8)     // Catch:{ JSONException -> 0x0104 }
            if (r7 != 0) goto L_0x00a2
            r9 = r8
            goto L_0x00a7
        L_0x00a2:
            if (r14 != r10) goto L_0x00a5
            goto L_0x00a7
        L_0x00a5:
            java.lang.String r9 = "#696969"
        L_0x00a7:
            r6.f14001c = r9     // Catch:{ JSONException -> 0x0104 }
            r.f r14 = r1.f14032p     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r6 = "PCenterApplyFiltersText"
            java.lang.String r6 = r2.optString(r6)     // Catch:{ JSONException -> 0x0104 }
            r14.f14043g = r6     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r6 = r14.c()     // Catch:{ JSONException -> 0x0104 }
            boolean r6 = b.c.o(r6)     // Catch:{ JSONException -> 0x0104 }
            if (r6 == 0) goto L_0x00c5
            java.lang.String r6 = "PcButtonTextColor"
            java.lang.String r6 = r2.optString(r6)     // Catch:{ JSONException -> 0x0104 }
            r14.f14043g = r6     // Catch:{ JSONException -> 0x0104 }
        L_0x00c5:
            java.lang.String r6 = r14.f14038b     // Catch:{ JSONException -> 0x0104 }
            boolean r6 = b.c.o(r6)     // Catch:{ JSONException -> 0x0104 }
            if (r6 == 0) goto L_0x00d3
            java.lang.String r15 = r2.optString(r15)     // Catch:{ JSONException -> 0x0104 }
            r14.f14043g = r15     // Catch:{ JSONException -> 0x0104 }
        L_0x00d3:
            r.c r14 = r1.f14026j     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r15 = r14.f14003e     // Catch:{ JSONException -> 0x0104 }
            boolean r15 = b.c.o(r15)     // Catch:{ JSONException -> 0x0104 }
            if (r15 == 0) goto L_0x00e5
            java.lang.String r15 = "PCenterCancelFiltersText"
            java.lang.String r15 = r2.optString(r15)     // Catch:{ JSONException -> 0x0104 }
            r14.f14003e = r15     // Catch:{ JSONException -> 0x0104 }
        L_0x00e5:
            java.lang.String r15 = r14.f14001c     // Catch:{ JSONException -> 0x0104 }
            boolean r15 = b.c.o(r15)     // Catch:{ JSONException -> 0x0104 }
            if (r15 == 0) goto L_0x00f3
            java.lang.String r15 = r2.optString(r0)     // Catch:{ JSONException -> 0x0104 }
            r14.f14003e = r15     // Catch:{ JSONException -> 0x0104 }
        L_0x00f3:
            r.c r14 = r1.f14029m     // Catch:{ JSONException -> 0x0104 }
            java.lang.String r15 = r14.f14001c     // Catch:{ JSONException -> 0x0104 }
            boolean r15 = b.c.o(r15)     // Catch:{ JSONException -> 0x0104 }
            if (r15 == 0) goto L_0x0122
            java.lang.String r15 = r2.optString(r0)     // Catch:{ JSONException -> 0x0104 }
            r14.f14003e = r15     // Catch:{ JSONException -> 0x0104 }
            goto L_0x0122
        L_0x0104:
            r14 = move-exception
            goto L_0x010c
        L_0x0106:
            r14 = move-exception
            r1 = r5
            goto L_0x010c
        L_0x0109:
            r14 = move-exception
            r1 = r5
            r2 = r1
        L_0x010c:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r0 = "failed to initialize SDK list filter data, e: "
            r15.append(r0)
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            java.lang.String r15 = "VendorListFilter"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r15, r14)
        L_0x0122:
            int r14 = fd.d.filter_list
            android.view.View r14 = r13.findViewById(r14)
            androidx.recyclerview.widget.RecyclerView r14 = (androidx.recyclerview.widget.RecyclerView) r14
            r12.K = r14
            r15 = 1
            r14.setHasFixedSize(r15)
            androidx.recyclerview.widget.RecyclerView r14 = r12.K
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            androidx.fragment.app.s r6 = r12.getActivity()
            r0.<init>(r6)
            r14.setLayoutManager(r0)
            int r14 = fd.d.ot_cancel_filter
            android.view.View r14 = r13.findViewById(r14)
            android.widget.TextView r14 = (android.widget.TextView) r14
            r12.I = r14
            int r14 = fd.d.footer_layout
            android.view.View r0 = r13.findViewById(r14)
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r12.S = r0
            int r0 = fd.d.btn_apply_filter
            android.view.View r0 = r13.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r12.L = r0
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RelativeLayout r14 = (android.widget.RelativeLayout) r14
            r12.S = r14
            int r14 = fd.d.filter_layout
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RelativeLayout r14 = (android.widget.RelativeLayout) r14
            r12.Q = r14
            int r14 = fd.d.cancel_divider
            android.view.View r14 = r13.findViewById(r14)
            r12.f15223g0 = r14
            android.widget.Button r14 = r12.L
            r14.setOnClickListener(r12)
            android.widget.TextView r14 = r12.I
            r14.setOnClickListener(r12)
            r12.f15221a0 = r1
            java.lang.String r14 = r12.f15225i0
            java.lang.String r0 = "general"
            boolean r14 = r0.equalsIgnoreCase(r14)
            if (r14 == 0) goto L_0x0264
            android.content.Context r14 = r12.R
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "com.onetrust.otpublishers.headless.preference"
            r1.append(r2)
            java.lang.String r2 = "OTT_DEFAULT_USER"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences r1 = r14.getSharedPreferences(r1, r4)
            h.d r6 = new h.d
            r6.<init>(r14, r2, r4)
            android.content.SharedPreferences r2 = r6.a()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r2 = r2.getString(r7, r6)
            boolean r2 = e.x.v(r2, r4)
            java.lang.String r6 = ""
            if (r2 == 0) goto L_0x01d3
            java.lang.String r2 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r2 = r1.getString(r2, r6)
            h.f r5 = new h.f
            r5.<init>(r14, r1, r2)
            goto L_0x01d4
        L_0x01d3:
            r15 = 0
        L_0x01d4:
            if (r15 == 0) goto L_0x01d7
            r1 = r5
        L_0x01d7:
            java.lang.String r14 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r14 = r1.getString(r14, r6)
            boolean r15 = b.c.o(r14)
            if (r15 != 0) goto L_0x0204
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01e9 }
            r15.<init>(r14)     // Catch:{ JSONException -> 0x01e9 }
            goto L_0x0209
        L_0x01e9:
            r14 = move-exception
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r1 = "error while returning culture domain data, err: "
            r15.append(r1)
            java.lang.String r14 = r14.getMessage()
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            java.lang.String r15 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r15, r14)
        L_0x0204:
            org.json.JSONObject r15 = new org.json.JSONObject
            r15.<init>()
        L_0x0209:
            boolean r14 = b.a.d(r15)
            java.lang.String r1 = "GeneralVendors"
            if (r14 != 0) goto L_0x024e
            java.lang.String r14 = "Groups"
            boolean r2 = r15.has(r14)
            if (r2 == 0) goto L_0x024e
            org.json.JSONArray r14 = r15.getJSONArray(r14)     // Catch:{ JSONException -> 0x0239 }
        L_0x021d:
            int r15 = r14.length()     // Catch:{ JSONException -> 0x0239 }
            if (r4 >= r15) goto L_0x024e
            org.json.JSONObject r15 = r14.getJSONObject(r4)     // Catch:{ JSONException -> 0x0239 }
            java.lang.String r2 = "GeneralVendorsIds"
            org.json.JSONArray r2 = r15.getJSONArray(r2)     // Catch:{ JSONException -> 0x0239 }
            boolean r2 = b.a.c(r2)     // Catch:{ JSONException -> 0x0239 }
            if (r2 != 0) goto L_0x0236
            r0.put(r15)     // Catch:{ JSONException -> 0x0239 }
        L_0x0236:
            int r4 = r4 + 1
            goto L_0x021d
        L_0x0239:
            r14 = move-exception
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r2 = "error while filtering groups: "
            r15.append(r2)
            r15.append(r14)
            java.lang.String r14 = r15.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r14)
        L_0x024e:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "General Vendor Linked Groups on Filter: "
            r14.append(r15)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r15 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r1, r14)
            goto L_0x0271
        L_0x0264:
            n.k r14 = new n.k
            r14.<init>()
            org.json.JSONArray r15 = e.x.j(r2)
            org.json.JSONArray r0 = r14.j(r15)
        L_0x0271:
            r2 = r0
            s.p r14 = new s.p
            java.util.Map<java.lang.String, java.lang.String> r3 = r12.Z
            r.d0 r4 = r12.f15221a0
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r5 = r12.f15222f0
            r1 = r14
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            r12.P = r14
            androidx.recyclerview.widget.RecyclerView r15 = r12.K
            r15.setAdapter(r14)
            r.d0 r14 = r12.f15221a0
            if (r14 == 0) goto L_0x03b2
            android.widget.RelativeLayout r15 = r12.Q
            java.lang.String r14 = r14.f14017a
            int r14 = android.graphics.Color.parseColor(r14)
            r15.setBackgroundColor(r14)
            android.widget.RelativeLayout r14 = r12.S
            r.d0 r15 = r12.f15221a0
            java.lang.String r15 = r15.f14017a
            int r15 = android.graphics.Color.parseColor(r15)
            r14.setBackgroundColor(r15)
            r.d0 r14 = r12.f15221a0
            r.c r14 = r14.f14026j
            android.widget.TextView r15 = r12.I
            java.lang.String r0 = r14.f14003e
            r15.setText(r0)
            r.m r0 = r14.f13999a
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r1 = r12.f15222f0
            java.lang.String r2 = r0.f14062d
            boolean r3 = b.c.o(r2)
            r4 = -1
            if (r3 != 0) goto L_0x02c6
            if (r1 == 0) goto L_0x02c6
            android.graphics.Typeface r1 = r1.getOtTypeFaceMap(r2)
            if (r1 == 0) goto L_0x02c6
            r15.setTypeface(r1)
            goto L_0x02ee
        L_0x02c6:
            int r1 = r0.f14061c
            if (r1 != r4) goto L_0x02d4
            android.graphics.Typeface r2 = r15.getTypeface()
            if (r2 == 0) goto L_0x02d4
            int r1 = r2.getStyle()
        L_0x02d4:
            java.lang.String r2 = r0.f14059a
            boolean r2 = b.c.o(r2)
            if (r2 != 0) goto L_0x02e3
            java.lang.String r2 = r0.f14059a
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r2, r1)
            goto L_0x02eb
        L_0x02e3:
            android.graphics.Typeface r2 = r15.getTypeface()
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r2, r1)
        L_0x02eb:
            r15.setTypeface(r1)
        L_0x02ee:
            java.lang.String r1 = r0.f14060b
            boolean r1 = b.c.o(r1)
            if (r1 != 0) goto L_0x02ff
            java.lang.String r0 = r0.f14060b
            float r0 = java.lang.Float.parseFloat(r0)
            r15.setTextSize(r0)
        L_0x02ff:
            java.lang.String r0 = r14.f14001c
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x0310
            java.lang.String r0 = r14.f14001c
            int r0 = android.graphics.Color.parseColor(r0)
            r15.setTextColor(r0)
        L_0x0310:
            java.lang.String r0 = r14.f14000b
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x0321
            java.lang.String r14 = r14.f14000b
            int r14 = java.lang.Integer.parseInt(r14)
            n.k.t(r15, r14)
        L_0x0321:
            r.d0 r14 = r12.f15221a0
            r.f r15 = r14.f14032p
            java.lang.String r14 = r14.f14018b
            boolean r14 = b.c.o(r14)
            if (r14 != 0) goto L_0x033a
            android.view.View r14 = r12.f15223g0
            r.d0 r0 = r12.f15221a0
            java.lang.String r0 = r0.f14018b
            int r0 = android.graphics.Color.parseColor(r0)
            r14.setBackgroundColor(r0)
        L_0x033a:
            android.widget.Button r14 = r12.L
            java.lang.String r0 = r15.a()
            r14.setText(r0)
            r.m r0 = r15.f14037a
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r1 = r12.f15222f0
            java.lang.String r2 = r0.f14062d
            boolean r3 = b.c.o(r2)
            if (r3 != 0) goto L_0x035b
            if (r1 == 0) goto L_0x035b
            android.graphics.Typeface r1 = r1.getOtTypeFaceMap(r2)
            if (r1 == 0) goto L_0x035b
            r14.setTypeface(r1)
            goto L_0x0383
        L_0x035b:
            int r1 = r0.f14061c
            if (r1 != r4) goto L_0x0369
            android.graphics.Typeface r2 = r14.getTypeface()
            if (r2 == 0) goto L_0x0369
            int r1 = r2.getStyle()
        L_0x0369:
            java.lang.String r2 = r0.f14059a
            boolean r2 = b.c.o(r2)
            if (r2 != 0) goto L_0x0378
            java.lang.String r2 = r0.f14059a
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r2, r1)
            goto L_0x0380
        L_0x0378:
            android.graphics.Typeface r2 = r14.getTypeface()
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r2, r1)
        L_0x0380:
            r14.setTypeface(r1)
        L_0x0383:
            java.lang.String r1 = r0.f14060b
            boolean r1 = b.c.o(r1)
            if (r1 != 0) goto L_0x0394
            java.lang.String r0 = r0.f14060b
            float r0 = java.lang.Float.parseFloat(r0)
            r14.setTextSize(r0)
        L_0x0394:
            java.lang.String r0 = r15.c()
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x03a9
            java.lang.String r0 = r15.c()
            int r0 = android.graphics.Color.parseColor(r0)
            r14.setTextColor(r0)
        L_0x03a9:
            android.content.Context r0 = r12.R
            java.lang.String r1 = r15.f14038b
            java.lang.String r2 = r15.f14040d
            n.k.k(r0, r14, r15, r1, r2)
        L_0x03b2:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: u.m0.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
