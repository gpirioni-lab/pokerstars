package s;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import fd.d;
import fd.e;
import n.k;
import org.json.JSONArray;
import r.c0;
import r.m;
import v.c;

public class b extends RecyclerView.h<a> {

    /* renamed from: f  reason: collision with root package name */
    public final OTConfiguration f14296f;

    /* renamed from: g  reason: collision with root package name */
    public final String f14297g;

    /* renamed from: h  reason: collision with root package name */
    public final int f14298h;

    /* renamed from: i  reason: collision with root package name */
    public final c0 f14299i;

    /* renamed from: j  reason: collision with root package name */
    public final String f14300j;

    /* renamed from: k  reason: collision with root package name */
    public final Context f14301k;

    /* renamed from: l  reason: collision with root package name */
    public final c f14302l;

    /* renamed from: m  reason: collision with root package name */
    public final JSONArray f14303m;

    /* renamed from: n  reason: collision with root package name */
    public final String f14304n;

    /* renamed from: o  reason: collision with root package name */
    public final c0 f14305o;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f14306d;

        /* renamed from: e  reason: collision with root package name */
        public final RelativeLayout f14307e;

        /* renamed from: f  reason: collision with root package name */
        public final View f14308f;

        /* renamed from: g  reason: collision with root package name */
        public final TextView f14309g;

        /* renamed from: h  reason: collision with root package name */
        public final TextView f14310h;

        /* renamed from: i  reason: collision with root package name */
        public final TextView f14311i;

        public a(View view) {
            super(view);
            this.f14306d = (TextView) view.findViewById(d.iab_illustration_purpose_item);
            this.f14307e = (RelativeLayout) view.findViewById(d.iab_illustration_item_header);
            this.f14308f = view.findViewById(d.iab_illustration_purpose_item_divider);
            this.f14309g = (TextView) view.findViewById(d.general_vendor_description);
            this.f14310h = (TextView) view.findViewById(d.general_vendor_sdk_list_title);
            this.f14311i = (TextView) view.findViewById(d.view_powered_by_logo);
        }
    }

    public b(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull String str, @Nullable c0 c0Var, @Nullable OTConfiguration oTConfiguration, @Nullable String str2, int i10, @NonNull c0 c0Var2, @Nullable String str3, @NonNull c cVar) {
        this.f14301k = context;
        this.f14303m = jSONArray;
        this.f14304n = str;
        this.f14305o = c0Var;
        this.f14296f = oTConfiguration;
        this.f14297g = str2;
        this.f14298h = i10;
        this.f14299i = c0Var2;
        this.f14300j = str3;
        this.f14302l = cVar;
    }

    public final void E(@NonNull r.c cVar, @NonNull TextView textView) {
        if (!b.c.o(cVar.f13999a.f14060b)) {
            textView.setTextSize(Float.parseFloat(cVar.f13999a.f14060b));
        }
    }

    public final void F(@NonNull a aVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        E(this.f14305o.f14011g, aVar.f14306d);
        if (!b.c.o(this.f14305o.f14011g.f14000b)) {
            aVar.f14306d.setTextAlignment(Integer.parseInt(this.f14305o.f14011g.f14000b));
        }
        m mVar = this.f14305o.f14011g.f13999a;
        TextView textView = aVar.f14306d;
        OTConfiguration oTConfiguration = this.f14296f;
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
            return;
        }
        textView.setTypeface(otTypeFaceMap);
    }

    public int getItemCount() {
        return this.f14303m.length() + 3;
    }

    public void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        TextView textView;
        r.c cVar;
        TextView textView2;
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        Typeface typeface3;
        Typeface typeface4;
        Typeface otTypeFaceMap2;
        a aVar = (a) f0Var;
        aVar.setIsRecyclable(false);
        try {
            if (i10 == this.f14303m.length() + 2) {
                aVar.f14306d.setVisibility(8);
                aVar.f14310h.setVisibility(8);
                aVar.f14309g.setVisibility(8);
                this.f14302l.d(aVar.f14311i, this.f14296f);
            } else if (i10 > 1) {
                if (i10 == 2) {
                    aVar.f14308f.setVisibility(8);
                }
                aVar.f14307e.setVisibility(0);
                new k().l(this.f14301k, aVar.f14306d, this.f14303m.getString(i10 - 2));
                aVar.f14306d.setTextColor(Color.parseColor(this.f14304n));
                if (this.f14305o != null) {
                    F(aVar);
                }
            } else {
                if (i10 == 0) {
                    aVar.f14306d.setVisibility(8);
                    aVar.f14310h.setVisibility(8);
                    aVar.f14311i.setVisibility(8);
                    if (!b.c.o(this.f14300j)) {
                        aVar.f14309g.setVisibility(0);
                        new k().l(this.f14301k, aVar.f14309g, this.f14300j);
                        aVar.f14309g.setTextColor(Color.parseColor(this.f14304n));
                        m mVar = this.f14299i.f14011g.f13999a;
                        TextView textView3 = aVar.f14309g;
                        OTConfiguration oTConfiguration = this.f14296f;
                        String str = mVar.f14062d;
                        if (b.c.o(str) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str)) == null) {
                            int i11 = mVar.f14061c;
                            if (i11 == -1 && (typeface4 = textView3.getTypeface()) != null) {
                                i11 = typeface4.getStyle();
                            }
                            if (!b.c.o(mVar.f14059a)) {
                                typeface3 = Typeface.create(mVar.f14059a, i11);
                            } else {
                                typeface3 = Typeface.create(textView3.getTypeface(), i11);
                            }
                            textView3.setTypeface(typeface3);
                        } else {
                            textView3.setTypeface(otTypeFaceMap2);
                        }
                        r.c cVar2 = this.f14299i.f14011g;
                        TextView textView4 = aVar.f14309g;
                        if (!b.c.o(cVar2.f14000b)) {
                            textView4.setTextAlignment(Integer.parseInt(cVar2.f14000b));
                        }
                        cVar = this.f14299i.f14011g;
                        textView2 = aVar.f14309g;
                    } else {
                        textView = aVar.f14309g;
                        textView.setVisibility(8);
                        return;
                    }
                } else if (i10 == 1) {
                    aVar.f14306d.setVisibility(8);
                    aVar.f14309g.setVisibility(8);
                    aVar.f14311i.setVisibility(8);
                    if (!b.c.o(this.f14297g)) {
                        aVar.f14310h.setVisibility(0);
                        aVar.f14310h.setText(this.f14297g);
                        aVar.f14310h.setTextColor(this.f14298h);
                        n0.w0(aVar.f14310h, true);
                        m mVar2 = this.f14299i.f14010f.f13999a;
                        TextView textView5 = aVar.f14310h;
                        OTConfiguration oTConfiguration2 = this.f14296f;
                        String str2 = mVar2.f14062d;
                        if (b.c.o(str2) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str2)) == null) {
                            int i12 = mVar2.f14061c;
                            if (i12 == -1 && (typeface2 = textView5.getTypeface()) != null) {
                                i12 = typeface2.getStyle();
                            }
                            if (!b.c.o(mVar2.f14059a)) {
                                typeface = Typeface.create(mVar2.f14059a, i12);
                            } else {
                                typeface = Typeface.create(textView5.getTypeface(), i12);
                            }
                            textView5.setTypeface(typeface);
                        } else {
                            textView5.setTypeface(otTypeFaceMap);
                        }
                        r.c cVar3 = this.f14299i.f14010f;
                        TextView textView6 = aVar.f14310h;
                        if (!b.c.o(cVar3.f14000b)) {
                            textView6.setTextAlignment(Integer.parseInt(cVar3.f14000b));
                        }
                        cVar = this.f14299i.f14010f;
                        textView2 = aVar.f14310h;
                    } else {
                        textView = aVar.f14310h;
                        textView.setVisibility(8);
                        return;
                    }
                } else {
                    return;
                }
                E(cVar, textView2);
            }
        } catch (Exception e10) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e10.getMessage());
        }
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_iab_illustration_details_purpose_item, viewGroup, false));
    }
}
