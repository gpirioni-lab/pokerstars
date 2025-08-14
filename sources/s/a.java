package s;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import fd.d;
import fd.e;
import n.k;
import org.json.JSONArray;
import r.c0;
import r.m;
import v.c;

public class a extends RecyclerView.h<C0198a> {

    /* renamed from: f  reason: collision with root package name */
    public final OTConfiguration f14279f;

    /* renamed from: g  reason: collision with root package name */
    public final String f14280g;

    /* renamed from: h  reason: collision with root package name */
    public final int f14281h;

    /* renamed from: i  reason: collision with root package name */
    public final c0 f14282i;

    /* renamed from: j  reason: collision with root package name */
    public final String f14283j;

    /* renamed from: k  reason: collision with root package name */
    public final Context f14284k;

    /* renamed from: l  reason: collision with root package name */
    public final c f14285l;

    /* renamed from: m  reason: collision with root package name */
    public JSONArray f14286m;

    /* renamed from: n  reason: collision with root package name */
    public String f14287n;

    /* renamed from: o  reason: collision with root package name */
    public c0 f14288o;

    /* renamed from: p  reason: collision with root package name */
    public String f14289p;

    /* renamed from: s.a$a  reason: collision with other inner class name */
    public static class C0198a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f14290d;

        /* renamed from: e  reason: collision with root package name */
        public final TextView f14291e;

        /* renamed from: f  reason: collision with root package name */
        public final TextView f14292f;

        /* renamed from: g  reason: collision with root package name */
        public final TextView f14293g;

        public C0198a(View view) {
            super(view);
            this.f14290d = (TextView) view.findViewById(d.vd_purpose_item);
            this.f14291e = (TextView) view.findViewById(d.general_vendor_description);
            this.f14292f = (TextView) view.findViewById(d.general_vendor_sdk_list_title);
            this.f14293g = (TextView) view.findViewById(d.view_powered_by_logo);
        }
    }

    public a(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull String str, @Nullable c0 c0Var, @Nullable OTConfiguration oTConfiguration, @NonNull String str2, @Nullable String str3, @NonNull OTConfiguration oTConfiguration2, int i10, @NonNull c0 c0Var2, @Nullable String str4, @NonNull c cVar) {
        this.f14284k = context;
        this.f14286m = jSONArray;
        this.f14287n = str;
        this.f14288o = c0Var;
        this.f14279f = oTConfiguration;
        this.f14289p = str2;
        this.f14280g = str3;
        this.f14281h = i10;
        this.f14282i = c0Var2;
        this.f14283j = str4;
        this.f14285l = cVar;
    }

    public final void E(@NonNull r.c cVar, @NonNull TextView textView) {
        if (!b.c.o(cVar.f13999a.f14060b)) {
            textView.setTextSize(Float.parseFloat(cVar.f13999a.f14060b));
        }
    }

    public final void F(@NonNull C0198a aVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        E(this.f14288o.f14011g, aVar.f14290d);
        if (!b.c.o(this.f14288o.f14011g.f14000b)) {
            aVar.f14290d.setTextAlignment(Integer.parseInt(this.f14288o.f14011g.f14000b));
        }
        m mVar = this.f14288o.f14011g.f13999a;
        TextView textView = aVar.f14290d;
        OTConfiguration oTConfiguration = this.f14279f;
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
        return this.f14286m.length() + 3;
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
        String str;
        C0198a aVar = (C0198a) f0Var;
        aVar.setIsRecyclable(false);
        try {
            if (i10 == this.f14286m.length() + 2) {
                aVar.f14290d.setVisibility(8);
                aVar.f14292f.setVisibility(8);
                aVar.f14291e.setVisibility(8);
                this.f14285l.d(aVar.f14293g, this.f14279f);
            } else if (i10 > 1) {
                if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.f14289p)) {
                    str = "Name";
                } else {
                    str = AppMeasurementSdk.ConditionalUserProperty.NAME;
                }
                aVar.f14290d.setText(this.f14286m.getJSONObject(i10 - 2).getString(str));
                aVar.f14290d.setTextColor(Color.parseColor(this.f14287n));
                TextView textView3 = aVar.f14290d;
                String str2 = this.f14287n;
                for (Drawable drawable : textView3.getCompoundDrawablesRelative()) {
                    if (drawable != null) {
                        drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str2), PorterDuff.Mode.SRC_IN));
                    }
                }
                if (this.f14288o != null) {
                    F(aVar);
                }
            } else {
                if (i10 == 0) {
                    aVar.f14290d.setVisibility(8);
                    aVar.f14292f.setVisibility(8);
                    aVar.f14293g.setVisibility(8);
                    if (!b.c.o(this.f14283j)) {
                        aVar.f14291e.setVisibility(0);
                        new k().l(this.f14284k, aVar.f14291e, this.f14283j);
                        aVar.f14291e.setTextColor(Color.parseColor(this.f14287n));
                        m mVar = this.f14282i.f14011g.f13999a;
                        TextView textView4 = aVar.f14291e;
                        OTConfiguration oTConfiguration = this.f14279f;
                        String str3 = mVar.f14062d;
                        if (b.c.o(str3) || oTConfiguration == null || (otTypeFaceMap2 = oTConfiguration.getOtTypeFaceMap(str3)) == null) {
                            int i11 = mVar.f14061c;
                            if (i11 == -1 && (typeface4 = textView4.getTypeface()) != null) {
                                i11 = typeface4.getStyle();
                            }
                            if (!b.c.o(mVar.f14059a)) {
                                typeface3 = Typeface.create(mVar.f14059a, i11);
                            } else {
                                typeface3 = Typeface.create(textView4.getTypeface(), i11);
                            }
                            textView4.setTypeface(typeface3);
                        } else {
                            textView4.setTypeface(otTypeFaceMap2);
                        }
                        r.c cVar2 = this.f14282i.f14011g;
                        TextView textView5 = aVar.f14291e;
                        if (!b.c.o(cVar2.f14000b)) {
                            textView5.setTextAlignment(Integer.parseInt(cVar2.f14000b));
                        }
                        cVar = this.f14282i.f14011g;
                        textView2 = aVar.f14291e;
                    } else {
                        textView = aVar.f14291e;
                        textView.setVisibility(8);
                        return;
                    }
                } else if (i10 == 1) {
                    aVar.f14290d.setVisibility(8);
                    aVar.f14291e.setVisibility(8);
                    aVar.f14293g.setVisibility(8);
                    if (!b.c.o(this.f14280g)) {
                        aVar.f14292f.setVisibility(0);
                        aVar.f14292f.setText(this.f14280g);
                        aVar.f14292f.setTextColor(this.f14281h);
                        n0.w0(aVar.f14292f, true);
                        m mVar2 = this.f14282i.f14010f.f13999a;
                        TextView textView6 = aVar.f14292f;
                        OTConfiguration oTConfiguration2 = this.f14279f;
                        String str4 = mVar2.f14062d;
                        if (b.c.o(str4) || oTConfiguration2 == null || (otTypeFaceMap = oTConfiguration2.getOtTypeFaceMap(str4)) == null) {
                            int i12 = mVar2.f14061c;
                            if (i12 == -1 && (typeface2 = textView6.getTypeface()) != null) {
                                i12 = typeface2.getStyle();
                            }
                            if (!b.c.o(mVar2.f14059a)) {
                                typeface = Typeface.create(mVar2.f14059a, i12);
                            } else {
                                typeface = Typeface.create(textView6.getTypeface(), i12);
                            }
                            textView6.setTypeface(typeface);
                        } else {
                            textView6.setTypeface(otTypeFaceMap);
                        }
                        r.c cVar3 = this.f14282i.f14010f;
                        TextView textView7 = aVar.f14292f;
                        if (!b.c.o(cVar3.f14000b)) {
                            textView7.setTextAlignment(Integer.parseInt(cVar3.f14000b));
                        }
                        cVar = this.f14282i.f14010f;
                        textView2 = aVar.f14292f;
                    } else {
                        textView = aVar.f14292f;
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
        return new C0198a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_general_vendor_details_purpose_item, viewGroup, false));
    }
}
