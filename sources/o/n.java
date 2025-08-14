package o;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import fd.d;
import fd.e;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import q.r;

public class n extends RecyclerView.h<b> {

    /* renamed from: f  reason: collision with root package name */
    public final a f13060f;

    /* renamed from: g  reason: collision with root package name */
    public JSONArray f13061g;

    /* renamed from: h  reason: collision with root package name */
    public String f13062h;

    /* renamed from: i  reason: collision with root package name */
    public List<String> f13063i;

    public interface a {
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f13064d;

        /* renamed from: e  reason: collision with root package name */
        public final CheckBox f13065e;

        /* renamed from: f  reason: collision with root package name */
        public final LinearLayout f13066f;

        /* renamed from: g  reason: collision with root package name */
        public CardView f13067g;

        public b(View view) {
            super(view);
            this.f13064d = (TextView) view.findViewById(d.ot_tv_filter_purpose);
            this.f13065e = (CheckBox) view.findViewById(d.ot_tv_filter_item_cb);
            this.f13066f = (LinearLayout) view.findViewById(d.ot_tv_filter_item_layout);
            this.f13067g = (CardView) view.findViewById(d.ot_tv_filter_item_card);
        }
    }

    public n(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull List<String> list, @NonNull a aVar) {
        new ArrayList();
        this.f13061g = jSONArray;
        this.f13062h = str;
        this.f13060f = aVar;
        this.f13063i = list;
    }

    /* access modifiers changed from: private */
    public void I(b bVar, String str, CompoundButton compoundButton, boolean z10) {
        String str2;
        if (!bVar.f13065e.isChecked()) {
            this.f13063i.remove(str);
            ((r) this.f13060f).R = this.f13063i;
            str2 = "Purposes Removed : " + str;
        } else if (!this.f13063i.contains(str)) {
            this.f13063i.add(str);
            ((r) this.f13060f).R = this.f13063i;
            str2 = "Purposes Added : " + str;
        } else {
            return;
        }
        OTLogger.a(4, "OneTrust", str2);
    }

    /* access modifiers changed from: private */
    public void J(b bVar, c cVar, String str, View view, boolean z10) {
        if (z10) {
            bVar.f13066f.setBackgroundColor(Color.parseColor(cVar.f13298k.f14151y.f14045i));
            bVar.f13064d.setTextColor(Color.parseColor(cVar.f13298k.f14151y.f14046j));
            G(bVar.f13065e, Color.parseColor(cVar.f13298k.f14151y.f14046j));
            bVar.f13067g.setCardElevation(6.0f);
            return;
        }
        bVar.f13066f.setBackgroundColor(Color.parseColor(str));
        bVar.f13064d.setTextColor(Color.parseColor(this.f13062h));
        G(bVar.f13065e, Color.parseColor(this.f13062h));
        bVar.f13067g.setCardElevation(1.0f);
    }

    public static /* synthetic */ boolean K(b bVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) != 21) {
            return false;
        }
        CheckBox checkBox = bVar.f13065e;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    public void G(@NonNull CheckBox checkBox, int i10) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{16842912}, new int[0]}, new int[]{i10, i10}));
    }

    public void H(b bVar) {
        boolean z10 = false;
        bVar.setIsRecyclable(false);
        try {
            c o10 = c.o();
            JSONObject jSONObject = this.f13061g.getJSONObject(bVar.getAdapterPosition());
            bVar.f13064d.setText(jSONObject.getString("GroupName"));
            String optString = jSONObject.optString("CustomGroupId", "");
            int i10 = 0;
            while (true) {
                if (i10 >= this.f13063i.size()) {
                    break;
                } else if (this.f13063i.get(i10).trim().equals(optString)) {
                    z10 = true;
                    break;
                } else {
                    i10++;
                }
            }
            bVar.f13065e.setChecked(z10);
            String c10 = new n.d().c(o10.k());
            bVar.f13066f.setBackgroundColor(Color.parseColor(c10));
            bVar.f13064d.setTextColor(Color.parseColor(this.f13062h));
            G(bVar.f13065e, Color.parseColor(this.f13062h));
            bVar.f13067g.setCardElevation(1.0f);
            bVar.itemView.setOnFocusChangeListener(new k(this, bVar, o10, c10));
            bVar.f13067g.setOnKeyListener(new l(bVar));
            bVar.f13065e.setOnCheckedChangeListener(new m(this, bVar, optString));
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e10.getMessage());
        }
    }

    public int getItemCount() {
        return this.f13061g.length();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        H((b) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_tv_purpose_filter_item, viewGroup, false));
    }
}
