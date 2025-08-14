package q;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import d.b;
import fd.e;
import g.i;
import java.util.List;
import java.util.Map;
import o.g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import q.d;
import q.f;
import q.m;

public class p extends Fragment implements g.a, View.OnKeyListener, View.OnFocusChangeListener, f.a, m.a, d.a {
    public Context I;
    public OTPublishersHeadlessSDK K;
    public a L;
    public d.a O;
    public Button P;
    public Button Q;
    public Button R;
    public RecyclerView S;
    public c T;
    public RelativeLayout X;
    public LinearLayout Y;
    public ImageView Z;

    /* renamed from: a0  reason: collision with root package name */
    public f f13682a0;

    /* renamed from: f0  reason: collision with root package name */
    public m f13683f0;

    /* renamed from: g0  reason: collision with root package name */
    public d f13684g0;

    /* renamed from: h0  reason: collision with root package name */
    public View f13685h0;

    /* renamed from: i0  reason: collision with root package name */
    public g f13686i0;

    /* renamed from: j0  reason: collision with root package name */
    public boolean f13687j0;

    /* renamed from: k0  reason: collision with root package name */
    public OTConfiguration f13688k0;

    public interface a {
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(v vVar, m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.R.clearFocus();
            this.Q.clearFocus();
            this.P.clearFocus();
            this.f13683f0.c();
        }
    }

    /* access modifiers changed from: private */
    public void F0(v vVar, m.a aVar) {
        if (aVar.compareTo(m.a.ON_RESUME) == 0) {
            this.R.clearFocus();
            this.Q.clearFocus();
            this.P.clearFocus();
            TextView textView = this.f13684g0.K;
            if (textView != null) {
                textView.requestFocus();
            }
        }
    }

    public final JSONArray A0(@Nullable JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArray != null) {
            try {
                String str = this.T.f13298k.f14137k.f14003e;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("GroupName", str);
                String str2 = this.T.f13298k.f14138l.f14003e;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("GroupDescription", str2);
                jSONObject.put("isAlertNotice", true);
                jSONArray2.put(jSONObject);
                if (this.T.f13292e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("GroupName", p.d.d().g());
                    jSONObject2.put("GroupDescription", "");
                    jSONObject2.put("IS_PARTNERS_LINK", true);
                    jSONArray2.put(jSONObject2);
                }
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    jSONArray2.put(jSONArray.getJSONObject(i10));
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "Exception while setting alert notice text, err : " + e10.toString());
                return jSONArray;
            }
        }
        return jSONArray2;
    }

    public void B0(int i10, boolean z10, boolean z11) {
        getChildFragmentManager().l1();
        f fVar = this.f13682a0;
        if (fVar != null) {
            fVar.H0.requestFocus();
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        this.f13682a0.D0(z10);
                    } else {
                        return;
                    }
                }
                this.f13682a0.I0(z11);
                return;
            }
            this.f13682a0.D0(z10);
        }
    }

    public void D0(List<String> list) {
        j jVar = (j) this.L;
        jVar.T = 6;
        jVar.b(1);
        jVar.S.v(new b(25), jVar.Q);
        d.a aVar = jVar.Q;
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = jVar.P;
        OTConfiguration oTConfiguration = jVar.Y;
        t tVar = new t();
        Bundle bundle = new Bundle();
        bundle.putString("TV_PC_CONTENT", OTFragmentTags.OT_SDK_LIST_FRAGMENT_TAG);
        tVar.setArguments(bundle);
        tVar.K = jVar;
        tVar.Y = list;
        tVar.f13713r0 = oTPublishersHeadlessSDK;
        tVar.f13714s0 = aVar;
        tVar.f13716u0 = oTConfiguration;
        jVar.getChildFragmentManager().q().q(fd.d.tv_main_lyt, tVar).h(OTFragmentTags.OT_VENDOR_LIST_FRAGMENT_TAG).i();
    }

    public final void E0(@Nullable JSONObject jSONObject, boolean z10) {
        if (jSONObject != null) {
            d.a aVar = this.O;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.K;
            f fVar = new f();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", "GroupDetails");
            fVar.setArguments(bundle);
            boolean z11 = false;
            if (fVar.f13637m0 != null) {
                z11 = true;
            }
            fVar.f13637m0 = jSONObject;
            if (z11) {
                fVar.b();
            }
            fVar.f13639o0 = aVar;
            fVar.f13640p0 = this;
            fVar.f13641q0 = z10;
            fVar.Y = oTPublishersHeadlessSDK;
            this.f13682a0 = fVar;
            getChildFragmentManager().q().q(fd.d.ot_pc_detail_container, this.f13682a0).h((String) null).i();
        }
    }

    public void a() {
        Button button;
        if (this.Q.getVisibility() == 0) {
            button = this.Q;
        } else if (this.R.getVisibility() == 0) {
            button = this.R;
        } else if (this.P.getVisibility() == 0) {
            button = this.P;
        } else {
            return;
        }
        button.requestFocus();
    }

    public void a(int i10) {
        if (i10 == 24) {
            this.f13686i0.notifyDataSetChanged();
        }
        if (i10 == 26) {
            this.Q.requestFocus();
        }
        if (18 == i10) {
            ((j) this.L).a(18);
        }
        if (17 == i10) {
            ((j) this.L).a(17);
        }
    }

    public void a(Map<String, String> map) {
        j jVar = (j) this.L;
        jVar.T = 4;
        jVar.b(1);
        jVar.F0(map, true, false);
    }

    public final void b() {
        TextView textView;
        if (!this.f13687j0) {
            this.f13686i0.notifyDataSetChanged();
            return;
        }
        m mVar = this.f13683f0;
        if (mVar != null) {
            mVar.c();
        }
        d dVar = this.f13684g0;
        if (!(dVar == null || (textView = dVar.K) == null)) {
            textView.requestFocus();
        }
        this.f13682a0.c();
    }

    public final void c() {
        if (this.T.f13298k.A.b()) {
            if (new h.d(this.I, "OTT_DEFAULT_USER").a().getBoolean("OTT_LOAD_OFFLINE_DATA", false)) {
                OTConfiguration oTConfiguration = this.f13688k0;
                if (oTConfiguration == null || oTConfiguration.getPcLogo() == null) {
                    return;
                }
            } else if (!new h.d(this.I, "OTT_DEFAULT_USER").a().getBoolean("OTT_OFFLINE_DATA_SET_FLAG", false) || new i().a(this.I)) {
                ((com.bumptech.glide.i) ((com.bumptech.glide.i) ((com.bumptech.glide.i) com.bumptech.glide.b.v(this).o(this.T.f13298k.A.a()).j()).c0(10000)).i(fd.c.ic_ot)).t0(this.Z);
                return;
            } else {
                OTConfiguration oTConfiguration2 = this.f13688k0;
                if (oTConfiguration2 == null || oTConfiguration2.getPcLogo() == null) {
                    return;
                }
            }
            this.Z.setImageDrawable(this.f13688k0.getPcLogo());
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.I = getActivity();
        this.T = c.o();
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        StringBuilder sb2;
        String str;
        int i10;
        Context context = this.I;
        int i11 = e.ot_pc_tvfragment;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, fd.g.f25324b));
        }
        View inflate = layoutInflater.inflate(i11, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(fd.d.tv_grp_list);
        this.S = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.S.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.P = (Button) inflate.findViewById(fd.d.tv_btn_confirm);
        this.Q = (Button) inflate.findViewById(fd.d.tv_btn_accept_pc);
        this.R = (Button) inflate.findViewById(fd.d.tv_btn_reject_pc);
        this.X = (RelativeLayout) inflate.findViewById(fd.d.tv_pc_lyt);
        this.Y = (LinearLayout) inflate.findViewById(fd.d.tv_btn_layout);
        this.Z = (ImageView) inflate.findViewById(fd.d.ot_tv_pc_logo);
        this.f13685h0 = inflate.findViewById(fd.d.ot_pc_list_div_tv);
        this.P.setOnKeyListener(this);
        this.Q.setOnKeyListener(this);
        this.R.setOnKeyListener(this);
        this.P.setOnFocusChangeListener(this);
        this.Q.setOnFocusChangeListener(this);
        this.R.setOnFocusChangeListener(this);
        try {
            JSONObject m10 = this.T.m(this.I);
            this.X.setBackgroundColor(Color.parseColor(this.T.k()));
            this.Y.setBackgroundColor(Color.parseColor(this.T.k()));
            this.f13685h0.setBackgroundColor(Color.parseColor(this.T.r()));
            this.S.setBackgroundColor(Color.parseColor(this.T.f13298k.B.f14072a));
            n.d.f(this.T.f13298k.f14151y, this.P);
            n.d.f(this.T.f13298k.f14149w, this.Q);
            n.d.f(this.T.f13298k.f14150x, this.R);
            c();
            if (m10 != null) {
                JSONArray A0 = A0(m10.getJSONArray("Groups"));
                if (getArguments() == null || !getArguments().containsKey("OT_FOCUSED_PC_LIST_ITEM")) {
                    i10 = 0;
                } else {
                    i10 = getArguments().getInt("OT_FOCUSED_PC_LIST_ITEM");
                }
                g gVar = new g(this.I, A0, this);
                this.f13686i0 = gVar;
                gVar.f13028i = i10;
                this.S.setAdapter(gVar);
                E0(A0.getJSONObject(0), false);
            }
        } catch (JSONException e10) {
            e = e10;
            sb2 = new StringBuilder();
            str = "JSON error while populating PC fields";
            sb2.append(str);
            sb2.append(e.getMessage());
            OTLogger.a(6, "TVPreferenceCenter", sb2.toString());
            return inflate;
        } catch (IndexOutOfBoundsException e11) {
            e = e11;
            sb2 = new StringBuilder();
            str = "error while populating PC list";
            sb2.append(str);
            sb2.append(e.getMessage());
            OTLogger.a(6, "TVPreferenceCenter", sb2.toString());
            return inflate;
        }
        return inflate;
    }

    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.tv_btn_confirm) {
            n.d.l(z10, this.P, this.T.f13298k.f14151y);
        }
        if (view.getId() == fd.d.tv_btn_reject_pc) {
            n.d.l(z10, this.R, this.T.f13298k.f14150x);
        }
        if (view.getId() == fd.d.tv_btn_accept_pc) {
            n.d.l(z10, this.Q, this.T.f13298k.f14149w);
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        int id2 = view.getId();
        int i11 = fd.d.tv_btn_confirm;
        if (id2 == i11 && n.d.a(i10, keyEvent) == 21) {
            ((j) this.L).a(14);
        }
        if (view.getId() == i11 && n.d.a(i10, keyEvent) == 25) {
            b();
            return true;
        }
        int id3 = view.getId();
        int i12 = fd.d.tv_btn_accept_pc;
        if (id3 == i12 && n.d.a(i10, keyEvent) == 25) {
            b();
            return true;
        }
        int id4 = view.getId();
        int i13 = fd.d.tv_btn_reject_pc;
        if (id4 == i13 && n.d.a(i10, keyEvent) == 25) {
            b();
            return true;
        }
        if (view.getId() == i12 && n.d.a(i10, keyEvent) == 21) {
            ((j) this.L).a(21);
        }
        if (view.getId() == i13 && n.d.a(i10, keyEvent) == 21) {
            ((j) this.L).a(22);
        }
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        ((j) this.L).a(23);
        return false;
    }

    @RequiresApi
    public void t(JSONObject jSONObject, boolean z10, boolean z11) {
        boolean z12 = true;
        if (!z11) {
            d.a aVar = this.O;
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.K;
            m mVar = new m();
            Bundle bundle = new Bundle();
            bundle.putString("GroupDetails", OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
            mVar.setArguments(bundle);
            if (mVar.Z == null) {
                z12 = false;
            }
            mVar.Z = jSONObject;
            if (z12) {
                mVar.b();
            }
            mVar.f13659f0 = aVar;
            mVar.f13660g0 = this;
            mVar.f13661h0 = z10;
            mVar.Y = oTPublishersHeadlessSDK;
            this.f13683f0 = mVar;
            getChildFragmentManager().q().q(fd.d.ot_pc_detail_container, this.f13683f0).h((String) null).i();
            this.f13683f0.getLifecycle().a(new n(this));
            return;
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK2 = this.K;
        d dVar = new d();
        Bundle bundle2 = new Bundle();
        bundle2.putString("TVIllustration", OTFragmentTags.OT_PREFERENCE_CENTER_DETAILS_FRAGMENT_TAG);
        dVar.setArguments(bundle2);
        if (dVar.Q == null) {
            z12 = false;
        }
        dVar.Q = jSONObject;
        if (z12) {
            dVar.b();
        }
        dVar.S = this;
        dVar.P = oTPublishersHeadlessSDK2;
        this.f13684g0 = dVar;
        getChildFragmentManager().q().q(fd.d.ot_pc_detail_container, this.f13684g0).h((String) null).i();
        this.f13684g0.getLifecycle().a(new o(this));
    }
}
