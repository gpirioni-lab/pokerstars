package o;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import fd.d;
import fd.e;
import n.k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import r.q;

public class j extends RecyclerView.h<b> {

    /* renamed from: f  reason: collision with root package name */
    public final JSONObject f13038f;

    /* renamed from: g  reason: collision with root package name */
    public a f13039g;

    /* renamed from: h  reason: collision with root package name */
    public JSONArray f13040h;

    /* renamed from: i  reason: collision with root package name */
    public Context f13041i;

    /* renamed from: j  reason: collision with root package name */
    public OTPublishersHeadlessSDK f13042j;

    /* renamed from: k  reason: collision with root package name */
    public p.b f13043k;

    /* renamed from: l  reason: collision with root package name */
    public c f13044l;

    /* renamed from: m  reason: collision with root package name */
    public String f13045m = "OTPCSubGroupTVAdapter";

    public interface a {
        void a();

        void t(JSONObject jSONObject, boolean z10, boolean z11);
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f13046d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f13047e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f13048f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f13049g;

        /* renamed from: h  reason: collision with root package name */
        public ImageView f13050h;

        /* renamed from: i  reason: collision with root package name */
        public LinearLayout f13051i;

        public b(View view) {
            super(view);
            this.f13047e = (TextView) view.findViewById(d.tv_grp_name);
            this.f13048f = (TextView) view.findViewById(d.tv_sub_group_vendor_count);
            this.f13049g = (TextView) view.findViewById(d.always_active_textview);
            this.f13046d = (TextView) view.findViewById(d.group_status_text);
            this.f13050h = (ImageView) view.findViewById(d.group_show_more);
            this.f13051i = (LinearLayout) view.findViewById(d.tv_grp_layout);
        }
    }

    public j(@NonNull JSONArray jSONArray, @NonNull Context context, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, a aVar, @NonNull JSONObject jSONObject) {
        this.f13041i = context;
        this.f13040h = jSONArray;
        this.f13042j = oTPublishersHeadlessSDK;
        this.f13039g = aVar;
        this.f13043k = p.b.a();
        this.f13044l = c.o();
        this.f13038f = jSONObject;
    }

    /* access modifiers changed from: private */
    public void H(b bVar, String str, View view, boolean z10) {
        String str2;
        if (z10) {
            q qVar = this.f13044l.f13298k.B;
            str2 = qVar.f14075d;
            str = qVar.f14074c;
        } else {
            str2 = this.f13044l.r();
        }
        I(bVar, str2, str);
    }

    @RequiresApi
    public static void I(@NonNull b bVar, @NonNull String str, @NonNull String str2) {
        bVar.f13051i.setBackgroundColor(Color.parseColor(str2));
        bVar.f13047e.setTextColor(Color.parseColor(str));
        bVar.f13048f.setTextColor(Color.parseColor(str));
        bVar.f13046d.setTextColor(Color.parseColor(str));
        bVar.f13049g.setTextColor(Color.parseColor(str));
        bVar.f13050h.getDrawable().setTint(Color.parseColor(str));
    }

    /* access modifiers changed from: private */
    public boolean K(b bVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) == 22 || n.d.a(i10, keyEvent) == 21) {
            try {
                this.f13039g.t(this.f13040h.getJSONObject(bVar.getAdapterPosition()), true, false);
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "Error in navigating to subgroups : " + e10.getMessage());
            }
        }
        if (n.d.a(i10, keyEvent) == 24) {
            this.f13039g.a();
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x007e A[Catch:{ JSONException -> 0x00d4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00a3 A[Catch:{ JSONException -> 0x00d4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00a8 A[Catch:{ JSONException -> 0x00d4 }] */
    @androidx.annotation.RequiresApi
    /* renamed from: G */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBindViewHolder(@androidx.annotation.NonNull o.j.b r8, int r9) {
        /*
            r7 = this;
            java.lang.String r0 = "GroupNameOTT"
            org.json.JSONArray r1 = r7.f13040h     // Catch:{ JSONException -> 0x00d4 }
            int r2 = r8.getAdapterPosition()     // Catch:{ JSONException -> 0x00d4 }
            org.json.JSONObject r1 = r1.getJSONObject(r2)     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r2 = "Type"
            java.lang.String r1 = r1.optString(r2)     // Catch:{ JSONException -> 0x00d4 }
            org.json.JSONArray r2 = r7.f13040h     // Catch:{ JSONException -> 0x00d4 }
            int r3 = r8.getAdapterPosition()     // Catch:{ JSONException -> 0x00d4 }
            org.json.JSONObject r2 = r2.getJSONObject(r3)     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r3 = "Status"
            java.lang.String r2 = r2.optString(r3)     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r3 = "always"
            boolean r2 = r2.contains(r3)     // Catch:{ JSONException -> 0x00d4 }
            r3 = 8
            r4 = 0
            if (r2 != 0) goto L_0x0045
            boolean r2 = b.c.w(r1)     // Catch:{ JSONException -> 0x00d4 }
            if (r2 != 0) goto L_0x0045
            boolean r1 = b.c.u(r1)     // Catch:{ JSONException -> 0x00d4 }
            if (r1 == 0) goto L_0x003a
            goto L_0x0045
        L_0x003a:
            android.widget.TextView r1 = r8.f13049g     // Catch:{ JSONException -> 0x00d4 }
            r1.setVisibility(r3)     // Catch:{ JSONException -> 0x00d4 }
            android.widget.TextView r1 = r8.f13046d     // Catch:{ JSONException -> 0x00d4 }
            r1.setVisibility(r4)     // Catch:{ JSONException -> 0x00d4 }
            goto L_0x005c
        L_0x0045:
            android.widget.TextView r1 = r8.f13049g     // Catch:{ JSONException -> 0x00d4 }
            r1.setVisibility(r4)     // Catch:{ JSONException -> 0x00d4 }
            android.widget.TextView r1 = r8.f13049g     // Catch:{ JSONException -> 0x00d4 }
            p.c r2 = p.c.o()     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r2 = r2.b()     // Catch:{ JSONException -> 0x00d4 }
            r1.setText(r2)     // Catch:{ JSONException -> 0x00d4 }
            android.widget.TextView r1 = r8.f13046d     // Catch:{ JSONException -> 0x00d4 }
            r1.setVisibility(r3)     // Catch:{ JSONException -> 0x00d4 }
        L_0x005c:
            org.json.JSONArray r1 = r7.f13040h     // Catch:{ JSONException -> 0x00d4 }
            int r2 = r8.getAdapterPosition()     // Catch:{ JSONException -> 0x00d4 }
            org.json.JSONObject r1 = r1.getJSONObject(r2)     // Catch:{ JSONException -> 0x00d4 }
            n.k r2 = new n.k     // Catch:{ JSONException -> 0x00d4 }
            r2.<init>()     // Catch:{ JSONException -> 0x00d4 }
            android.content.Context r3 = r7.f13041i     // Catch:{ JSONException -> 0x00d4 }
            android.widget.TextView r5 = r8.f13047e     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r6 = r1.optString(r0)     // Catch:{ JSONException -> 0x00d4 }
            boolean r6 = b.c.o(r6)     // Catch:{ JSONException -> 0x00d4 }
            if (r6 != 0) goto L_0x007e
        L_0x0079:
            java.lang.String r0 = r1.optString(r0)     // Catch:{ JSONException -> 0x00d4 }
            goto L_0x0081
        L_0x007e:
            java.lang.String r0 = "GroupName"
            goto L_0x0079
        L_0x0081:
            r2.l(r3, r5, r0)     // Catch:{ JSONException -> 0x00d4 }
            android.widget.ImageView r0 = r8.f13050h     // Catch:{ JSONException -> 0x00d4 }
            r0.setVisibility(r4)     // Catch:{ JSONException -> 0x00d4 }
            r7.J(r8, r1)     // Catch:{ JSONException -> 0x00d4 }
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = r7.f13042j     // Catch:{ JSONException -> 0x00d4 }
            org.json.JSONArray r1 = r7.f13040h     // Catch:{ JSONException -> 0x00d4 }
            org.json.JSONObject r9 = r1.getJSONObject(r9)     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r1 = "CustomGroupId"
            java.lang.String r2 = ""
            java.lang.String r9 = r9.optString(r1, r2)     // Catch:{ JSONException -> 0x00d4 }
            int r9 = r0.getPurposeConsentLocal(r9)     // Catch:{ JSONException -> 0x00d4 }
            r0 = 1
            if (r9 != r0) goto L_0x00a8
            p.b r9 = r7.f13043k     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r9 = r9.f13266b     // Catch:{ JSONException -> 0x00d4 }
            goto L_0x00ac
        L_0x00a8:
            p.b r9 = r7.f13043k     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r9 = r9.f13267c     // Catch:{ JSONException -> 0x00d4 }
        L_0x00ac:
            android.widget.TextView r0 = r8.f13046d     // Catch:{ JSONException -> 0x00d4 }
            r0.setText(r9)     // Catch:{ JSONException -> 0x00d4 }
            n.d r9 = new n.d     // Catch:{ JSONException -> 0x00d4 }
            r9.<init>()     // Catch:{ JSONException -> 0x00d4 }
            p.c r0 = r7.f13044l     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r0 = r0.k()     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r9 = r9.c(r0)     // Catch:{ JSONException -> 0x00d4 }
            p.c r0 = r7.f13044l     // Catch:{ JSONException -> 0x00d4 }
            java.lang.String r0 = r0.r()     // Catch:{ JSONException -> 0x00d4 }
            I(r8, r0, r9)     // Catch:{ JSONException -> 0x00d4 }
            android.view.View r0 = r8.itemView     // Catch:{ JSONException -> 0x00d4 }
            o.h r1 = new o.h     // Catch:{ JSONException -> 0x00d4 }
            r1.<init>(r7, r8, r9)     // Catch:{ JSONException -> 0x00d4 }
            r0.setOnFocusChangeListener(r1)     // Catch:{ JSONException -> 0x00d4 }
            goto L_0x00f0
        L_0x00d4:
            r9 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error while rendering subgroup "
            r0.append(r1)
            java.lang.String r9 = r9.getMessage()
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r0 = 6
            java.lang.String r1 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r9)
        L_0x00f0:
            android.view.View r9 = r8.itemView
            o.i r0 = new o.i
            r0.<init>(r7, r8)
            r9.setOnKeyListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.j.onBindViewHolder(o.j$b, int):void");
    }

    public final void J(@NonNull b bVar, @NonNull JSONObject jSONObject) {
        try {
            k kVar = new k();
            c cVar = this.f13044l;
            String f10 = kVar.f(cVar.f13294g, this.f13038f, jSONObject, cVar.f13293f, cVar.f13292e);
            if (!b.c.o(f10)) {
                bVar.f13048f.setText(f10);
                bVar.f13048f.setVisibility(0);
                return;
            }
            bVar.f13048f.setVisibility(8);
        } catch (JSONException e10) {
            String str = this.f13045m;
            OTLogger.a(6, str, "Error on displaying vendor count on TV pc details page. Error = " + e10.getMessage());
        }
    }

    public int getItemCount() {
        JSONArray jSONArray = this.f13040h;
        if (jSONArray != null) {
            return jSONArray.length();
        }
        return 0;
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(this.f13041i).inflate(e.ot_pc_groupitem_tv, viewGroup, false));
    }
}
