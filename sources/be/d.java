package be;

import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputLayout;
import com.pokerstars.casinog.fragments.q;
import com.pokerstars.casinog.views.MfInfoLabelView;
import com.pokerstars.mf.g3;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y6;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.Navigator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ld.f0;
import ld.m1;
import ld.o1;
import org.jetbrains.annotations.NotNull;
import sk.m;

public abstract class d extends q implements NavigationBarDelegate {
    @NotNull

    /* renamed from: f0  reason: collision with root package name */
    public static final a f20619f0 = new a((DefaultConstructorMarker) null);
    private RecyclerView O;
    private RecyclerView P;
    private TextInputLayout Q;
    private EditText R;
    private TextView S;
    private TextView T;
    private MfInfoLabelView X;
    private Button Y;
    @NotNull
    private final m Z = o.a(new e(this));
    @NotNull

    /* renamed from: a0  reason: collision with root package name */
    private final m f20620a0 = o.a(new b(this));

    public static final class a {

        /* renamed from: be.d$a$a  reason: collision with other inner class name */
        public static final class C0279a implements Navigator.OnCompletedListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Function0<Unit> f20621a;

            C0279a(Function0<Unit> function0) {
                this.f20621a = function0;
            }

            public void onCompleted(@NotNull Navigator.ActionResult actionResult) {
                this.f20621a.invoke();
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: protected */
        public final void a(@NotNull Fragment fragment, @NotNull Function0<Unit> function0) {
            g3.F(fragment, Navigator.AnimationType.DEFAULT, new C0279a(function0));
        }
    }

    static final class b extends t implements Function0<od.b<?>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f20622l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(d dVar) {
            super(0);
            this.f20622l = dVar;
        }

        @NotNull
        /* renamed from: b */
        public final od.b<?> invoke() {
            return this.f20622l.I0();
        }
    }

    public static final class c extends RecyclerView.u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f20623a;

        c(d dVar) {
            this.f20623a = dVar;
        }

        public void onScrollStateChanged(@NotNull RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            this.f20623a.Y0();
        }
    }

    /* renamed from: be.d$d  reason: collision with other inner class name */
    public static final class C0280d extends ue.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f20624a;

        C0280d(d dVar) {
            this.f20624a = dVar;
        }

        public void a(@NotNull String str) {
            this.f20624a.O0().getFilter().filter(str);
        }
    }

    static final class e extends t implements Function0<od.b<?>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f20625l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(d dVar) {
            super(0);
            this.f20625l = dVar;
        }

        /* renamed from: b */
        public final od.b<?> invoke() {
            return this.f20625l.J0();
        }
    }

    /* access modifiers changed from: private */
    public static final boolean U0(d dVar, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1) {
            return false;
        }
        view.performClick();
        dVar.Y0();
        return false;
    }

    /* access modifiers changed from: private */
    public static final void V0(d dVar, View view, boolean z10) {
        if (z10) {
            RecyclerView recyclerView = dVar.O;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            f0.M.postDelayed(new c(dVar), 50);
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(d dVar) {
        EditText editText = dVar.R;
        if (editText != null) {
            editText.requestFocus();
        }
    }

    protected static final void X0(@NotNull Fragment fragment, @NotNull Function0<Unit> function0) {
        f20619f0.a(fragment, function0);
    }

    /* access modifiers changed from: private */
    public final void Y0() {
        int i10;
        Editable text;
        if (k1.UNI_CLIENT.off()) {
            RecyclerView recyclerView = this.P;
            int i11 = 0;
            if (recyclerView != null) {
                i10 = recyclerView.computeVerticalScrollOffset();
            } else {
                i10 = 0;
            }
            EditText editText = this.R;
            boolean z10 = true;
            if (!(editText == null || (text = editText.getText()) == null || text.length() == 0)) {
                z10 = false;
            }
            RecyclerView recyclerView2 = this.O;
            if (recyclerView2 != null) {
                if (i10 != 0 || !z10) {
                    i11 = 8;
                }
                recyclerView2.setVisibility(i11);
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract od.b<?> I0();

    /* access modifiers changed from: protected */
    public abstract od.b<?> J0();

    /* access modifiers changed from: protected */
    public final Button K0() {
        return this.Y;
    }

    /* access modifiers changed from: protected */
    public final TextView L0() {
        return this.S;
    }

    /* access modifiers changed from: protected */
    public final EditText M0() {
        return this.R;
    }

    /* access modifiers changed from: protected */
    public final MfInfoLabelView N0() {
        return this.X;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final od.b<?> O0() {
        return (od.b) this.f20620a0.getValue();
    }

    /* access modifiers changed from: protected */
    public RecyclerView.o P0() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final RecyclerView Q0() {
        return this.O;
    }

    /* access modifiers changed from: protected */
    public final od.b<?> R0() {
        return (od.b) this.Z.getValue();
    }

    /* access modifiers changed from: protected */
    public final TextInputLayout S0() {
        return this.Q;
    }

    /* access modifiers changed from: protected */
    public final TextView T0() {
        return this.T;
    }

    public boolean Z0() {
        return true;
    }

    public /* synthetic */ List getLeftButtons() {
        return com.pokerstars.mpbba.api.e.a(this);
    }

    @NotNull
    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return com.pokerstars.mpbba.api.e.b(this);
    }

    public String getTitleText() {
        return y6.f(i0());
    }

    public /* synthetic */ View getTitleView() {
        return com.pokerstars.mpbba.api.e.d(this);
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 0;
        View inflate = layoutInflater.inflate(o1.fragment_choice, viewGroup, false);
        this.O = (RecyclerView) inflate.findViewById(m1.preferredList);
        this.P = (RecyclerView) inflate.findViewById(m1.list);
        int i11 = m1.tilSearch;
        this.Q = (TextInputLayout) inflate.findViewById(i11);
        this.R = (EditText) inflate.findViewById(m1.etSearch);
        this.Q = (TextInputLayout) inflate.findViewById(i11);
        this.S = (TextView) inflate.findViewById(m1.f26672o3);
        this.T = (TextView) inflate.findViewById(m1.Eg);
        this.X = (MfInfoLabelView) inflate.findViewById(m1.infoLabelView);
        this.Y = (Button) inflate.findViewById(m1.confirmButton);
        RecyclerView recyclerView = this.O;
        if (recyclerView != null) {
            recyclerView.setAdapter(R0());
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        }
        RecyclerView recyclerView2 = this.P;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(O0());
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 1, false));
            recyclerView2.addOnScrollListener(new c(this));
            recyclerView2.setOnTouchListener(new a(this));
            RecyclerView.o P0 = P0();
            if (P0 != null) {
                recyclerView2.addItemDecoration(P0);
            }
        }
        TextInputLayout textInputLayout = this.Q;
        if (textInputLayout != null) {
            if (!Z0()) {
                i10 = 8;
            }
            textInputLayout.setVisibility(i10);
        }
        EditText editText = this.R;
        if (editText != null) {
            editText.setHint(z2.r("TXTWCL_Search", (String) null, (String) null, (String) null, (String) null, (String) null, 62, (Object) null));
            editText.addTextChangedListener(new C0280d(this));
            editText.setOnFocusChangeListener(new b(this));
        }
        return inflate;
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NotNull View view) {
        super.y0(view);
        com.pokerstars.casinog.views.d.K(view, w1.L(y7.e().h("@base-choice-style")));
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
