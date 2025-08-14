package s;

import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.s;
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import e.c0;
import fd.d;
import java.util.ArrayList;
import java.util.Objects;
import m.e;
import n.k;
import org.json.JSONException;
import r.a0;
import r.b0;
import r.x;
import u.n1;

public class f0 extends RecyclerView.h<a> implements l.a {

    /* renamed from: f  reason: collision with root package name */
    public String f14345f;

    /* renamed from: g  reason: collision with root package name */
    public Context f14346g;

    /* renamed from: h  reason: collision with root package name */
    public String f14347h;

    /* renamed from: i  reason: collision with root package name */
    public String f14348i;

    /* renamed from: j  reason: collision with root package name */
    public ArrayList<e> f14349j;

    /* renamed from: k  reason: collision with root package name */
    public final l.a f14350k;

    /* renamed from: l  reason: collision with root package name */
    public c0 f14351l;

    /* renamed from: m  reason: collision with root package name */
    public b0 f14352m;

    /* renamed from: n  reason: collision with root package name */
    public a0 f14353n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f14354o;

    /* renamed from: p  reason: collision with root package name */
    public OTConfiguration f14355p;

    /* renamed from: q  reason: collision with root package name */
    public x f14356q;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14357d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f14358e;

        /* renamed from: f  reason: collision with root package name */
        public LinearLayout f14359f;

        public a(View view) {
            super(view);
            this.f14358e = (TextView) view.findViewById(d.item_title);
            this.f14357d = (TextView) view.findViewById(d.item_status);
            this.f14359f = (LinearLayout) view.findViewById(d.H2);
        }
    }

    public f0(@NonNull Context context, @NonNull ArrayList<e> arrayList, @NonNull String str, @NonNull String str2, x xVar, @NonNull String str3, @NonNull l.a aVar, @NonNull c0 c0Var, boolean z10, OTConfiguration oTConfiguration) {
        this.f14346g = context;
        this.f14349j = arrayList;
        this.f14348i = str;
        this.f14347h = str2;
        this.f14345f = str3;
        this.f14356q = xVar;
        this.f14350k = aVar;
        this.f14351l = c0Var;
        this.f14354o = z10;
        try {
            this.f14352m = new b0(context);
            this.f14353n = this.f14352m.c(this.f14351l, k.b(this.f14346g, oTConfiguration));
        } catch (JSONException e10) {
            OTLogger.f("OneTrust", "error in parsing ucp data " + e10.getMessage());
        }
        this.f14355p = oTConfiguration;
    }

    /* access modifiers changed from: private */
    public void G(n1 n1Var, a aVar, View view) {
        if (!n1Var.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("TOPIC_PREF_ARRAY", this.f14349j);
            bundle.putString("ITEM_LABEL", this.f14348i);
            bundle.putString("ITEM_DESC", this.f14347h);
            bundle.putInt("ITEM_POSITION", aVar.getAdapterPosition());
            bundle.putString("DESC_TEXT_COLOR", this.f14345f);
            bundle.putString("TITLE_TEXT_COLOR", this.f14345f);
            bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.f14354o);
            n1Var.setArguments(bundle);
            n1Var.f15235j0 = this.f14351l;
            n1Var.Y = this.f14350k;
            s sVar = (s) this.f14346g;
            Objects.requireNonNull(sVar);
            n1Var.show(sVar.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
        }
    }

    public void F(a aVar) {
        e eVar = this.f14349j.get(aVar.getAdapterPosition());
        String str = this.f14356q.f14146t.f14001c;
        String str2 = this.f14345f;
        if (c.o(str)) {
            str = str2;
        }
        TextView textView = aVar.f14358e;
        String str3 = eVar.f12167a;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.f14358e;
        r.c cVar = this.f14356q.f14138l;
        if (!c.o(cVar.f13999a.f14060b)) {
            textView2.setTextSize(Float.parseFloat(cVar.f13999a.f14060b));
        }
        TextView textView3 = aVar.f14357d;
        String str4 = this.f14353n.f13985b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.f14357d;
        r.c cVar2 = this.f14356q.f14138l;
        if (!c.o(cVar2.f13999a.f14060b)) {
            textView4.setTextSize(Float.parseFloat(cVar2.f13999a.f14060b));
        }
        String str5 = this.f14356q.f14133g;
        String str6 = this.f14345f;
        if (c.o(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            n.d.e(aVar.f14357d, str5);
        }
        OTConfiguration oTConfiguration = this.f14355p;
        n1 n1Var = new n1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_FRAGMENT_TAG);
        n1Var.setArguments(bundle);
        n1Var.f15240o0 = oTConfiguration;
        aVar.f14359f.setOnClickListener(new e0(this, n1Var, aVar));
    }

    public void a(int i10) {
        l.a aVar = this.f14350k;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public int getItemCount() {
        return this.f14349j.size();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        F((a) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_uc_purposes_item_list, viewGroup, false));
    }
}
