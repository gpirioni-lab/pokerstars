package o;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import fd.d;
import fd.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.e0;

public class c extends RecyclerView.h<C0183c> {

    /* renamed from: f  reason: collision with root package name */
    public b f12987f;

    /* renamed from: g  reason: collision with root package name */
    public OTPublishersHeadlessSDK f12988g;

    /* renamed from: h  reason: collision with root package name */
    public OTVendorUtils f12989h;

    /* renamed from: i  reason: collision with root package name */
    public p.c f12990i = p.c.o();

    /* renamed from: j  reason: collision with root package name */
    public int f12991j;

    /* renamed from: k  reason: collision with root package name */
    public JSONObject f12992k;

    /* renamed from: l  reason: collision with root package name */
    public List<JSONObject> f12993l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList<String> f12994m;

    public class a implements Comparator<JSONObject> {
        public a(c cVar) {
        }

        public int compare(Object obj, Object obj2) {
            String str;
            String str2 = "";
            JSONObject jSONObject = (JSONObject) obj2;
            try {
                String string = ((JSONObject) obj).getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                Locale locale = Locale.ENGLISH;
                str = string.toLowerCase(locale);
                try {
                    str2 = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME).toLowerCase(locale);
                } catch (JSONException e10) {
                    e = e10;
                    OTLogger.a(6, "TVGoogleVendors", "error while sorting VL json object lists,err : " + e.toString());
                    return str.compareTo(str2);
                }
            } catch (JSONException e11) {
                e = e11;
                str = str2;
                OTLogger.a(6, "TVGoogleVendors", "error while sorting VL json object lists,err : " + e.toString());
                return str.compareTo(str2);
            }
            return str.compareTo(str2);
        }
    }

    public interface b {
    }

    /* renamed from: o.c$c  reason: collision with other inner class name */
    public static class C0183c extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f12995d;

        /* renamed from: e  reason: collision with root package name */
        public final LinearLayout f12996e;

        public C0183c(View view) {
            super(view);
            this.f12995d = (TextView) view.findViewById(d.tv_grp_name);
            this.f12996e = (LinearLayout) view.findViewById(d.tv_grp_layout);
        }
    }

    public c(@NonNull OTVendorUtils oTVendorUtils, @NonNull b bVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        this.f12989h = oTVendorUtils;
        this.f12987f = bVar;
        this.f12988g = oTPublishersHeadlessSDK;
        oTVendorUtils.refreshList(OTVendorListMode.GOOGLE);
        oTVendorUtils.setVendorsListObject(OTVendorListMode.GOOGLE, G(), false);
    }

    /* access modifiers changed from: private */
    public void H(String str, C0183c cVar, View view, boolean z10) {
        if (z10) {
            e0 e0Var = (e0) this.f12987f;
            e0Var.A0 = false;
            e0Var.E0(str);
            cVar.f12995d.setTextColor(Color.parseColor(this.f12990i.f13298k.B.f14075d));
            cVar.f12996e.setBackgroundColor(Color.parseColor(this.f12990i.f13298k.B.f14074c));
            if (cVar.getAdapterPosition() != -1 && cVar.getAdapterPosition() != this.f12991j) {
                this.f12991j = cVar.getAdapterPosition();
                return;
            }
            return;
        }
        cVar.f12995d.setTextColor(Color.parseColor(this.f12990i.f13298k.B.f14073b));
        cVar.f12996e.setBackgroundColor(Color.parseColor(this.f12990i.f13298k.B.f14072a));
    }

    /* access modifiers changed from: private */
    public boolean K(C0183c cVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) == 22) {
            this.f12991j = cVar.getAdapterPosition();
            ((e0) this.f12987f).c();
            cVar.f12995d.setTextColor(Color.parseColor(this.f12990i.f13298k.B.f14077f));
            cVar.f12996e.setBackgroundColor(Color.parseColor(this.f12990i.f13298k.B.f14076e));
            return true;
        } else if (cVar.getAdapterPosition() != 0 || n.d.a(i10, keyEvent) != 25) {
            return false;
        } else {
            ((e0) this.f12987f).b();
            return true;
        }
    }

    @NonNull
    public final JSONObject G() {
        JSONObject jSONObject = new JSONObject();
        JSONObject vendorListUI = this.f12988g.getVendorListUI(OTVendorListMode.GOOGLE);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.a(3, "TVGoogleVendors", "Total Google vendors count: " + jSONObject.length());
        return jSONObject;
    }

    public final void I(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String lowerCase = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME).toLowerCase(Locale.ENGLISH);
        if (this.f12994m.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f]).*")) {
            list.add(jSONObject);
        }
        if (this.f12994m.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l]).*")) {
            list.add(jSONObject);
        }
        if (this.f12994m.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r]).*")) {
            list.add(jSONObject);
        }
        if (this.f12994m.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z]).*")) {
            list.add(jSONObject);
        }
    }

    public void J(@NonNull C0183c cVar) {
        int adapterPosition = cVar.getAdapterPosition();
        String str = "";
        if (this.f12992k.names() != null) {
            try {
                cVar.setIsRecyclable(false);
                JSONObject jSONObject = this.f12993l.get(adapterPosition);
                str = jSONObject.getString(TtmlNode.ATTR_ID);
                cVar.f12995d.setText(jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "exception thrown when rendering vendors, err : " + e10.getMessage());
            }
        }
        cVar.f12995d.setTextColor(Color.parseColor(this.f12990i.f13298k.B.f14073b));
        cVar.f12996e.setBackgroundColor(Color.parseColor(this.f12990i.f13298k.B.f14072a));
        cVar.itemView.setOnFocusChangeListener(new a(this, str, cVar));
        cVar.itemView.setOnKeyListener(new b(this, cVar));
    }

    public void L() {
        this.f12989h.setVendorsListObject(OTVendorListMode.GOOGLE, G(), false);
        this.f12992k = new JSONObject();
        this.f12992k = this.f12989h.getVendorsListObject(OTVendorListMode.GOOGLE);
        this.f12993l = new ArrayList();
        if (this.f12994m == null) {
            this.f12994m = new ArrayList<>();
        }
        if (b.a.d(this.f12992k)) {
            OTLogger.a(6, "TVGoogleVendors", "setVendorListObject: Empty data found for Vendors");
            return;
        }
        JSONArray names = this.f12992k.names();
        if (names == null) {
            OTLogger.a(6, "TVGoogleVendors", "setVendorListObject: Vendor data is empty");
            return;
        }
        for (int i10 = 0; i10 < this.f12992k.length(); i10++) {
            try {
                JSONObject jSONObject = this.f12992k.getJSONObject(names.get(i10).toString());
                if (this.f12994m.isEmpty()) {
                    this.f12993l.add(jSONObject);
                } else {
                    I(this.f12993l, jSONObject);
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "TVGoogleVendors", "error while constructing VL json object lists,err : " + e10.toString());
            }
        }
        Collections.sort(this.f12993l, new a(this));
    }

    public int getItemCount() {
        return this.f12993l.size();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        J((C0183c) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new C0183c(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_pc_list_item_tv, viewGroup, false));
    }

    public void onViewAttachedToWindow(@NonNull RecyclerView.f0 f0Var) {
        C0183c cVar = (C0183c) f0Var;
        super.onViewAttachedToWindow(cVar);
        if (cVar.getAdapterPosition() == this.f12991j) {
            cVar.itemView.requestFocus();
        }
    }
}
