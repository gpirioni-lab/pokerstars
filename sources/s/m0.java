package s;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import fd.d;
import fd.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.c;
import r.c0;
import r.m;

public class m0 extends RecyclerView.h<a> {

    /* renamed from: f  reason: collision with root package name */
    public JSONArray f14448f;

    /* renamed from: g  reason: collision with root package name */
    public c0 f14449g;

    /* renamed from: h  reason: collision with root package name */
    public JSONObject f14450h;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14451d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f14452e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f14453f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f14454g;

        public a(View view) {
            super(view);
            this.f14451d = (TextView) view.findViewById(d.domain_label);
            this.f14452e = (TextView) view.findViewById(d.domain_value);
            this.f14453f = (TextView) view.findViewById(d.used_label);
            this.f14454g = (TextView) view.findViewById(d.used_val);
        }
    }

    public m0(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, @NonNull c0 c0Var) {
        this.f14448f = jSONArray;
        this.f14450h = jSONObject;
        this.f14449g = c0Var;
    }

    public final void E(@NonNull TextView textView, String str) {
        String str2;
        Typeface typeface;
        Typeface typeface2;
        c0 c0Var = this.f14449g;
        if (c0Var != null) {
            c cVar = c0Var.f14011g;
            if (!b.c.o(str)) {
                textView.setText(str);
            }
            if (!b.c.o(cVar.f14001c)) {
                str2 = cVar.f14001c;
            } else {
                str2 = this.f14450h.optString("PcTextColor");
            }
            textView.setTextColor(Color.parseColor(str2));
            if (!b.c.o(cVar.f14000b)) {
                textView.setTextAlignment(Integer.parseInt(cVar.f14000b));
            }
            if (!b.c.o(cVar.f13999a.f14060b)) {
                textView.setTextSize(Float.parseFloat(cVar.f13999a.f14060b));
            }
            m mVar = cVar.f13999a;
            b.c.o(mVar.f14062d);
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!b.c.o(mVar.f14059a)) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(textView.getTypeface(), i10);
            }
            textView.setTypeface(typeface);
        }
    }

    public int getItemCount() {
        try {
            return this.f14448f.length();
        } catch (Exception unused) {
            OTLogger.a(6, "OneTrust", "Error on populating domains used");
            return 0;
        }
    }

    public void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        a aVar = (a) f0Var;
        try {
            JSONObject jSONObject = this.f14448f.getJSONObject(aVar.getAdapterPosition());
            if (this.f14450h != null && !b.a.d(jSONObject)) {
                if (!jSONObject.has("domain") || b.c.o(jSONObject.optString("domain"))) {
                    aVar.f14451d.setVisibility(8);
                    aVar.f14452e.setVisibility(8);
                } else {
                    E(aVar.f14451d, this.f14450h.optString("PCenterVendorListStorageDomain"));
                    E(aVar.f14452e, jSONObject.optString("domain"));
                }
                if (!jSONObject.has("use") || b.c.o(jSONObject.optString("use"))) {
                    aVar.f14453f.setVisibility(8);
                    aVar.f14454g.setVisibility(8);
                    return;
                }
                E(aVar.f14453f, this.f14450h.optString("PCVLSUse"));
                E(aVar.f14454g, jSONObject.optString("use"));
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error on populating disclosures, err : " + e10.getMessage());
        }
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_vendor_domains_used_item, viewGroup, false));
    }
}
