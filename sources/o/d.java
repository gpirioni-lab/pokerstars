package o;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import fd.e;
import n.k;
import org.json.JSONArray;

public class d extends RecyclerView.h<a> {

    /* renamed from: f  reason: collision with root package name */
    public final Context f12999f;

    /* renamed from: g  reason: collision with root package name */
    public final JSONArray f13000g;

    /* renamed from: h  reason: collision with root package name */
    public final String f13001h;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f13002d;

        /* renamed from: e  reason: collision with root package name */
        public final RelativeLayout f13003e;

        /* renamed from: f  reason: collision with root package name */
        public final View f13004f;

        public a(View view) {
            super(view);
            this.f13002d = (TextView) view.findViewById(fd.d.iab_illustration_purpose_item);
            this.f13003e = (RelativeLayout) view.findViewById(fd.d.iab_illustration_item_header);
            this.f13004f = view.findViewById(fd.d.iab_illustration_purpose_item_divider);
        }
    }

    public d(@NonNull Context context, @NonNull JSONArray jSONArray, @NonNull String str) {
        this.f12999f = context;
        this.f13000g = jSONArray;
        this.f13001h = str;
    }

    public int getItemCount() {
        return this.f13000g.length();
    }

    public void onBindViewHolder(@NonNull RecyclerView.f0 f0Var, int i10) {
        a aVar = (a) f0Var;
        aVar.setIsRecyclable(false);
        if (i10 == 0) {
            try {
                aVar.f13004f.setVisibility(8);
            } catch (Exception e10) {
                OTLogger.a(6, "OneTrust", "error while rendering purpose items in Vendor detail screen " + e10.getMessage());
                return;
            }
        }
        aVar.f13003e.setVisibility(0);
        new k().l(this.f12999f, aVar.f13002d, this.f13000g.getString(i10));
        aVar.f13002d.setTextColor(Color.parseColor(this.f13001h));
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_iab_illustration_details_purpose_tv_item, viewGroup, false));
    }
}
