package q;

import android.content.Context;
import android.content.SharedPreferences;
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
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.pokerstars.mpsrv.mpsrvConstants;
import e.x;
import h.e;
import java.util.ArrayList;
import java.util.List;
import o.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import p.d;
import q.q;
import q.r;
import r.f;

public class t extends Fragment implements q.b, View.OnKeyListener, q.a, r.a, View.OnFocusChangeListener {
    public Context I;
    public a K;
    public RecyclerView L;
    public c O;
    public d P;
    public RelativeLayout Q;
    public LinearLayout R;
    public ImageView S;
    public ImageView T;
    public View X;
    public List<String> Y = new ArrayList();
    public o.q Z;

    /* renamed from: a0  reason: collision with root package name */
    public View f13700a0;

    /* renamed from: f0  reason: collision with root package name */
    public TextView f13701f0;

    /* renamed from: g0  reason: collision with root package name */
    public q f13702g0;

    /* renamed from: h0  reason: collision with root package name */
    public Button f13703h0;

    /* renamed from: i0  reason: collision with root package name */
    public Button f13704i0;

    /* renamed from: j0  reason: collision with root package name */
    public Button f13705j0;

    /* renamed from: k0  reason: collision with root package name */
    public Button f13706k0;

    /* renamed from: l0  reason: collision with root package name */
    public Button f13707l0;

    /* renamed from: m0  reason: collision with root package name */
    public Button f13708m0;

    /* renamed from: n0  reason: collision with root package name */
    public Button f13709n0;

    /* renamed from: o0  reason: collision with root package name */
    public ImageView f13710o0;

    /* renamed from: p0  reason: collision with root package name */
    public ArrayList<String> f13711p0;

    /* renamed from: q0  reason: collision with root package name */
    public String f13712q0;

    /* renamed from: r0  reason: collision with root package name */
    public OTPublishersHeadlessSDK f13713r0;

    /* renamed from: s0  reason: collision with root package name */
    public d.a f13714s0;

    /* renamed from: t0  reason: collision with root package name */
    public boolean f13715t0;

    /* renamed from: u0  reason: collision with root package name */
    public OTConfiguration f13716u0;

    public interface a {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(v vVar, m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.f13705j0.clearFocus();
            this.f13704i0.clearFocus();
            this.f13703h0.clearFocus();
        }
    }

    @RequiresApi
    public static void D0(@Nullable String str, @Nullable String str2, @NonNull Button button) {
        if (str != null && str2 != null) {
            button.getBackground().setTint(Color.parseColor(str));
            button.setTextColor(Color.parseColor(str2));
        }
    }

    public final void A0(@NonNull Fragment fragment) {
        getChildFragmentManager().q().q(fd.d.ot_sdk_detail_container, fragment).h((String) null).i();
        fragment.getLifecycle().a(new s(this));
    }

    public final void C0(@NonNull String str, @NonNull Button button) {
        String str2;
        button.setSelected(!button.isSelected());
        if (!button.isSelected()) {
            this.f13711p0.remove(str);
            r.q qVar = this.O.f13298k.B;
            z0(button, false, qVar.f14076e, qVar.f14077f);
            if (this.f13711p0.size() == 0) {
                str2 = "A_F";
            } else if (!this.f13711p0.contains(this.f13712q0)) {
                ArrayList<String> arrayList = this.f13711p0;
                str2 = arrayList.get(arrayList.size() - 1);
            }
            this.f13712q0 = str2;
        } else {
            this.f13712q0 = str;
            this.f13711p0.add(str);
            r.q qVar2 = this.O.f13298k.B;
            z0(button, true, qVar2.f14076e, qVar2.f14077f);
        }
        o.q qVar3 = this.Z;
        qVar3.f13083l = this.f13711p0;
        List<JSONObject> G = qVar3.G();
        o.q qVar4 = this.Z;
        qVar4.f13081j = 0;
        qVar4.notifyDataSetChanged();
        E0(G);
    }

    public final void E0(List<JSONObject> list) {
        if (list != null && !list.isEmpty()) {
            F0(list.get(0));
        }
    }

    public final void F0(JSONObject jSONObject) {
        d.a aVar = this.f13714s0;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f13713r0;
        q qVar = new q();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_SDK_DETAIL_FRAGMENT);
        qVar.setArguments(bundle);
        qVar.f13692h0 = this;
        qVar.Z = jSONObject;
        qVar.f13697m0 = aVar;
        qVar.f13698n0 = oTPublishersHeadlessSDK;
        this.f13702g0 = qVar;
        A0(qVar);
    }

    @RequiresApi
    public final void G0(boolean z10, Button button, f fVar) {
        boolean z11;
        if (z10) {
            button.setElevation(6.0f);
            if (!b.c.o(fVar.f14040d)) {
                n.d.g(true, button, this.O, "300", 0, false);
            } else if (!b.c.o(fVar.f14045i) && !b.c.o(fVar.f14046j)) {
                button.getBackground().setTint(Color.parseColor(fVar.f14045i));
                button.setTextColor(Color.parseColor(fVar.f14046j));
            }
        } else {
            button.setElevation(0.0f);
            if (I0(button, "A_F", "A") || I0(button, "G_L", RequestConfiguration.MAX_AD_CONTENT_RATING_G) || I0(button, "M_R", mpsrvConstants.PYRGenderMale) || I0(button, "S_Z", "S")) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (!b.c.o(fVar.f14040d)) {
                    n.d.g(false, button, this.O, "300", 0, true);
                    return;
                }
                button.getBackground().setTint(Color.parseColor(this.O.f13298k.B.f14076e));
                button.setTextColor(Color.parseColor(this.O.f13298k.B.f14077f));
            } else if (!b.c.o(fVar.f14040d)) {
                n.d.g(false, button, this.O, "300", 0, false);
            } else {
                button.getBackground().setTint(Color.parseColor(fVar.f14038b));
                button.setTextColor(Color.parseColor(fVar.c()));
            }
        }
    }

    @RequiresApi
    public final void H0(boolean z10, @NonNull ImageView imageView) {
        String str;
        Drawable drawable;
        if (z10) {
            drawable = imageView.getDrawable();
            str = this.P.f13313g.f14045i;
        } else {
            List<String> list = this.Y;
            if (list == null || list.isEmpty()) {
                drawable = imageView.getDrawable();
                str = this.P.f13313g.f14038b;
            } else {
                imageView.getDrawable().setTint(Color.parseColor(this.P.f13313g.c()));
                return;
            }
        }
        drawable.setTint(Color.parseColor(str));
    }

    public final boolean I0(@NonNull Button button, @NonNull String str, @NonNull String str2) {
        return this.f13711p0.contains(str) && button.getText().toString().startsWith(str2);
    }

    public final void a() {
        List<String> list;
        boolean z10;
        boolean z11;
        List<String> list2 = this.Y;
        if (list2 == null || list2.isEmpty()) {
            JSONArray a10 = d.d().a();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < a10.length(); i10++) {
                try {
                    arrayList.add(a10.getJSONObject(i10).optString("CustomGroupId", ""));
                } catch (JSONException e10) {
                    OTLogger.a(6, "TVDataUtils", "addCategoriesToMapForClearFilter: " + e10);
                }
            }
            list = arrayList;
        } else {
            list = this.Y;
        }
        Context requireContext = requireContext();
        new JSONObject();
        h.f fVar = null;
        SharedPreferences sharedPreferences = requireContext.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(requireContext, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new h.f(requireContext, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        new e(requireContext);
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.f13713r0;
        if (list != null && !list.isEmpty()) {
            for (String next : list) {
                String string = sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", "");
                JSONArray jSONArray = new JSONArray();
                if (!b.c.o(string)) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        if (jSONObject.has(next)) {
                            jSONArray = new JSONArray(jSONObject.get(next).toString());
                        }
                    } catch (JSONException e11) {
                        OTLogger.a(6, "SdkListHelper", "Error while fetching Sdks by group : " + e11.getMessage());
                    }
                }
                int purposeConsentLocal = oTPublishersHeadlessSDK.getPurposeConsentLocal(next);
                int length = jSONArray.length();
                if (length == 1) {
                    int consentStatusForSDKId = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(0));
                    if (purposeConsentLocal != consentStatusForSDKId) {
                        oTPublishersHeadlessSDK.updatePurposeConsent(next, consentStatusForSDKId == 1, true);
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    for (int i11 = 1; i11 < length; i11++) {
                        int consentStatusForSDKId2 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(i11 - 1));
                        int consentStatusForSDKId3 = oTPublishersHeadlessSDK.getConsentStatusForSDKId(jSONArray.optString(i11));
                        if (consentStatusForSDKId2 != consentStatusForSDKId3) {
                            break;
                        }
                        if (i11 == length - 1) {
                            oTPublishersHeadlessSDK.updatePurposeConsent(next, consentStatusForSDKId3 == 1, true);
                        }
                    }
                }
            }
        }
    }

    public void a(int i10) {
        if (i10 == 24) {
            o.q qVar = this.Z;
            if (qVar != null) {
                qVar.notifyDataSetChanged();
                return;
            }
            return;
        }
        getChildFragmentManager().l1();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.I = getActivity();
        this.O = c.o();
        this.P = d.d();
        this.f13711p0 = new ArrayList<>();
        this.f13712q0 = "A_F";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0281, code lost:
        if (r1.getPcLogo() != null) goto L_0x02ec;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x02ea, code lost:
        if (r1.getPcLogo() != null) goto L_0x02ec;
     */
    @androidx.annotation.RequiresApi
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View onCreateView(@androidx.annotation.NonNull android.view.LayoutInflater r27, android.view.ViewGroup r28, android.os.Bundle r29) {
        /*
            r26 = this;
            r0 = r26
            r1 = r27
            r2 = r28
            android.content.Context r3 = r0.I
            int r4 = fd.e.ot_sdk_list_tvfragment
            b.c r5 = new b.c
            r5.<init>()
            boolean r5 = r5.B(r3)
            r6 = 0
            if (r5 == 0) goto L_0x0021
            androidx.appcompat.view.d r5 = new androidx.appcompat.view.d
            int r7 = fd.g.f25324b
            r5.<init>((android.content.Context) r3, (int) r7)
            android.view.LayoutInflater r1 = r1.cloneInContext(r5)
        L_0x0021:
            android.view.View r1 = r1.inflate(r4, r2, r6)
            int r2 = fd.d.tv_sdk_list
            android.view.View r2 = r1.findViewById(r2)
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            r0.L = r2
            r3 = 1
            r2.setHasFixedSize(r3)
            androidx.recyclerview.widget.RecyclerView r2 = r0.L
            androidx.recyclerview.widget.LinearLayoutManager r4 = new androidx.recyclerview.widget.LinearLayoutManager
            androidx.fragment.app.s r5 = r26.getActivity()
            r4.<init>(r5)
            r2.setLayoutManager(r4)
            int r2 = fd.d.tv_sdk_main_lyt
            android.view.View r2 = r1.findViewById(r2)
            android.widget.RelativeLayout r2 = (android.widget.RelativeLayout) r2
            r0.Q = r2
            int r2 = fd.d.tv_btn_sdk_layout
            android.view.View r2 = r1.findViewById(r2)
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r0.R = r2
            int r2 = fd.d.ot_sdk_logo_tv
            android.view.View r2 = r1.findViewById(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r0.S = r2
            int r2 = fd.d.ot_sdk_list_div_tv
            android.view.View r2 = r1.findViewById(r2)
            r0.X = r2
            int r2 = fd.d.ot_sdk_back_tv
            android.view.View r4 = r1.findViewById(r2)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r0.T = r4
            int r4 = fd.d.sdk_logo_div_tv
            android.view.View r4 = r1.findViewById(r4)
            r0.f13700a0 = r4
            int r4 = fd.d.tv_sdk_title
            android.view.View r4 = r1.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r0.f13701f0 = r4
            int r4 = fd.d.tv_btn_sdk_confirm
            android.view.View r4 = r1.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            r0.f13703h0 = r4
            int r4 = fd.d.tv_btn_sdk_accept
            android.view.View r4 = r1.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            r0.f13704i0 = r4
            int r4 = fd.d.tv_btn_sdk_reject
            android.view.View r4 = r1.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            r0.f13705j0 = r4
            int r4 = fd.d.ot_sdk_tv_filter
            android.view.View r4 = r1.findViewById(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r0.f13710o0 = r4
            int r4 = fd.d.ot_tv_alphabet_a_f_sdk
            android.view.View r5 = r1.findViewById(r4)
            android.widget.Button r5 = (android.widget.Button) r5
            r0.f13706k0 = r5
            int r5 = fd.d.ot_tv_alphabet_g_l_sdk
            android.view.View r7 = r1.findViewById(r5)
            android.widget.Button r7 = (android.widget.Button) r7
            r0.f13707l0 = r7
            int r7 = fd.d.ot_tv_alphabet_m_r_sdk
            android.view.View r8 = r1.findViewById(r7)
            android.widget.Button r8 = (android.widget.Button) r8
            r0.f13708m0 = r8
            int r8 = fd.d.ot_tv_alphabet_s_z_sdk
            android.view.View r9 = r1.findViewById(r8)
            android.widget.Button r9 = (android.widget.Button) r9
            r0.f13709n0 = r9
            android.widget.ImageView r9 = r0.T
            r9.setOnKeyListener(r0)
            android.widget.Button r9 = r0.f13705j0
            r9.setOnKeyListener(r0)
            android.widget.Button r9 = r0.f13704i0
            r9.setOnKeyListener(r0)
            android.widget.Button r9 = r0.f13703h0
            r9.setOnKeyListener(r0)
            android.widget.ImageView r9 = r0.f13710o0
            r9.setOnKeyListener(r0)
            android.widget.Button r9 = r0.f13706k0
            r9.setOnKeyListener(r0)
            android.widget.Button r9 = r0.f13707l0
            r9.setOnKeyListener(r0)
            android.widget.Button r9 = r0.f13708m0
            r9.setOnKeyListener(r0)
            android.widget.Button r9 = r0.f13709n0
            r9.setOnKeyListener(r0)
            android.widget.ImageView r9 = r0.T
            r9.setOnFocusChangeListener(r0)
            android.widget.Button r9 = r0.f13705j0
            r9.setOnFocusChangeListener(r0)
            android.widget.Button r9 = r0.f13704i0
            r9.setOnFocusChangeListener(r0)
            android.widget.Button r9 = r0.f13703h0
            r9.setOnFocusChangeListener(r0)
            android.widget.ImageView r9 = r0.f13710o0
            r9.setOnFocusChangeListener(r0)
            android.widget.Button r9 = r0.f13706k0
            r9.setOnFocusChangeListener(r0)
            android.widget.Button r9 = r0.f13707l0
            r9.setOnFocusChangeListener(r0)
            android.widget.Button r9 = r0.f13708m0
            r9.setOnFocusChangeListener(r0)
            android.widget.Button r9 = r0.f13709n0
            r9.setOnFocusChangeListener(r0)
            p.c r9 = r0.O
            java.lang.String r9 = r9.k()
            p.c r10 = r0.O
            java.lang.String r10 = r10.r()
            p.c r11 = r0.O
            r.x r11 = r11.f13298k
            r.f r11 = r11.f14151y
            java.lang.String r12 = r11.f14038b
            java.lang.String r13 = r11.c()
            android.widget.Button r14 = r0.f13703h0
            int r15 = r11.d()
            r14.setVisibility(r15)
            java.lang.String r15 = r11.a()
            r14.setText(r15)
            n.d.i(r6, r11, r14)
            p.c r14 = r0.O
            r.x r14 = r14.f13298k
            r.f r14 = r14.f14149w
            android.widget.Button r15 = r0.f13704i0
            n.d.f(r14, r15)
            p.c r14 = r0.O
            r.x r14 = r14.f13298k
            r.f r14 = r14.f14150x
            android.widget.Button r15 = r0.f13705j0
            n.d.f(r14, r15)
            android.widget.RelativeLayout r14 = r0.Q
            int r15 = android.graphics.Color.parseColor(r9)
            r14.setBackgroundColor(r15)
            android.widget.LinearLayout r14 = r0.R
            int r9 = android.graphics.Color.parseColor(r9)
            r14.setBackgroundColor(r9)
            android.view.View r9 = r0.X
            int r14 = android.graphics.Color.parseColor(r10)
            r9.setBackgroundColor(r14)
            android.view.View r9 = r0.f13700a0
            int r14 = android.graphics.Color.parseColor(r10)
            r9.setBackgroundColor(r14)
            android.widget.TextView r9 = r0.f13701f0
            int r10 = android.graphics.Color.parseColor(r10)
            r9.setTextColor(r10)
            p.c r9 = r0.O
            r.x r9 = r9.f13298k
            r.f r9 = r9.f14151y
            java.lang.String r9 = r9.f14040d
            boolean r9 = b.c.o(r9)
            if (r9 != 0) goto L_0x01ec
            android.widget.Button r15 = r0.f13706k0
            p.c r9 = r0.O
            r14 = 0
            r18 = 0
            r19 = 0
            java.lang.String r17 = "300"
            r16 = r9
            n.d.g(r14, r15, r16, r17, r18, r19)
            android.widget.Button r9 = r0.f13707l0
            p.c r10 = r0.O
            r20 = 0
            r24 = 0
            r25 = 0
            java.lang.String r23 = "300"
            r21 = r9
            r22 = r10
            n.d.g(r20, r21, r22, r23, r24, r25)
            android.widget.Button r13 = r0.f13708m0
            p.c r14 = r0.O
            r12 = 0
            r16 = 0
            r17 = 0
            java.lang.String r15 = "300"
            n.d.g(r12, r13, r14, r15, r16, r17)
            android.widget.Button r9 = r0.f13709n0
            p.c r10 = r0.O
            r22 = 0
            r23 = 0
            java.lang.String r21 = "300"
            r19 = r9
            r20 = r10
            n.d.g(r18, r19, r20, r21, r22, r23)
            goto L_0x0200
        L_0x01ec:
            android.widget.Button r9 = r0.f13706k0
            D0(r12, r13, r9)
            android.widget.Button r9 = r0.f13707l0
            D0(r12, r13, r9)
            android.widget.Button r9 = r0.f13708m0
            D0(r12, r13, r9)
            android.widget.Button r9 = r0.f13709n0
            D0(r12, r13, r9)
        L_0x0200:
            android.widget.ImageView r9 = r0.T
            n.d.j(r6, r11, r9)
            android.widget.ImageView r9 = r0.f13710o0
            r0.H0(r6, r9)
            p.c r9 = r0.O
            r.x r9 = r9.f13298k
            r.p r9 = r9.A
            boolean r9 = r9.b()
            if (r9 == 0) goto L_0x0326
            android.content.Context r9 = r0.I
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "com.onetrust.otpublishers.headless.preference"
            r11.append(r12)
            java.lang.String r13 = "OTT_DEFAULT_USER"
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r9.getSharedPreferences(r11, r6)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r12)
            r14.append(r13)
            java.lang.String r14 = r14.toString()
            android.content.SharedPreferences r14 = r9.getSharedPreferences(r14, r6)
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            java.lang.String r3 = r15.toString()
            java.lang.String r10 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r3 = r14.getString(r10, r3)
            boolean r3 = e.x.v(r3, r6)
            java.lang.String r14 = ""
            java.lang.String r6 = "OT_ACTIVE_PROFILE_ID"
            r16 = 0
            if (r3 == 0) goto L_0x0268
            java.lang.String r3 = r11.getString(r6, r14)
            r17 = r1
            h.f r1 = new h.f
            r1.<init>(r9, r11, r3)
            r3 = r1
            r1 = 1
            goto L_0x026d
        L_0x0268:
            r17 = r1
            r3 = r16
            r1 = 0
        L_0x026d:
            if (r1 == 0) goto L_0x0270
            r11 = r3
        L_0x0270:
            java.lang.String r1 = "OTT_LOAD_OFFLINE_DATA"
            r3 = 0
            boolean r1 = r11.getBoolean(r1, r3)
            if (r1 == 0) goto L_0x0284
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r1 = r0.f13716u0
            if (r1 == 0) goto L_0x0334
            android.graphics.drawable.Drawable r1 = r1.getPcLogo()
            if (r1 == 0) goto L_0x0334
            goto L_0x02ec
        L_0x0284:
            android.content.Context r1 = r0.I
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r12)
            r3.append(r13)
            java.lang.String r3 = r3.toString()
            r9 = 0
            android.content.SharedPreferences r3 = r1.getSharedPreferences(r3, r9)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r12)
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r1.getSharedPreferences(r11, r9)
            java.lang.String r12 = r15.toString()
            java.lang.String r10 = r11.getString(r10, r12)
            boolean r10 = e.x.v(r10, r9)
            if (r10 == 0) goto L_0x02c8
            java.lang.String r6 = r3.getString(r6, r14)
            h.f r10 = new h.f
            r10.<init>(r1, r3, r6)
            r16 = r10
            r1 = 1
            goto L_0x02c9
        L_0x02c8:
            r1 = 0
        L_0x02c9:
            if (r1 == 0) goto L_0x02cd
            r3 = r16
        L_0x02cd:
            java.lang.String r1 = "OTT_OFFLINE_DATA_SET_FLAG"
            boolean r1 = r3.getBoolean(r1, r9)
            if (r1 == 0) goto L_0x02f8
            g.i r1 = new g.i
            r1.<init>()
            android.content.Context r3 = r0.I
            boolean r1 = r1.a(r3)
            if (r1 != 0) goto L_0x02f8
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r1 = r0.f13716u0
            if (r1 == 0) goto L_0x0334
            android.graphics.drawable.Drawable r1 = r1.getPcLogo()
            if (r1 == 0) goto L_0x0334
        L_0x02ec:
            android.widget.ImageView r1 = r0.S
            com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r3 = r0.f13716u0
            android.graphics.drawable.Drawable r3 = r3.getPcLogo()
            r1.setImageDrawable(r3)
            goto L_0x0334
        L_0x02f8:
            com.bumptech.glide.j r1 = com.bumptech.glide.b.v(r26)
            p.c r3 = r0.O
            r.x r3 = r3.f13298k
            r.p r3 = r3.A
            java.lang.String r3 = r3.a()
            com.bumptech.glide.i r1 = r1.o(r3)
            com.bumptech.glide.request.a r1 = r1.j()
            com.bumptech.glide.i r1 = (com.bumptech.glide.i) r1
            r3 = 10000(0x2710, float:1.4013E-41)
            com.bumptech.glide.request.a r1 = r1.c0(r3)
            com.bumptech.glide.i r1 = (com.bumptech.glide.i) r1
            int r3 = fd.c.ic_ot
            com.bumptech.glide.request.a r1 = r1.i(r3)
            com.bumptech.glide.i r1 = (com.bumptech.glide.i) r1
            android.widget.ImageView r3 = r0.S
            r1.t0(r3)
            goto L_0x0334
        L_0x0326:
            r17 = r1
            android.widget.ImageView r1 = r0.S
            r3 = 8
            r1.setVisibility(r3)
            android.view.View r1 = r0.f13700a0
            r1.setVisibility(r3)
        L_0x0334:
            android.widget.TextView r1 = r0.f13701f0
            p.d r3 = r0.P
            java.lang.String r3 = r3.f13311e
            r1.setText(r3)
            android.widget.Button r1 = r0.f13706k0
            r1.setNextFocusUpId(r4)
            android.widget.Button r1 = r0.f13707l0
            r1.setNextFocusUpId(r5)
            android.widget.Button r1 = r0.f13708m0
            r1.setNextFocusUpId(r7)
            android.widget.Button r1 = r0.f13709n0
            r1.setNextFocusUpId(r8)
            android.widget.ImageView r1 = r0.T
            r1.setNextFocusUpId(r2)
            o.q r1 = new o.q
            android.content.Context r2 = r26.getContext()
            java.util.List<java.lang.String> r3 = r0.Y
            r1.<init>(r2, r0, r3)
            r0.Z = r1
            java.util.List r1 = r1.G()
            androidx.recyclerview.widget.RecyclerView r2 = r0.L
            o.q r3 = r0.Z
            r2.setAdapter(r3)
            p.d r2 = r0.P
            r.f r2 = r2.f13313g
            int r2 = r2.d()
            r3 = 8
            if (r3 != r2) goto L_0x037e
            android.widget.ImageView r2 = r0.f13710o0
            r3 = 4
            goto L_0x0381
        L_0x037e:
            android.widget.ImageView r2 = r0.f13710o0
            r3 = 0
        L_0x0381:
            r2.setVisibility(r3)
            r0.E0(r1)
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: q.t.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @RequiresApi
    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.tv_btn_sdk_confirm) {
            n.d.l(z10, this.f13703h0, this.O.f13298k.f14151y);
        }
        if (view.getId() == fd.d.tv_btn_sdk_reject) {
            n.d.l(z10, this.f13705j0, this.O.f13298k.f14150x);
        }
        if (view.getId() == fd.d.tv_btn_sdk_accept) {
            n.d.l(z10, this.f13704i0, this.O.f13298k.f14149w);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_a_f_sdk) {
            G0(z10, this.f13706k0, this.O.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_g_l_sdk) {
            G0(z10, this.f13707l0, this.O.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_m_r_sdk) {
            G0(z10, this.f13708m0, this.O.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_s_z_sdk) {
            G0(z10, this.f13709n0, this.O.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_sdk_tv_filter) {
            H0(z10, this.f13710o0);
        }
        if (view.getId() == fd.d.ot_sdk_back_tv) {
            n.d.j(z10, this.O.f13298k.f14151y, this.T);
        }
    }

    @RequiresApi
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        boolean z10;
        if (view.getId() == fd.d.ot_sdk_back_tv && n.d.a(i10, keyEvent) == 21) {
            a();
            ((j) this.K).a(23);
        }
        int id2 = view.getId();
        int i11 = fd.d.tv_btn_sdk_confirm;
        if (id2 == i11 && n.d.a(i10, keyEvent) == 21) {
            a();
            ((j) this.K).a(43);
        }
        int id3 = view.getId();
        int i12 = fd.d.tv_btn_sdk_accept;
        if ((id3 == i12 || view.getId() == fd.d.tv_btn_sdk_reject || view.getId() == i11) && n.d.a(i10, keyEvent) == 25) {
            if (this.f13715t0) {
                this.f13702g0.a();
            } else {
                this.Z.notifyDataSetChanged();
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return true;
        }
        if (view.getId() == i12 && n.d.a(i10, keyEvent) == 21) {
            ((j) this.K).a(41);
        }
        if (view.getId() == fd.d.tv_btn_sdk_reject && n.d.a(i10, keyEvent) == 21) {
            ((j) this.K).a(42);
        }
        if (view.getId() == fd.d.ot_sdk_tv_filter && n.d.a(i10, keyEvent) == 21) {
            List<String> list = this.Y;
            r rVar = new r();
            Bundle bundle = new Bundle();
            bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FILTER_FRAGMENT_TAG);
            rVar.setArguments(bundle);
            rVar.R = list;
            rVar.L = this;
            getChildFragmentManager().q().q(fd.d.ot_sdk_detail_container, rVar).h((String) null).i();
        }
        if (view.getId() == fd.d.ot_tv_alphabet_a_f_sdk && n.d.a(i10, keyEvent) == 21) {
            C0("A_F", this.f13706k0);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_g_l_sdk && n.d.a(i10, keyEvent) == 21) {
            C0("G_L", this.f13707l0);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_m_r_sdk && n.d.a(i10, keyEvent) == 21) {
            C0("M_R", this.f13708m0);
        }
        if (view.getId() == fd.d.ot_tv_alphabet_s_z_sdk && n.d.a(i10, keyEvent) == 21) {
            C0("S_Z", this.f13709n0);
        }
        return false;
    }

    @RequiresApi
    public final void z0(@NonNull Button button, boolean z10, String str, String str2) {
        if (!b.c.o(this.O.f13298k.f14151y.f14040d)) {
            n.d.g(false, button, this.O, "300", 0, z10);
            return;
        }
        D0(str, str2, button);
    }
}
