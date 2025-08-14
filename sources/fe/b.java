package fe;

import ag.b;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.pokerstars.casinog.views.PinView;
import com.pokerstars.mf.g3;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.ScreenType;
import fe.i;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import we.i2;

public abstract class b {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f25326c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static boolean f25327d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static a.C0365a f25328e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static ag.b f25329f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f25330a;

    /* renamed from: b  reason: collision with root package name */
    private i f25331b;

    public static final class a {

        /* renamed from: fe.b$a$a  reason: collision with other inner class name */
        public static final class C0365a implements b.a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private WeakReference<b> f25332a = new WeakReference<>((Object) null);

            public void a() {
                b bVar;
                if (b.f25326c.c() && (bVar = this.f25332a.get()) != null) {
                    bVar.g(false);
                    b.v(bVar, 0, 1, (Object) null);
                }
            }

            public final void b(b bVar) {
                this.f25332a = new WeakReference<>(bVar);
            }

            public Fragment getFragment() {
                b bVar = this.f25332a.get();
                if (bVar != null) {
                    return bVar.h();
                }
                return null;
            }

            public void onSuccess(@NotNull String str) {
                b bVar = this.f25332a.get();
                if (bVar != null) {
                    bVar.q(str);
                }
            }
        }

        /* renamed from: fe.b$a$b  reason: collision with other inner class name */
        public static final class C0366b implements PinView.a.C0475a {

            /* renamed from: a  reason: collision with root package name */
            private final Button f25333a;

            public C0366b(Button button) {
                this.f25333a = button;
            }

            public void a(@NotNull CharSequence charSequence) {
            }

            public void b() {
                i2.f28687a.y(this.f25333a);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ag.b a() {
            return b.f25329f;
        }

        public final C0365a b() {
            return b.f25328e;
        }

        public final boolean c() {
            return b.f25327d;
        }

        public final void d(@NotNull b bVar) {
            f(new C0365a());
            C0365a b10 = b();
            if (b10 != null) {
                b10.b(bVar);
                a aVar = b.f25326c;
                aVar.e(new ag.b(new WeakReference(aVar.b())));
                ag.b a10 = aVar.a();
                boolean z10 = true;
                if (a10 == null || !a10.b()) {
                    z10 = false;
                }
                if (!z10) {
                    b10.a();
                }
            }
        }

        public final void e(ag.b bVar) {
            b.f25329f = bVar;
        }

        public final void f(C0365a aVar) {
            b.f25328e = aVar;
        }
    }

    public b(@NotNull String str) {
        this.f25330a = str;
    }

    /* access modifiers changed from: private */
    public static final boolean s(b bVar, TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 2 && i10 != 4 && i10 != 5) {
            return false;
        }
        i2.l(textView);
        bVar.p();
        return true;
    }

    public static /* synthetic */ void v(b bVar, long j10, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                j10 = 600;
            }
            bVar.u(j10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: requestPasswordFocus");
    }

    public void g(boolean z10) {
    }

    public final i h() {
        return this.f25331b;
    }

    /* access modifiers changed from: protected */
    public EditText i() {
        return null;
    }

    public boolean j() {
        return false;
    }

    @NotNull
    public final String k() {
        return this.f25330a;
    }

    public final void l(@NotNull i iVar) {
        this.f25331b = iVar;
    }

    public abstract View m(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    public abstract void n();

    public final void o() {
        this.f25331b = null;
    }

    public void p() {
    }

    public void q(String str) {
    }

    public final void r() {
        EditText i10 = i();
        if (i10 != null) {
            i10.setOnEditorActionListener(new a(this));
        }
    }

    public final void t(@NotNull i.d dVar) {
        if (this.f25331b != null) {
            Navigator.PresentationRequest presentationRequest = new Navigator.PresentationRequest(ScreenType.SECONDARY, i.f25346j0.c(dVar), (Navigator.AnimationType) null, (Navigator.OnCompletedListener) null, (Class) null, (Object) null, 60, (DefaultConstructorMarker) null);
            presentationRequest.setParentFragment(this.f25331b);
            g3.w(presentationRequest);
        }
    }

    public void u(long j10) {
    }

    public void w(boolean z10) {
    }

    public abstract void x(@NotNull View view);
}
