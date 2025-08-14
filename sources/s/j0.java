package s;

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
import androidx.recyclerview.widget.RecyclerView;
import b.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import fd.d;
import fd.e;
import org.json.JSONArray;
import org.json.JSONObject;
import r.c0;
import r.m;

public class j0 extends RecyclerView.h<a> {

    /* renamed from: f  reason: collision with root package name */
    public final OTConfiguration f14416f;

    /* renamed from: g  reason: collision with root package name */
    public final String f14417g;

    /* renamed from: h  reason: collision with root package name */
    public JSONArray f14418h;

    /* renamed from: i  reason: collision with root package name */
    public JSONObject f14419i;

    /* renamed from: j  reason: collision with root package name */
    public String f14420j;

    /* renamed from: k  reason: collision with root package name */
    public c0 f14421k;

    /* renamed from: l  reason: collision with root package name */
    public String f14422l;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f14423d;

        public a(View view) {
            super(view);
            this.f14423d = (TextView) view.findViewById(d.vd_purpose_item);
        }
    }

    public j0(@NonNull JSONArray jSONArray, @NonNull String str, @Nullable c0 c0Var, @Nullable OTConfiguration oTConfiguration, @NonNull String str2, @Nullable JSONObject jSONObject, @Nullable String str3) {
        this.f14418h = jSONArray;
        this.f14419i = jSONObject;
        this.f14420j = str;
        this.f14421k = c0Var;
        this.f14416f = oTConfiguration;
        this.f14422l = str2;
        this.f14417g = str3;
    }

    @NonNull
    public final String E(@NonNull a aVar, @NonNull String str) {
        String string = this.f14418h.getJSONObject(aVar.getAdapterPosition()).getString(str);
        if (this.f14419i == null) {
            return string;
        }
        String optString = this.f14419i.optString(this.f14418h.getJSONObject(aVar.getAdapterPosition()).getString(TtmlNode.ATTR_ID));
        if (c.o(optString) || Integer.parseInt(optString) < 0) {
            return string;
        }
        return string + " (" + optString + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + this.f14417g + ")";
    }

    public final void F(@NonNull a aVar) {
        Typeface typeface;
        Typeface typeface2;
        Typeface otTypeFaceMap;
        if (!c.o(this.f14421k.f14011g.f13999a.f14060b)) {
            aVar.f14423d.setTextSize(Float.parseFloat(this.f14421k.f14011g.f13999a.f14060b));
        }
        if (!c.o(this.f14421k.f14011g.f14000b)) {
            aVar.f14423d.setTextAlignment(Integer.parseInt(this.f14421k.f14011g.f14000b));
        }
        m mVar = this.f14421k.f14011g.f13999a;
        TextView textView = aVar.f14423d;
        OTConfiguration oTConfiguration = this.f14416f;
        String str = mVar.f14062d;
        if (c.o(str) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str)) == null) {
            int i10 = mVar.f14061c;
            if (i10 == -1 && (typeface2 = textView.getTypeface()) != null) {
                i10 = typeface2.getStyle();
            }
            if (!c.o(mVar.f14059a)) {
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
        return this.f14418h.length();
    }

    public void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        String str;
        a aVar = (a) f0Var;
        aVar.setIsRecyclable(false);
        try {
            if (OTVendorListMode.GENERAL.equalsIgnoreCase(this.f14422l)) {
                str = "Name";
            } else {
                str = AppMeasurementSdk.ConditionalUserProperty.NAME;
            }
            aVar.f14423d.setText(E(aVar, str));
            aVar.f14423d.setTextColor(Color.parseColor(this.f14420j));
            TextView textView = aVar.f14423d;
            String str2 = this.f14420j;
            for (Drawable drawable : textView.getCompoundDrawablesRelative()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str2), PorterDuff.Mode.SRC_IN));
                }
            }
            if (this.f14421k != null) {
                F(aVar);
            }
        } catch (Exception e10) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e10.getMessage());
        }
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_vendor_details_purpose_item, viewGroup, false));
    }
}
