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
import java.util.ArrayList;
import java.util.List;
import o.n;
import o.q;
import org.json.JSONObject;
import p.c;
import p.d;
import r.f;

public class r extends Fragment implements n.a, View.OnKeyListener, View.OnFocusChangeListener {
    public TextView I;
    public Context K;
    public a L;
    public RecyclerView O;
    public c P;
    public d Q;
    public List<String> R = new ArrayList();
    public Button S;
    public Button T;
    public n X;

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
        this.I.setText("Filter SDK List");
        this.I.setTextColor(Color.parseColor(r10));
        try {
            this.T.setText(this.Q.f13310d);
            this.S.setText(this.Q.f13309c);
            if (this.R == null) {
                this.R = new ArrayList();
            }
            this.X = new n(this.Q.a(), this.P.r(), this.R, this);
            this.O.setLayoutManager(new LinearLayoutManager(this.K));
            this.O.setAdapter(this.X);
        } catch (Exception e10) {
            OTLogger.a(6, "TVVendorListFilter", "error while populating SDK List fields" + e10.getMessage());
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
            this.X.f13063i = new ArrayList();
            this.X.notifyDataSetChanged();
            this.R = new ArrayList();
        }
        if (view.getId() == fd.d.ot_tv_filter_apply && n.d.a(i10, keyEvent) == 21) {
            a aVar = this.L;
            List<String> list = this.R;
            t tVar = (t) aVar;
            tVar.Y = list;
            f fVar = tVar.P.f13313g;
            if (!list.isEmpty()) {
                tVar.f13710o0.getDrawable().setTint(Color.parseColor(fVar.c()));
            } else {
                tVar.f13710o0.getDrawable().setTint(Color.parseColor(fVar.f14038b));
            }
            q qVar = tVar.Z;
            qVar.f13080i = list;
            List<JSONObject> G = qVar.G();
            q qVar2 = tVar.Z;
            qVar2.f13081j = 0;
            qVar2.notifyDataSetChanged();
            tVar.E0(G);
        }
        if (i10 == 4 && keyEvent.getAction() == 1) {
            ((t) this.L).a(23);
        }
        return false;
    }
}
