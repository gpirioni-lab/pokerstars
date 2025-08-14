package wd;

import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.pokerstars.mf.MfLobbyService;
import com.pokerstars.mf.MfRAMService;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.w1;
import com.pokerstars.mppoker.PKRRunItTwice;
import com.pokerstars.mppoker.PKRTimeBankTriggerOption;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ld.q1;
import org.jetbrains.annotations.NotNull;
import vf.b0;
import we.p1;

public final class a extends ud.a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final C0443a f28605a = new C0443a((DefaultConstructorMarker) null);

    /* renamed from: wd.a$a  reason: collision with other inner class name */
    public static final class C0443a {
        private C0443a() {
        }

        public /* synthetic */ C0443a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f28606a;

        b(int i10) {
            this.f28606a = i10;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            int i10 = this.f28606a;
            boolean z10 = false;
            if (i10 >= 0 && i10 < 4) {
                z10 = true;
            }
            if (z10) {
                b0.f40106c.C(PKRRunItTwice.swigToEnum(i10));
            }
        }
    }

    public static final class c extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f28607a;

        c(int i10) {
            this.f28607a = i10;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            int i10 = this.f28607a;
            boolean z10 = false;
            if (i10 >= 0 && i10 < 3) {
                z10 = true;
            }
            if (z10) {
                b0.f40106c.D(PKRTimeBankTriggerOption.swigToEnum(i10));
            }
        }
    }

    public static final class d extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f28608a;

        d(int i10) {
            this.f28608a = i10;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            int i10 = this.f28608a;
            boolean z10 = false;
            if (i10 >= 0 && i10 < 3) {
                z10 = true;
            }
            if (z10) {
                MfRAMService.R1().j6(MfRAMService.c0.values()[this.f28608a]);
            }
        }
    }

    public static final class e extends hf.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f28609a;

        e(int i10) {
            this.f28609a = i10;
        }

        /* access modifiers changed from: protected */
        public void a(Fragment fragment) {
            boolean z10;
            int i10 = this.f28609a;
            if (i10 < 0 || i10 >= 5) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                f4.f31157e.a().A("kBusinessEventsEndPoint", this.f28609a);
            }
            MfLobbyService.n1().t2(false);
        }
    }

    public hf.b a(@NotNull JsonObject jsonObject) {
        String C = p1.C(w1.z(jsonObject, "uuid"));
        switch (C.hashCode()) {
            case -1511501931:
                if (C.equals("action-set-rit-mode")) {
                    return new b((int) w1.w(jsonObject, "d", -1));
                }
                break;
            case -305973442:
                if (C.equals("action-set-time-bank-state")) {
                    return new c((int) w1.w(jsonObject, "d", -1));
                }
                break;
            case 159416179:
                if (C.equals("action-business-events-endpoint")) {
                    return new e(w1.r(jsonObject, "d", -1));
                }
                break;
            case 1934287871:
                if (C.equals("action-set-announcements-display")) {
                    return new d((int) w1.w(jsonObject, "d", -1));
                }
                break;
        }
        return null;
    }

    @NotNull
    public List<Integer> b() {
        return q.e(Integer.valueOf(q1.foundation_layouts_poker));
    }

    @NotNull
    public List<Integer> c() {
        return r.m(Integer.valueOf(q1.stylesheets_poker), Integer.valueOf(q1.stylesheets_poker_android));
    }
}
