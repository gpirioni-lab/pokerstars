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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import fd.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.c;
import r.m;
import r.z;
import u.f1;
import v.e;

public class v extends RecyclerView.h<b> {

    /* renamed from: f  reason: collision with root package name */
    public final OTConfiguration f14540f;

    /* renamed from: g  reason: collision with root package name */
    public JSONArray f14541g;

    /* renamed from: h  reason: collision with root package name */
    public List<String> f14542h;

    /* renamed from: i  reason: collision with root package name */
    public z f14543i;

    /* renamed from: j  reason: collision with root package name */
    public a f14544j;

    public interface a {
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14545d;

        /* renamed from: e  reason: collision with root package name */
        public CheckBox f14546e;

        /* renamed from: f  reason: collision with root package name */
        public View f14547f;

        public b(View view) {
            super(view);
            this.f14545d = (TextView) view.findViewById(d.category_name);
            this.f14546e = (CheckBox) view.findViewById(d.category_select);
            this.f14547f = view.findViewById(d.sdk_name_divider);
        }
    }

    public v(@NonNull JSONArray jSONArray, @NonNull List<String> list, @Nullable OTConfiguration oTConfiguration, e eVar, a aVar) {
        this.f14541g = jSONArray;
        this.f14543i = eVar.b();
        this.f14540f = oTConfiguration;
        this.f14544j = aVar;
        a(list);
    }

    /* access modifiers changed from: private */
    public void H(b bVar, String str, String str2, String str3, View view) {
        String str4;
        boolean isChecked = bVar.f14546e.isChecked();
        v.b.d(bVar.f14546e, Color.parseColor(str), Color.parseColor(str2));
        if (!isChecked) {
            boolean remove = this.f14542h.remove(str3);
            a aVar = this.f14544j;
            List<String> list = this.f14542h;
            f1 f1Var = (f1) aVar;
            f1Var.getClass();
            f1Var.Z = Collections.unmodifiableList(list);
            str4 = "onClick remove:" + str3 + ", status : " + remove;
        } else if (!this.f14542h.contains(str3)) {
            this.f14542h.add(str3);
            a aVar2 = this.f14544j;
            List<String> list2 = this.f14542h;
            f1 f1Var2 = (f1) aVar2;
            f1Var2.getClass();
            f1Var2.Z = Collections.unmodifiableList(list2);
            str4 = "onClick add:" + str3;
        } else {
            return;
        }
        OTLogger.a(4, "OTPurposeListAdapter", str4);
    }

    public final void F(@NonNull TextView textView, @NonNull c cVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        m mVar = cVar.f13999a;
        OTConfiguration oTConfiguration = this.f14540f;
        String str = mVar.f14062d;
        if (b.c.o(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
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
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (!b.c.o(mVar.f14060b)) {
            textView.setTextSize(Float.parseFloat(mVar.f14060b));
        }
        if (!b.c.o(cVar.f14001c)) {
            textView.setTextColor(Color.parseColor(cVar.f14001c));
        }
        if (!b.c.o(cVar.f14000b)) {
            k.t(textView, Integer.parseInt(cVar.f14000b));
        }
    }

    public void G(b bVar) {
        boolean z10 = false;
        bVar.setIsRecyclable(false);
        try {
            JSONObject jSONObject = this.f14541g.getJSONObject(bVar.getAdapterPosition());
            String string = jSONObject.getString("GroupName");
            bVar.f14545d.setText(string);
            if (this.f14543i != null) {
                bVar.f14545d.setLabelFor(d.category_select);
                z zVar = this.f14543i;
                String str = zVar.f14163j;
                String str2 = zVar.f14165l.f14001c;
                String string2 = jSONObject.getString("CustomGroupId");
                int i10 = 0;
                while (true) {
                    if (i10 >= this.f14542h.size()) {
                        break;
                    } else if (this.f14542h.get(i10).trim().equals(string2)) {
                        z10 = true;
                        break;
                    } else {
                        i10++;
                    }
                }
                OTLogger.a(3, "OTPurposeListAdapter", "CategoryName : " + string + ", purpose status : " + z10);
                bVar.f14546e.setChecked(z10);
                F(bVar.f14545d, this.f14543i.f14165l);
                v.b.d(bVar.f14546e, Color.parseColor(str), Color.parseColor(str2));
                String str3 = this.f14543i.f14155b;
                v.b.c(bVar.f14547f, str3);
                if (bVar.getAdapterPosition() == 0) {
                    OTLogger.a(3, "OT_Automation", "setLineBreakColor SDK Filter List: " + str3);
                }
                bVar.f14546e.setContentDescription("Filter");
                bVar.f14546e.setOnClickListener(new u(this, bVar, str, str2, string2));
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e10.getMessage());
        }
    }

    public final void a(@NonNull List<String> list) {
        this.f14542h = new ArrayList(list);
    }

    public int getItemCount() {
        return this.f14541g.length();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        G((b) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_sdk_list_filter_item, viewGroup, false));
    }
}
