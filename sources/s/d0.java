package s;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import e.c0;
import fd.e;
import java.util.List;
import java.util.Objects;
import m.d;
import r.c;
import r.x;
import v.b;

public class d0 extends RecyclerView.h<a> implements l.a {

    /* renamed from: f  reason: collision with root package name */
    public String f14325f;

    /* renamed from: g  reason: collision with root package name */
    public String f14326g;

    /* renamed from: h  reason: collision with root package name */
    public int f14327h = -1;

    /* renamed from: i  reason: collision with root package name */
    public RadioButton f14328i;

    /* renamed from: j  reason: collision with root package name */
    public List<d> f14329j;

    /* renamed from: k  reason: collision with root package name */
    public c0 f14330k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f14331l;

    /* renamed from: m  reason: collision with root package name */
    public String f14332m;

    /* renamed from: n  reason: collision with root package name */
    public x f14333n;

    public static class a extends RecyclerView.f0 {

        /* renamed from: d  reason: collision with root package name */
        public CheckBox f14334d;

        /* renamed from: e  reason: collision with root package name */
        public RadioButton f14335e;

        public a(View view) {
            super(view);
            this.f14334d = (CheckBox) view.findViewById(fd.d.multi_selection);
            this.f14335e = (RadioButton) view.findViewById(fd.d.single_selection);
        }
    }

    public d0(@NonNull List<d> list, @NonNull String str, String str2, @NonNull c0 c0Var, boolean z10, String str3, x xVar) {
        this.f14329j = list;
        this.f14326g = str;
        this.f14325f = str2;
        this.f14330k = c0Var;
        this.f14331l = z10;
        this.f14333n = xVar;
        this.f14332m = str3;
    }

    public static void H(@NonNull c cVar, @Nullable String str, @NonNull TextView textView) {
        if (!b.c.o(str)) {
            textView.setTextColor(Color.parseColor(str));
        }
        String str2 = cVar.f13999a.f14060b;
        if (!b.c.o(str2)) {
            textView.setTextSize(Float.parseFloat(str2));
        }
    }

    /* access modifiers changed from: private */
    public void K(a aVar, int i10, View view) {
        String str;
        d dVar;
        if (aVar.f14334d.isChecked()) {
            c0 c0Var = this.f14330k;
            String str2 = this.f14329j.get(i10).f12166l;
            String str3 = this.f14329j.get(i10).f12155a;
            Objects.requireNonNull(str3);
            c0Var.t(str2, str3, true);
            dVar = this.f14329j.get(i10);
            str = "OPT_IN";
        } else {
            c0 c0Var2 = this.f14330k;
            String str4 = this.f14329j.get(i10).f12166l;
            String str5 = this.f14329j.get(i10).f12155a;
            Objects.requireNonNull(str5);
            c0Var2.t(str4, str5, false);
            dVar = this.f14329j.get(i10);
            str = "OPT_OUT";
        }
        dVar.f12162h = str;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(a aVar, View view) {
        RadioButton radioButton = this.f14328i;
        if (radioButton != null) {
            radioButton.setChecked(false);
        }
        aVar.f14335e.setChecked(true);
        this.f14328i = aVar.f14335e;
    }

    /* access modifiers changed from: private */
    public void M(a aVar, int i10, View view) {
        String str;
        d dVar;
        if (aVar.f14334d.isChecked()) {
            this.f14330k.g(this.f14329j.get(i10).f12165k, this.f14329j.get(i10).f12163i, true, this.f14329j.get(i10).f12155a);
            dVar = this.f14329j.get(i10);
            str = "OPT_IN";
        } else {
            this.f14330k.g(this.f14329j.get(i10).f12165k, this.f14329j.get(i10).f12163i, false, this.f14329j.get(i10).f12155a);
            dVar = this.f14329j.get(i10);
            str = "OPT_OUT";
        }
        dVar.f12162h = str;
    }

    public void I(a aVar) {
        int adapterPosition = aVar.getAdapterPosition();
        aVar.f14334d.setEnabled(this.f14331l);
        c cVar = this.f14333n.f14138l;
        H(cVar, this.f14332m, aVar.f14334d);
        H(cVar, this.f14332m, aVar.f14335e);
        if (this.f14331l) {
            b.d(aVar.f14334d, Color.parseColor(this.f14332m), Color.parseColor(this.f14332m));
        }
        b.d(aVar.f14335e, Color.parseColor(this.f14332m), Color.parseColor(this.f14332m));
        boolean z10 = true;
        if (this.f14326g.equals("customPrefOptionType")) {
            if ("MULTI_CHOICE".equals(this.f14325f)) {
                aVar.f14335e.setVisibility(8);
                aVar.f14334d.setVisibility(0);
                aVar.f14334d.setText(this.f14329j.get(adapterPosition).f12159e);
                CheckBox checkBox = aVar.f14334d;
                if (this.f14330k.b(this.f14329j.get(adapterPosition).f12155a, this.f14329j.get(adapterPosition).f12164j, this.f14329j.get(adapterPosition).f12165k) != 1) {
                    z10 = false;
                }
                checkBox.setChecked(z10);
                J(aVar, adapterPosition);
            } else if ("SINGLE_CHOICE".equals(this.f14325f)) {
                aVar.f14335e.setText(this.f14329j.get(adapterPosition).f12159e);
                aVar.f14335e.setTag(Integer.valueOf(adapterPosition));
                RadioButton radioButton = aVar.f14335e;
                if (adapterPosition != this.f14327h) {
                    z10 = false;
                }
                radioButton.setChecked(z10);
                aVar.f14334d.setVisibility(8);
                aVar.f14335e.setVisibility(0);
                if (this.f14328i == null) {
                    aVar.f14335e.setChecked(this.f14329j.get(adapterPosition).f12162h.equals("OPT_IN"));
                    this.f14328i = aVar.f14335e;
                }
            }
            aVar.f14335e.setOnClickListener(new a0(this, aVar));
        } else if (this.f14326g.equals("topicOptionType") && this.f14325f.equals("null")) {
            aVar.f14335e.setVisibility(8);
            aVar.f14334d.setVisibility(0);
            aVar.f14334d.setText(this.f14329j.get(adapterPosition).f12157c);
            CheckBox checkBox2 = aVar.f14334d;
            if (this.f14330k.a(this.f14329j.get(adapterPosition).f12155a, this.f14329j.get(adapterPosition).f12164j) != 1) {
                z10 = false;
            }
            checkBox2.setChecked(z10);
            aVar.f14334d.setOnClickListener(new b0(this, aVar, adapterPosition));
        }
    }

    public final void J(a aVar, int i10) {
        aVar.f14334d.setOnClickListener(new c0(this, aVar, i10));
    }

    public void a(int i10) {
        if (i10 == 4) {
            notifyDataSetChanged();
        }
    }

    public int getItemCount() {
        return this.f14329j.size();
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.f0 f0Var, int i10) {
        I((a) f0Var);
    }

    @NonNull
    public RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(e.ot_uc_purposes_options_item, viewGroup, false));
    }
}
