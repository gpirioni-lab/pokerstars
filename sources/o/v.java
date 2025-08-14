package o;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import fd.d;
import fd.e;
import org.json.JSONArray;

public class v extends RecyclerView.h<a> {

    /* renamed from: f  reason: collision with root package name */
    public JSONArray f13104f;

    /* renamed from: g  reason: collision with root package name */
    public String f13105g;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public TextView f13106d;

        public a(View view) {
            super(view);
            this.f13106d = (TextView) view.findViewById(d.tv_vd_purpose_item);
        }
    }

    public v(@NonNull JSONArray jSONArray, @NonNull String str) {
        this.f13104f = jSONArray;
        this.f13105g = str;
    }

    public int getItemCount() {
        return this.f13104f.length();
    }

    public void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        a aVar = (a) f0Var;
        aVar.setIsRecyclable(false);
        try {
            aVar.f13106d.setText(this.f13104f.getJSONObject(aVar.getAdapterPosition()).getString(AppMeasurementSdk.ConditionalUserProperty.NAME));
            aVar.f13106d.setTextColor(Color.parseColor(this.f13105g));
            TextView textView = aVar.f13106d;
            String str = this.f13105g;
            for (Drawable drawable : textView.getCompoundDrawables()) {
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(Color.parseColor(str), PorterDuff.Mode.SRC_IN));
                }
            }
        } catch (Exception e10) {
            OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e10.getMessage());
        }
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_tv_vendor_details_purpose_item, viewGroup, false));
    }
}
