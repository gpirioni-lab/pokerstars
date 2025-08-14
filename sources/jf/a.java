package jf;

import ce.s0;
import com.google.gson.JsonObject;
import com.pokerstars.mf.a3;
import com.pokerstars.mf.e;
import com.pokerstars.mf.f;
import com.pokerstars.mf.f4;
import com.pokerstars.mpbba.api.utils.Finishable;
import com.pokerstars.mpsrv.PYRAccountReinstateType;
import com.pokerstars.mpsrv.PYRLoginAction;
import com.pokerstars.mpsrv.VectorLimitInfo;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public abstract class a implements Finishable {

    /* renamed from: a  reason: collision with root package name */
    private C0674a f38920a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f38921b;

    /* renamed from: jf.a$a  reason: collision with other inner class name */
    public interface C0674a {

        /* renamed from: jf.a$a$a  reason: collision with other inner class name */
        public static final class C0675a {
            public static void a(@NotNull C0674a aVar) {
            }
        }

        void a();

        void onCompleted();
    }

    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f38922l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(0);
            this.f38922l = str;
        }

        @NotNull
        public final String invoke() {
            return String.valueOf(this.f38922l);
        }
    }

    public a() {
        this((C0674a) null, 1, (DefaultConstructorMarker) null);
    }

    public a(C0674a aVar) {
        this.f38920a = aVar;
    }

    public final void A(C0674a aVar) {
        this.f38920a = aVar;
    }

    public boolean B(@NotNull String str, @NotNull String str2, VectorLimitInfo vectorLimitInfo) {
        return false;
    }

    public boolean C(boolean z10, @NotNull PYRAccountReinstateType pYRAccountReinstateType) {
        l.f38944o.a().z0(new s0(z10, pYRAccountReinstateType), true);
        return true;
    }

    public boolean D() {
        return false;
    }

    public boolean E() {
        return false;
    }

    public boolean F(@NotNull String str, @NotNull String str2, String str3, @NotNull ArrayList<String> arrayList) {
        l.f38944o.a().z0(new t0(arrayList, this.f38920a), true);
        return true;
    }

    public boolean G() {
        return false;
    }

    public boolean H() {
        return false;
    }

    public boolean I() {
        l.f38944o.a().z0(new x0(), true);
        return true;
    }

    public boolean J(@NotNull String str) {
        if (!Intrinsics.a("sn.whatsnew", str)) {
            return false;
        }
        f4 a10 = f4.f31157e.a();
        a10.g();
        a10.C("POKERSTARSCASINONGWHATSNEW", "");
        a10.v();
        return false;
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public boolean f() {
        return false;
    }

    public void finish() {
        l.f38944o.a().o0();
    }

    public boolean g(String str, String str2, String str3) {
        l.f38944o.a().z0(new m(str, str2, str3, this.f38920a), false);
        return true;
    }

    public boolean h() {
        return false;
    }

    public boolean i(@NotNull String str) {
        return false;
    }

    public void j() {
    }

    @NotNull
    public final String k() {
        return getClass().getSimpleName();
    }

    public final C0674a l() {
        return this.f38920a;
    }

    public void m() {
    }

    public final void n() {
        String n10 = n0.b(getClass()).n();
        if (n10 != null) {
            a3.J(a3.f30956a, this, (f) null, (e) null, (f[]) null, new b("MF - Entering State: " + n10), 7, (Object) null);
        }
        if (!this.f38921b) {
            this.f38921b = true;
            m();
        }
        j();
    }

    public boolean o(boolean z10) {
        l.f38944o.a().u(z10, this.f38920a);
        return false;
    }

    public boolean p() {
        return false;
    }

    public boolean q() {
        l.f38944o.a().z0(new w(false, 1, (DefaultConstructorMarker) null), false);
        return true;
    }

    public boolean r(@NotNull String str) {
        return false;
    }

    public boolean s(@NotNull String str, @NotNull String str2, @NotNull PYRLoginAction pYRLoginAction) {
        return false;
    }

    public boolean t() {
        return false;
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName();
    }

    public boolean u(C0674a aVar) {
        return false;
    }

    public boolean v(C0674a aVar) {
        return false;
    }

    public boolean w() {
        l.f38944o.a().z0(new n0(), true);
        return true;
    }

    public boolean x(@NotNull JsonObject jsonObject) {
        return false;
    }

    public boolean y() {
        return false;
    }

    public boolean z(@NotNull String str, @NotNull String str2) {
        return false;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(C0674a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : aVar);
    }
}
