package ga;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.s;
import androidx.fragment.app.s0;
import androidx.lifecycle.b1;
import androidx.lifecycle.e0;
import androidx.lifecycle.x0;
import androidx.recyclerview.widget.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b,\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0002H\u0002J$\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0002H\u0016R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0013R\u0014\u0010+\u001a\u00020\u00128BX\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u00060"}, d2 = {"Lga/a;", "Landroidx/fragment/app/Fragment;", "", "I0", "E0", "F0", "H0", "J0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "onStart", "onDestroyView", "Lia/b;", "I", "Lia/b;", "_binding", "Lka/e;", "K", "Lka/e;", "lpAppointmentInfo", "Lka/a;", "L", "Lka/a;", "viewModel", "Lka/b;", "O", "Lka/b;", "viewModelFactory", "Lha/b;", "P", "Lha/b;", "appointmentListAdapter", "", "Q", "mOldOrientation", "G0", "()Lia/b;", "binding", "<init>", "()V", "S", "a", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class a extends Fragment {
    /* access modifiers changed from: private */
    @NotNull
    public static final String R = R;
    public static final C0367a S = new C0367a((DefaultConstructorMarker) null);
    private ia.b I;
    /* access modifiers changed from: private */
    public ka.e K;
    /* access modifiers changed from: private */
    public ka.a L;
    private ka.b O;
    /* access modifiers changed from: private */
    public ha.b P;
    private int Q = -1;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006XD¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lga/a$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: ga.a$a  reason: collision with other inner class name */
    public static final class C0367a {
        private C0367a() {
        }

        public /* synthetic */ C0367a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return a.R;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 4, 0})
    static final class b<T> implements e0<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f25379a;

        b(a aVar) {
            this.f25379a = aVar;
        }

        /* renamed from: a */
        public final void onChanged(String str) {
            this.f25379a.G0().f26105j.setText(str);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 4, 0})
    static final class c<T> implements e0<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f25380a;

        c(a aVar) {
            this.f25380a = aVar;
        }

        /* renamed from: a */
        public final void onChanged(String str) {
            this.f25380a.G0().f26104i.setText(str);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 4, 0})
    static final class d<T> implements e0<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f25381a;

        d(a aVar) {
            this.f25381a = aVar;
        }

        /* renamed from: a */
        public final void onChanged(Boolean bool) {
            if (bool != null) {
                this.f25381a.G0().f26101f.setEnabled(bool.booleanValue());
            }
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/lang/String;)V"}, k = 3, mv = {1, 4, 0})
    static final class e<T> implements e0<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f25382a;

        e(a aVar) {
            this.f25382a = aVar;
        }

        /* renamed from: a */
        public final void onChanged(String str) {
            this.f25382a.G0().f26106k.setText(str);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "Lka/c;", "kotlin.jvm.PlatformType", "it", "", "a", "(Ljava/util/List;)V"}, k = 3, mv = {1, 4, 0})
    static final class f<T> implements e0<List<? extends ka.c>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f25383a;

        f(a aVar) {
            this.f25383a = aVar;
        }

        /* renamed from: a */
        public final void onChanged(List<ka.c> list) {
            if (list != null) {
                this.f25383a.P.submitList(list);
                this.f25383a.P.notifyDataSetChanged();
                ja.b bVar = ja.b.f26250b;
                String a10 = a.S.a();
                bVar.b(a10, "Loaded " + list.size() + " appointment slots into the view");
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/liveperson/lpappointmentscheduler/AppointmentSchedulerFragment$initViews$1$1"}, k = 3, mv = {1, 1, 16})
    static final class g implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f25384a;

        g(a aVar) {
            this.f25384a = aVar;
        }

        public final void onClick(View view) {
            this.f25384a.F0();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick", "com/liveperson/lpappointmentscheduler/AppointmentSchedulerFragment$initViews$1$2"}, k = 3, mv = {1, 1, 16})
    static final class h implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f25385a;

        h(a aVar) {
            this.f25385a = aVar;
        }

        public final void onClick(View view) {
            b d10;
            ka.c value = this.f25385a.L.E().getValue();
            if (value != null) {
                ja.b bVar = ja.b.f26250b;
                String a10 = a.S.a();
                bVar.d(a10, "Consumer confirmed appointment: " + value);
                ka.e B0 = this.f25385a.K;
                if (!(B0 == null || (d10 = B0.d()) == null)) {
                    d10.b(value);
                }
            }
            this.f25385a.F0();
        }
    }

    private final void E0() {
        ja.b.f26250b.b(R, "addViewModelObservers: Setting LiveData observers");
        this.L.D().observe(getViewLifecycleOwner(), new b(this));
        this.L.C().observe(getViewLifecycleOwner(), new c(this));
        this.L.G().observe(getViewLifecycleOwner(), new d(this));
        this.L.F().observe(getViewLifecycleOwner(), new e(this));
        this.L.B().observe(getViewLifecycleOwner(), new f(this));
    }

    /* access modifiers changed from: private */
    public final void F0() {
        FragmentManager supportFragmentManager;
        s0 q10;
        s0 p10;
        b bVar;
        b d10;
        ka.e eVar = this.K;
        if (eVar != null) {
            if (eVar != null) {
                bVar = eVar.d();
            } else {
                bVar = null;
            }
            if (bVar != null) {
                ka.e eVar2 = this.K;
                if (!(eVar2 == null || (d10 = eVar2.d()) == null)) {
                    d10.w();
                }
                J0();
            }
        }
        s activity = getActivity();
        if (!(activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (q10 = supportFragmentManager.q()) == null || (p10 = q10.p(this)) == null)) {
            p10.i();
        }
        J0();
    }

    /* access modifiers changed from: private */
    public final ia.b G0() {
        ia.b bVar = this.I;
        if (bVar == null) {
            Intrinsics.j();
        }
        return bVar;
    }

    private final void H0() {
        String str;
        int i10 = getResources().getConfiguration().orientation;
        ja.b bVar = ja.b.f26250b;
        String str2 = R;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("holdCurrentOrientation: config = ");
        if (i10 == 1) {
            str = "Configuration.ORIENTATION_PORTRAIT";
        } else {
            str = "Configuration.ORIENTATION_LANDSCAPE";
        }
        sb2.append(str);
        bVar.b(str2, sb2.toString());
        bVar.b(str2, "holdCurrentOrientation: old orientation = " + requireActivity().getRequestedOrientation());
        if (this.Q == -1) {
            this.Q = requireActivity().getRequestedOrientation();
        }
        bVar.b(str2, "holdCurrentOrientation: Getting old orientation: " + this.Q);
        if (i10 == 1) {
            requireActivity().setRequestedOrientation(1);
        } else if (i10 == 2) {
            requireActivity().setRequestedOrientation(0);
        }
    }

    private final void I0() {
        ja.b bVar = ja.b.f26250b;
        String str = R;
        bVar.b(str, "initViews: Initializing views");
        ia.b G0 = G0();
        if (getContext() != null) {
            G0.f26100e.d(requireContext(), this.L, this.K);
            G0.f26102g.setOnClickListener(new g(this));
            G0.f26101f.setOnClickListener(new h(this));
            return;
        }
        bVar.c(str, "initViews: context is null. Closing Appointment Scheduler");
        F0();
    }

    private final void J0() {
        ja.b bVar = ja.b.f26250b;
        String str = R;
        bVar.b(str, "restoreOriginalOrientation: oldOrientation = " + this.Q);
        requireActivity().setRequestedOrientation(this.Q);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ka.e eVar;
        this.I = ia.b.c(layoutInflater, viewGroup, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            eVar = (ka.e) arguments.getParcelable("LPAppointmentInitInfo");
        } else {
            eVar = null;
        }
        this.K = eVar;
        if (eVar == null) {
            ja.b.f26250b.f(R, "LPAppointmentInfo is null. Closing Appointment Scheduler");
            F0();
        } else {
            if (eVar == null) {
                Intrinsics.j();
            }
            ka.b bVar = new ka.b(eVar);
            this.O = bVar;
            this.L = (ka.a) new x0((b1) this, (x0.b) bVar).a(ka.a.class);
            ka.e eVar2 = this.K;
            if (eVar2 == null) {
                Intrinsics.j();
            }
            this.P = new ha.b(eVar2);
            G0().f26097b.setAdapter(this.P);
            G0().f26097b.addItemDecoration(new i(requireContext(), 1));
            E0();
            I0();
        }
        return G0().b();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.I = null;
    }

    public void onStart() {
        super.onStart();
        H0();
    }
}
