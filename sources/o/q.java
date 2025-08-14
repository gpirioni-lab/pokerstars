package o;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import fd.d;
import fd.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.t;

public class q extends RecyclerView.h<c> {

    /* renamed from: n  reason: collision with root package name */
    public static final Pattern f13073n = Pattern.compile("([a-f]).*");

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f13074o = Pattern.compile("([g-l]).*");

    /* renamed from: p  reason: collision with root package name */
    public static final Pattern f13075p = Pattern.compile("([m-r]).*");

    /* renamed from: q  reason: collision with root package name */
    public static final Pattern f13076q = Pattern.compile("([s-z]).*");

    /* renamed from: f  reason: collision with root package name */
    public b f13077f;

    /* renamed from: g  reason: collision with root package name */
    public JSONArray f13078g;

    /* renamed from: h  reason: collision with root package name */
    public p.c f13079h;

    /* renamed from: i  reason: collision with root package name */
    public List<String> f13080i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    public int f13081j;

    /* renamed from: k  reason: collision with root package name */
    public List<JSONObject> f13082k;

    /* renamed from: l  reason: collision with root package name */
    public ArrayList<String> f13083l;

    /* renamed from: m  reason: collision with root package name */
    public Context f13084m;

    public class a implements Comparator<JSONObject> {
        public a(q qVar) {
        }

        public int compare(Object obj, Object obj2) {
            String str;
            String str2 = "";
            JSONObject jSONObject = (JSONObject) obj2;
            try {
                String string = ((JSONObject) obj).getString("Name");
                Locale locale = Locale.ENGLISH;
                str = string.toLowerCase(locale);
                try {
                    str2 = jSONObject.getString("Name").toLowerCase(locale);
                } catch (JSONException e10) {
                    e = e10;
                    OTLogger.a(6, "TVSdkList", "error while sorting VL json object lists,err : " + e.toString());
                    return str.compareTo(str2);
                }
            } catch (JSONException e11) {
                e = e11;
                str = str2;
                OTLogger.a(6, "TVSdkList", "error while sorting VL json object lists,err : " + e.toString());
                return str.compareTo(str2);
            }
            return str.compareTo(str2);
        }
    }

    public interface b {
    }

    public static class c extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f13085d;

        /* renamed from: e  reason: collision with root package name */
        public final LinearLayout f13086e;

        public c(View view) {
            super(view);
            this.f13085d = (TextView) view.findViewById(d.tv_grp_name);
            this.f13086e = (LinearLayout) view.findViewById(d.tv_grp_layout);
        }
    }

    public q(@NonNull Context context, @NonNull b bVar, @Nullable List<String> list) {
        this.f13077f = bVar;
        this.f13079h = p.c.o();
        this.f13080i = list;
        this.f13078g = p.d.d().f();
        this.f13084m = context;
    }

    /* access modifiers changed from: private */
    public void J(JSONObject jSONObject, c cVar, View view, boolean z10) {
        if (z10) {
            t tVar = (t) this.f13077f;
            tVar.f13715t0 = false;
            tVar.F0(jSONObject);
            cVar.f13085d.setTextColor(Color.parseColor(this.f13079h.f13298k.B.f14075d));
            cVar.f13086e.setBackgroundColor(Color.parseColor(this.f13079h.f13298k.B.f14074c));
            if (cVar.getAdapterPosition() != -1 && cVar.getAdapterPosition() != this.f13081j) {
                this.f13081j = cVar.getAdapterPosition();
                return;
            }
            return;
        }
        cVar.f13085d.setTextColor(Color.parseColor(this.f13079h.f13298k.B.f14073b));
        cVar.f13086e.setBackgroundColor(Color.parseColor(this.f13079h.f13298k.B.f14072a));
    }

    /* access modifiers changed from: private */
    public boolean K(c cVar, View view, int i10, KeyEvent keyEvent) {
        Button button;
        if (n.d.a(i10, keyEvent) == 22) {
            this.f13081j = cVar.getAdapterPosition();
            t tVar = (t) this.f13077f;
            tVar.f13715t0 = true;
            tVar.f13702g0.a();
            tVar.f13705j0.clearFocus();
            tVar.f13704i0.clearFocus();
            tVar.f13703h0.clearFocus();
            cVar.f13085d.setTextColor(Color.parseColor(this.f13079h.f13298k.B.f14077f));
            cVar.f13086e.setBackgroundColor(Color.parseColor(this.f13079h.f13298k.B.f14076e));
            return true;
        } else if (cVar.getAdapterPosition() != 0 || n.d.a(i10, keyEvent) != 25) {
            return false;
        } else {
            t tVar2 = (t) this.f13077f;
            if (tVar2.f13712q0.equals("A_F")) {
                button = tVar2.f13706k0;
            } else if (tVar2.f13712q0.equals("G_L")) {
                button = tVar2.f13707l0;
            } else if (tVar2.f13712q0.equals("M_R")) {
                button = tVar2.f13708m0;
            } else {
                if (tVar2.f13712q0.equals("S_Z")) {
                    button = tVar2.f13709n0;
                }
                return true;
            }
            button.requestFocus();
            return true;
        }
    }

    public List<JSONObject> G() {
        JSONArray b10 = new e.d(this.f13084m).b(this.f13080i, this.f13078g);
        this.f13082k = new ArrayList();
        if (this.f13083l == null) {
            this.f13083l = new ArrayList<>();
        }
        if (b.a.c(b10)) {
            OTLogger.a(6, "TVSdkList", "setSDKListData: Empty data found for SDKs");
            return null;
        }
        for (int i10 = 0; i10 < b10.length(); i10++) {
            try {
                JSONObject jSONObject = b10.getJSONObject(i10);
                if (this.f13083l.isEmpty()) {
                    this.f13082k.add(jSONObject);
                } else {
                    H(this.f13082k, jSONObject);
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "TVSdkList", "error while constructing SDK List json object lists,err : " + e10.toString());
            }
        }
        Collections.sort(this.f13082k, new a(this));
        return this.f13082k;
    }

    public final void H(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String trim = jSONObject.getString("Name").toLowerCase(Locale.ENGLISH).trim();
        if (this.f13083l.contains("A_F") && f13073n.matcher(trim).matches()) {
            list.add(jSONObject);
        }
        if (this.f13083l.contains("G_L") && f13074o.matcher(trim).matches()) {
            list.add(jSONObject);
        }
        if (this.f13083l.contains("M_R") && f13075p.matcher(trim).matches()) {
            list.add(jSONObject);
        }
        if (this.f13083l.contains("S_Z") && f13076q.matcher(trim).matches()) {
            list.add(jSONObject);
        }
    }

    public void I(@NonNull c cVar) {
        JSONObject jSONObject;
        JSONException e10;
        int adapterPosition = cVar.getAdapterPosition();
        OTLogger.a(2, "TVSdkList", "filtered sdks count " + this.f13082k.size());
        JSONObject jSONObject2 = new JSONObject();
        if (this.f13082k != null) {
            try {
                cVar.setIsRecyclable(false);
                jSONObject = this.f13082k.get(adapterPosition);
                try {
                    new k().l(cVar.f13086e.getContext(), cVar.f13085d, jSONObject.getString("Name"));
                } catch (JSONException e11) {
                    e10 = e11;
                }
            } catch (JSONException e12) {
                JSONObject jSONObject3 = jSONObject2;
                e10 = e12;
                jSONObject = jSONObject3;
                OTLogger.a(6, "OneTrust", "exception thrown when rendering SDKs, err : " + e10.getMessage());
                jSONObject2 = jSONObject;
                cVar.f13085d.setTextColor(Color.parseColor(this.f13079h.f13298k.B.f14073b));
                cVar.f13086e.setBackgroundColor(Color.parseColor(this.f13079h.f13298k.B.f14072a));
                cVar.itemView.setOnFocusChangeListener(new o(this, jSONObject2, cVar));
                cVar.itemView.setOnKeyListener(new p(this, cVar));
            }
            jSONObject2 = jSONObject;
        }
        cVar.f13085d.setTextColor(Color.parseColor(this.f13079h.f13298k.B.f14073b));
        cVar.f13086e.setBackgroundColor(Color.parseColor(this.f13079h.f13298k.B.f14072a));
        cVar.itemView.setOnFocusChangeListener(new o(this, jSONObject2, cVar));
        cVar.itemView.setOnKeyListener(new p(this, cVar));
    }

    public int getItemCount() {
        return this.f13082k.size();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        I((c) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_pc_list_item_tv, viewGroup, false));
    }

    public void onViewAttachedToWindow(@NonNull RecyclerView.f0 f0Var) {
        c cVar = (c) f0Var;
        super.onViewAttachedToWindow(cVar);
        if (cVar.getAdapterPosition() == this.f13081j) {
            cVar.itemView.requestFocus();
        }
    }
}
