package q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import d.b;
import fd.d;
import fd.g;
import o.a0;
import okhttp3.OkHttpClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import p.e;
import r.f;
import retrofit2.v;
import wo.k;

public class z extends Fragment implements a0.c, View.OnKeyListener, View.OnFocusChangeListener {
    public TextView I;
    public TextView K;
    public TextView L;
    public TextView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public TextView S;
    public RelativeLayout T;
    public CardView X;
    public CardView Y;
    public LinearLayout Z;

    /* renamed from: a0  reason: collision with root package name */
    public LinearLayout f13723a0;

    /* renamed from: f0  reason: collision with root package name */
    public View f13724f0;

    /* renamed from: g0  reason: collision with root package name */
    public RecyclerView f13725g0;

    /* renamed from: h0  reason: collision with root package name */
    public Context f13726h0;

    /* renamed from: i0  reason: collision with root package name */
    public OTPublishersHeadlessSDK f13727i0;

    /* renamed from: j0  reason: collision with root package name */
    public JSONObject f13728j0;

    /* renamed from: k0  reason: collision with root package name */
    public a f13729k0;

    /* renamed from: l0  reason: collision with root package name */
    public c f13730l0;

    /* renamed from: m0  reason: collision with root package name */
    public CheckBox f13731m0;

    /* renamed from: n0  reason: collision with root package name */
    public CheckBox f13732n0;

    /* renamed from: o0  reason: collision with root package name */
    public JSONObject f13733o0;

    /* renamed from: p0  reason: collision with root package name */
    public a0 f13734p0;

    /* renamed from: q0  reason: collision with root package name */
    public d.a f13735q0;

    /* renamed from: r0  reason: collision with root package name */
    public boolean f13736r0 = true;

    /* renamed from: s0  reason: collision with root package name */
    public boolean f13737s0 = true;

    /* renamed from: t0  reason: collision with root package name */
    public ScrollView f13738t0;

    /* renamed from: u0  reason: collision with root package name */
    public String f13739u0;

    /* renamed from: v0  reason: collision with root package name */
    public e f13740v0;

    /* renamed from: w0  reason: collision with root package name */
    public int f13741w0 = -1;

    public interface a {
    }

    /* access modifiers changed from: private */
    public void D0(CompoundButton compoundButton, boolean z10) {
        String trim = this.f13728j0.optString(TtmlNode.ATTR_ID).trim();
        this.f13727i0.updateVendorConsent(trim, z10);
        if (this.f13736r0) {
            I0(z10, trim, 15);
        }
        ((e0) this.f13729k0).getClass();
    }

    public static void F0(@Nullable JSONArray jSONArray, @NonNull String str, @NonNull JSONObject jSONObject, boolean z10, boolean z11, @Nullable JSONObject jSONObject2, @Nullable String str2) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    jSONObject.put(str, 1);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        H0(jSONObject, z11, jSONArray.optJSONObject(i10), z10, jSONObject2, str2);
                    }
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "exception thrown while constructing vendor purpose data, err: " + e10);
            }
        }
    }

    public static void G0(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull e eVar) {
        String string = jSONObject.getString("stdRetention");
        if (!b.c.o(string) && Integer.parseInt(string) >= 0) {
            jSONObject2.put(eVar.A + " (" + string + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + eVar.B + ")", 5);
        }
    }

    public static void H0(@NonNull JSONObject jSONObject, boolean z10, JSONObject jSONObject2, boolean z11, @Nullable JSONObject jSONObject3, @Nullable String str) {
        String str2;
        int i10;
        if (!b.a.d(jSONObject2)) {
            if (z10) {
                str2 = jSONObject2.toString();
            } else {
                str2 = jSONObject2.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            }
            if (jSONObject3 != null && jSONObject2.has(TtmlNode.ATTR_ID)) {
                String string = jSONObject2.getString(TtmlNode.ATTR_ID);
                if (jSONObject3.has(string) && !b.c.o(str)) {
                    String optString = jSONObject3.optString(string);
                    if (!b.c.o(optString) && Integer.parseInt(optString) >= 0) {
                        str2 = str2 + " (" + optString + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str + ")";
                    }
                }
            }
            if (z10) {
                i10 = 3;
                if (z11) {
                    i10 = 4;
                }
            } else {
                i10 = 2;
            }
            jSONObject.put(str2, i10);
        }
    }

    /* access modifiers changed from: private */
    public void J0(CompoundButton compoundButton, boolean z10) {
        String trim = this.f13728j0.optString(TtmlNode.ATTR_ID).trim();
        this.f13727i0.updateVendorLegitInterest(trim, z10);
        if (this.f13737s0) {
            I0(z10, trim, 16);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a() {
        a0 a0Var = this.f13734p0;
        if (a0Var != null) {
            a0Var.notifyDataSetChanged();
            this.f13741w0 = 2;
        }
    }

    @NonNull
    public final JSONObject B0(@NonNull e eVar, @NonNull JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = this.f13728j0;
        if (jSONObject4 != null) {
            JSONObject optJSONObject = jSONObject4.optJSONObject("dataRetention");
            JSONObject jSONObject5 = null;
            if (b.c.s(this.f13730l0.f13293f)) {
                F0(this.f13728j0.optJSONArray("dataDeclaration"), eVar.f13338y, jSONObject3, false, false, (JSONObject) null, (String) null);
                if (optJSONObject != null) {
                    try {
                        jSONObject3.put(eVar.f13339z, 1);
                        if (optJSONObject.has("stdRetention") && !b.c.o(optJSONObject.getString("stdRetention"))) {
                            G0(optJSONObject, jSONObject3, eVar);
                        }
                    } catch (JSONException e10) {
                        OTLogger.a(6, "TV Vendor", "Error on updating data retention, error = " + e10.getMessage());
                    }
                }
                if (optJSONObject != null) {
                    jSONObject2 = optJSONObject.optJSONObject("purposes");
                    jSONObject5 = optJSONObject.optJSONObject("specialPurposes");
                    JSONObject jSONObject6 = jSONObject3;
                    F0(this.f13728j0.optJSONArray("purposes"), eVar.f13324k, jSONObject6, false, false, jSONObject2, eVar.B);
                    F0(this.f13728j0.optJSONArray("specialPurposes"), eVar.f13327n, jSONObject6, false, false, jSONObject5, eVar.B);
                    F0(this.f13728j0.optJSONArray("legIntPurposes"), eVar.f13325l, jSONObject6, false, false, (JSONObject) null, (String) null);
                    F0(jSONObject.optJSONArray("disclosures"), eVar.f13323j, jSONObject6, false, true, (JSONObject) null, (String) null);
                    F0(jSONObject.optJSONArray("domains"), eVar.f13336w, jSONObject6, true, true, (JSONObject) null, (String) null);
                    F0(this.f13728j0.optJSONArray("specialFeatures"), eVar.f13328o, jSONObject6, false, false, (JSONObject) null, (String) null);
                    F0(this.f13728j0.optJSONArray("features"), eVar.f13326m, jSONObject6, false, false, (JSONObject) null, (String) null);
                    OTLogger.a(2, "OneTrust", "vendor purposes:" + jSONObject3);
                }
            }
            jSONObject2 = null;
            JSONObject jSONObject62 = jSONObject3;
            F0(this.f13728j0.optJSONArray("purposes"), eVar.f13324k, jSONObject62, false, false, jSONObject2, eVar.B);
            F0(this.f13728j0.optJSONArray("specialPurposes"), eVar.f13327n, jSONObject62, false, false, jSONObject5, eVar.B);
            F0(this.f13728j0.optJSONArray("legIntPurposes"), eVar.f13325l, jSONObject62, false, false, (JSONObject) null, (String) null);
            F0(jSONObject.optJSONArray("disclosures"), eVar.f13323j, jSONObject62, false, true, (JSONObject) null, (String) null);
            F0(jSONObject.optJSONArray("domains"), eVar.f13336w, jSONObject62, true, true, (JSONObject) null, (String) null);
            F0(this.f13728j0.optJSONArray("specialFeatures"), eVar.f13328o, jSONObject62, false, false, (JSONObject) null, (String) null);
            F0(this.f13728j0.optJSONArray("features"), eVar.f13326m, jSONObject62, false, false, (JSONObject) null, (String) null);
            OTLogger.a(2, "OneTrust", "vendor purposes:" + jSONObject3);
        }
        return jSONObject3;
    }

    public final void C0(@NonNull View view) {
        CardView cardView;
        this.I = (TextView) view.findViewById(d.vendor_name_tv);
        this.K = (TextView) view.findViewById(d.vendors_privacy_notice_tv);
        this.L = (TextView) view.findViewById(d.vendors_privacy_li_notice_tv);
        this.O = (TextView) view.findViewById(d.lifespan_label_tv);
        this.P = (TextView) view.findViewById(d.VD_lifespan_value);
        this.T = (RelativeLayout) view.findViewById(d.vd_linearLyt_tv);
        this.X = (CardView) view.findViewById(d.tv_vd_card_consent);
        this.Y = (CardView) view.findViewById(d.tv_vd_card_li);
        this.Z = (LinearLayout) view.findViewById(d.vd_consent_lyt);
        this.f13723a0 = (LinearLayout) view.findViewById(d.vd_li_lyt);
        this.Q = (TextView) view.findViewById(d.vd_consent_label_tv);
        this.R = (TextView) view.findViewById(d.vd_li_label_tv);
        int i10 = d.lifespan_desc_tv;
        this.S = (TextView) view.findViewById(i10);
        this.f13724f0 = view.findViewById(d.tv_vd_cb_div);
        this.f13725g0 = (RecyclerView) view.findViewById(d.vd_purpose_rv);
        this.f13731m0 = (CheckBox) view.findViewById(d.tv_vd_consent_cb);
        this.f13732n0 = (CheckBox) view.findViewById(d.tv_vd_li_cb);
        this.f13738t0 = (ScrollView) view.findViewById(d.bg_main);
        this.f13731m0.setOnCheckedChangeListener(new w(this));
        this.f13732n0.setOnCheckedChangeListener(new x(this));
        this.X.setOnKeyListener(this);
        this.Y.setOnKeyListener(this);
        this.X.setOnFocusChangeListener(this);
        this.Y.setOnFocusChangeListener(this);
        this.K.setOnKeyListener(this);
        this.L.setOnKeyListener(this);
        this.K.setOnFocusChangeListener(this);
        this.L.setOnFocusChangeListener(this);
        this.S.setOnFocusChangeListener(this);
        if (this.Y.getVisibility() == 8 && this.X.getVisibility() == 0) {
            cardView = this.X;
        } else if (this.Y.getVisibility() == 0) {
            cardView = this.Y;
        } else {
            return;
        }
        cardView.setNextFocusDownId(i10);
    }

    public final void E0(String str, String str2) {
        androidx.core.widget.d.d(this.f13731m0, new ColorStateList(new int[][]{new int[]{16842912}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.Q.setTextColor(Color.parseColor(str));
        this.Z.setBackgroundColor(Color.parseColor(str2));
    }

    public final void I0(boolean z10, @NonNull String str, int i10) {
        b bVar = new b(i10);
        bVar.f10790b = str;
        bVar.f10791c = z10 ? 1 : 0;
        d.a aVar = this.f13735q0;
        if (aVar != null) {
            aVar.a(bVar);
        } else {
            OTLogger.a(6, "OneTrust", "Error on sending UI events, listener set was found to be null.This could be because the activity has been recreated. \n Please set listener to get UI event callbacks.");
        }
    }

    public final void K0(String str, String str2) {
        androidx.core.widget.d.d(this.f13732n0, new ColorStateList(new int[][]{new int[]{16842912}, new int[0]}, new int[]{Color.parseColor(str), Color.parseColor(str)}));
        this.R.setTextColor(Color.parseColor(str));
        this.f13723a0.setBackgroundColor(Color.parseColor(str2));
    }

    public void b() {
        ((e0) this.f13729k0).a(24);
    }

    public void c() {
        CardView cardView;
        TextView textView;
        e eVar = this.f13740v0;
        if (eVar != null && !b.c.o(eVar.f13330q)) {
            String str = this.f13740v0.f13330q;
            OTLogger.a(3, "TV Vendor", "IAB Vendor Disclosure API called ");
            ((g.a) new v.b().c("https://geolocation.1trust.app/").b(k.f()).g(new OkHttpClient.Builder().build()).e().b(g.a.class)).a(str).enqueue(new v(this));
        }
        TextView textView2 = this.K;
        if (textView2 == null || b.c.o(textView2.getText().toString())) {
            TextView textView3 = this.L;
            if (textView3 == null || b.c.o(textView3.getText().toString())) {
                CardView cardView2 = this.X;
                if (cardView2 == null || cardView2.getVisibility() != 0) {
                    CardView cardView3 = this.Y;
                    if (cardView3 != null && cardView3.getVisibility() == 0) {
                        cardView = this.Y;
                    } else {
                        return;
                    }
                } else {
                    cardView = this.X;
                }
                cardView.requestFocus();
                return;
            }
            textView = this.L;
        } else {
            textView = this.K;
        }
        textView.requestFocus();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f13726h0 = getContext();
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z10;
        Context context = this.f13726h0;
        int i10 = fd.e.ot_vendor_details_tv_fragment;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        this.f13733o0 = new JSONObject();
        this.f13740v0 = e.b();
        C0(inflate);
        this.f13740v0.c(this.f13728j0, OTVendorListMode.IAB);
        this.f13730l0 = c.o();
        this.f13734p0 = new a0(B0(this.f13740v0, this.f13733o0), this);
        this.f13725g0.setLayoutManager(new LinearLayoutManager(this.f13726h0));
        this.f13725g0.setAdapter(this.f13734p0);
        boolean z11 = true;
        this.f13738t0.setSmoothScrollingEnabled(true);
        this.I.setText(this.f13740v0.f13316c);
        int i11 = 8;
        if (!b.c.o(this.f13740v0.f13317d)) {
            this.K.setText(this.f13740v0.f13319f);
        } else {
            this.K.setVisibility(8);
        }
        if (!b.c.o(this.f13740v0.f13318e)) {
            this.L.setText(this.f13740v0.f13320g);
            this.L.setVisibility(0);
        } else {
            this.L.setVisibility(8);
        }
        this.O.setText(this.f13740v0.f13321h);
        this.P.setText(this.f13740v0.f13322i);
        this.Q.setText(this.f13730l0.c(false));
        this.R.setText(this.f13730l0.f13296i);
        this.S.setText(this.f13740v0.f13329p);
        JSONObject jSONObject = this.f13728j0;
        if (jSONObject != null) {
            int optInt = jSONObject.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            this.f13736r0 = false;
            this.f13737s0 = false;
            CheckBox checkBox = this.f13732n0;
            if (optInt == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            checkBox.setChecked(z10);
            int optInt2 = this.f13728j0.optInt(OTVendorUtils.CONSENT_TYPE);
            CheckBox checkBox2 = this.f13731m0;
            if (optInt2 != 1) {
                z11 = false;
            }
            checkBox2.setChecked(z11);
            this.Y.setVisibility(this.f13730l0.a(this.f13728j0.optInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE)));
            int optInt3 = this.f13728j0.optInt(OTVendorUtils.CONSENT_TYPE);
            CardView cardView = this.X;
            if (optInt3 > -1) {
                i11 = 0;
            }
            cardView.setVisibility(i11);
        }
        this.f13739u0 = new n.d().c(this.f13730l0.k());
        String r10 = this.f13730l0.r();
        this.I.setTextColor(Color.parseColor(r10));
        this.K.setTextColor(Color.parseColor(r10));
        this.L.setTextColor(Color.parseColor(r10));
        this.S.setTextColor(Color.parseColor(r10));
        this.O.setTextColor(Color.parseColor(r10));
        this.P.setTextColor(Color.parseColor(r10));
        this.T.setBackgroundColor(Color.parseColor(this.f13730l0.k()));
        this.f13724f0.setBackgroundColor(Color.parseColor(r10));
        this.X.setCardElevation(1.0f);
        this.Y.setCardElevation(1.0f);
        E0(r10, this.f13739u0);
        K0(r10, this.f13739u0);
        this.f13741w0 = 0;
        return inflate;
    }

    public void onFocusChange(View view, boolean z10) {
        String str;
        TextView textView;
        String str2;
        TextView textView2;
        if (view.getId() == d.tv_vd_card_consent) {
            if (z10) {
                f fVar = this.f13730l0.f13298k.f14151y;
                E0(fVar.f14046j, fVar.f14045i);
                this.X.setCardElevation(6.0f);
            } else {
                E0(this.f13730l0.r(), this.f13739u0);
                this.X.setCardElevation(1.0f);
            }
        }
        if (view.getId() == d.tv_vd_card_li) {
            if (z10) {
                f fVar2 = this.f13730l0.f13298k.f14151y;
                K0(fVar2.f14046j, fVar2.f14045i);
                this.Y.setCardElevation(6.0f);
            } else {
                K0(this.f13730l0.r(), this.f13739u0);
                this.Y.setCardElevation(1.0f);
            }
        }
        if (view.getId() == d.vendors_privacy_notice_tv) {
            if (z10) {
                this.K.setBackgroundColor(Color.parseColor(this.f13730l0.f13298k.f14151y.f14045i));
                textView2 = this.K;
                str2 = this.f13730l0.f13298k.f14151y.f14046j;
            } else {
                this.K.setBackgroundColor(Color.parseColor(this.f13739u0));
                textView2 = this.K;
                str2 = this.f13730l0.r();
            }
            textView2.setTextColor(Color.parseColor(str2));
        }
        if (view.getId() == d.vendors_privacy_li_notice_tv) {
            if (z10) {
                this.L.setBackgroundColor(Color.parseColor(this.f13730l0.f13298k.f14151y.f14045i));
                textView = this.L;
                str = this.f13730l0.f13298k.f14151y.f14046j;
            } else {
                this.L.setBackgroundColor(Color.parseColor(this.f13739u0));
                textView = this.L;
                str = this.f13730l0.r();
            }
            textView.setTextColor(Color.parseColor(str));
        }
        if (view.getId() == d.lifespan_desc_tv && z10 && this.f13741w0 <= 1) {
            new Handler(Looper.getMainLooper()).post(new y(this));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c7 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onKey(android.view.View r9, int r10, android.view.KeyEvent r11) {
        /*
            r8 = this;
            int r0 = r9.getId()
            int r1 = fd.d.tv_vd_card_consent
            r2 = 21
            r3 = 1
            if (r0 != r1) goto L_0x001a
            int r0 = n.d.a(r10, r11)
            if (r0 != r2) goto L_0x001a
            r8.f13736r0 = r3
            android.widget.CheckBox r0 = r8.f13731m0
        L_0x0015:
            boolean r1 = r0.isChecked()
            goto L_0x002d
        L_0x001a:
            int r0 = r9.getId()
            int r1 = fd.d.tv_vd_card_li
            if (r0 != r1) goto L_0x0031
            int r0 = n.d.a(r10, r11)
            if (r0 != r2) goto L_0x0031
            r8.f13737s0 = r3
            android.widget.CheckBox r0 = r8.f13732n0
            goto L_0x0015
        L_0x002d:
            r1 = r1 ^ r3
            r0.setChecked(r1)
        L_0x0031:
            p.e r0 = r8.f13740v0
            java.lang.String r0 = r0.f13317d
            boolean r0 = b.c.o(r0)
            r1 = 8
            if (r0 != 0) goto L_0x0064
            int r0 = r9.getId()
            int r4 = fd.d.vendors_privacy_notice_tv
            if (r0 != r4) goto L_0x0069
            int r0 = n.d.a(r10, r11)
            if (r0 != r2) goto L_0x0069
            n.d r0 = new n.d
            r0.<init>()
            androidx.fragment.app.s r4 = r8.getActivity()
            p.e r5 = r8.f13740v0
            java.lang.String r6 = r5.f13317d
            java.lang.String r5 = r5.f13319f
            p.c r7 = r8.f13730l0
            r.x r7 = r7.f13298k
            r.f r7 = r7.f14151y
            r0.d(r4, r6, r5, r7)
            goto L_0x0069
        L_0x0064:
            android.widget.TextView r0 = r8.K
            r0.setVisibility(r1)
        L_0x0069:
            p.e r0 = r8.f13740v0
            java.lang.String r0 = r0.f13318e
            boolean r0 = b.c.o(r0)
            r4 = 0
            if (r0 != 0) goto L_0x00a0
            int r9 = r9.getId()
            int r0 = fd.d.vendors_privacy_li_notice_tv
            if (r9 != r0) goto L_0x00a5
            int r9 = n.d.a(r10, r11)
            if (r9 != r2) goto L_0x00a5
            android.widget.TextView r9 = r8.L
            r9.setVisibility(r4)
            n.d r9 = new n.d
            r9.<init>()
            androidx.fragment.app.s r0 = r8.getActivity()
            p.e r1 = r8.f13740v0
            java.lang.String r2 = r1.f13318e
            java.lang.String r1 = r1.f13320g
            p.c r5 = r8.f13730l0
            r.x r5 = r5.f13298k
            r.f r5 = r5.f14151y
            r9.d(r0, r2, r1, r5)
            goto L_0x00a5
        L_0x00a0:
            android.widget.TextView r9 = r8.L
            r9.setVisibility(r1)
        L_0x00a5:
            r9 = 4
            if (r10 != r9) goto L_0x00b7
            int r9 = r11.getAction()
            if (r9 != r3) goto L_0x00b7
            q.z$a r9 = r8.f13729k0
            q.e0 r9 = (q.e0) r9
            r0 = 23
            r9.a(r0)
        L_0x00b7:
            int r9 = n.d.a(r10, r11)
            r10 = 24
            if (r9 != r10) goto L_0x00c7
            q.z$a r9 = r8.f13729k0
            q.e0 r9 = (q.e0) r9
            r9.a(r10)
            return r3
        L_0x00c7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: q.z.onKey(android.view.View, int, android.view.KeyEvent):boolean");
    }
}
