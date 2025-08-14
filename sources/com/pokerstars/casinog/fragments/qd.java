package com.pokerstars.casinog.fragments;

import ae.e0;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.l;
import androidx.appcompat.app.m;
import androidx.appcompat.app.n;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;

public final class qd extends n {
    /* access modifiers changed from: private */
    @NotNull
    public final String[] I = {"PR", "QA", "UAT", "GLI", "QA_RELEASE", "QA_RELEASE_EXT", "QA_CORE", "QA_LOAD", "QACOREUS", "MINI_10", "MINI_11", "MINI_13", "MINI_14", "MINI_50", "MINI_51", "MINI_52", "MINI_53", "MINI_54", "MINI_55", "MINI_56", "MINI_57", "MINI_58", "MINI_59", "MINI_60", "MINI_61"};
    private e0 K;

    public final class a extends RecyclerView.h<C0347a> {
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final Function0<Unit> f24383f;

        /* renamed from: com.pokerstars.casinog.fragments.qd$a$a  reason: collision with other inner class name */
        public final class C0347a extends RecyclerView.f0 {

            /* renamed from: d  reason: collision with root package name */
            private TextView f24385d;

            /* renamed from: e  reason: collision with root package name */
            private ImageView f24386e;

            public C0347a(@NotNull View view) {
                super(view);
                this.f24385d = (TextView) view.findViewById(m1.env_text);
                this.f24386e = (ImageView) view.findViewById(m1.env_checked);
            }

            public final ImageView m() {
                return this.f24386e;
            }

            public final TextView n() {
                return this.f24385d;
            }
        }

        public a(@NotNull Function0<Unit> function0) {
            this.f24383f = function0;
        }

        /* access modifiers changed from: private */
        public static final void G(String str, a aVar, View view) {
            f4.f31157e.a().C("mfprefs_environment", str);
            Toast.makeText(f0.y0(), "Restart app to apply changes", 1).show();
            aVar.f24383f.invoke();
        }

        /* renamed from: F */
        public void onBindViewHolder(@NotNull C0347a aVar, int i10) {
            int i11;
            String r10 = f4.f31157e.a().r("mfprefs_environment");
            String str = qd.this.I[i10];
            TextView n10 = aVar.n();
            if (n10 != null) {
                n10.setText(str);
            }
            ImageView m10 = aVar.m();
            if (m10 != null) {
                if (Intrinsics.a(str, r10)) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                m10.setVisibility(i11);
            }
            aVar.itemView.setOnClickListener(new pd(str, this));
        }

        @NotNull
        /* renamed from: H */
        public C0347a onCreateViewHolder(@NotNull ViewGroup viewGroup, int i10) {
            return new C0347a(LayoutInflater.from(viewGroup.getContext()).inflate(o1.environment_switch_item, viewGroup, false));
        }

        public int getItemCount() {
            return qd.this.I.length;
        }
    }

    public static final class b extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ qd f24388a;

        public static final class a extends l {

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ qd f24389d;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(qd qdVar) {
                super(true);
                this.f24389d = qdVar;
            }

            public void b() {
                g3.f(this.f24389d, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(qd qdVar, Context context, int i10) {
            super(context, i10);
            this.f24388a = qdVar;
        }

        /* access modifiers changed from: private */
        public static final void c(qd qdVar) {
            g3.f(qdVar, Navigator.AnimationType.NONE, (Navigator.OnCompletedListener) null);
        }

        /* access modifiers changed from: protected */
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            if (Build.VERSION.SDK_INT >= 33) {
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new rd(this.f24388a));
            } else {
                getOnBackPressedDispatcher().c(this, new a(this.f24388a));
            }
        }

        public void setCancelable(boolean z10) {
            super.setCancelable(false);
        }
    }

    static final class c extends t implements Function0<Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ qd f24390l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(qd qdVar) {
            super(0);
            this.f24390l = qdVar;
        }

        public final void invoke() {
            g3.f(this.f24390l, Navigator.AnimationType.SYMMETRIC, (Navigator.OnCompletedListener) null);
        }
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        return new b(this, requireContext(), getTheme());
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        e0 c10 = e0.c(layoutInflater, viewGroup, false);
        this.K = c10;
        return c10.b();
    }

    public void onDestroyView() {
        this.K = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        a aVar = new a(new c(this));
        e0 e0Var = this.K;
        if (e0Var != null) {
            e0Var.f19392b.setAdapter(aVar);
            e0Var.f19392b.addItemDecoration(new i(getContext(), 1));
        }
    }
}
