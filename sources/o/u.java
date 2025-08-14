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
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import fd.d;
import fd.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p.c;
import q.a0;

public class u extends RecyclerView.h<b> {

    /* renamed from: f  reason: collision with root package name */
    public final a f13096f;

    /* renamed from: g  reason: collision with root package name */
    public JSONArray f13097g;

    /* renamed from: h  reason: collision with root package name */
    public String f13098h;

    /* renamed from: i  reason: collision with root package name */
    public Map<String, String> f13099i = new HashMap();

    public interface a {
    }

    public static class b extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public final TextView f13100d;

        /* renamed from: e  reason: collision with root package name */
        public final CheckBox f13101e;

        /* renamed from: f  reason: collision with root package name */
        public final LinearLayout f13102f;

        /* renamed from: g  reason: collision with root package name */
        public CardView f13103g;

        public b(View view) {
            super(view);
            this.f13100d = (TextView) view.findViewById(d.ot_tv_filter_purpose);
            this.f13101e = (CheckBox) view.findViewById(d.ot_tv_filter_item_cb);
            this.f13102f = (LinearLayout) view.findViewById(d.ot_tv_filter_item_layout);
            this.f13103g = (CardView) view.findViewById(d.ot_tv_filter_item_card);
        }
    }

    public u(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull Map<String, String> map, @NonNull a aVar) {
        this.f13097g = jSONArray;
        this.f13098h = str;
        this.f13096f = aVar;
        this.f13099i = new HashMap(map);
    }

    /* access modifiers changed from: private */
    public void J(b bVar, String str, String str2, CompoundButton compoundButton, boolean z10) {
        String str3;
        if (!bVar.f13101e.isChecked()) {
            this.f13099i.remove(str);
            ((a0) this.f13096f).R = this.f13099i;
            str3 = "Purposes Removed : " + str;
        } else if (!this.f13099i.containsKey(str)) {
            this.f13099i.put(str, str2);
            ((a0) this.f13096f).R = this.f13099i;
            str3 = "Purposes Added : " + str;
        } else {
            return;
        }
        OTLogger.a(4, "OneTrust", str3);
    }

    /* access modifiers changed from: private */
    public void K(b bVar, c cVar, String str, View view, boolean z10) {
        if (z10) {
            bVar.f13102f.setBackgroundColor(Color.parseColor(cVar.f13298k.f14151y.f14045i));
            bVar.f13100d.setTextColor(Color.parseColor(cVar.f13298k.f14151y.f14046j));
            H(bVar.f13101e, Color.parseColor(cVar.f13298k.f14151y.f14046j));
            bVar.f13103g.setCardElevation(6.0f);
            return;
        }
        bVar.f13102f.setBackgroundColor(Color.parseColor(str));
        bVar.f13100d.setTextColor(Color.parseColor(this.f13098h));
        H(bVar.f13101e, Color.parseColor(this.f13098h));
        bVar.f13103g.setCardElevation(1.0f);
    }

    public static /* synthetic */ boolean L(b bVar, View view, int i10, KeyEvent keyEvent) {
        if (n.d.a(i10, keyEvent) != 21) {
            return false;
        }
        CheckBox checkBox = bVar.f13101e;
        checkBox.setChecked(!checkBox.isChecked());
        return false;
    }

    @Nullable
    public Map<String, String> G() {
        OTLogger.a(4, "OneTrust", "Purposes to pass on apply filters : " + this.f13099i);
        return this.f13099i;
    }

    public void H(@NonNull CheckBox checkBox, int i10) {
        checkBox.setButtonTintList(new ColorStateList(new int[][]{new int[]{16842912}, new int[0]}, new int[]{i10, i10}));
    }

    public void I(b bVar) {
        boolean z10 = false;
        bVar.setIsRecyclable(false);
        try {
            c o10 = c.o();
            JSONObject jSONObject = this.f13097g.getJSONObject(bVar.getAdapterPosition());
            bVar.f13100d.setText(jSONObject.getString("GroupName"));
            String optString = jSONObject.optString("CustomGroupId", "");
            if (G() != null) {
                z10 = G().containsKey(optString);
            }
            bVar.f13101e.setChecked(z10);
            String c10 = new n.d().c(o10.k());
            bVar.f13102f.setBackgroundColor(Color.parseColor(c10));
            bVar.f13100d.setTextColor(Color.parseColor(this.f13098h));
            H(bVar.f13101e, Color.parseColor(this.f13098h));
            bVar.f13103g.setCardElevation(1.0f);
            bVar.itemView.setOnFocusChangeListener(new r(this, bVar, o10, c10));
            bVar.f13103g.setOnKeyListener(new s(bVar));
            bVar.f13101e.setOnCheckedChangeListener(new t(this, bVar, optString, jSONObject.getString("Type")));
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while parsing " + e10.getMessage());
        }
    }

    public int getItemCount() {
        return this.f13097g.length();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        I((b) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_tv_purpose_filter_item, viewGroup, false));
    }
}
