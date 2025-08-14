package o;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q.e0;

public class d0 extends RecyclerView.h<c> {

    /* renamed from: f  reason: collision with root package name */
    public b f13005f;

    /* renamed from: g  reason: collision with root package name */
    public OTPublishersHeadlessSDK f13006g;

    /* renamed from: h  reason: collision with root package name */
    public OTVendorUtils f13007h;

    /* renamed from: i  reason: collision with root package name */
    public p.c f13008i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f13009j;

    /* renamed from: k  reason: collision with root package name */
    public Map<String, String> f13010k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public int f13011l;

    /* renamed from: m  reason: collision with root package name */
    public JSONObject f13012m;

    /* renamed from: n  reason: collision with root package name */
    public List<JSONObject> f13013n;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList<String> f13014o;

    public class a implements Comparator<JSONObject> {
        public a(d0 d0Var) {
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
                    OTLogger.a(6, "TVVendorlist", "error while sorting VL json object lists,err : " + e.toString());
                    return str.compareTo(str2);
                }
            } catch (JSONException e11) {
                e = e11;
                str = str2;
                OTLogger.a(6, "TVVendorlist", "error while sorting VL json object lists,err : " + e.toString());
                return str.compareTo(str2);
            }
            return str.compareTo(str2);
        }
    }

    public interface b {
    }

    public static class c extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f13015d;

        /* renamed from: e  reason: collision with root package name */
        public final LinearLayout f13016e;

        public c(View view) {
            super(view);
            this.f13015d = (TextView) view.findViewById(d.tv_grp_name);
            this.f13016e = (LinearLayout) view.findViewById(d.tv_grp_layout);
        }
    }

    public d0(@NonNull OTVendorUtils oTVendorUtils, @NonNull b bVar, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, boolean z10, @Nullable Map<String, String> map) {
        this.f13007h = oTVendorUtils;
        this.f13005f = bVar;
        this.f13006g = oTPublishersHeadlessSDK;
        this.f13008i = p.c.o();
        this.f13009j = z10;
        this.f13010k = map;
        oTVendorUtils.refreshList(OTVendorListMode.IAB);
        oTVendorUtils.setVendorsListObject(OTVendorListMode.IAB, G(), false);
    }

    /* access modifiers changed from: private */
    public void H(String str, c cVar, View view, boolean z10) {
        if (z10) {
            e0 e0Var = (e0) this.f13005f;
            e0Var.A0 = false;
            e0Var.E0(str);
            cVar.f13015d.setTextColor(Color.parseColor(this.f13008i.f13298k.B.f14075d));
            cVar.f13016e.setBackgroundColor(Color.parseColor(this.f13008i.f13298k.B.f14074c));
            if (cVar.getAdapterPosition() != -1 && cVar.getAdapterPosition() != this.f13011l) {
                this.f13011l = cVar.getAdapterPosition();
                return;
            }
            return;
        }
        cVar.f13015d.setTextColor(Color.parseColor(this.f13008i.f13298k.B.f14073b));
        cVar.f13016e.setBackgroundColor(Color.parseColor(this.f13008i.f13298k.B.f14072a));
    }

    /* access modifiers changed from: private */
    public boolean K(c cVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) == 22) {
            this.f13011l = cVar.getAdapterPosition();
            ((e0) this.f13005f).c();
            cVar.f13015d.setTextColor(Color.parseColor(this.f13008i.f13298k.B.f14077f));
            cVar.f13016e.setBackgroundColor(Color.parseColor(this.f13008i.f13298k.B.f14076e));
            return true;
        } else if (cVar.getAdapterPosition() != 0 || n.d.a(i10, keyEvent) != 25) {
            return false;
        } else {
            ((e0) this.f13005f).b();
            return true;
        }
    }

    @NonNull
    public final JSONObject G() {
        JSONObject jSONObject = new JSONObject();
        if (this.f13009j) {
            JSONObject vendorsByPurpose = this.f13007h.getVendorsByPurpose(this.f13010k, this.f13006g.getVendorListUI(OTVendorListMode.IAB));
            OTLogger.a(3, "TVVendorlist", "Total vendors count with filtered purpose : " + vendorsByPurpose.length());
            return vendorsByPurpose;
        }
        JSONObject vendorListUI = this.f13006g.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            jSONObject = vendorListUI;
        }
        OTLogger.a(3, "TVVendorlist", "Total IAB vendors count without filter : " + jSONObject.length());
        return jSONObject;
    }

    public final void I(@NonNull List<JSONObject> list, @NonNull JSONObject jSONObject) {
        String lowerCase = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME).toLowerCase(Locale.ENGLISH);
        if (this.f13014o.contains("A_F") && lowerCase.matches("(a|b|c|d|e|f).*")) {
            list.add(jSONObject);
        }
        if (this.f13014o.contains("G_L") && lowerCase.matches("(g|h|i|j|k|l).*")) {
            list.add(jSONObject);
        }
        if (this.f13014o.contains("M_R") && lowerCase.matches("(m|n|o|p|q|r).*")) {
            list.add(jSONObject);
        }
        if (this.f13014o.contains("S_Z") && lowerCase.matches("(s|t|u|v|w|x|y|z).*")) {
            list.add(jSONObject);
        }
    }

    public void J(@NonNull c cVar) {
        int adapterPosition = cVar.getAdapterPosition();
        OTLogger.a(2, "TVVendorlist", "filtered vendors count " + this.f13013n.size());
        String str = "";
        if (this.f13012m.names() != null) {
            try {
                cVar.setIsRecyclable(false);
                JSONObject jSONObject = this.f13013n.get(adapterPosition);
                str = jSONObject.getString(TtmlNode.ATTR_ID);
                cVar.f13015d.setText(jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "exception thrown when rendering vendors, err : " + e10.getMessage());
            }
        }
        cVar.f13015d.setTextColor(Color.parseColor(this.f13008i.f13298k.B.f14073b));
        cVar.f13016e.setBackgroundColor(Color.parseColor(this.f13008i.f13298k.B.f14072a));
        cVar.itemView.setOnFocusChangeListener(new b0(this, str, cVar));
        cVar.itemView.setOnKeyListener(new c0(this, cVar));
    }

    public void L() {
        this.f13007h.setVendorsListObject(OTVendorListMode.IAB, G(), false);
        this.f13012m = new JSONObject();
        this.f13012m = this.f13007h.getVendorsListObject(OTVendorListMode.IAB);
        this.f13013n = new ArrayList();
        if (this.f13014o == null) {
            this.f13014o = new ArrayList<>();
        }
        if (b.a.d(this.f13012m)) {
            OTLogger.a(6, "TVVendorlist", "setVendorListObject: Empty data found for Vendors");
            return;
        }
        JSONArray names = this.f13012m.names();
        if (names == null) {
            OTLogger.a(6, "TVVendorlist", "setVendorListObject: Vendor data is empty");
            return;
        }
        for (int i10 = 0; i10 < this.f13012m.length(); i10++) {
            try {
                JSONObject jSONObject = this.f13012m.getJSONObject(names.get(i10).toString());
                if (this.f13014o.isEmpty()) {
                    this.f13013n.add(jSONObject);
                } else {
                    I(this.f13013n, jSONObject);
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "TVVendorlist", "error while constructing VL json object lists,err : " + e10.toString());
            }
        }
        Collections.sort(this.f13013n, new a(this));
    }

    public int getItemCount() {
        return this.f13013n.size();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        J((c) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_pc_list_item_tv, viewGroup, false));
    }

    public void onViewAttachedToWindow(@NonNull RecyclerView.f0 f0Var) {
        c cVar = (c) f0Var;
        super.onViewAttachedToWindow(cVar);
        if (cVar.getAdapterPosition() == this.f13011l) {
            cVar.itemView.requestFocus();
        }
    }
}
