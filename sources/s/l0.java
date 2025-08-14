package s;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import fd.d;
import fd.e;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.c0;
import r.m;

public class l0 extends RecyclerView.h<a> {

    /* renamed from: f  reason: collision with root package name */
    public JSONObject f14431f;

    /* renamed from: g  reason: collision with root package name */
    public OTPublishersHeadlessSDK f14432g;

    /* renamed from: h  reason: collision with root package name */
    public c0 f14433h;

    /* renamed from: i  reason: collision with root package name */
    public JSONObject f14434i;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14435d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f14436e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f14437f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f14438g;

        /* renamed from: h  reason: collision with root package name */
        public TextView f14439h;

        /* renamed from: i  reason: collision with root package name */
        public TextView f14440i;

        /* renamed from: j  reason: collision with root package name */
        public TextView f14441j;

        /* renamed from: k  reason: collision with root package name */
        public TextView f14442k;

        /* renamed from: l  reason: collision with root package name */
        public TextView f14443l;

        /* renamed from: m  reason: collision with root package name */
        public RecyclerView f14444m;

        public a(View view) {
            super(view);
            this.f14436e = (TextView) view.findViewById(d.disclosure_id_label);
            this.f14439h = (TextView) view.findViewById(d.disclosure_type_label);
            this.f14437f = (TextView) view.findViewById(d.disclosure_ls_label);
            this.f14438g = (TextView) view.findViewById(d.disclosure_domain_label);
            this.f14435d = (TextView) view.findViewById(d.disclosure_purpose_label);
            this.f14440i = (TextView) view.findViewById(d.disclosure_id_val);
            this.f14441j = (TextView) view.findViewById(d.disclosure_type_val);
            this.f14442k = (TextView) view.findViewById(d.disclosure_ls_val);
            this.f14443l = (TextView) view.findViewById(d.disclosure_domain_val);
            this.f14444m = (RecyclerView) view.findViewById(d.disclosure_purpose_listview);
        }
    }

    public l0(@NonNull JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull c0 c0Var, JSONObject jSONObject2) {
        this.f14431f = jSONObject;
        this.f14432g = oTPublishersHeadlessSDK;
        this.f14433h = c0Var;
        this.f14434i = jSONObject2;
    }

    public static void G(@NonNull a aVar, c0 c0Var) {
        if (!c.o(c0Var.f14011g.f14000b)) {
            int parseInt = Integer.parseInt(c0Var.f14011g.f14000b);
            aVar.f14436e.setTextAlignment(parseInt);
            aVar.f14440i.setTextAlignment(parseInt);
            aVar.f14439h.setTextAlignment(parseInt);
            aVar.f14441j.setTextAlignment(parseInt);
            aVar.f14438g.setTextAlignment(parseInt);
            aVar.f14443l.setTextAlignment(parseInt);
            aVar.f14437f.setTextAlignment(parseInt);
            aVar.f14442k.setTextAlignment(parseInt);
            aVar.f14435d.setTextAlignment(parseInt);
        }
    }

    public final void E(@NonNull JSONObject jSONObject, @NonNull a aVar) {
        String str;
        try {
            c0 c0Var = this.f14433h;
            if (c0Var != null) {
                r.c cVar = c0Var.f14011g;
                if (!c.o(cVar.f14001c)) {
                    str = cVar.f14001c;
                } else {
                    str = jSONObject.optString("PcTextColor");
                }
                if (!c.o(this.f14433h.f14011g.f13999a.f14060b)) {
                    float parseFloat = Float.parseFloat(this.f14433h.f14011g.f13999a.f14060b);
                    aVar.f14436e.setTextSize(parseFloat);
                    aVar.f14440i.setTextSize(parseFloat);
                    aVar.f14439h.setTextSize(parseFloat);
                    aVar.f14441j.setTextSize(parseFloat);
                    aVar.f14438g.setTextSize(parseFloat);
                    aVar.f14443l.setTextSize(parseFloat);
                    aVar.f14437f.setTextSize(parseFloat);
                    aVar.f14442k.setTextSize(parseFloat);
                    aVar.f14435d.setTextSize(parseFloat);
                }
                G(aVar, this.f14433h);
                k kVar = new k();
                m mVar = this.f14433h.f14011g.f13999a;
                kVar.u(aVar.f14436e, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14440i, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14439h, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14441j, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14438g, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14443l, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14437f, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14442k, mVar, (OTConfiguration) null);
                kVar.u(aVar.f14435d, mVar, (OTConfiguration) null);
            } else {
                str = jSONObject.optString("PcTextColor");
            }
            aVar.f14436e.setTextColor(Color.parseColor(str));
            aVar.f14440i.setTextColor(Color.parseColor(str));
            aVar.f14439h.setTextColor(Color.parseColor(str));
            aVar.f14441j.setTextColor(Color.parseColor(str));
            aVar.f14438g.setTextColor(Color.parseColor(str));
            aVar.f14443l.setTextColor(Color.parseColor(str));
            aVar.f14437f.setTextColor(Color.parseColor(str));
            aVar.f14442k.setTextColor(Color.parseColor(str));
            aVar.f14435d.setTextColor(Color.parseColor(str));
        } catch (Exception e10) {
            OTLogger.a(6, "OneTrust", "Error while applying styles to Vendor disclosures, err : " + e10.getMessage());
        }
    }

    public final void F(@NonNull a aVar, JSONObject jSONObject, JSONArray jSONArray) {
        String str;
        if (b.a.c(jSONArray) || b.a.d(this.f14434i)) {
            aVar.f14435d.setVisibility(8);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        JSONObject jSONObject2 = this.f14434i;
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (jSONArray.getInt(i10) <= 10) {
                jSONArray2.put(jSONObject2.getJSONObject(jSONArray.get(i10).toString()));
            }
        }
        r.c cVar = this.f14433h.f14011g;
        if (!c.o(cVar.f14001c)) {
            str = cVar.f14001c;
        } else {
            str = jSONObject.optString("PcTextColor");
        }
        j0 j0Var = new j0(jSONArray2, str, this.f14433h, (OTConfiguration) null, OTVendorListMode.IAB, (JSONObject) null, (String) null);
        RecyclerView recyclerView = aVar.f14444m;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        aVar.f14444m.setAdapter(j0Var);
    }

    public int getItemCount() {
        try {
            return this.f14431f.getJSONArray("disclosures").length();
        } catch (JSONException unused) {
            OTLogger.a(6, "OneTrust", "Error on populating disclosures");
            return 0;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0085 A[Catch:{ Exception -> 0x0106 }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0093 A[Catch:{ Exception -> 0x0106 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00b2 A[Catch:{ Exception -> 0x0106 }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x00c0 A[Catch:{ Exception -> 0x0106 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull androidx.recyclerview.widget.RecyclerView.f0 r10, int r11) {
        /*
            r9 = this;
            java.lang.String r0 = "domain"
            java.lang.String r1 = "type"
            java.lang.String r2 = "name"
            java.lang.String r3 = "identifier"
            s.l0$a r10 = (s.l0.a) r10
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r4 = r9.f14432g     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r4 = r4.getPreferenceCenterData()     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r5 = r9.f14431f     // Catch:{ Exception -> 0x0106 }
            java.lang.String r6 = "disclosures"
            org.json.JSONArray r5 = r5.getJSONArray(r6)     // Catch:{ Exception -> 0x0106 }
            if (r4 == 0) goto L_0x0122
            r9.E(r4, r10)     // Catch:{ Exception -> 0x0106 }
            android.widget.TextView r6 = r10.f14436e     // Catch:{ Exception -> 0x0106 }
            java.lang.String r7 = "PCenterVendorListStorageIdentifier"
            java.lang.String r7 = r4.optString(r7)     // Catch:{ Exception -> 0x0106 }
            r6.setText(r7)     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r6 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r6 = r6.optString(r3)     // Catch:{ Exception -> 0x0106 }
            boolean r6 = b.c.o(r6)     // Catch:{ Exception -> 0x0106 }
            r7 = 8
            if (r6 != 0) goto L_0x0043
            android.widget.TextView r2 = r10.f14440i     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r6 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r3 = r6.optString(r3)     // Catch:{ Exception -> 0x0106 }
            goto L_0x005e
        L_0x0043:
            org.json.JSONObject r3 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r3 = r3.optString(r2)     // Catch:{ Exception -> 0x0106 }
            boolean r3 = b.c.o(r3)     // Catch:{ Exception -> 0x0106 }
            if (r3 != 0) goto L_0x0062
            android.widget.TextView r3 = r10.f14440i     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r6 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r2 = r6.optString(r2)     // Catch:{ Exception -> 0x0106 }
            r8 = r3
            r3 = r2
            r2 = r8
        L_0x005e:
            r2.setText(r3)     // Catch:{ Exception -> 0x0106 }
            goto L_0x006c
        L_0x0062:
            android.widget.TextView r2 = r10.f14440i     // Catch:{ Exception -> 0x0106 }
            r2.setVisibility(r7)     // Catch:{ Exception -> 0x0106 }
            android.widget.TextView r2 = r10.f14436e     // Catch:{ Exception -> 0x0106 }
            r2.setVisibility(r7)     // Catch:{ Exception -> 0x0106 }
        L_0x006c:
            android.widget.TextView r2 = r10.f14439h     // Catch:{ Exception -> 0x0106 }
            java.lang.String r3 = "PCenterVendorListStorageType"
            java.lang.String r3 = r4.optString(r3)     // Catch:{ Exception -> 0x0106 }
            r2.setText(r3)     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r2 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r2 = r2.optString(r1)     // Catch:{ Exception -> 0x0106 }
            boolean r2 = b.c.o(r2)     // Catch:{ Exception -> 0x0106 }
            if (r2 != 0) goto L_0x0093
            android.widget.TextView r2 = r10.f14441j     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r3 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r1 = r3.optString(r1)     // Catch:{ Exception -> 0x0106 }
            r2.setText(r1)     // Catch:{ Exception -> 0x0106 }
            goto L_0x009d
        L_0x0093:
            android.widget.TextView r1 = r10.f14441j     // Catch:{ Exception -> 0x0106 }
            r1.setVisibility(r7)     // Catch:{ Exception -> 0x0106 }
            android.widget.TextView r1 = r10.f14439h     // Catch:{ Exception -> 0x0106 }
            r1.setVisibility(r7)     // Catch:{ Exception -> 0x0106 }
        L_0x009d:
            android.widget.TextView r1 = r10.f14438g     // Catch:{ Exception -> 0x0106 }
            java.lang.String r2 = "PCenterVendorListStorageDomain"
            java.lang.String r2 = r4.optString(r2)     // Catch:{ Exception -> 0x0106 }
            r1.setText(r2)     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r1 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            boolean r1 = r1.has(r0)     // Catch:{ Exception -> 0x0106 }
            if (r1 == 0) goto L_0x00c0
            android.widget.TextView r1 = r10.f14443l     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r2 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r0 = r2.optString(r0)     // Catch:{ Exception -> 0x0106 }
            r1.setText(r0)     // Catch:{ Exception -> 0x0106 }
            goto L_0x00ca
        L_0x00c0:
            android.widget.TextView r0 = r10.f14438g     // Catch:{ Exception -> 0x0106 }
            r0.setVisibility(r7)     // Catch:{ Exception -> 0x0106 }
            android.widget.TextView r0 = r10.f14443l     // Catch:{ Exception -> 0x0106 }
            r0.setVisibility(r7)     // Catch:{ Exception -> 0x0106 }
        L_0x00ca:
            android.widget.TextView r0 = r10.f14437f     // Catch:{ Exception -> 0x0106 }
            java.lang.String r1 = "PCenterVendorListLifespan"
            java.lang.String r1 = r4.optString(r1)     // Catch:{ Exception -> 0x0106 }
            r0.setText(r1)     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r0 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r1 = "maxAgeSeconds"
            long r0 = r0.optLong(r1)     // Catch:{ Exception -> 0x0106 }
            android.widget.TextView r2 = r10.f14442k     // Catch:{ Exception -> 0x0106 }
            n.k r3 = new n.k     // Catch:{ Exception -> 0x0106 }
            r3.<init>()     // Catch:{ Exception -> 0x0106 }
            java.lang.String r0 = r3.d(r0, r4)     // Catch:{ Exception -> 0x0106 }
            r2.setText(r0)     // Catch:{ Exception -> 0x0106 }
            android.widget.TextView r0 = r10.f14435d     // Catch:{ Exception -> 0x0106 }
            java.lang.String r1 = "PCenterVendorListStoragePurposes"
            java.lang.String r1 = r4.optString(r1)     // Catch:{ Exception -> 0x0106 }
            r0.setText(r1)     // Catch:{ Exception -> 0x0106 }
            org.json.JSONObject r11 = r5.getJSONObject(r11)     // Catch:{ Exception -> 0x0106 }
            java.lang.String r0 = "purposes"
            org.json.JSONArray r11 = r11.optJSONArray(r0)     // Catch:{ Exception -> 0x0106 }
            r9.F(r10, r4, r11)     // Catch:{ Exception -> 0x0106 }
            goto L_0x0122
        L_0x0106:
            r10 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = "Error on populating disclosures, err : "
            r11.append(r0)
            java.lang.String r10 = r10.getMessage()
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            r11 = 6
            java.lang.String r0 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r11, r0, r10)
        L_0x0122:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: s.l0.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$f0, int):void");
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_vendor_disclosure_item, viewGroup, false));
    }
}
