package o;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import e.x;
import fd.d;
import fd.e;
import h.f;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import q.p;
import r.q;

public class g extends RecyclerView.h<b> {

    /* renamed from: f  reason: collision with root package name */
    public a f13025f;

    /* renamed from: g  reason: collision with root package name */
    public JSONArray f13026g;

    /* renamed from: h  reason: collision with root package name */
    public c f13027h = c.o();

    /* renamed from: i  reason: collision with root package name */
    public int f13028i;

    /* renamed from: j  reason: collision with root package name */
    public final JSONObject f13029j;

    public interface a {
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f13030d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f13031e;

        /* renamed from: f  reason: collision with root package name */
        public LinearLayout f13032f;

        public b(View view) {
            super(view);
            this.f13030d = (TextView) view.findViewById(d.tv_grp_name);
            this.f13031e = (TextView) view.findViewById(d.tv_group_vendor_count);
            this.f13032f = (LinearLayout) view.findViewById(d.tv_grp_layout);
        }
    }

    public g(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull a aVar) {
        f fVar;
        JSONObject jSONObject;
        this.f13026g = jSONArray;
        this.f13025f = aVar;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        String string = (z10 ? fVar : sharedPreferences).getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
        if (!b.c.o(string)) {
            try {
                jSONObject = new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e10.getMessage());
            }
            this.f13029j = jSONObject;
        }
        jSONObject = new JSONObject();
        this.f13029j = jSONObject;
    }

    /* access modifiers changed from: private */
    public void H(JSONObject jSONObject, b bVar, q qVar, View view, boolean z10) {
        if (z10) {
            a aVar = this.f13025f;
            int adapterPosition = bVar.getAdapterPosition();
            p pVar = (p) aVar;
            pVar.E0(jSONObject, false);
            if (adapterPosition != -1) {
                g gVar = pVar.f13686i0;
                if (adapterPosition != gVar.f13028i) {
                    gVar.f13028i = adapterPosition;
                    pVar.f13687j0 = false;
                }
            }
            bVar.f13032f.setBackgroundColor(Color.parseColor(qVar.f14074c));
            bVar.f13030d.setTextColor(Color.parseColor(qVar.f14075d));
            bVar.f13031e.setTextColor(Color.parseColor(qVar.f14075d));
            return;
        }
        bVar.f13032f.setBackgroundColor(Color.parseColor(qVar.f14072a));
        bVar.f13030d.setTextColor(Color.parseColor(qVar.f14073b));
        bVar.f13031e.setTextColor(Color.parseColor(qVar.f14073b));
    }

    /* access modifiers changed from: private */
    public boolean I(b bVar, q qVar, int i10, View view, int i11, KeyEvent keyEvent) {
        if (n.d.a(i11, keyEvent) == 22) {
            int adapterPosition = bVar.getAdapterPosition();
            this.f13028i = adapterPosition;
            p pVar = (p) this.f13025f;
            pVar.f13687j0 = true;
            pVar.f13682a0.c();
            Bundle bundle = new Bundle();
            bundle.putInt("OT_FOCUSED_PC_LIST_ITEM", adapterPosition);
            pVar.setArguments(bundle);
            bVar.f13032f.setBackgroundColor(Color.parseColor(qVar.f14076e));
            bVar.f13030d.setTextColor(Color.parseColor(qVar.f14077f));
            bVar.f13031e.setTextColor(Color.parseColor(qVar.f14077f));
            return true;
        }
        if (n.d.a(i11, keyEvent) == 24) {
            ((p) this.f13025f).f13686i0.notifyDataSetChanged();
        }
        if (bVar.getAdapterPosition() == 0 && n.d.a(i11, keyEvent) == 25) {
            bVar.f13032f.requestFocus();
            return true;
        } else if (i10 != this.f13026g.length() - 1 || n.d.a(i11, keyEvent) != 26) {
            return false;
        } else {
            p pVar2 = (p) this.f13025f;
            pVar2.f13687j0 = false;
            pVar2.P.requestFocus();
            return true;
        }
    }

    /* renamed from: G */
    public void onBindViewHolder(b bVar, int i10) {
        StringBuilder sb2;
        String str = "GroupNameOTT";
        try {
            q qVar = this.f13027h.f13298k.B;
            JSONObject jSONObject = this.f13026g.getJSONObject(bVar.getAdapterPosition());
            bVar.f13030d.setTextColor(Color.parseColor(this.f13027h.f13298k.B.f14073b));
            bVar.f13032f.setBackgroundColor(Color.parseColor(qVar.f14072a));
            k kVar = new k();
            Context context = bVar.f13032f.getContext();
            TextView textView = bVar.f13030d;
            if (b.c.o(jSONObject.optString(str))) {
                str = "GroupName";
            }
            kVar.l(context, textView, jSONObject.optString(str));
            bVar.f13031e.setTextColor(Color.parseColor(this.f13027h.f13298k.B.f14073b));
            c cVar = this.f13027h;
            String f10 = kVar.f(cVar.f13294g, this.f13029j, jSONObject, cVar.f13293f, cVar.f13292e);
            if (!b.c.o(f10)) {
                kVar.l(bVar.f13032f.getContext(), bVar.f13031e, f10);
                bVar.f13031e.setVisibility(0);
            } else {
                bVar.f13031e.setVisibility(8);
            }
            bVar.itemView.setOnFocusChangeListener(new e(this, jSONObject, bVar, qVar));
            bVar.itemView.setOnKeyListener(new f(this, bVar, qVar, i10));
        } catch (JSONException e10) {
            sb2 = new StringBuilder();
            sb2.append("TV PC: error in rendering groups ");
            sb2.append(e10.getMessage());
            OTLogger.a(6, "OneTrust", sb2.toString());
        } catch (StringIndexOutOfBoundsException e11) {
            sb2 = new StringBuilder();
            sb2.append("TV PC: error in rendering groups due to corrupted data,  ");
            sb2.append(e11);
            OTLogger.a(6, "OneTrust", sb2.toString());
        }
    }

    public int getItemCount() {
        return this.f13026g.length();
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_pc_list_item_tv, viewGroup, false));
    }

    public void onViewAttachedToWindow(@NonNull RecyclerView.f0 f0Var) {
        b bVar = (b) f0Var;
        super.onViewAttachedToWindow(bVar);
        if (bVar.getAdapterPosition() == this.f13028i) {
            bVar.itemView.requestFocus();
        }
    }
}
