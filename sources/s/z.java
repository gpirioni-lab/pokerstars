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
import fd.e;
import java.util.ArrayList;
import java.util.Objects;
import m.b;
import n.k;
import org.json.JSONException;
import r.a0;
import r.b0;
import r.x;
import u.n1;

public class z extends RecyclerView.h<a> implements l.a {

    /* renamed from: f  reason: collision with root package name */
    public final l.a f14571f;

    /* renamed from: g  reason: collision with root package name */
    public String f14572g;

    /* renamed from: h  reason: collision with root package name */
    public Context f14573h;

    /* renamed from: i  reason: collision with root package name */
    public String f14574i;

    /* renamed from: j  reason: collision with root package name */
    public String f14575j;

    /* renamed from: k  reason: collision with root package name */
    public c0 f14576k;

    /* renamed from: l  reason: collision with root package name */
    public ArrayList<b> f14577l;

    /* renamed from: m  reason: collision with root package name */
    public b0 f14578m;

    /* renamed from: n  reason: collision with root package name */
    public a0 f14579n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f14580o;

    /* renamed from: p  reason: collision with root package name */
    public OTConfiguration f14581p;

    /* renamed from: q  reason: collision with root package name */
    public x f14582q;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14583d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f14584e;

        /* renamed from: f  reason: collision with root package name */
        public LinearLayout f14585f;

        public a(View view) {
            super(view);
            this.f14584e = (TextView) view.findViewById(d.item_title);
            this.f14583d = (TextView) view.findViewById(d.item_status);
            this.f14585f = (LinearLayout) view.findViewById(d.H2);
        }
    }

    public z(@NonNull Context context, @NonNull ArrayList<b> arrayList, @NonNull String str, @NonNull String str2, x xVar, @NonNull String str3, @NonNull l.a aVar, @NonNull c0 c0Var, boolean z10, @NonNull OTConfiguration oTConfiguration) {
        this.f14573h = context;
        this.f14577l = arrayList;
        this.f14575j = str;
        this.f14574i = str2;
        this.f14572g = str3;
        this.f14582q = xVar;
        this.f14571f = aVar;
        this.f14576k = c0Var;
        this.f14580o = z10;
        try {
            this.f14578m = new b0(context);
            this.f14579n = this.f14578m.c(this.f14576k, k.b(this.f14573h, oTConfiguration));
        } catch (JSONException e10) {
            OTLogger.f("OneTrust", "error in parsing ucp data " + e10.getMessage());
        }
        this.f14581p = oTConfiguration;
    }

    /* access modifiers changed from: private */
    public void G(n1 n1Var, a aVar, View view) {
        if (!n1Var.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("CUSTOM_PREF_ARRAY", this.f14577l);
            bundle.putString("ITEM_LABEL", this.f14575j);
            bundle.putString("ITEM_DESC", this.f14574i);
            bundle.putInt("ITEM_POSITION", aVar.getAdapterPosition());
            bundle.putString("DESC_TEXT_COLOR", this.f14572g);
            bundle.putString("TITLE_TEXT_COLOR", (String) null);
            bundle.putBoolean("PURPOSE_TOGGLE_STATE", this.f14580o);
            n1Var.setArguments(bundle);
            n1Var.f15235j0 = this.f14576k;
            n1Var.Y = this.f14571f;
            s sVar = (s) this.f14573h;
            Objects.requireNonNull(sVar);
            n1Var.show(sVar.getSupportFragmentManager(), OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        }
    }

    public void F(a aVar) {
        b bVar = this.f14577l.get(aVar.getAdapterPosition());
        String str = this.f14582q.f14146t.f14001c;
        String str2 = this.f14572g;
        if (c.o(str)) {
            str = str2;
        }
        TextView textView = aVar.f14584e;
        String str3 = bVar.f12139b;
        if (str3 != null) {
            textView.setText(str3);
        }
        if (str != null) {
            textView.setTextColor(Color.parseColor(str));
        }
        TextView textView2 = aVar.f14584e;
        r.c cVar = this.f14582q.f14138l;
        if (!c.o(cVar.f13999a.f14060b)) {
            textView2.setTextSize(Float.parseFloat(cVar.f13999a.f14060b));
        }
        TextView textView3 = aVar.f14583d;
        String str4 = this.f14579n.f13985b;
        if (str4 != null) {
            textView3.setText(str4);
        }
        if (str != null) {
            textView3.setTextColor(Color.parseColor(str));
        }
        TextView textView4 = aVar.f14583d;
        r.c cVar2 = this.f14582q.f14138l;
        if (!c.o(cVar2.f13999a.f14060b)) {
            textView4.setTextSize(Float.parseFloat(cVar2.f13999a.f14060b));
        }
        String str5 = this.f14582q.f14133g;
        String str6 = this.f14572g;
        if (c.o(str5)) {
            str5 = str6;
        }
        if (str5 != null) {
            n.d.e(aVar.f14583d, str5);
        }
        OTConfiguration oTConfiguration = this.f14581p;
        n1 n1Var = new n1();
        Bundle bundle = new Bundle();
        bundle.putString(OTFragmentTags.FRAGMENT_TAG, OTFragmentTags.OT_CONSENT_PREF_OPTION_FRAGMENT_TAG);
        n1Var.setArguments(bundle);
        n1Var.f15240o0 = oTConfiguration;
        aVar.f14585f.setOnClickListener(new y(this, n1Var, aVar));
    }

    public void a(int i10) {
        l.a aVar = this.f14571f;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public int getItemCount() {
        return this.f14577l.size();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        F((a) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_uc_purposes_item_list, viewGroup, false));
    }
}
