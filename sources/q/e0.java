package q;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import o.c;
import o.d0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.d;
import q.a0;
import q.c;
import q.z;
import r.f;
import r.q;

public class e0 extends Fragment implements d0.b, View.OnKeyListener, z.a, a0.a, OTVendorUtils.ItemListener, View.OnFocusChangeListener, c.b, c.a {
    public boolean A0;
    public OTConfiguration B0;
    public Context I;
    public OTPublishersHeadlessSDK K;
    public a L;
    public d.a O;
    public RecyclerView P;
    public p.c Q;
    public d R;
    public RelativeLayout S;
    public LinearLayout T;
    public ImageView X;
    public ImageView Y;
    public View Z;

    /* renamed from: a0  reason: collision with root package name */
    public Map<String, String> f13607a0 = new HashMap();

    /* renamed from: f0  reason: collision with root package name */
    public boolean f13608f0;

    /* renamed from: g0  reason: collision with root package name */
    public OTVendorUtils f13609g0;

    /* renamed from: h0  reason: collision with root package name */
    public d0 f13610h0;

    /* renamed from: i0  reason: collision with root package name */
    public o.c f13611i0;

    /* renamed from: j0  reason: collision with root package name */
    public View f13612j0;

    /* renamed from: k0  reason: collision with root package name */
    public TextView f13613k0;

    /* renamed from: l0  reason: collision with root package name */
    public z f13614l0;

    /* renamed from: m0  reason: collision with root package name */
    public c f13615m0;

    /* renamed from: n0  reason: collision with root package name */
    public Button f13616n0;

    /* renamed from: o0  reason: collision with root package name */
    public Button f13617o0;

    /* renamed from: p0  reason: collision with root package name */
    public Button f13618p0;

    /* renamed from: q0  reason: collision with root package name */
    public Button f13619q0;

    /* renamed from: r0  reason: collision with root package name */
    public Button f13620r0;

    /* renamed from: s0  reason: collision with root package name */
    public Button f13621s0;

    /* renamed from: t0  reason: collision with root package name */
    public Button f13622t0;

    /* renamed from: u0  reason: collision with root package name */
    public Button f13623u0;

    /* renamed from: v0  reason: collision with root package name */
    public Button f13624v0;

    /* renamed from: w0  reason: collision with root package name */
    public ImageView f13625w0;

    /* renamed from: x0  reason: collision with root package name */
    public ArrayList<String> f13626x0;

    /* renamed from: y0  reason: collision with root package name */
    public String f13627y0;

    /* renamed from: z0  reason: collision with root package name */
    public String f13628z0 = OTVendorListMode.IAB;

    public interface a {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(v vVar, m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.f13614l0.c();
        }
    }

    @RequiresApi
    public static void H0(@Nullable String str, @Nullable String str2, @NonNull Button button) {
        if (str != null && str2 != null) {
            button.getBackground().setTint(Color.parseColor(str));
            button.setTextColor(Color.parseColor(str2));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0(v vVar, m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.f13615m0.a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0(v vVar, m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.f13618p0.clearFocus();
            this.f13617o0.clearFocus();
            this.f13616n0.clearFocus();
        }
    }

    @RequiresApi
    public final void B0(@NonNull Button button, boolean z10, String str, String str2) {
        if (!b.c.o(this.Q.f13298k.f14151y.f14040d)) {
            n.d.g(false, button, this.Q, "300", 0, z10);
            return;
        }
        H0(str, str2, button);
    }

    public final void C0(@NonNull Fragment fragment) {
        getChildFragmentManager().q().q(fd.d.ot_vl_detail_container, fragment).h((String) null).i();
        fragment.getLifecycle().a(new b0(this));
    }

    public final void E0(@NonNull String str) {
        if (b.c.o(str)) {
            return;
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.f13628z0)) {
            if (this.K.getVendorDetails(OTVendorListMode.IAB, str) == null) {
                this.K.reInitVendorArray();
            }
            d.a aVar = this.O;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.K;
            z zVar = new z();
            Bundle bundle = new Bundle();
            bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            zVar.setArguments(bundle);
            zVar.f13729k0 = this;
            zVar.f13727i0 = oTPublishersHeadlessSDK;
            zVar.f13728j0 = oTPublishersHeadlessSDK.getVendorDetails(Integer.parseInt(str));
            zVar.f13735q0 = aVar;
            this.f13614l0 = zVar;
            C0(zVar);
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f13628z0)) {
            if (this.K.getVendorDetails(OTVendorListMode.GOOGLE, str) == null) {
                this.K.reInitVendorArray();
            }
            d.a aVar2 = this.O;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.K;
            c cVar = new c();
            Bundle bundle2 = new Bundle();
            bundle2.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_VENDOR_DETAILS_FRAGMENT_TAG);
            cVar.setArguments(bundle2);
            cVar.Y = this;
            cVar.T = oTPublishersHeadlessSDK2;
            cVar.X = oTPublishersHeadlessSDK2.getVendorDetails(OTVendorListMode.GOOGLE, str);
            cVar.f13599f0 = aVar2;
            this.f13615m0 = cVar;
            C0(cVar);
        }
    }

    public final void F0(@NonNull String str, @NonNull Button button) {
        String str2;
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            this.f13626x0.remove(str);
            f fVar = this.Q.f13298k.f14151y;
            B0(button, false, fVar.f14038b, fVar.c());
            if (this.f13626x0.isEmpty()) {
                str2 = "A_F";
            } else if (!this.f13626x0.contains(this.f13627y0)) {
                ArrayList<String> arrayList = this.f13626x0;
                str2 = arrayList.get(arrayList.size() - 1);
            }
            this.f13627y0 = str2;
        } else {
            this.f13627y0 = str;
            this.f13626x0.add(str);
            q qVar = this.Q.f13298k.B;
            B0(button, true, qVar.f14076e, qVar.f14077f);
        }
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.f13628z0)) {
            d0 d0Var = this.f13610h0;
            d0Var.f13014o = this.f13626x0;
            d0Var.L();
            d0 d0Var2 = this.f13610h0;
            d0Var2.f13011l = 0;
            d0Var2.notifyDataSetChanged();
        } else if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f13628z0)) {
            o.c cVar = this.f13611i0;
            cVar.f12994m = this.f13626x0;
            cVar.L();
            o.c cVar2 = this.f13611i0;
            cVar2.f12991j = 0;
            cVar2.notifyDataSetChanged();
        }
    }

    @RequiresApi
    public final void G0(String str, String str2) {
        if (!b.c.o(this.Q.f13298k.f14151y.f14040d)) {
            n.d.g(false, this.f13619q0, this.Q, "300", 0, false);
            n.d.g(false, this.f13620r0, this.Q, "300", 0, false);
            n.d.g(false, this.f13621s0, this.Q, "300", 0, false);
            n.d.g(false, this.f13622t0, this.Q, "300", 0, false);
            n.d.g(false, this.f13623u0, this.Q, "3", 0, false);
            n.d.g(false, this.f13624v0, this.Q, "3", 0, false);
            this.f13623u0.setMinHeight(0);
            this.f13623u0.setMinimumHeight(0);
            this.f13624v0.setMinHeight(0);
            this.f13624v0.setMinimumHeight(0);
            this.f13623u0.setPadding(0, 5, 0, 5);
            this.f13624v0.setPadding(0, 5, 0, 5);
            return;
        }
        H0(str, str2, this.f13619q0);
        H0(str, str2, this.f13620r0);
        H0(str, str2, this.f13621s0);
        H0(str, str2, this.f13622t0);
        H0(str, str2, this.f13623u0);
        H0(str, str2, this.f13624v0);
        this.f13623u0.setMinHeight(70);
        this.f13623u0.setMinimumHeight(70);
        this.f13624v0.setMinHeight(70);
        this.f13624v0.setMinimumHeight(70);
    }

    @RequiresApi
    public final void I0(boolean z10, Button button, f fVar) {
        boolean z11;
        if (z10) {
            button.setElevation(6.0f);
            if (!b.c.o(fVar.f14040d)) {
                n.d.g(true, button, this.Q, "300", 0, false);
            } else if (!b.c.o(fVar.f14045i) && !b.c.o(fVar.f14046j)) {
                button.getBackground().setTint(Color.parseColor(fVar.f14045i));
                button.setTextColor(Color.parseColor(fVar.f14046j));
            }
        } else {
            button.setElevation(0.0f);
            if (L0(button, "A_F", "A") || L0(button, "G_L", RequestConfiguration.MAX_AD_CONTENT_RATING_G) || L0(button, "M_R", mpsrvConstants.PYRGenderMale) || L0(button, "S_Z", "S")) {
                z11 = true;
            } else {
                z11 = false;
            }
            K0(z11, fVar, button, "300");
        }
    }

    @RequiresApi
    public final void J0(boolean z10, @NonNull ImageView imageView) {
        String str;
        Drawable drawable;
        if (z10) {
            drawable = imageView.getDrawable();
            str = this.R.f13313g.f14045i;
        } else {
            Map<String, String> map = this.f13607a0;
            if (map == null || map.isEmpty()) {
                drawable = imageView.getDrawable();
                str = this.R.f13313g.f14038b;
            } else {
                imageView.getDrawable().setTint(Color.parseColor(this.R.f13313g.c()));
                return;
            }
        }
        drawable.setTint(Color.parseColor(str));
    }

    @RequiresApi
    public final void K0(boolean z10, f fVar, Button button, String str) {
        if (z10) {
            if (!b.c.o(fVar.f14040d)) {
                n.d.g(false, button, this.Q, str, 0, true);
                return;
            }
            button.getBackground().setTint(Color.parseColor(this.Q.f13298k.B.f14076e));
            button.setTextColor(Color.parseColor(this.Q.f13298k.B.f14077f));
        } else if (!b.c.o(fVar.f14040d)) {
            n.d.g(false, button, this.Q, str, 0, false);
        } else {
            button.getBackground().setTint(Color.parseColor(fVar.f14038b));
            button.setTextColor(Color.parseColor(fVar.c()));
        }
    }

    public final boolean L0(@NonNull Button button, @NonNull String str, @NonNull String str2) {
        return this.f13626x0.contains(str) && button.getText().toString().startsWith(str2);
    }

    @RequiresApi
    public final void N0(boolean z10, Button button, f fVar) {
        if (z10) {
            button.setElevation(6.0f);
            if (!b.c.o(fVar.f14040d)) {
                n.d.i(true, fVar, button);
            } else if (!b.c.o(fVar.f14045i) && !b.c.o(fVar.f14046j)) {
                button.getBackground().setTint(Color.parseColor(fVar.f14045i));
                button.setTextColor(Color.parseColor(fVar.f14046j));
            }
        } else {
            button.setElevation(0.0f);
            K0(button.isSelected(), fVar, button, "3");
        }
    }

    @RequiresApi
    public final void P0() {
        d0 d0Var = new d0(this.f13609g0, this, this.K, this.f13608f0, this.f13607a0);
        this.f13610h0 = d0Var;
        d0Var.L();
        this.P.setAdapter(this.f13610h0);
        if (8 == this.R.f13313g.d()) {
            this.f13625w0.setVisibility(4);
        } else {
            this.f13625w0.setVisibility(0);
        }
        this.f13613k0.setText(this.Q.f13299l);
        this.f13623u0.setSelected(true);
        this.f13624v0.setSelected(false);
        N0(false, this.f13623u0, this.Q.f13298k.f14151y);
        d();
    }

    @RequiresApi
    public final void a() {
        this.f13626x0.clear();
        this.f13622t0.setSelected(false);
        this.f13620r0.setSelected(false);
        this.f13621s0.setSelected(false);
        this.f13619q0.setSelected(false);
        f fVar = this.Q.f13298k.f14151y;
        H0(fVar.f14038b, fVar.c(), this.f13619q0);
        H0(fVar.f14038b, fVar.c(), this.f13620r0);
        H0(fVar.f14038b, fVar.c(), this.f13621s0);
        H0(fVar.f14038b, fVar.c(), this.f13622t0);
    }

    public void a(int i10) {
        o.c cVar;
        d0 d0Var;
        if (i10 == 24) {
            if (OTVendorListMode.IAB.equalsIgnoreCase(this.f13628z0) && (d0Var = this.f13610h0) != null) {
                d0Var.notifyDataSetChanged();
            }
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f13628z0) && (cVar = this.f13611i0) != null) {
                cVar.notifyDataSetChanged();
                return;
            }
            return;
        }
        getChildFragmentManager().l1();
    }

    public void b() {
        Button button;
        Button button2;
        if (this.f13627y0.equals("A_F")) {
            button2 = this.f13619q0;
        } else if (this.f13627y0.equals("G_L")) {
            button2 = this.f13620r0;
        } else {
            if (this.f13627y0.equals("M_R")) {
                button = this.f13621s0;
            } else if (this.f13627y0.equals("S_Z")) {
                button = this.f13622t0;
            } else {
                return;
            }
            button.requestFocus();
            return;
        }
        button2.requestFocus();
    }

    public void c() {
        m lifecycle;
        u d0Var;
        this.A0 = true;
        if (OTVendorListMode.IAB.equalsIgnoreCase(this.f13628z0)) {
            lifecycle = this.f13614l0.getLifecycle();
            d0Var = new c0(this);
        } else {
            if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f13628z0)) {
                lifecycle = this.f13615m0.getLifecycle();
                d0Var = new d0(this);
            }
            this.f13618p0.clearFocus();
            this.f13617o0.clearFocus();
            this.f13616n0.clearFocus();
        }
        lifecycle.a(d0Var);
        this.f13618p0.clearFocus();
        this.f13617o0.clearFocus();
        this.f13616n0.clearFocus();
    }

    public final void d() {
        JSONObject vendorsByPurpose = this.f13608f0 ? this.f13609g0.getVendorsByPurpose(this.f13607a0, this.K.getVendorListUI(OTVendorListMode.IAB)) : this.K.getVendorListUI(OTVendorListMode.IAB);
        if (vendorsByPurpose != null && vendorsByPurpose.length() > 0) {
            JSONArray names = vendorsByPurpose.names();
            Objects.requireNonNull(names);
            JSONArray jSONArray = names;
            E0(names.getString(0));
        }
    }

    @RequiresApi
    public final void e() {
        o.c cVar = new o.c(this.f13609g0, this, this.K);
        this.f13611i0 = cVar;
        cVar.L();
        this.P.setAdapter(this.f13611i0);
        this.f13625w0.setVisibility(4);
        this.f13613k0.setText(this.Q.f13300m);
        this.f13623u0.setSelected(false);
        this.f13624v0.setSelected(true);
        N0(false, this.f13624v0, this.Q.f13298k.f14151y);
        JSONObject vendorListUI = this.K.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI != null && vendorListUI.length() > 0) {
            JSONArray names = vendorListUI.names();
            Objects.requireNonNull(names);
            JSONArray jSONArray = names;
            E0(names.getString(0));
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.I = getActivity();
        this.Q = p.c.o();
        this.R = d.d();
        this.f13626x0 = new ArrayList<>();
        this.f13627y0 = "A_F";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0241, code lost:
        if (r2.getPcLogo() != null) goto L_0x02a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x02a7, code lost:
        if (r2.getPcLogo() != null) goto L_0x02a9;
     */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r19, android.view.ViewGroup r20, android.os.Bundle r21) {
        /*
            r18 = this;
            r1 = r18
            r0 = r19
            r2 = r20
            android.content.Context r3 = r1.I
            int r4 = fd.e.ot_vendor_list_tvfragment
            b.c r5 = new b.c
            r5.<init>()
            boolean r5 = r5.B(r3)
            r6 = 0
            if (r5 == 0) goto L_0x0021
            androidx.appcompat.view.d r5 = new androidx.appcompat.view.d
            int r7 = fd.g.f25324b
            r5.<init>((android.content.Context) r3, (int) r7)
            android.view.LayoutInflater r0 = r0.cloneInContext(r5)
        L_0x0021:
            android.view.View r0 = r0.inflate(r4, r2, r6)
            r2 = r0
            int r0 = fd.d.tv_grp_list
            android.view.View r0 = r2.findViewById(r0)
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            r1.P = r0
            r3 = 1
            r0.setHasFixedSize(r3)
            androidx.recyclerview.widget.RecyclerView r0 = r1.P
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            androidx.fragment.app.s r5 = r18.getActivity()
            r4.<init>(r5)
            r0.setLayoutManager(r4)
            int r0 = fd.d.tv_vl_main_lyt
            android.view.View r0 = r2.findViewById(r0)
            android.widget.RelativeLayout r0 = (android.widget.RelativeLayout) r0
            r1.S = r0
            int r0 = fd.d.tv_btn_vl_layout
            android.view.View r0 = r2.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r1.T = r0
            int r0 = fd.d.ot_vl_logo
            android.view.View r0 = r2.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r1.X = r0
            int r0 = fd.d.ot_vl_list_div_tv
            android.view.View r0 = r2.findViewById(r0)
            r1.Z = r0
            int r0 = fd.d.ot_vl_back
            android.view.View r4 = r2.findViewById(r0)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r1.Y = r4
            int r4 = fd.d.vl_logo_div
            android.view.View r4 = r2.findViewById(r4)
            r1.f13612j0 = r4
            int r4 = fd.d.tv_vl_title
            android.view.View r4 = r2.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r1.f13613k0 = r4
            int r4 = fd.d.tv_btn_vl_confirm
            android.view.View r4 = r2.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            r1.f13616n0 = r4
            int r4 = fd.d.tv_btn_vl_accept
            android.view.View r4 = r2.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            r1.f13617o0 = r4
            int r4 = fd.d.tv_btn_vl_reject
            android.view.View r4 = r2.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            r1.f13618p0 = r4
            int r4 = fd.d.ot_vl_tv_filter
            android.view.View r4 = r2.findViewById(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r1.f13625w0 = r4
            int r4 = fd.d.ot_tv_alphabet_a_f
            android.view.View r5 = r2.findViewById(r4)
            android.widget.Button r5 = (android.widget.Button) r5
            r1.f13619q0 = r5
            int r5 = fd.d.ot_tv_alphabet_g_l
            android.view.View r7 = r2.findViewById(r5)
            android.widget.Button r7 = (android.widget.Button) r7
            r1.f13620r0 = r7
            int r7 = fd.d.ot_tv_alphabet_m_r
            android.view.View r8 = r2.findViewById(r7)
            android.widget.Button r8 = (android.widget.Button) r8
            r1.f13621s0 = r8
            int r8 = fd.d.ot_tv_alphabet_s_z
            android.view.View r9 = r2.findViewById(r8)
            android.widget.Button r9 = (android.widget.Button) r9
            r1.f13622t0 = r9
            int r9 = fd.d.tv_iab_tab
            android.view.View r9 = r2.findViewById(r9)
            android.widget.Button r9 = (android.widget.Button) r9
            r1.f13623u0 = r9
            int r9 = fd.d.tv_google_tab
            android.view.View r9 = r2.findViewById(r9)
            android.widget.Button r9 = (android.widget.Button) r9
            r1.f13624v0 = r9
            android.widget.ImageView r9 = r1.Y
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13618p0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13617o0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13616n0
            r9.setOnKeyListener(r1)
            android.widget.ImageView r9 = r1.f13625w0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13619q0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13620r0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13621s0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13622t0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13623u0
            r9.setOnKeyListener(r1)
            android.widget.Button r9 = r1.f13624v0
            r9.setOnKeyListener(r1)
            android.widget.ImageView r9 = r1.Y
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13618p0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13617o0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13616n0
            r9.setOnFocusChangeListener(r1)
            android.widget.ImageView r9 = r1.f13625w0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13619q0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13620r0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13621s0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13622t0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13623u0
            r9.setOnFocusChangeListener(r1)
            android.widget.Button r9 = r1.f13624v0
            r9.setOnFocusChangeListener(r1)
            p.c r9 = r1.Q
            java.lang.String r9 = r9.k()
            p.c r10 = r1.Q
            java.lang.String r10 = r10.r()
            p.c r11 = r1.Q
            r.x r11 = r11.f13298k
            r.f r11 = r11.f14151y
            java.lang.String r12 = r11.f14038b
            java.lang.String r13 = r11.c()
            android.widget.Button r14 = r1.f13616n0
            int r15 = r11.d()
            r14.setVisibility(r15)
            java.lang.String r15 = r11.a()
            r14.setText(r15)
            n.d.i(r6, r11, r14)
            p.c r14 = r1.Q
            r.x r14 = r14.f13298k
            r.f r14 = r14.f14149w
            android.widget.Button r15 = r1.f13617o0
            n.d.f(r14, r15)
            p.c r14 = r1.Q
            r.x r14 = r14.f13298k
            r.f r14 = r14.f14150x
            android.widget.Button r15 = r1.f13618p0
            n.d.f(r14, r15)
            android.widget.RelativeLayout r14 = r1.S
            int r15 = android.graphics.Color.parseColor(r9)
            r14.setBackgroundColor(r15)
            android.widget.LinearLayout r14 = r1.T
            int r9 = android.graphics.Color.parseColor(r9)
            r14.setBackgroundColor(r9)
            android.view.View r9 = r1.Z
            int r14 = android.graphics.Color.parseColor(r10)
            r9.setBackgroundColor(r14)
            android.view.View r9 = r1.f13612j0
            int r14 = android.graphics.Color.parseColor(r10)
            r9.setBackgroundColor(r14)
            android.widget.TextView r9 = r1.f13613k0
            int r10 = android.graphics.Color.parseColor(r10)
            r9.setTextColor(r10)
            r1.G0(r12, r13)
            android.widget.ImageView r9 = r1.Y
            n.d.j(r6, r11, r9)
            android.widget.ImageView r9 = r1.f13625w0
            r1.J0(r6, r9)
            p.c r9 = r1.Q
            r.x r9 = r9.f13298k
            r.p r9 = r9.A
            boolean r9 = r9.b()
            java.lang.String r10 = ""
            java.lang.String r11 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r12 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r15 = "com.onetrust.otpublishers.headless.preference"
            java.lang.String r3 = "OTT_DEFAULT_USER"
            if (r9 == 0) goto L_0x02e3
            android.content.Context r9 = r1.I
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r15)
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r13 = r9.getSharedPreferences(r13, r6)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r15)
            r14.append(r3)
            java.lang.String r14 = r14.toString()
            android.content.SharedPreferences r14 = r9.getSharedPreferences(r14, r6)
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            r17 = r2
            java.lang.String r2 = r16.toString()
            java.lang.String r2 = r14.getString(r12, r2)
            boolean r2 = e.x.v(r2, r6)
            if (r2 == 0) goto L_0x022c
            java.lang.String r2 = r13.getString(r11, r10)
            h.f r14 = new h.f
            r14.<init>(r9, r13, r2)
            r2 = 1
            goto L_0x022e
        L_0x022c:
            r2 = 0
            r14 = 0
        L_0x022e:
            if (r2 == 0) goto L_0x0231
            r13 = r14
        L_0x0231:
            java.lang.String r2 = "OTT_LOAD_OFFLINE_DATA"
            boolean r2 = r13.getBoolean(r2, r6)
            if (r2 == 0) goto L_0x0244
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.B0
            if (r2 == 0) goto L_0x02f1
            android.graphics.drawable.Drawable r2 = r2.getPcLogo()
            if (r2 == 0) goto L_0x02f1
            goto L_0x02a9
        L_0x0244:
            android.content.Context r2 = r1.I
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r15)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            android.content.SharedPreferences r9 = r2.getSharedPreferences(r9, r6)
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r15)
            r13.append(r3)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r13 = r2.getSharedPreferences(r13, r6)
            java.lang.String r14 = r16.toString()
            java.lang.String r13 = r13.getString(r12, r14)
            boolean r13 = e.x.v(r13, r6)
            if (r13 == 0) goto L_0x0285
            java.lang.String r13 = r9.getString(r11, r10)
            h.f r14 = new h.f
            r14.<init>(r2, r9, r13)
            r2 = 1
            goto L_0x0287
        L_0x0285:
            r2 = 0
            r14 = 0
        L_0x0287:
            if (r2 == 0) goto L_0x028a
            r9 = r14
        L_0x028a:
            java.lang.String r2 = "OTT_OFFLINE_DATA_SET_FLAG"
            boolean r2 = r9.getBoolean(r2, r6)
            if (r2 == 0) goto L_0x02b5
            g.i r2 = new g.i
            r2.<init>()
            android.content.Context r9 = r1.I
            boolean r2 = r2.a(r9)
            if (r2 != 0) goto L_0x02b5
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r2 = r1.B0
            if (r2 == 0) goto L_0x02f1
            android.graphics.drawable.Drawable r2 = r2.getPcLogo()
            if (r2 == 0) goto L_0x02f1
        L_0x02a9:
            android.widget.ImageView r2 = r1.X
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r9 = r1.B0
            android.graphics.drawable.Drawable r9 = r9.getPcLogo()
            r2.setImageDrawable(r9)
            goto L_0x02f1
        L_0x02b5:
            com.bumptech.glide.j r2 = com.bumptech.glide.b.v(r18)
            p.c r9 = r1.Q
            r.x r9 = r9.f13298k
            r.p r9 = r9.A
            java.lang.String r9 = r9.a()
            com.bumptech.glide.i r2 = r2.o(r9)
            com.bumptech.glide.request.a r2 = r2.j()
            com.bumptech.glide.i r2 = (com.bumptech.glide.i) r2
            r9 = 10000(0x2710, float:1.4013E-41)
            com.bumptech.glide.request.a r2 = r2.c0(r9)
            com.bumptech.glide.i r2 = (com.bumptech.glide.i) r2
            int r9 = fd.c.ic_ot
            com.bumptech.glide.request.a r2 = r2.i(r9)
            com.bumptech.glide.i r2 = (com.bumptech.glide.i) r2
            android.widget.ImageView r9 = r1.X
            r2.t0(r9)
            goto L_0x02f1
        L_0x02e3:
            r17 = r2
            android.widget.ImageView r2 = r1.X
            r9 = 8
            r2.setVisibility(r9)
            android.view.View r2 = r1.f13612j0
            r2.setVisibility(r9)
        L_0x02f1:
            android.widget.TextView r2 = r1.f13613k0     // Catch:{ JSONException -> 0x039f }
            p.d r9 = r1.R     // Catch:{ JSONException -> 0x039f }
            java.lang.String r9 = r9.g()     // Catch:{ JSONException -> 0x039f }
            r2.setText(r9)     // Catch:{ JSONException -> 0x039f }
            android.content.Context r2 = r1.I     // Catch:{ JSONException -> 0x039f }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x039f }
            r9.<init>()     // Catch:{ JSONException -> 0x039f }
            r9.append(r15)     // Catch:{ JSONException -> 0x039f }
            r9.append(r3)     // Catch:{ JSONException -> 0x039f }
            java.lang.String r9 = r9.toString()     // Catch:{ JSONException -> 0x039f }
            android.content.SharedPreferences r9 = r2.getSharedPreferences(r9, r6)     // Catch:{ JSONException -> 0x039f }
            h.d r13 = new h.d     // Catch:{ JSONException -> 0x039f }
            r13.<init>(r2, r3, r6)     // Catch:{ JSONException -> 0x039f }
            android.content.SharedPreferences r3 = r13.a()     // Catch:{ JSONException -> 0x039f }
            java.lang.Boolean r13 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x039f }
            java.lang.String r13 = r13.toString()     // Catch:{ JSONException -> 0x039f }
            java.lang.String r3 = r3.getString(r12, r13)     // Catch:{ JSONException -> 0x039f }
            boolean r3 = e.x.v(r3, r6)     // Catch:{ JSONException -> 0x039f }
            if (r3 == 0) goto L_0x0335
            java.lang.String r3 = r9.getString(r11, r10)     // Catch:{ JSONException -> 0x039f }
            h.f r13 = new h.f     // Catch:{ JSONException -> 0x039f }
            r13.<init>(r2, r9, r3)     // Catch:{ JSONException -> 0x039f }
            r3 = 1
            goto L_0x0337
        L_0x0335:
            r3 = 0
            r13 = 0
        L_0x0337:
            if (r3 == 0) goto L_0x033a
            r9 = r13
        L_0x033a:
            java.lang.String r2 = "OT_GOOGLE_VENDORS_ENABLED_STATE"
            boolean r2 = r9.getBoolean(r2, r6)     // Catch:{ JSONException -> 0x039f }
            if (r2 == 0) goto L_0x034d
            android.widget.Button r0 = r1.f13623u0     // Catch:{ JSONException -> 0x039f }
            r0.setVisibility(r6)     // Catch:{ JSONException -> 0x039f }
            android.widget.Button r0 = r1.f13624v0     // Catch:{ JSONException -> 0x039f }
            r0.setVisibility(r6)     // Catch:{ JSONException -> 0x039f }
            goto L_0x0372
        L_0x034d:
            android.widget.Button r2 = r1.f13623u0     // Catch:{ JSONException -> 0x039f }
            r3 = 8
            r2.setVisibility(r3)     // Catch:{ JSONException -> 0x039f }
            android.widget.Button r2 = r1.f13624v0     // Catch:{ JSONException -> 0x039f }
            r2.setVisibility(r3)     // Catch:{ JSONException -> 0x039f }
            android.widget.Button r2 = r1.f13619q0     // Catch:{ JSONException -> 0x039f }
            r2.setNextFocusUpId(r4)     // Catch:{ JSONException -> 0x039f }
            android.widget.Button r2 = r1.f13620r0     // Catch:{ JSONException -> 0x039f }
            r2.setNextFocusUpId(r5)     // Catch:{ JSONException -> 0x039f }
            android.widget.Button r2 = r1.f13621s0     // Catch:{ JSONException -> 0x039f }
            r2.setNextFocusUpId(r7)     // Catch:{ JSONException -> 0x039f }
            android.widget.Button r2 = r1.f13622t0     // Catch:{ JSONException -> 0x039f }
            r2.setNextFocusUpId(r8)     // Catch:{ JSONException -> 0x039f }
            android.widget.ImageView r2 = r1.Y     // Catch:{ JSONException -> 0x039f }
            r2.setNextFocusUpId(r0)     // Catch:{ JSONException -> 0x039f }
        L_0x0372:
            android.widget.Button r0 = r1.f13623u0     // Catch:{ JSONException -> 0x039f }
            p.c r2 = r1.Q     // Catch:{ JSONException -> 0x039f }
            java.lang.String r2 = r2.f13299l     // Catch:{ JSONException -> 0x039f }
            r0.setText(r2)     // Catch:{ JSONException -> 0x039f }
            android.widget.Button r0 = r1.f13624v0     // Catch:{ JSONException -> 0x039f }
            p.c r2 = r1.Q     // Catch:{ JSONException -> 0x039f }
            java.lang.String r2 = r2.f13300m     // Catch:{ JSONException -> 0x039f }
            r0.setText(r2)     // Catch:{ JSONException -> 0x039f }
            java.lang.String r0 = "iab"
            java.lang.String r2 = r1.f13628z0     // Catch:{ JSONException -> 0x039f }
            boolean r0 = r0.equalsIgnoreCase(r2)     // Catch:{ JSONException -> 0x039f }
            if (r0 == 0) goto L_0x0391
            r18.P0()     // Catch:{ JSONException -> 0x039f }
        L_0x0391:
            java.lang.String r0 = "google"
            java.lang.String r2 = r1.f13628z0     // Catch:{ JSONException -> 0x039f }
            boolean r0 = r0.equalsIgnoreCase(r2)     // Catch:{ JSONException -> 0x039f }
            if (r0 == 0) goto L_0x03bb
            r18.e()     // Catch:{ JSONException -> 0x039f }
            goto L_0x03bb
        L_0x039f:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error while populating VL fields"
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            java.lang.String r3 = "TVVendorList"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
        L_0x03bb:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: q.e0.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @RequiresApi
    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.tv_btn_vl_confirm) {
            n.d.l(z10, this.f13616n0, this.Q.f13298k.f14151y);
        }
        if (view.getId() == fd.d.tv_btn_vl_reject) {
            n.d.l(z10, this.f13618p0, this.Q.f13298k.f14150x);
        }
        if (view.getId() == fd.d.tv_btn_vl_accept) {
            n.d.l(z10, this.f13617o0, this.Q.f13298k.f14149w);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_a_f) {
            I0(z10, this.f13619q0, this.Q.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_g_l) {
            I0(z10, this.f13620r0, this.Q.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_m_r) {
            I0(z10, this.f13621s0, this.Q.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_s_z) {
            I0(z10, this.f13622t0, this.Q.f13298k.f14151y);
        }
        if (view.getId() == fd.d.tv_google_tab) {
            N0(z10, this.f13624v0, this.Q.f13298k.f14151y);
        }
        if (view.getId() == fd.d.tv_iab_tab) {
            N0(z10, this.f13623u0, this.Q.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_vl_tv_filter) {
            J0(z10, this.f13625w0);
        }
        if (view.getId() == fd.d.ot_vl_back) {
            n.d.j(z10, this.Q.f13298k.f14151y, this.Y);
        }
    }

    public void onItemClick(@NonNull String str, boolean z10) {
    }

    @RequiresApi
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        o.c cVar;
        c cVar2;
        z zVar;
        if (view.getId() == fd.d.ot_vl_back && n.d.a(i10, keyEvent) == 21) {
            ((j) this.L).a(23);
        }
        int id2 = view.getId();
        int i11 = fd.d.tv_btn_vl_confirm;
        if (id2 == i11 && n.d.a(i10, keyEvent) == 21) {
            ((j) this.L).a(33);
        }
        int id3 = view.getId();
        int i12 = fd.d.tv_btn_vl_accept;
        if ((id3 == i12 || view.getId() == fd.d.tv_btn_vl_reject || view.getId() == i11) && n.d.a(i10, keyEvent) == 25) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.A0) {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.f13628z0) && (zVar = this.f13614l0) != null) {
                    zVar.c();
                }
                if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f13628z0) && (cVar2 = this.f13615m0) != null) {
                    cVar2.a();
                }
            } else {
                if (OTVendorListMode.IAB.equalsIgnoreCase(this.f13628z0)) {
                    this.f13610h0.notifyDataSetChanged();
                }
                if (OTVendorListMode.GOOGLE.equalsIgnoreCase(this.f13628z0) && (cVar = this.f13611i0) != null) {
                    cVar.notifyDataSetChanged();
                }
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return true;
        }
        if (view.getId() == i12 && n.d.a(i10, keyEvent) == 21) {
            ((j) this.L).a(31);
        }
        if (view.getId() == fd.d.tv_btn_vl_reject && n.d.a(i10, keyEvent) == 21) {
            ((j) this.L).a(32);
        }
        if (view.getId() == fd.d.ot_vl_tv_filter && n.d.a(i10, keyEvent) == 21) {
            Map<String, String> map = this.f13607a0;
            a0 a0Var = new a0();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_VENDOR_LIST_FILTER_FRAGMENT_TAG);
            a0Var.setArguments(bundle);
            a0Var.L = this;
            a0Var.R = map;
            getChildFragmentManager().q().q(fd.d.ot_vl_detail_container, a0Var).h((String) null).i();
        }
        if (view.getId() == fd.d.ot_tv_alphabet_a_f && n.d.a(i10, keyEvent) == 21) {
            F0("A_F", this.f13619q0);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_g_l && n.d.a(i10, keyEvent) == 21) {
            F0("G_L", this.f13620r0);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_m_r && n.d.a(i10, keyEvent) == 21) {
            F0("M_R", this.f13621s0);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_s_z && n.d.a(i10, keyEvent) == 21) {
            F0("S_Z", this.f13622t0);
        }
        if (view.getId() == fd.d.tv_iab_tab && n.d.a(i10, keyEvent) == 21) {
            try {
                this.f13628z0 = OTVendorListMode.IAB;
                a();
                P0();
                N0(false, this.f13624v0, this.Q.f13298k.f14151y);
                f fVar = this.Q.f13298k.f14151y;
                G0(fVar.f14038b, fVar.c());
            } catch (JSONException e10) {
                OTLogger.a(6, "TVVendorList", "onKey: error on setIABVendorData , " + e10);
            }
        }
        if (view.getId() == fd.d.tv_google_tab && n.d.a(i10, keyEvent) == 21) {
            try {
                this.f13628z0 = OTVendorListMode.GOOGLE;
                a();
                e();
                N0(false, this.f13623u0, this.Q.f13298k.f14151y);
                f fVar2 = this.Q.f13298k.f14151y;
                G0(fVar2.f14038b, fVar2.c());
            } catch (JSONException e11) {
                OTLogger.a(6, "TVVendorList", "onKey: error on setGoogleVendorData , " + e11);
            }
        }
        return false;
    }
}
