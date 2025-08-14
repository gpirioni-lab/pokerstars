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
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONObject;
import q.z;

public class a0 extends RecyclerView.h<RecyclerView.f0> {

    /* renamed from: f  reason: collision with root package name */
    public JSONObject f12958f;

    /* renamed from: g  reason: collision with root package name */
    public final p.d f12959g = p.d.d();

    /* renamed from: h  reason: collision with root package name */
    public c f12960h;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f12961d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f12962e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f12963f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f12964g;

        /* renamed from: h  reason: collision with root package name */
        public TextView f12965h;

        /* renamed from: i  reason: collision with root package name */
        public TextView f12966i;

        /* renamed from: j  reason: collision with root package name */
        public TextView f12967j;

        /* renamed from: k  reason: collision with root package name */
        public TextView f12968k;

        /* renamed from: l  reason: collision with root package name */
        public TextView f12969l;

        /* renamed from: m  reason: collision with root package name */
        public RecyclerView f12970m;

        /* renamed from: n  reason: collision with root package name */
        public LinearLayout f12971n;

        /* renamed from: o  reason: collision with root package name */
        public LinearLayout f12972o;

        /* renamed from: p  reason: collision with root package name */
        public LinearLayout f12973p;

        /* renamed from: q  reason: collision with root package name */
        public LinearLayout f12974q;

        /* renamed from: r  reason: collision with root package name */
        public LinearLayout f12975r;

        public a(View view) {
            super(view);
            this.f12961d = (TextView) view.findViewById(fd.d.disclosure_id_label);
            this.f12962e = (TextView) view.findViewById(fd.d.disclosure_type_label);
            this.f12963f = (TextView) view.findViewById(fd.d.disclosure_ls_label);
            this.f12964g = (TextView) view.findViewById(fd.d.disclosure_domain_label);
            this.f12965h = (TextView) view.findViewById(fd.d.disclosure_purpose_label);
            this.f12966i = (TextView) view.findViewById(fd.d.disclosure_id_val);
            this.f12967j = (TextView) view.findViewById(fd.d.disclosure_type_val);
            this.f12968k = (TextView) view.findViewById(fd.d.disclosure_ls_val);
            this.f12969l = (TextView) view.findViewById(fd.d.disclosure_domain_val);
            this.f12970m = (RecyclerView) view.findViewById(fd.d.disclosure_purpose_listview);
            this.f12971n = (LinearLayout) view.findViewById(fd.d.disclosure_id_lyt);
            this.f12972o = (LinearLayout) view.findViewById(fd.d.disclosure_type_lyt);
            this.f12973p = (LinearLayout) view.findViewById(fd.d.disclosure_ls_lyt);
            this.f12974q = (LinearLayout) view.findViewById(fd.d.disclosure_domain_lyt);
            this.f12975r = (LinearLayout) view.findViewById(fd.d.disclosure_purpose_lyt);
        }
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f12976d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f12977e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f12978f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f12979g;

        public b(View view) {
            super(view);
            this.f12976d = (TextView) view.findViewById(fd.d.domain_label);
            this.f12977e = (TextView) view.findViewById(fd.d.domain_value);
            this.f12978f = (TextView) view.findViewById(fd.d.used_label);
            this.f12979g = (TextView) view.findViewById(fd.d.used_val);
        }
    }

    public interface c {
    }

    public static class d extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f12980d;

        public d(View view) {
            super(view);
            this.f12980d = (TextView) view.findViewById(fd.d.tv_vd_purpose_item);
        }
    }

    public static class e extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f12981d;

        public e(View view) {
            super(view);
            this.f12981d = (TextView) view.findViewById(fd.d.tv_vd_purpose_title);
        }
    }

    public a0(@NonNull JSONObject jSONObject, c cVar) {
        this.f12958f = jSONObject;
        this.f12960h = cVar;
    }

    public static void J(@NonNull TextView textView, @NonNull String str, @NonNull TextView textView2, @NonNull String str2, @NonNull LinearLayout linearLayout) {
        if (!b.c.o(str2)) {
            textView.setText(str);
            textView2.setText(str2);
            return;
        }
        linearLayout.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean O(a aVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) != 24) {
            return false;
        }
        ((z) this.f12960h).b();
        aVar.itemView.setFocusable(false);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean P(b bVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) != 24) {
            return false;
        }
        ((z) this.f12960h).b();
        bVar.itemView.setFocusable(false);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Q(d dVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) != 24) {
            return false;
        }
        ((z) this.f12960h).b();
        dVar.itemView.setFocusable(false);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean R(e eVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) != 24) {
            return false;
        }
        ((z) this.f12960h).b();
        eVar.itemView.setFocusable(false);
        return true;
    }

    public final void I(@NonNull TextView textView, String str) {
        String str2 = this.f12959g.f13308b;
        if (!b.c.o(str)) {
            textView.setText(str);
        }
        textView.setTextColor(Color.parseColor(str2));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0109, code lost:
        if (r8.has(com.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.NAME) != false) goto L_0x010b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void K(o.a0.a r17, int r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            java.lang.String r2 = "OTT_DEFAULT_USER"
            java.lang.String r3 = "identifier"
            java.lang.String r4 = "purposes"
            org.json.JSONObject r5 = r1.f12958f
            org.json.JSONArray r5 = r5.names()
            if (r5 != 0) goto L_0x0013
            return
        L_0x0013:
            r6 = r18
            java.lang.String r5 = r5.optString(r6)
            p.e r6 = p.e.b()
            p.d r7 = r1.f12959g
            java.lang.String r7 = r7.f13308b
            android.view.View r8 = r0.itemView
            r9 = 1
            r8.setFocusable(r9)
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01c3 }
            r8.<init>(r5)     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r5 = "maxAgeSeconds"
            long r10 = r8.optLong(r5)     // Catch:{ JSONException -> 0x01c3 }
            androidx.recyclerview.widget.RecyclerView r5 = r0.f12970m     // Catch:{ JSONException -> 0x01c3 }
            android.content.Context r5 = r5.getContext()     // Catch:{ JSONException -> 0x01c3 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x01c3 }
            r12.<init>()     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r13 = "com.onetrust.otpublishers.headless.preference"
            r12.append(r13)     // Catch:{ JSONException -> 0x01c3 }
            r12.append(r2)     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r12 = r12.toString()     // Catch:{ JSONException -> 0x01c3 }
            r13 = 0
            android.content.SharedPreferences r12 = r5.getSharedPreferences(r12, r13)     // Catch:{ JSONException -> 0x01c3 }
            h.d r14 = new h.d     // Catch:{ JSONException -> 0x01c3 }
            r14.<init>(r5, r2, r13)     // Catch:{ JSONException -> 0x01c3 }
            android.content.SharedPreferences r2 = r14.a()     // Catch:{ JSONException -> 0x01c3 }
            java.lang.Boolean r14 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r14 = r14.toString()     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r15 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r2 = r2.getString(r15, r14)     // Catch:{ JSONException -> 0x01c3 }
            boolean r2 = e.x.v(r2, r13)     // Catch:{ JSONException -> 0x01c3 }
            r14 = 0
            java.lang.String r15 = ""
            if (r2 == 0) goto L_0x007a
            java.lang.String r2 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r2 = r12.getString(r2, r15)     // Catch:{ JSONException -> 0x01c3 }
            h.f r9 = new h.f     // Catch:{ JSONException -> 0x01c3 }
            r9.<init>(r5, r12, r2)     // Catch:{ JSONException -> 0x01c3 }
            r2 = r9
            r9 = 1
            goto L_0x007c
        L_0x007a:
            r2 = r14
            r9 = 0
        L_0x007c:
            if (r9 == 0) goto L_0x007f
            r12 = r2
        L_0x007f:
            java.lang.String r2 = "OT_IAB_PURPOSES_TRANSLATED"
            java.lang.String r2 = r12.getString(r2, r15)     // Catch:{ JSONException -> 0x01c3 }
            boolean r5 = b.c.o(r2)     // Catch:{ JSONException -> 0x01c3 }
            if (r5 != 0) goto L_0x00f0
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01c3 }
            r5.<init>(r2)     // Catch:{ JSONException -> 0x01c3 }
            boolean r2 = r5.has(r4)     // Catch:{ JSONException -> 0x01c3 }
            if (r2 == 0) goto L_0x009a
            org.json.JSONObject r14 = r5.getJSONObject(r4)     // Catch:{ JSONException -> 0x01c3 }
        L_0x009a:
            org.json.JSONArray r2 = r8.optJSONArray(r4)     // Catch:{ JSONException -> 0x01c3 }
            boolean r4 = b.a.c(r2)     // Catch:{ JSONException -> 0x01c3 }
            if (r4 != 0) goto L_0x00f7
            boolean r4 = b.a.d(r14)     // Catch:{ JSONException -> 0x01c3 }
            if (r4 != 0) goto L_0x00f7
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch:{ JSONException -> 0x01c3 }
            r4.<init>()     // Catch:{ JSONException -> 0x01c3 }
        L_0x00af:
            int r5 = r2.length()     // Catch:{ JSONException -> 0x01c3 }
            if (r13 >= r5) goto L_0x00c7
            java.lang.Object r5 = r2.get(r13)     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r5 = r5.toString()     // Catch:{ JSONException -> 0x01c3 }
            org.json.JSONObject r5 = r14.getJSONObject(r5)     // Catch:{ JSONException -> 0x01c3 }
            r4.put(r5)     // Catch:{ JSONException -> 0x01c3 }
            int r13 = r13 + 1
            goto L_0x00af
        L_0x00c7:
            o.v r2 = new o.v     // Catch:{ JSONException -> 0x01c3 }
            r2.<init>(r4, r7)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r4 = r0.f12965h     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r5 = r6.f13335v     // Catch:{ JSONException -> 0x01c3 }
            r4.setText(r5)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r4 = r0.f12965h     // Catch:{ JSONException -> 0x01c3 }
            int r5 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r4.setTextColor(r5)     // Catch:{ JSONException -> 0x01c3 }
            androidx.recyclerview.widget.RecyclerView r4 = r0.f12970m     // Catch:{ JSONException -> 0x01c3 }
            androidx.recyclerview.widget.LinearLayoutManager r5 = new androidx.recyclerview.widget.LinearLayoutManager     // Catch:{ JSONException -> 0x01c3 }
            android.content.Context r9 = r4.getContext()     // Catch:{ JSONException -> 0x01c3 }
            r5.<init>(r9)     // Catch:{ JSONException -> 0x01c3 }
            r4.setLayoutManager(r5)     // Catch:{ JSONException -> 0x01c3 }
            androidx.recyclerview.widget.RecyclerView r4 = r0.f12970m     // Catch:{ JSONException -> 0x01c3 }
            r4.setAdapter(r2)     // Catch:{ JSONException -> 0x01c3 }
            goto L_0x00f7
        L_0x00f0:
            android.widget.LinearLayout r2 = r0.f12975r     // Catch:{ JSONException -> 0x01c3 }
            r4 = 8
            r2.setVisibility(r4)     // Catch:{ JSONException -> 0x01c3 }
        L_0x00f7:
            android.widget.TextView r2 = r0.f12961d     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r4 = r6.f13331r     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r5 = r0.f12966i     // Catch:{ JSONException -> 0x01c3 }
            boolean r9 = r8.has(r3)     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r12 = "name"
            if (r9 != 0) goto L_0x010b
            boolean r9 = r8.has(r12)     // Catch:{ JSONException -> 0x01c3 }
            if (r9 == 0) goto L_0x0120
        L_0x010b:
            java.lang.String r9 = r8.optString(r3)     // Catch:{ JSONException -> 0x01c3 }
            boolean r9 = r9.isEmpty()     // Catch:{ JSONException -> 0x01c3 }
            if (r9 == 0) goto L_0x011b
            java.lang.String r3 = r8.optString(r12)     // Catch:{ JSONException -> 0x01c3 }
        L_0x0119:
            r15 = r3
            goto L_0x0120
        L_0x011b:
            java.lang.String r3 = r8.optString(r3)     // Catch:{ JSONException -> 0x01c3 }
            goto L_0x0119
        L_0x0120:
            android.widget.LinearLayout r3 = r0.f12971n     // Catch:{ JSONException -> 0x01c3 }
            J(r2, r4, r5, r15, r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12962e     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r3 = r6.f13332s     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r4 = r0.f12967j     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r5 = "type"
            java.lang.String r5 = r8.optString(r5)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.LinearLayout r9 = r0.f12972o     // Catch:{ JSONException -> 0x01c3 }
            J(r2, r3, r4, r5, r9)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12964g     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r3 = r6.f13334u     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r4 = r0.f12969l     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r5 = "domain"
            java.lang.String r5 = r8.optString(r5)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.LinearLayout r8 = r0.f12974q     // Catch:{ JSONException -> 0x01c3 }
            J(r2, r3, r4, r5, r8)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12963f     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r3 = r6.f13333t     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r4 = r0.f12968k     // Catch:{ JSONException -> 0x01c3 }
            n.k r5 = new n.k     // Catch:{ JSONException -> 0x01c3 }
            r5.<init>()     // Catch:{ JSONException -> 0x01c3 }
            p.d r6 = r1.f12959g     // Catch:{ JSONException -> 0x01c3 }
            android.view.View r8 = r0.itemView     // Catch:{ JSONException -> 0x01c3 }
            android.content.Context r8 = r8.getContext()     // Catch:{ JSONException -> 0x01c3 }
            org.json.JSONObject r6 = r6.b(r8)     // Catch:{ JSONException -> 0x01c3 }
            java.lang.String r5 = r5.d(r10, r6)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.LinearLayout r6 = r0.f12973p     // Catch:{ JSONException -> 0x01c3 }
            J(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12965h     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12961d     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12964g     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12963f     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12962e     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12966i     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12969l     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12968k     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.widget.TextView r2 = r0.f12967j     // Catch:{ JSONException -> 0x01c3 }
            int r3 = android.graphics.Color.parseColor(r7)     // Catch:{ JSONException -> 0x01c3 }
            r2.setTextColor(r3)     // Catch:{ JSONException -> 0x01c3 }
            android.view.View r2 = r0.itemView     // Catch:{ JSONException -> 0x01c3 }
            o.w r3 = new o.w     // Catch:{ JSONException -> 0x01c3 }
            r3.<init>(r1, r0)     // Catch:{ JSONException -> 0x01c3 }
            r2.setOnKeyListener(r3)     // Catch:{ JSONException -> 0x01c3 }
            goto L_0x01df
        L_0x01c3:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "exception thrown while populating disclosure items, err : "
            r2.append(r3)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            java.lang.String r3 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
        L_0x01df:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.a0.K(o.a0$a, int):void");
    }

    public final void L(b bVar, int i10) {
        JSONArray names = this.f12958f.names();
        if (names != null) {
            try {
                JSONObject jSONObject = new JSONObject(names.optString(i10));
                p.e b10 = p.e.b();
                if (!b.a.d(jSONObject)) {
                    if (!jSONObject.has("domain") || b.c.o(jSONObject.optString("domain"))) {
                        bVar.f12976d.setVisibility(8);
                        bVar.f12977e.setVisibility(8);
                    } else {
                        I(bVar.f12976d, b10.f13334u);
                        I(bVar.f12977e, jSONObject.optString("domain"));
                    }
                    if (!jSONObject.has("use") || b.c.o(jSONObject.optString("use"))) {
                        bVar.f12978f.setVisibility(8);
                        bVar.f12979g.setVisibility(8);
                    } else {
                        I(bVar.f12978f, b10.f13337x);
                        I(bVar.f12979g, jSONObject.optString("use"));
                    }
                }
                bVar.itemView.setFocusable(true);
                bVar.itemView.setOnKeyListener(new z(this, bVar));
            } catch (Exception e10) {
                OTLogger.a(6, "OneTrust", "Error on populating disclosures, err : " + e10.getMessage());
            }
        }
    }

    public final void M(d dVar, int i10) {
        JSONArray names = this.f12958f.names();
        if (names != null) {
            dVar.f12980d.setText(names.optString(i10));
            dVar.f12980d.setTextColor(Color.parseColor(this.f12959g.f13308b));
            n.d.e(dVar.f12980d, this.f12959g.f13308b);
            dVar.itemView.setFocusable(true);
            dVar.itemView.setOnKeyListener(new y(this, dVar));
        }
    }

    public final void N(e eVar, int i10) {
        JSONArray names = this.f12958f.names();
        if (names != null) {
            eVar.f12981d.setText(names.optString(i10));
            eVar.f12981d.setTextColor(Color.parseColor(this.f12959g.f13308b));
            eVar.itemView.setFocusable(true);
            eVar.itemView.setOnKeyListener(new x(this, eVar));
        }
    }

    public int getItemCount() {
        JSONObject jSONObject = this.f12958f;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.length();
    }

    public int getItemViewType(int i10) {
        try {
            JSONArray names = this.f12958f.names();
            if (names != null) {
                return this.f12958f.getInt(names.get(i10).toString());
            }
        } catch (Exception e10) {
            OTLogger.a(6, "OneTrust", "error while getting view type " + e10.getMessage());
        }
        return 0;
    }

    public void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        int itemViewType = f0Var.getItemViewType();
        if (itemViewType != 1) {
            if (itemViewType != 2) {
                if (itemViewType == 3) {
                    K((a) f0Var, i10);
                    return;
                } else if (itemViewType == 4) {
                    L((b) f0Var, i10);
                    return;
                } else if (itemViewType != 5) {
                    return;
                }
            }
            M((d) f0Var, i10);
            return;
        }
        N((e) f0Var, i10);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 1) {
            return new e(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_tv_vendor_details_purpose_title_item, viewGroup, false));
        }
        if (i10 == 2) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_tv_vendor_details_purpose_item, viewGroup, false));
        }
        if (i10 == 3) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_tv_vendor_disclosure_item, viewGroup, false));
        }
        if (i10 == 4) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_tv_vendor_domains_used_item, viewGroup, false));
        }
        if (i10 == 5) {
            return new d(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_tv_vendor_details_standard_retention_item, viewGroup, false));
        }
        throw new RuntimeException("Invalid view type found");
    }
}
