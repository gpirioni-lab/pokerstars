package s;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import e.c0;
import fd.d;
import java.util.ArrayList;
import m.b;
import m.c;
import m.e;
import r.a0;

public class x extends RecyclerView.h<a> implements l.a {

    /* renamed from: f  reason: collision with root package name */
    public final l.a f14552f;

    /* renamed from: g  reason: collision with root package name */
    public String f14553g;

    /* renamed from: h  reason: collision with root package name */
    public String f14554h;

    /* renamed from: i  reason: collision with root package name */
    public Context f14555i;

    /* renamed from: j  reason: collision with root package name */
    public String f14556j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList<c> f14557k;

    /* renamed from: l  reason: collision with root package name */
    public a0 f14558l;

    /* renamed from: m  reason: collision with root package name */
    public c0 f14559m;

    /* renamed from: n  reason: collision with root package name */
    public OTConfiguration f14560n = null;

    /* renamed from: o  reason: collision with root package name */
    public r.x f14561o;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14562d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f14563e;

        /* renamed from: f  reason: collision with root package name */
        public SwitchCompat f14564f;

        /* renamed from: g  reason: collision with root package name */
        public RecyclerView f14565g;

        /* renamed from: h  reason: collision with root package name */
        public RecyclerView f14566h;

        /* renamed from: i  reason: collision with root package name */
        public View f14567i;

        public a(View view) {
            super(view);
            this.f14563e = (TextView) view.findViewById(d.purpose_name);
            this.f14562d = (TextView) view.findViewById(d.purpose_description);
            this.f14566h = (RecyclerView) view.findViewById(d.consent_preferences_list_child);
            this.f14565g = (RecyclerView) view.findViewById(d.consent_preferences_list_topic);
            this.f14564f = (SwitchCompat) view.findViewById(d.purpose_toggle);
            this.f14567i = view.findViewById(d.purpose_divider);
        }
    }

    public x(@NonNull Context context, @NonNull a0 a0Var, r.x xVar, @NonNull String str, @NonNull l.a aVar, @NonNull c0 c0Var, @NonNull OTConfiguration oTConfiguration) {
        this.f14555i = context;
        this.f14558l = a0Var;
        this.f14561o = xVar;
        this.f14557k = a0Var.a();
        this.f14556j = str;
        this.f14552f = aVar;
        this.f14559m = c0Var;
    }

    /* access modifiers changed from: private */
    public void H(c cVar, a aVar, int i10, View view) {
        this.f14559m.h(cVar.f12144a, aVar.f14564f.isChecked());
        if (aVar.f14564f.isChecked()) {
            K(aVar.f14564f);
            this.f14557k.get(i10).f12154k = "ACTIVE";
            J(aVar, cVar, true);
            return;
        }
        G(aVar.f14564f);
        this.f14557k.get(i10).f12154k = "OPT_OUT";
        J(aVar, cVar, false);
        ArrayList<e> arrayList = cVar.f12152i;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            ArrayList<m.d> arrayList2 = arrayList.get(i11).f12168b;
            for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                arrayList2.get(i12).f12162h = "OPT_OUT";
            }
        }
        ArrayList<b> arrayList3 = cVar.f12153j;
        for (int i13 = 0; i13 < arrayList3.size(); i13++) {
            ArrayList<m.d> arrayList4 = arrayList3.get(i13).f12143f;
            for (int i14 = 0; i14 < arrayList4.size(); i14++) {
                arrayList4.get(i14).f12162h = "OPT_OUT";
            }
        }
    }

    public final void F(@NonNull TextView textView, @NonNull r.c cVar, @NonNull String str) {
        String str2 = cVar.f14001c;
        if (b.c.o(str2)) {
            str2 = this.f14556j;
        }
        textView.setTextColor(Color.parseColor(str2));
        textView.setText(str);
        if (!b.c.o(cVar.f13999a.f14060b)) {
            textView.setTextSize(Float.parseFloat(cVar.f13999a.f14060b));
        }
    }

    public final void G(@NonNull SwitchCompat switchCompat) {
        Drawable drawable;
        int i10;
        switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(this.f14555i, fd.a.light_greyOT));
        if (!b.c.o(this.f14561o.f14130d)) {
            drawable = switchCompat.getThumbDrawable();
            i10 = Color.parseColor(this.f14561o.f14130d);
        } else {
            drawable = switchCompat.getThumbDrawable();
            i10 = androidx.core.content.a.getColor(this.f14555i, fd.a.contentTextColorOT);
        }
        drawable.setTint(i10);
    }

    public void I(a aVar) {
        int adapterPosition = aVar.getAdapterPosition();
        c cVar = this.f14557k.get(adapterPosition);
        boolean z10 = true;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(aVar.f14566h.getContext(), 1, false);
        linearLayoutManager.setInitialPrefetchItemCount(cVar.f12153j.size());
        aVar.f14566h.setLayoutManager(linearLayoutManager);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(aVar.f14565g.getContext(), 1, false);
        linearLayoutManager2.setInitialPrefetchItemCount(cVar.f12152i.size());
        aVar.f14565g.setLayoutManager(linearLayoutManager2);
        if (!b.c.o(cVar.f12145b)) {
            this.f14553g = cVar.f12145b;
        }
        if (!b.c.o(cVar.f12146c)) {
            this.f14554h = cVar.f12146c;
        }
        OTLogger.a(3, "OTConsentPreferencesAdapter", "error in setting subgroup consent parent " + cVar.f12152i.size());
        aVar.f14566h.setRecycledViewPool((RecyclerView.v) null);
        aVar.f14565g.setRecycledViewPool((RecyclerView.v) null);
        if (this.f14559m.u(cVar.f12144a) != 1) {
            z10 = false;
        }
        aVar.f14564f.setChecked(z10);
        String str = this.f14561o.f14128b;
        if (!b.c.o(str)) {
            aVar.f14567i.setBackgroundColor(Color.parseColor(str));
        }
        if (z10) {
            K(aVar.f14564f);
        } else {
            G(aVar.f14564f);
        }
        F(aVar.f14563e, this.f14561o.f14146t, this.f14553g);
        F(aVar.f14562d, this.f14561o.f14146t, this.f14554h);
        TextView textView = aVar.f14562d;
        r.c cVar2 = this.f14561o.f14138l;
        if (!b.c.o(cVar2.f13999a.f14060b)) {
            textView.setTextSize(Float.parseFloat(cVar2.f13999a.f14060b));
        }
        aVar.f14564f.setOnClickListener(new w(this, cVar, aVar, adapterPosition));
        J(aVar, cVar, aVar.f14564f.isChecked());
    }

    public final void J(a aVar, c cVar, boolean z10) {
        a aVar2 = aVar;
        c cVar2 = cVar;
        f0 f0Var = new f0(this.f14555i, cVar2.f12152i, this.f14553g, this.f14554h, this.f14561o, this.f14556j, this.f14552f, this.f14559m, z10, this.f14560n);
        z zVar = new z(this.f14555i, cVar2.f12153j, this.f14553g, this.f14554h, this.f14561o, this.f14556j, this.f14552f, this.f14559m, z10, this.f14560n);
        aVar2.f14565g.setAdapter(f0Var);
        aVar2.f14566h.setAdapter(zVar);
    }

    public final void K(@NonNull SwitchCompat switchCompat) {
        Drawable drawable;
        int i10;
        switchCompat.getTrackDrawable().setTint(androidx.core.content.a.getColor(this.f14555i, fd.a.light_greyOT));
        if (!b.c.o(this.f14561o.f14129c)) {
            drawable = switchCompat.getThumbDrawable();
            i10 = Color.parseColor(this.f14561o.f14129c);
        } else {
            drawable = switchCompat.getThumbDrawable();
            i10 = androidx.core.content.a.getColor(this.f14555i, fd.a.colorPrimaryOT);
        }
        drawable.setTint(i10);
    }

    public void a(int i10) {
        l.a aVar = this.f14552f;
        if (aVar != null) {
            aVar.a(i10);
        }
    }

    public int getItemCount() {
        return this.f14557k.size();
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        I((a) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(fd.e.ot_uc_purposes_list, viewGroup, false));
    }
}
