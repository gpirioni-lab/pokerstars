package ka;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.u0;
import ga.c;
import ja.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010,\u001a\u00020)¢\u0006\u0004\b7\u00108J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u000b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bJ\u001e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\u0004H\u0014R\u001a\u0010\u0015\u001a\u00020\b8\u0006XD¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\"\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020 0\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\u0018R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\u0012R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\b0-8F¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0-8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010/R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0-8F¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u001c0-8F¢\u0006\u0006\u001a\u0004\b2\u0010/R\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00020-8F¢\u0006\u0006\u001a\u0004\b4\u0010/R\u001d\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020 0-8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010/¨\u00069"}, d2 = {"Lka/a;", "Landroidx/lifecycle/u0;", "Lka/c;", "appointment", "", "L", "H", "J", "", "date", "M", "K", "headerDate", "weekDate", "selectedDate", "I", "onCleared", "B", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroidx/lifecycle/d0;", "C", "Landroidx/lifecycle/d0;", "_headerTitle", "_headerDate", "_weekDate", "", "_isAppointmentSelected", "O", "_selectedAppointmentSlot", "", "P", "_currentAppointmentSlots", "Lga/c;", "Q", "Lga/c;", "appointmentSelectionListener", "R", "currentSelectedDate", "Lka/e;", "S", "Lka/e;", "lpAppointmentInfo", "Landroidx/lifecycle/LiveData;", "D", "()Landroidx/lifecycle/LiveData;", "headerTitle", "F", "G", "isAppointmentSelected", "E", "selectedAppointmentSlot", "currentAppointmentSlots", "<init>", "(Lka/e;)V", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
public final class a extends u0 {
    @NotNull
    private final String B = "AppointmentSchedulerViewModel";
    private d0<String> C = new d0<>();
    private d0<String> I = new d0<>();
    private d0<String> K = new d0<>();
    /* access modifiers changed from: private */
    public d0<Boolean> L = new d0<>();
    private d0<c> O = new d0<>();
    private d0<List<c>> P = new d0<>();
    private c Q;
    private String R = "";
    private final e S;

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"ka/a$a", "Lga/c;", "Lka/c;", "appointment", "", "a", "AppointmentScheduler_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: ka.a$a  reason: collision with other inner class name */
    public static final class C0382a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f26418a;

        C0382a(a aVar) {
            this.f26418a = aVar;
        }

        public void a(@NotNull c cVar) {
            this.f26418a.L(cVar);
            this.f26418a.L.setValue(Boolean.TRUE);
        }
    }

    public a(@NotNull e eVar) {
        this.S = eVar;
        this.C.setValue(eVar.i());
        J();
        H();
    }

    private final void H() {
        b.f26250b.b(this.B, "observeAppointmentSelection: Subscribe to appointment selection");
        this.S.n(this.Q);
    }

    private final void J() {
        this.Q = new C0382a(this);
    }

    /* access modifiers changed from: private */
    public final void L(c cVar) {
        this.O.setValue(cVar);
    }

    @NotNull
    public final LiveData<List<c>> B() {
        return this.P;
    }

    @NotNull
    public final LiveData<String> C() {
        return this.I;
    }

    @NotNull
    public final LiveData<String> D() {
        return this.C;
    }

    @NotNull
    public final LiveData<c> E() {
        return this.O;
    }

    @NotNull
    public final LiveData<String> F() {
        return this.K;
    }

    @NotNull
    public final LiveData<Boolean> G() {
        return this.L;
    }

    public final void I(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        if (!Intrinsics.a(this.R, str3)) {
            K(str);
            M(str2);
            this.P.setValue(this.S.e().get(str3));
            this.L.setValue(Boolean.FALSE);
            L((c) null);
            this.S.b();
            this.R = str3;
        }
    }

    public final void K(String str) {
        this.I.postValue(str);
    }

    public final void M(String str) {
        this.K.postValue(str);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b.f26250b.b(this.B, "onCleared: Clear appointment selection subscription");
        this.S.o(this.Q);
    }
}
