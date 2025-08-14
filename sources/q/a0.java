package q;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import fd.e;
import fd.g;
import java.util.HashMap;
import java.util.Map;
import n.k;
import o.d0;
import o.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import p.d;
import r.f;

public class a0 extends Fragment implements u.a, View.OnKeyListener, View.OnFocusChangeListener {
    public TextView I;
    public Context K;
    public a L;
    public RecyclerView O;
    public c P;
    public d Q;
    public Map<String, String> R = new HashMap();
    public Button S;
    public Button T;
    public u X;

    public interface a {
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.K = getActivity();
        this.P = c.o();
        this.Q = d.d();
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = this.K;
        int i10 = e.ot_tv_purpose_filter;
        if (new b.c().B(context)) {
            layoutInflater = layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, g.f25324b));
        }
        View inflate = layoutInflater.inflate(i10, viewGroup, false);
        this.I = (TextView) inflate.findViewById(fd.d.ot_tv_filter_title);
        this.O = (RecyclerView) inflate.findViewById(fd.d.ot_tv_filter_list);
        this.T = (Button) inflate.findViewById(fd.d.ot_tv_filter_clear);
        this.S = (Button) inflate.findViewById(fd.d.ot_tv_filter_apply);
        this.I.requestFocus();
        this.S.setOnKeyListener(this);
        this.T.setOnKeyListener(this);
        this.S.setOnFocusChangeListener(this);
        this.T.setOnFocusChangeListener(this);
        String r10 = this.P.r();
        n.d.l(false, this.S, this.P.f13298k.f14151y);
        n.d.l(false, this.T, this.P.f13298k.f14151y);
        this.I.setTextColor(Color.parseColor(r10));
        try {
            this.T.setText(this.Q.f13310d);
            this.S.setText(this.Q.f13309c);
            JSONObject m10 = this.P.m(this.K);
            if (this.R == null) {
                this.R = new HashMap();
            }
            if (m10 != null) {
                k kVar = new k();
                JSONArray optJSONArray = m10.optJSONArray("Groups");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                this.X = new u(kVar.j(optJSONArray), this.P.r(), this.R, this);
                this.O.setLayoutManager(new LinearLayoutManager(this.K));
                this.O.setAdapter(this.X);
            }
        } catch (Exception e10) {
            OTLogger.a(6, "TVVendorListFilter", "error while populating VL fields" + e10.getMessage());
        }
        return inflate;
    }

    public void onFocusChange(View view, boolean z10) {
        if (view.getId() == fd.d.ot_tv_filter_clear) {
            n.d.l(z10, this.T, this.P.f13298k.f14151y);
        }
        if (view.getId() == fd.d.ot_tv_filter_apply) {
            n.d.l(z10, this.S, this.P.f13298k.f14151y);
        }
    }

    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (view.getId() == fd.d.ot_tv_filter_clear && n.d.a(i10, keyEvent) == 21) {
            u uVar = this.X;
            HashMap hashMap = new HashMap();
            uVar.getClass();
            uVar.f13099i = new HashMap(hashMap);
            this.X.notifyDataSetChanged();
            this.R = new HashMap();
        }
        if (view.getId() == fd.d.ot_tv_filter_apply && n.d.a(i10, keyEvent) == 21) {
            a aVar = this.L;
            Map<String, String> map = this.R;
            e0 e0Var = (e0) aVar;
            e0Var.getClass();
            e0Var.f13608f0 = !map.isEmpty();
            e0Var.f13607a0 = map;
            f fVar = e0Var.R.f13313g;
            if (!map.isEmpty()) {
                e0Var.f13625w0.getDrawable().setTint(Color.parseColor(fVar.c()));
            } else {
                e0Var.f13625w0.getDrawable().setTint(Color.parseColor(fVar.f14038b));
            }
            e0Var.f13610h0.f13009j = !map.isEmpty();
            d0 d0Var = e0Var.f13610h0;
            d0Var.f13010k = map;
            d0Var.L();
            d0 d0Var2 = e0Var.f13610h0;
            d0Var2.f13011l = 0;
            d0Var2.notifyDataSetChanged();
            try {
                e0Var.d();
            } catch (JSONException e10) {
                OTLogger.a(6, "TVVendorList", "error while setting first vendor detail,err " + e10.toString());
            }
        }
        if (i10 == 4 && keyEvent.getAction() == 1) {
            ((e0) this.L).a(23);
        }
        return false;
    }
}
