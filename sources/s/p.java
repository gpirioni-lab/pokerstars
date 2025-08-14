package s;

import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import fd.d;
import fd.e;
import java.util.HashMap;
import java.util.Map;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.d0;
import r.m;
import u.m0;

public class p extends RecyclerView.h<b> {

    /* renamed from: f  reason: collision with root package name */
    public final OTConfiguration f14483f;

    /* renamed from: g  reason: collision with root package name */
    public final a f14484g;

    /* renamed from: h  reason: collision with root package name */
    public JSONArray f14485h;

    /* renamed from: i  reason: collision with root package name */
    public Map<String, String> f14486i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    public d0 f14487j;

    public interface a {
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14488d;

        /* renamed from: e  reason: collision with root package name */
        public CheckBox f14489e;

        /* renamed from: f  reason: collision with root package name */
        public View f14490f;

        public b(View view) {
            super(view);
            this.f14488d = (TextView) view.findViewById(d.purpose_name);
            this.f14489e = (CheckBox) view.findViewById(d.purpose_select);
            this.f14490f = view.findViewById(d.purpose_name_divider);
        }
    }

    public p(@NonNull JSONArray jSONArray, @NonNull Map<String, String> map, @NonNull d0 d0Var, @Nullable OTConfiguration oTConfiguration, @NonNull a aVar) {
        this.f14485h = jSONArray;
        this.f14487j = d0Var;
        this.f14483f = oTConfiguration;
        this.f14484g = aVar;
        H(map);
    }

    /* access modifiers changed from: private */
    public void J(b bVar, String str, String str2, View view) {
        String str3;
        boolean isChecked = bVar.f14489e.isChecked();
        d0 d0Var = this.f14487j;
        if (d0Var != null && !c.o(d0Var.f14024h) && !c.o(this.f14487j.f14029m.f14001c)) {
            v.b.d(bVar.f14489e, Color.parseColor(this.f14487j.f14024h), Color.parseColor(this.f14487j.f14029m.f14001c));
        }
        if (!isChecked) {
            this.f14486i.remove(str);
            ((m0) this.f14484g).Z = this.f14486i;
            str3 = "Purposes Removed : " + str;
        } else if (!this.f14486i.containsKey(str)) {
            this.f14486i.put(str, str2);
            ((m0) this.f14484g).Z = this.f14486i;
            str3 = "Purposes Added : " + str;
        } else {
            return;
        }
        OTLogger.a(4, "OneTrust", str3);
    }

    @NonNull
    public Map<String, String> F() {
        OTLogger.a(4, "OneTrust", "Purposes to pass on apply filters : " + this.f14486i);
        return this.f14486i;
    }

    public final void G(@NonNull TextView textView, @NonNull r.c cVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        m mVar = cVar.f13999a;
        OTConfiguration oTConfiguration = this.f14483f;
        String str = mVar.f14062d;
        if (c.o(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!c.o(mVar.f14059a)) {
                typeface = Typeface.create(mVar.f14059a, i10);
            } else {
                typeface = Typeface.create(textView.getTypeface(), i10);
            }
            textView.setTypeface(typeface);
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!c.o(mVar.f14060b)) {
            textView.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        if (!c.o(cVar.f14001c)) {
            textView.setTextColor(Color.parseColor(cVar.f14001c));
        }
        if (!c.o(cVar.f14000b)) {
            k.t(textView, Integer.parseInt(cVar.f14000b));
        }
    }

    public final void H(@NonNull Map<String, String> map) {
        this.f14486i = new HashMap(map);
    }

    public void I(b bVar) {
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.f14485h.getJSONObject(bVar.getAdapterPosition());
            String string = jSONObject.getString("Type");
            bVar.f14488d.setText(jSONObject.getString("GroupName"));
            String string2 = jSONObject.getString("CustomGroupId");
            boolean containsKey = F().containsKey(string2);
            OTLogger.a(3, "OTPurposeListAdapter", "purpose status : " + containsKey);
            bVar.f14489e.setChecked(containsKey);
            bVar.f14489e.setContentDescription("Filter");
            bVar.f14488d.setLabelFor(d.purpose_select);
            d0 d0Var = this.f14487j;
            if (d0Var != null) {
                G(bVar.f14488d, d0Var.f14029m);
                if (!c.o(this.f14487j.f14024h) && !c.o(this.f14487j.f14029m.f14001c)) {
                    v.b.d(bVar.f14489e, Color.parseColor(this.f14487j.f14024h), Color.parseColor(this.f14487j.f14029m.f14001c));
                }
                String str = this.f14487j.f14018b;
                v.b.c(bVar.f14490f, str);
                if (bVar.getAdapterPosition() == 0) {
                    OTLogger.a(3, "OT_Automation", "setLineBreakColor Vendor Filter List: " + str);
                }
            }
            bVar.f14489e.setOnClickListener(new o(this, bVar, string2, string));
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e10.getMessage());
        }
    }

    public int getItemCount() {
        return this.f14485h.length();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        I((b) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_purpose_list_item, viewGroup, false));
    }
}
