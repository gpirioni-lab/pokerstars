package q;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import fd.e;
import fd.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import n.k;
import o.j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import r.x;

public class d extends Fragment implements j.a, View.OnKeyListener, View.OnFocusChangeListener {
    public TextView I;
    public TextView K;
    public RecyclerView L;
    public Context O;
    public OTPublishersHeadlessSDK P;
    public JSONObject Q;
    public LinearLayout R;
    public a S;
    public c T;
    public ImageView X;

    public interface a {
    }

    public void a() {
    }

    @RequiresApi
    public final void b() {
        k kVar = new k();
        c o10 = c.o();
        this.T = o10;
        kVar.l(this.O, this.I, o10.f13305r);
        Context context = this.O;
        TextView textView = this.K;
        JSONObject jSONObject = this.Q;
        String str = "GroupNameOTT";
        if (b.c.o(jSONObject.optString(str))) {
            str = "GroupName";
        }
        kVar.l(context, textView, jSONObject.optString(str));
        this.X.setVisibility(0);
        c cVar = this.T;
        String r10 = cVar.r();
        x xVar = cVar.f13298k;
        r.c cVar2 = xVar.f14137k;
        r.c cVar3 = xVar.f14145s;
        if (!b.c.o(cVar2.f13999a.f14060b)) {
            this.I.setTextSize(Float.parseFloat(cVar2.f13999a.f14060b));
        }
        if (!b.c.o(cVar3.f13999a.f14060b)) {
            this.K.setTextSize(Float.parseFloat(cVar3.f13999a.f14060b));
        }
        if (!b.c.o(cVar2.f14001c)) {
            this.I.setTextColor(Color.parseColor(cVar2.f14001c));
        } else {
            this.I.setTextColor(Color.parseColor(r10));
        }
        if (!b.c.o(cVar3.f14001c)) {
            this.K.setTextColor(Color.parseColor(cVar3.f14001c));
        } else {
            this.K.setTextColor(Color.parseColor(r10));
        }
        this.R.setBackgroundColor(Color.parseColor(cVar.k()));
        n.d.j(false, cVar.f13298k.f14151y, this.X);
        this.X.setNextFocusDownId(fd.d.tv_category_desc);
        JSONArray jSONArray = null;
        if (this.Q.has("IabIllustrations")) {
            try {
                jSONArray = this.Q.getJSONArray("IabIllustrations");
            } catch (JSONException e10) {
                OTLogger.a(6, "TVIllustration", "Error on parsing iab illustrations. Error = " + e10.getMessage());
            }
        }
        if (jSONArray != null && !b.a.c(jSONArray)) {
            String r11 = this.T.r();
            this.K.setTextColor(Color.parseColor(r11));
            this.L.setAdapter(new o.d(this.O, jSONArray, r11));
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.O = getContext();
    }

    @RequiresApi
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.O;
        int i10 = e.ot_pc_illustration_detail_tv;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        this.I = (TextView) inflate.findViewById(fd.d.tv_category_title);
        this.K = (TextView) inflate.findViewById(fd.d.subgroup_list_title);
        this.L = (RecyclerView) inflate.findViewById(fd.d.tv_subgroup_list);
        this.R = (LinearLayout) inflate.findViewById(fd.d.tv_grp_detail_lyt);
        this.X = (ImageView) inflate.findViewById(fd.d.tv_sub_grp_back);
        this.L.setHasFixedSize(true);
        this.L.setLayoutManager(new LinearLayoutManager(getActivity()));
        this.X.setOnKeyListener(this);
        this.X.setOnFocusChangeListener(this);
        b();
        return inflate;
    }

    @RequiresApi
    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.tv_sub_grp_back) {
            n.d.j(z10, this.T.f13298k.f14151y, this.X);
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        if (view.getId() == fd.d.card_list_of_partners && n.d.a(i10, keyEvent) == 21) {
            HashMap hashMap = new HashMap();
            hashMap.put(this.Q.optString("CustomGroupId"), this.Q.optString("Type"));
            ((p) this.S).a((Map<String, String>) hashMap);
        }
        if (view.getId() == fd.d.card_list_of_policy_link && n.d.a(i10, keyEvent) == 21) {
            n.d dVar = new n.d();
            s activity = getActivity();
            c cVar = this.T;
            dVar.d(activity, cVar.f13303p, cVar.f13304q, cVar.f13298k.f14151y);
        }
        if (view.getId() == fd.d.tv_sub_grp_back && n.d.a(i10, keyEvent) == 21) {
            if (this.P.getPurposeConsentLocal(this.Q.optString("CustomGroupId")) == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.P.getPurposeLegitInterestLocal(this.Q.optString("CustomGroupId")) == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            ((p) this.S).B0(0, z10, z11);
        }
        if (view.getId() == fd.d.ot_iab_legal_desc_tv && keyEvent.getKeyCode() == 20) {
            ((p) this.S).a();
            return true;
        }
        if (view.getId() == fd.d.card_list_of_sdks_sg && n.d.a(i10, keyEvent) == 21) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.Q.optString("CustomGroupId"));
            ((p) this.S).D0(arrayList);
        }
        return false;
    }

    public void t(JSONObject jSONObject, boolean z10, boolean z11) {
        ((p) this.S).t(jSONObject, z10, z11);
    }
}
